package com.example.controller;
/**
 * springboot
 * com.example.controller
 * 86138
 * 2023 12 28
 * 22 02
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/28 22:02
 **/

import com.example.common.Result;
import com.example.domain.Courses;
import com.example.domain.Items;
import com.example.service.ItemsService;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;
@CrossOrigin
@RestController
//@RequestMapping("/items")
public class ItemsController {
    @Autowired(required = false)
    private ItemsService itemsService;

    @GetMapping("/item")
    public Result itemsList(){
        List<Items> items=itemsService.findAlli();
        return Result.success(items);
    }

    //    新增数据
//    @PreAuthorize("hasAuthority('user:1')")
    @PostMapping("/item/add")
    public Result save(@RequestBody Items items){

        itemsService.savei(items);
        System.out.println("添加数据");
        return Result.success();
    }

    //    删除数据
    @DeleteMapping("/item/delete/{itemno}")
    public Result delete(@PathVariable String itemno ) throws IOException {
        itemsService.deletei(itemno);
        System.out.println("delete方法执行");
        return Result.success();
    }

//    根据id进行查找
@GetMapping("/item/select/{itemname}")
public Result select(@PathVariable String itemname){
    System.out.println("查找");
    List<Items> items=  itemsService.selecti(itemname);
    System.out.println("Test"+Result.success(items));
    return Result.success(items);
}
//    @GetMapping("/item/select/{itemno}")
//    public Result selectItems(@PathVariable String itemno){
//        Items items =itemsService.selecti(itemno);
//        return Result.success(items);
//    }

    //    更新
    @PutMapping("/item/update")
    public Result updateItem( @RequestBody Items items){
        itemsService.updatei(items);
        System.out.println(items);
        return Result.success();
    }

}
