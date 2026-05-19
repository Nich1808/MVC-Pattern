package model.service;

import mapper.UserMapper;
import model.User;
import model.UserDao;
import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

import static model.UserDatabase.users;

public class UserServiceImpl implements UserService {
    private final UserDao userDao = new UserDao();
    private final UserMapper userMapper = new UserMapper();


    @Override
    public UserResponseDto createUsers(CreateUserDto createUserDto) {
        User user = userMapper.fromCreateUserDatoToUser(createUserDto);
        userDao.save(user);
        UserResponseDto userResponseDto
                =userMapper.fromUserToUserResponseDto(user);
        return userResponseDto;
    }


    @Override
    public List<UserResponseDto> getAllUsers() {
        return userDao.findAll().stream()
                .map(userMapper::fromUserToUserResponseDto).toList();
    }



    @Override
    public UserResponseDto getUserByUuid(String uuid) {
        User user = userDao.findAll()
                .stream().filter(u->u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found with uuid: " + uuid));
        return userMapper.fromUserToUserResponseDto(user);
    }



    @Override
    public UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto) {

        User user = userDao.findAll()
                .stream()
                .filter(u -> u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found with uuid: " + uuid));

        if (updateRequestDto.name() != null && !updateRequestDto.name().isBlank()) {
            user.setName(updateRequestDto.name());
        }

        if (updateRequestDto.email() != null && !updateRequestDto.email().isBlank()) {
            user.setEmail(updateRequestDto.email());
        }

        if (updateRequestDto.password() != null && !updateRequestDto.password().isBlank()) {
            user.setPassword(updateRequestDto.password());
        }

        if (updateRequestDto.profile() != null && !updateRequestDto.profile().isBlank()) {
            user.setProfile(updateRequestDto.profile());
        }
        userDao.update(user);

        return userMapper.fromUserToUserResponseDto(user);
    }


    @Override
    public int deleteUserByUuid(String uuid) {
        User user = userDao.findAll()
                .stream()
                .filter(u->u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found with uuid: " + uuid));
        userDao.remove(user);
        return 1;
    }



    @Override
    public List<UserResponseDto> searchUserByName(String name) {

        return userDao.findAll()
                .stream()
                .filter(user -> user.getName() != null &&
                        user.getName().toLowerCase().contains(name.toLowerCase()))
                .map(userMapper::fromUserToUserResponseDto)
                .toList();
    }

}