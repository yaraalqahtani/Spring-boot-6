package com.example.exam_2.Service;

import com.example.exam_2.Model.Certificate;
import org.springframework.stereotype.Service;


import java.util.ArrayList;

@Service
public class CertificateService {

    ArrayList<Certificate>certificateArrayList=new ArrayList<>();
    //1- get
    public ArrayList<Certificate>get(){
        return certificateArrayList;
    }
    //2- add
    public void add(Certificate certificate){
        certificateArrayList.add(certificate);
    }
    //3- update
    public boolean update(String id,Certificate certificate){
        for (int i=0;i<certificateArrayList.size();i++){
            if(certificateArrayList.get(i).getId().equals(id)){
                certificateArrayList.set(i,certificate);
                return true;
            }
        }return false;
    }
   //4- delete
    public boolean delete(String id){
        for (int i=0;i<certificateArrayList.size();i++){
            if(certificateArrayList.get(i).getId().equals(id)){
                certificateArrayList.remove(i);
                return true;
            }
        }return false;
    }
    //5- filtering
    public ArrayList<Certificate>filtering(String courseName){
        ArrayList<Certificate>byCourseName=new ArrayList<>();
        for (Certificate certificate:certificateArrayList){
            if (certificate.getCourseName().equals(courseName)){
                byCourseName.add(certificate);
            }
        }return byCourseName;
    }

//6- revokeCertificate
    public boolean revokeCertificate(String id ){
        for (Certificate certificate:certificateArrayList){
            if (certificate.getId().equals(id)) {
                if (certificate.getStatus().equals("Issued") ){
                    certificate.setStatus("Revoked");
                    return true;
                }


            }
        }return false;
    }
//7- checkEligibility
    public boolean checkEligibility(String id){
        for (Certificate certificate:certificateArrayList){
            if (certificate.getId().equals(id)){
                if(certificate.getGrade()>=60){
                    return true;
                }
            }
        }return false;
    }
    //8- upgrade grade
    public boolean upgradeGrade(String id,double grade){
        for (Certificate certificate:certificateArrayList){
            if (certificate.getId().equals(id)){
                if (certificate.getGrade()<grade&&grade<=100){
                    certificate.setGrade(grade);
                    return true;
                }
            }
        }return false;
    }


}


