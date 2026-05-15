package controller;

import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;
import model.service.UserService;
import model.service.UserServiceImpl;
import utils.APIResponseTemplate;

import java.time.LocalDate;
import java.util.List;

public class UserController {
    private final UserService userService = new UserServiceImpl();

    public APIResponseTemplate<UserResponseDto> createUser(CreateUserDto createUserDto){
        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Created successfully")
                .data(userService.createUsers(createUserDto))
                .timeStamp(LocalDate.now())
                .build();
    }

    public APIResponseTemplate<List<UserResponseDto>> getAllUsers(){
        return new APIResponseTemplate<>(
                200,
                "Get all users successfully",
                LocalDate.now(),
                userService.getAllUsers()
        );
    }

    public APIResponseTemplate<UserResponseDto> getUserByUuid(String uuid){
        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Get user successfully")
                .data(userService.getUserByUuid(uuid))
                .timeStamp(LocalDate.now())
                .build();
    }

    public APIResponseTemplate<List<UserResponseDto>> searchUserByName(String name){
        return new APIResponseTemplate<>(
                200,
                "Search user successfully",
                LocalDate.now(),
                userService.searchUserByName(name)
        );
    }

    public APIResponseTemplate<Integer> deleteUserByUuid(String uuid){
        return APIResponseTemplate.<Integer>builder()
                .status(200)
                .message("Delete user successfully")
                .data(userService.deleteUserByUuid(uuid))
                .timeStamp(LocalDate.now())
                .build();
    }

    public APIResponseTemplate<UserResponseDto> updateUserByUuid(String uuid, UpdateRequestDto dto){
        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Update user successfully")
                .data(userService.updateUserByUuid(uuid, dto))
                .timeStamp(LocalDate.now())
                .build();
    }
}