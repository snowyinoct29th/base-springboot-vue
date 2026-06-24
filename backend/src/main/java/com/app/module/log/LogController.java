package com.app.module.log;

import com.app.common.PageResult;
import com.app.common.Result;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/log")
@RequiredArgsConstructor
public class LogController {

    private final OperLogMapper logMapper;

    @GetMapping("/list")
    public Result<PageResult<OperLog>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String module) {
        LambdaQueryWrapper<OperLog> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(module)) {
            wrapper.eq(OperLog::getModule, module);
        }
        wrapper.orderByDesc(OperLog::getCreateTime);
        Page<OperLog> result = logMapper.selectPage(new Page<>(page, size), wrapper);
        return Result.ok(PageResult.of(result));
    }
}
