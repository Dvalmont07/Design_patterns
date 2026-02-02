package com.designpatterns.builder;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class UserBuilderTest {
    @Test
    void build_shuld_return_success() {
        User user = new UserBuilder()
                .setFirstName("Dan")
                .setLastName("Man")
                .setPhone("1199999-9999")
                .build();
       assertEquals("Dan", user.getFirstName());
       assertEquals("Man", user.getLastName());
       assertEquals(42, user.getAge());
    }

}
