package com.api.redis.Entity;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User implements Serializable {

    private String userId;
    private String name;
    private String city;
    private String phone;
    private String email;
}
