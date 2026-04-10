package org.example;

import lombok.Getter;
import org.example.mapper.AdminDtoMapper;
import org.example.mapper.UserDtoMapper;
import org.example.service.FunctionalMapper;

@Getter
public enum UserType {
    USER(new UserDtoMapper()),
    ADMIN(new AdminDtoMapper());

    private final FunctionalMapper<?, ?> value;

    UserType(FunctionalMapper<?, ?> mapper) {
        this.value = mapper;
    }

}
