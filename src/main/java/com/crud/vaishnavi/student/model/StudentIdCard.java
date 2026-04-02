package com.crud.vaishnavi.student.model;

import java.time.LocalDate;

public class StudentIdCard {
    private long Id;
    private String studentName;
    private String studentCode;
    private String department;
    private String bloodGroup;
    private String email;
    private String phoneNumber;
    private LocalDate validTill;
    private LocalDate issuedOn; 
    private String photoFileName;
    public long getId() {
        return Id;
    }
    public void setId(long id) {
        Id = id;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public String getStudentCode() {
        return studentCode;
    }
    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public LocalDate getValidTill() {
        return validTill;
    }
    public void setValidTill(LocalDate validTill) {
        this.validTill = validTill;
    }
    public LocalDate getIssuedOn() {
        return issuedOn;
    }
    public void setIssuedOn(LocalDate issuedOn) {
        this.issuedOn = issuedOn;
    }
    public String getPhotoFileName() {
        return photoFileName;
    }
    public void setPhotoFileName(String photoFileName) {
        this.photoFileName = photoFileName;
    }
}
