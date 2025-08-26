package com.ark.dto;

import lombok.Data;

@Data
public class StudentDto{

public String name;
public String email;
public String course;
public String university;
public String resumeUrl;
private String degree;
private Integer yearOfStudy;

}
