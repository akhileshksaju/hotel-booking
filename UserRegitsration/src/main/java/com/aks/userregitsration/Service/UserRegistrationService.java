package com.aks.userregitsration.Service;

import com.aks.shareddtos.UserDto.UserDto;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public interface UserRegistrationService {

    public UserDto registerUser(@RequestBody UserDto userDto);


}
