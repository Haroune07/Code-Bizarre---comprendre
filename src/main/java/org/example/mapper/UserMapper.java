package org.example.mapper;

import org.example.dto.UserDto;
import org.example.model.UserModel;

/**
 * Facade
 */
public class UserMapper {

    private final UserDtoMapper mapper;

    public UserMapper(UserDtoMapper mapper) {
        this.mapper = mapper;
    }

    public UserDto toV1(UserModel model) {
        return mapper.apply(model);
    }
}
