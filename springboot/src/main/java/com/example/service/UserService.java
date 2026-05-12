package com.example.service;

import com.example.domain.User;
import org.springframework.transaction.annotation.Transactional;

/**
 * springboot
 * com.example.service
 * 86138
 * 2023 12 29
 * 13 04
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/29 13:04
 **/
@Transactional
public interface UserService {
  User loginService(String uname, String password,String role);

    User registService(User User);

//  User loginService(String uname, String password);
}
