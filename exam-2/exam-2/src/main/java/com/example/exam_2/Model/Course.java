package com.example.exam_2.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {
    @NotEmpty(message = "can not be null")
    private String id;
    @NotEmpty(message = "can not be null")
    @Size(min = 4,message = "you should be more than 4")
    private String title;
    @NotEmpty(message = "can not be null")
    @Pattern(regexp = "^(Bootcamp|Program)$")
    private String type;
    @Min(7)
    private int day;
    @Min(1)
    private int capacity;

    private boolean status;

}
