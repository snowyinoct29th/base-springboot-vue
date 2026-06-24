package com.app.module.log;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * AOP切面 — 拦截@Log注解的方法，自动记录操作日志
 */
@Aspect
@Component
@RequiredArgsConstructor
public class LogAspect {

    private final OperLogMapper logMapper;
    private final ObjectMapper objectMapper;

    @Around("@annotation(logAnno)")
    public Object around(ProceedingJoinPoint point, Log logAnno) throws Throwable {
        long start = System.currentTimeMillis();
        OperLog operLog = new OperLog();
        operLog.setModule(logAnno.module());
        operLog.setAction(logAnno.action());
        operLog.setMethod(point.getSignature().toShortString());

        try {
            String params = objectMapper.writeValueAsString(point.getArgs());
            operLog.setParams(params.length() > 2000 ? params.substring(0, 2000) : params);
        } catch (Exception ignored) {}

        // 获取IP
        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs != null) {
            HttpServletRequest request = attrs.getRequest();
            operLog.setIp(getIp(request));
        }

        // 获取当前用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof Long userId) {
            operLog.setUserId(userId);
        }

        Object result;
        try {
            result = point.proceed();
            operLog.setStatus(1);
        } catch (Throwable e) {
            operLog.setStatus(0);
            operLog.setErrorMsg(e.getMessage());
            throw e;
        } finally {
            operLog.setCostTime(System.currentTimeMillis() - start);
            logMapper.insert(operLog);
        }
        return result;
    }

    private String getIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty()) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
