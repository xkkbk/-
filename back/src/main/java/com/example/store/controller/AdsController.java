package com.example.store.controller;


import com.example.store.pojo.Ads;
import com.example.store.pojo.Result;
import com.example.store.service.IAdsService;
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
public class AdsController {
    @Autowired
    private IAdsService adsService;

    //获取所有的广告
    @GetMapping("/getallabs")
    public Result allAds(){
        List<Ads> ads = adsService.list();
        return Result.success(ads);
    }

    //更新广告
    @PostMapping("/updateAds")
    public Result updateAds(@RequestBody Ads ads){
        adsService.updateById(ads);
        return Result.success();
    }

    //删除广告
    @PostMapping("/deleteAds")
    public Result deleteAds(@RequestBody Ads ads){
        adsService.removeById(ads);
        return Result.success();
    }

    //添加广告
    @PostMapping("/addAds")
    public Result addAds(@RequestBody Ads ads){
        adsService.save(ads);
        return Result.success();
    }

}
