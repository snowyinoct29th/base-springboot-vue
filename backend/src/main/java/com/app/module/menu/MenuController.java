package com.app.module.menu;

import com.app.common.Result;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuMapper menuMapper;

    /** 获取当前用户的菜单树（动态菜单渲染用） */
    @GetMapping("/user")
    public Result<List<Menu>> userMenus() {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<Menu> menus = menuMapper.selectMenusByUserId(userId);
        return Result.ok(buildTree(menus));
    }

    /** 获取全量菜单树（菜单管理用） */
    @GetMapping("/tree")
    public Result<List<Menu>> tree() {
        List<Menu> all = menuMapper.selectList(
                new LambdaQueryWrapper<Menu>().orderByAsc(Menu::getSort));
        return Result.ok(buildTree(all));
    }

    @PostMapping
    public Result<Void> create(@RequestBody Menu menu) {
        menuMapper.insert(menu);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Menu menu) {
        menu.setId(id);
        menuMapper.updateById(menu);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        menuMapper.deleteById(id);
        return Result.ok();
    }

    private List<Menu> buildTree(List<Menu> menus) {
        List<Menu> tree = new ArrayList<>();
        for (Menu menu : menus) {
            if (menu.getParentId() == null || menu.getParentId() == 0) {
                menu.setChildren(findChildren(menu.getId(), menus));
                tree.add(menu);
            }
        }
        return tree;
    }

    private List<Menu> findChildren(Long parentId, List<Menu> all) {
        List<Menu> children = new ArrayList<>();
        for (Menu menu : all) {
            if (parentId.equals(menu.getParentId())) {
                menu.setChildren(findChildren(menu.getId(), all));
                children.add(menu);
            }
        }
        return children;
    }
}
