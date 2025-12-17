package com.example.store.controller;


import com.example.store.pojo.Orders;
import com.example.store.pojo.Result;
import com.example.store.service.IOrdersService;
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
public class OrdersController {

    @Autowired
    private IOrdersService ordersService;

    //获取所有的订单
    @GetMapping("/getallorders")
    public Result getAllOrders(){
        List<Orders> orders = ordersService.list();
        return Result.success(orders);
    }

    //新增订单
    @PostMapping("/addOrders")
    public Result addOrders(@RequestBody Orders orders){
       ordersService.save(orders);
       return Result.success();
    }

    //修改订单
    @PostMapping("/updateOrders")
    public Result updateOrders(@RequestBody Orders orders){
        ordersService.updateById(orders);
        return Result.success();
    }

    //删除订单
    @PostMapping("/deleteOrders")
    public Result deleteOrders(@RequestBody Orders orders){
        ordersService.removeById(orders);
        return Result.success();
    }
}
