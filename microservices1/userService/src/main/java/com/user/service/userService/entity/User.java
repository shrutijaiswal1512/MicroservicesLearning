package com.user.service.userService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="micro_user")
public class User {
    @Id
    @Column(name = "Id")
    private String  userId;

    @Column(name = "Name",length = 50)
    private String name;

    @Column(name = "Email",nullable = false)
    private String email;
    @Column(name = "About")
    private String about;

    @Transient
    private List<Rating> ratings=new ArrayList<>();

}
