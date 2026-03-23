package com.ruoyi.test;

import cn.dev33.satoken.secure.BCrypt;
import org.junit.jupiter.api.Test;

public class PasswordTest {
    @Test
    public void testPassword(){
        String password = "12345678";
        String encrypt = "$2a$10$GA5XVizfkXtM3gn7L8738uRQq4g/lc.m3YsZYnnV6ij9qjU1Mif7y";
        String encrypt2 = BCrypt.hashpw(password, BCrypt.gensalt());
        boolean result = BCrypt.checkpw(password, encrypt);
        System.out.println(result);
    }

    @Test
    public void testGeneratePassword(){
        String password = "123456";
        String encrypt = BCrypt.hashpw(password, BCrypt.gensalt());
        System.out.println(encrypt);
    }
}
