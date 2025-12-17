package com.example.store.controller;


import com.example.store.mapper.ProductsMapper;
import com.example.store.pojo.Products;
import com.example.store.pojo.Result;
import com.example.store.service.IProductsService;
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
public class ProductsController {
    @Autowired
    private IProductsService productsService;

    //获取商品数据
    @GetMapping("/getallProducts")
    public Result getallProducts(){
        List<Products> products = productsService.list();
        return Result.success(products);
    }

    //更新商品
    @PostMapping ("/updateProducts")
    public Result updateProducts(@RequestBody Products products){
        productsService.updateById(products);
        return Result.success();
    }

    //添加商品
    @PostMapping("/addProducts")
    public Result addProducts(@RequestBody Products products){
        productsService.save(products);
        return Result.success();
    }

    //删除商品
    @PostMapping("/deleteProducts")
    public Result deleteProducts(@RequestBody Products products){
        productsService.removeById(products);
        return Result.success();
    }
}
