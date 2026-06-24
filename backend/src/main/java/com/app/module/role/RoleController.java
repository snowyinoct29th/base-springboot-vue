package com.app.module.role;

import com.app.common.PageResult;
import com.app.common.Result;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/role")
@RequiredArgsConstructor
public class RoleController {

    private final RoleMapper roleMapper;
    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/list")
    public Result<PageResult<Role>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<Role> result = roleMapper.selectPage(
                new Page<>(page, size),
                new LambdaQueryWrapper<Role>().orderByAsc(Role::getId));
        // 填充每个角色的菜单id列表
        result.getRecords().forEach(r ->
                r.setMenuIds(roleMapper.selectMenuIdsByRoleId(r.getId())));
        return Result.ok(PageResult.of(result));
    }

    @GetMapping("/all")
    public Result<List<Role>> all() {
        return Result.ok(roleMapper.selectList(null));
    }

    @PostMapping
    public Result<Void> create(@RequestBody Role role) {
        roleMapper.insert(role);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Role role) {
        role.setId(id);
        roleMapper.updateById(role);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        roleMapper.deleteById(id);
        jdbcTemplate.update("DELETE FROM sys_role_menu WHERE role_id = ?", id);
        return Result.ok();
    }

    /** 给角色分配菜单权限 */
    @PostMapping("/{id}/menus")
    @Transactional
    public Result<Void> assignMenus(@PathVariable Long id, @RequestBody List<Long> menuIds) {
        jdbcTemplate.update("DELETE FROM sys_role_menu WHERE role_id = ?", id);
        for (Long menuId : menuIds) {
            jdbcTemplate.update("INSERT INTO sys_role_menu(role_id, menu_id) VALUES(?, ?)", id, menuId);
        }
        return Result.ok();
    }

    /** 给用户分配角色 */
    @PostMapping("/assign/{userId}")
    @Transactional
    public Result<Void> assignRoles(@PathVariable Long userId, @RequestBody List<Long> roleIds) {
        jdbcTemplate.update("DELETE FROM sys_user_role WHERE user_id = ?", userId);
        for (Long roleId : roleIds) {
            jdbcTemplate.update("INSERT INTO sys_user_role(user_id, role_id) VALUES(?, ?)", userId, roleId);
        }
        return Result.ok();
    }
}
