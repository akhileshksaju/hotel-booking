package com.aks.userregitsration.Mapper;

import com.aks.shareddtos.UserDto.UserDto;

import com.aks.userregitsration.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;



@Mapper(componentModel = "spring")
public interface UserRegistrationMapper {

    UserRegistrationMapper INSTANCE = Mappers.getMapper(UserRegistrationMapper.class);

    User mapToUser(UserDto dto);

    UserDto mapToUserDto(User user);
}
