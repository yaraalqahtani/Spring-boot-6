package com.example.exam_2.Controller;


import com.example.exam_2.Api.ApiResponse;
import com.example.exam_2.Model.Course;
import com.example.exam_2.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
    @GetMapping("/get")
    public ResponseEntity<?>get(){
        ArrayList<Course>courseArrayList=courseService.get();
        return ResponseEntity.status(200).body(courseArrayList);
    }
    @PostMapping("/add")
    public ResponseEntity<?>add(@RequestBody@Valid Course course, Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

       courseService.add(course);
        return ResponseEntity.status(200).body(new ApiResponse("add "));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?>update(@PathVariable String id,@RequestBody@Valid Course course,Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdate=courseService.update(id,course);
        if(isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("update done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>delete(@PathVariable String id){
        boolean isDeleted=courseService.delete(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("delete is done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    @GetMapping("/returnType/{type}")
    public ResponseEntity<?>returnType(@PathVariable String type){
        ArrayList<Course>courses=courseService.returnType(type);
        if (courses.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("not found"));
        }
        return ResponseEntity.status(200).body(courses);

    }
    @PutMapping("/changeStatus/{id}")
    public ResponseEntity<?>changeStatus(@PathVariable String id){
        boolean changeStatus=courseService.changeStatus(id);
        if (changeStatus){
            return ResponseEntity.status(200).body("change Status done");
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    @GetMapping("/count/{type}")
    public ResponseEntity<?>count(@PathVariable String type){
        int count=courseService.count(type);
        if (count==0){
            return ResponseEntity.status(400).body("count 0");
        }
        return ResponseEntity.status(200).body(count);
}
    @PutMapping("/extendDuration/{id}/{days}")
    public ResponseEntity<?>extendDuration(@PathVariable String id,@PathVariable int days){
        boolean extendDuration=courseService.extendDuration(id,days);
        if(extendDuration){
            return ResponseEntity.status(200).body(new ApiResponse("extend Duration done"));
        }

    return ResponseEntity.status(400).body(new ApiResponse("not found"));

}








}
