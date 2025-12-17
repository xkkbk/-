package com.example.store.controller;


import com.example.store.pojo.Admins;
import com.example.store.pojo.Result;
import com.example.store.service.IAdminsService;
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
public class AdminsController {

    @Autowired
    private IAdminsService adminsService;

    //获取所有管理员
    @GetMapping("/getallAdmins")
    public Result getallAdmins(){
        List<Admins> admins = adminsService.list();
        return Result.success(admins);
    }

    //更新管理员
    @PostMapping("/updateAdmins")
    public Result updateAdmins(@RequestBody Admins admins){
        adminsService.updateById(admins);
        return Result.success();
    }
}
