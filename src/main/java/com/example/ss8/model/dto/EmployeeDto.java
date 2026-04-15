package com.example.ss8.model.dto;

import jakarta.validation.constraints.*;

public class EmployeeDto {

    @NotBlank(message = "Tên nhân viên không được để trống")
    private String fullName;

    @NotNull(message = "Vui lòng nhập tuổi")
    @Min(value = 18, message = "Tuổi phải từ 18 trở lên")
    @Max(value = 60, message = "Tuổi không được vượt quá 60")
    private Integer age;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Định dạng email không hợp lệ")
    private String email;


    public EmployeeDto() {}

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}