package mapper;

import model.User;
import model.dto.CreateUserDto;
import model.dto.UserResponseDto;

import java.util.Random;
import java.util.UUID;

public class UserMapper {
    public User fromCreateUserDatoToUser(CreateUserDto createUserDto){
        return new User(new Random().nextInt(9999999),
                UUID.randomUUID().toString(),
                createUserDto.name(), createUserDto.email(),
                createUserDto.password(), "https://www.profile"
        );
    }
    public UserResponseDto fromUserToUserResponseDto(User user){
        return new UserResponseDto(user.getUuid(),
                user.getName(),
                user.getEmail(),
                user.getProfile()
                );
    }
}
