package org.example.mapper;

import org.example.dto.UserDto;
import org.example.model.UserModel;
import org.example.service.FunctionalMapper;

/**
 * Logic
 */
public class UserDtoMapper implements FunctionalMapper<UserModel, UserDto> {

    @Override
    public UserDto apply(UserModel model) {
        return UserDto.builder()
                .id(model.getId())
                .name(model.getName())
                .build();
    }
}
