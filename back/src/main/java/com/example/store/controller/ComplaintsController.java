package com.example.store.controller;


import com.example.store.pojo.Complaints;
import com.example.store.pojo.Result;
import com.example.store.service.IComplaintsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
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
public class ComplaintsController {
    @Autowired
    private IComplaintsService complaintsService;

    //获取所有的投诉
    @GetMapping("/getAllComplaints")
    public Result getAllComplaints(){
        List<Complaints> complaints = complaintsService.list();
        return Result.success(complaints);
    }


    //新增投诉
    @PostMapping("/addComplaints")
    public Result addComplaints(@RequestBody Complaints complaints){
        complaints.setSubmitdate(LocalDateTime.now());
        complaintsService.save(complaints);
        return Result.success();
    }

    //删除
    @PostMapping("/deleteComplaints")
    public Result deleteComplaints(@RequestBody Complaints complaints){
        complaintsService.removeById(complaints);
        return Result.success();
    }

    //更新
    @PostMapping("/updateComplaints")
    public Result updateComplaints(@RequestBody Complaints complaints){
        complaintsService.updateById(complaints);
        return Result.success();
    }
}
