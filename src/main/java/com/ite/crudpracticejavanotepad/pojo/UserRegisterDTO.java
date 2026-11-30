package com.ite.crudpracticejavanotepad.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterDTO {
    private String nickname;
    private String sex;
    private Date birthday;
    private String username;
    private String password;
}
