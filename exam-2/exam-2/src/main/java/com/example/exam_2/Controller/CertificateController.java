package com.example.exam_2.Controller;

import com.example.exam_2.Api.ApiResponse;
import com.example.exam_2.Model.Certificate;
import com.example.exam_2.Service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/certificate")
@RequiredArgsConstructor
public class CertificateController {
    private final CertificateService certificateService;
    
    @GetMapping("/get")
    public ResponseEntity<?>get(){
        ArrayList<Certificate>certificateArrayList=certificateService.get();
        return ResponseEntity.status(200).body(certificateArrayList);
    }
    @PostMapping("/add")
    public ResponseEntity<?>add(@RequestBody@Valid Certificate certificate, Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
           return ResponseEntity.status(400).body(message);
        }
        certificateService.add(certificate);
        return ResponseEntity.status(200).body("add done");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?>update(@PathVariable String id ,@RequestBody@Valid Certificate certificate,Errors errors){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdate =certificateService.update(id,certificate);
        if (isUpdate){
            return ResponseEntity.status(200).body("update done ");
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>delete(@PathVariable String id){
        boolean isDelete=certificateService.delete(id);
        if(isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("delete"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    
    @GetMapping("/filtering/{courseName}")
    public ResponseEntity<?>filtering(@PathVariable String courseName){
        ArrayList<Certificate>certificates=certificateService.filtering(courseName);
        if (certificates.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("filtering done"));
        }
        return ResponseEntity.status(200).body(certificates);
    }
    @PutMapping("/revokeCertificate/{id}")
    public ResponseEntity<?>revokeCertificate(@PathVariable String id){
        boolean revokeCertificate= certificateService.revokeCertificate(id);
        if (revokeCertificate){
            return ResponseEntity.status(200).body("revoke Certificate done");
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
        
    }
    @GetMapping("/checkEligibility/{id}")
    public ResponseEntity<?>checkEligibility(@PathVariable String id){
        boolean checkEligibility= certificateService.checkEligibility(id);
        if (checkEligibility){
            return ResponseEntity.status(200).body(new ApiResponse("check Eligibility done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    @PutMapping("/upgradeGrade/{id}/{grade}")
    public ResponseEntity<?>upgradeGrade(@PathVariable String id,@PathVariable double grade){
        boolean upgradeGrade = certificateService.upgradeGrade(id,grade);
        if (upgradeGrade){
            return ResponseEntity.status(200).body(new ApiResponse("upgrade Grade done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    
    
    
}
