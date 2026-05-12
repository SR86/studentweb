package com.example.controller;

/**
 * springboot
 * com.example.controller
 * 86138
 * 2023 12 29
 * 12 55
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/29 12:55
 **/
import com.example.common.Result;
import com.example.domain.Courses;
import com.example.domain.User;
import com.example.service.UserService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    @GetMapping("/login")
    public Result loginController(@RequestParam String uname,@RequestParam String password,@RequestParam String role){
        User nuser=userService.loginService(uname, password,role);
        if(nuser!=null){
            System.out.println("成功登陆");
            return Result.success();
        }else{
            return Result.error("账号或密码错误！");
        }
    }


    @PostMapping("/register")
    public Result registController(@RequestBody User newUser){
        User user = userService.registService(newUser);
        if(user!=null){
            System.out.println("注册成功！");
            return Result.success(user);
        }else{
            return Result.error("用户名已存在！");
        }
    }

}
