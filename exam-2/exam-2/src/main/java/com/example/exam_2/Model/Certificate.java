package com.example.exam_2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import javax.crypto.Mac;
import java.time.LocalDate;
@Data
@AllArgsConstructor
public class Certificate {
    @NotEmpty(message = "can not be empty")
    private String id;
    @NotEmpty(message = "can not be empty")
    @Size(min = 3,max = 20,message = "student Name should be more than 3 & lees than 20")
    private String studentName;
    @NotEmpty(message = "can not be empty")
    @Size(min = 3,max = 20,message = "course Name should be more than 3 & lees than 20")
    private String courseName;
    @JsonFormat(pattern = ("yyyy-MM-dd"))
    private LocalDate issueDate;
    @Min(0)
    @Max(100)
    private double grade;
    @Pattern(regexp = "^(Issued|Revoked)$")
    private String status;
}
