package com.aks.userregitsration.Service.imp;

import com.aks.shareddtos.UserDto.UserDto;
import com.aks.userregitsration.Exception.EmailAlreadyExistException;
import com.aks.userregitsration.Mapper.UserRegistrationMapper;
import com.aks.userregitsration.Model.User;
import com.aks.userregitsration.Repository.UserRegistrationRepo;
import com.aks.userregitsration.Service.UserRegistrationService;
import com.mongodb.DuplicateKeyException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserRegistrationServiceImp implements UserRegistrationService {

    private final UserRegistrationRepo userRegistrationRepo;
    private final UserRegistrationMapper userRegistrationMapper;

    public UserRegistrationServiceImp(UserRegistrationRepo userRegistrationRepo,
                                      UserRegistrationMapper userRegistrationMapper) {
        this.userRegistrationRepo = userRegistrationRepo;
        this.userRegistrationMapper = userRegistrationMapper;
    }



    @Override
    public UserDto registerUser(UserDto userDto) {

        User user = userRegistrationMapper.mapToUser(userDto);
        try {
            user = userRegistrationRepo.save(user);
        }
        catch (DuplicateKeyException e) {
            throw new EmailAlreadyExistException("Email already exist");
        }
        userDto =  userRegistrationMapper.mapToUserDto(user);

        return userDto;

    }
}
