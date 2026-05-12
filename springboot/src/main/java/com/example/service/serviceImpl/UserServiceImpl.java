package com.example.service.serviceImpl;


import com.example.domain.User;
import com.example.mapper.UserMapper;
import com.example.service.UserService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import javax.transaction.Transactional;

//import org.jasypt.encryption.StringEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
@Transactional
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;
//    private Object AESUtils;

    //    @Autowired
//    private EncryptionService encryptionService;
    @Override
    public User loginService(String uname,String password,String role){
        String password1 = password;
        password=AESUtils.encrypt(password1,"uUXsN6okXYqsh0BB");
        User user =userMapper.findByUnameAndPassword(uname,password,role);
        if(user!=null){
            user.setPassword("");
        }
        return user;
    }

    @Override
    public User registService(User user) {
        //当新用户的用户名已存在时
        if(userMapper.findByUname(user.getUname())!=null){
            // 无法注册
            return null;
        }else{
//            返回创建好的用户对象(带uid)
            String password1 = user.getPassword();
            // 对密码进行加密
            user.setPassword( AESUtils.encrypt(password1,"uUXsN6okXYqsh0BB"));
            User newUser = userMapper.save(user);
            System.out.println(newUser.toString());
            if(newUser != null){
                newUser.setPassword("");
            }
            return newUser;
//            userMapper.save(user);
        }
    }

}
