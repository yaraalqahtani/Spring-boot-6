package com.example.exam_2.Service;

import com.example.exam_2.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {
    ArrayList<Course>courseArrayList=new ArrayList<>();
//1- get
    public ArrayList<Course>get(){
        return courseArrayList;
    }
//2- add
    public void add(Course course){
        courseArrayList.add(course);
    }
//3- update
    public boolean update(String id,Course course){
        for (int i=0;i<courseArrayList.size();i++){
            if (courseArrayList.get(i).getId().equals(id)){
                   courseArrayList.set(i,course);
                return true;
            }
        }
        return false;

    }
    //4- delete
    public boolean delete (String id){
        for (int i=0;i<courseArrayList.size();i++) {
            if (courseArrayList.get(i).getId().equals(id)) {
                courseArrayList.remove(i);
                return true;
            }
        }
        return false;
    }
//5- returnType
    public ArrayList<Course>returnType(String type){
        ArrayList<Course>count=new ArrayList<>();
        for (Course course:courseArrayList){
            if (course.getType().equalsIgnoreCase(type)){
                count.add(course);
            }

        }
        return count;
    }
    //6- changeStatus
    public boolean changeStatus(String id){
        for (Course course:courseArrayList){
            if (course.getId().equals(id)){
                if(course.isStatus()){
                    course.setStatus(false);
                }else  course.setStatus(true);
                return true;
            }
        }
        return false;
    }
    //7- count
    public int count(String type){
        int count=0;
        for(Course course:courseArrayList){
            if (course.getType().equalsIgnoreCase(type)){
                count++;
            }
        }
        return count;
    }
    //8- extendDuration
    public boolean extendDuration(String id,int days){
        for (Course course:courseArrayList){
            if (course.getId().equals(id)){
                if (days>0){
                   int newDuration=course.getDay()+days;
                    course.setDay(newDuration);
                    return true;
                }

            }
        } return false;
    }


}
