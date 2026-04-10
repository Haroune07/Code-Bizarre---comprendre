package org.example;

import org.example.dto.UserDto;
import org.example.model.UserModel;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var user = UserModel.builder()
                .id(1L)
                .name("")
                .password("")
                .username("")
                .build();

        var dto = UserDto.builder()
                .id(1L)
                .name("")
                .build();


        var userType = UserType.USER.getValue();
    }
}