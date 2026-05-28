package com.student.management.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Student {


    private Integer id;
    private String  name;
    private String  course;
    private Integer  marks;
}
