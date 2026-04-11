package com.example.myblogs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.myblogs.entity.User;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {
    /**
     * 根据用户名查找用户
     * @param username 用户名
     * @return 用户信息
     */
    User findByUsername(String username);
}