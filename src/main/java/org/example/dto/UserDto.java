package org.example.dto;

import lombok.Builder;
import org.example.service.JsonDto;

@Builder
public record UserDto(
        Long id,
        String name
) implements JsonDto {}
