package com.samiwogdev.userService.business.abstracts;

import com.samiwogdev.userService.entity.User;
import com.samiwogdev.userService.entity.dto.UserAuthenticationResponseDto;
import com.samiwogdev.userService.entity.dto.UserRegisterRequestDto;
import com.samiwogdev.userService.entity.dto.UserLoginRequestDto;

public interface AuthService {

    UserAuthenticationResponseDto login(UserLoginRequestDto userLoginRequestDto);

}
