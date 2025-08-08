package com.samiwogdev.userService.business.abstracts;

import com.samiwogdev.userService.entity.User;
import com.samiwogdev.userService.entity.dto.UserRegisterRequestDto;

public interface UserService {

    Boolean isUserExist(String userId);

    void addUser(UserRegisterRequestDto userRegisterRequestDto);

    User getUserByEmail(String email);

    boolean isUserCustomer();

    boolean isUserAdmin();
}
