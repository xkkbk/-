package com.example.store.controller;


import com.example.store.pojo.Result;
import com.example.store.pojo.Users;
import com.example.store.service.IUsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 76EE15EC3260DE2E91C1B18FA40E81A6
 * @since 2025-11-01
 */
@RestController
public class UsersController {

    @Autowired
    private IUsersService usersService;

    //获取所有用户
    @GetMapping("/getallUsers")
    public Result getallUsers(){
        List<Users> users = usersService.list();
        return Result.success(users);
    }

    //新增用户
    @PostMapping("/addUsers")
    public Result addUsers(@RequestBody Users users){
        usersService.save(users);
        return Result.success();
    }

}
