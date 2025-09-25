/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Core.Entities;
import Utilities.*;
import java.util.*;
/**
 *
 * @author toila
 */
public class Student {
    String studentID;
    String name;
    String phone;
    String email;
    String muontainCode;
    double tuitionFee;

    public Student(String studentID, String name, String phone, String email, String muontainCode ) throws Exception {
        setStudentID(studentID);
        setName(name);
        setPhone(phone);
        setEmail(email);
        setMuontainCode(muontainCode);
        setTuitionFee(phone);
    }
    public Student(String studentID, String name, String phone, String email, String muontainCode, String tuitionFee ) throws Exception {
        setStudentID(studentID);
        setName(name);
        setPhone(phone);
        setEmail(email);
        setMuontainCode(muontainCode);
        this.tuitionFee = Double.parseDouble(tuitionFee);
    }
//==============================================================================
    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) throws Exception {
  
        if (!DataValidation.checkStringWithFormat(studentID.toUpperCase(), "SE\\d{6}") &&
                !DataValidation.checkStringWithFormat(studentID.toUpperCase(), "HE\\d{6}")&&
                !DataValidation.checkStringWithFormat(studentID.toUpperCase(), "DE\\d{6}")&&
                !DataValidation.checkStringWithFormat(studentID.toUpperCase(), "QE\\d{6}")&&
                !DataValidation.checkStringWithFormat(studentID.toUpperCase(), "CE\\d{6}")){
            throw new Exception("The first two characters represent the campus code (SE, HE,\n" +
"DE, QE, CE for FPTU's five campuses), followed by six numeric characters.");
        }
        this.studentID = studentID;
    }
//==============================================================================
    public String getName() {
        return name;
    }

    public void setName(String name) throws Exception {
        if (name.isEmpty()){
            System.out.println("name empty");
            return;
        }
           
        for (int i = 0; i < name.length(); i++) {
         if ( !name.matches("^[a-zA-Z\\s]+$")){
             throw new Exception("Name length must from 2 to 20 characters");
        }
        }
         if (name.length() < 2 || name.length() > 20) {
             throw new Exception("Name length must from 2 to 20 characters");
         }
         this.name = name;
    }
//==============================================================================
    public String getPhone() {
        return phone;
    }

 public void setPhone(String phone) throws Exception {
    // Kiểm tra xem chuỗi nhập vào có null hoặc rỗng không
    if (phone == null || phone.isEmpty()) {
        throw new Exception("Số điện thoại không được để trống.");
    }

    // Kiểm tra xem chuỗi có chỉ chứa số hay không
    if (!phone.matches("\\d+")) {
        throw new Exception("Số điện thoại chỉ được chứa các chữ số.");
    }

    // Kiểm tra số lượng chữ số (đúng 10 chữ số)
    if (phone.length() != 10) {
        throw new Exception("Số điện thoại phải chứa đúng 10 chữ số.");
    }

    // Kiểm tra đầu số hợp lệ (các nhà mạng Việt Nam)
    String validPrefixes = "03|05|07|08|09";
    if (!phone.matches("^(" + validPrefixes + ")\\d{8}$")) {
        throw new Exception("Số điện thoại phải thuộc nhà mạng Việt Nam hợp lệ.");
    }

    // Nếu vượt qua tất cả kiểm tra, gán giá trị cho thuộc tính phone
    this.phone = phone;
}

//==============================================================================
public void setEmail(String email) throws Exception {
    // Kiểm tra xem chuỗi email có null hoặc rỗng không
    if (email == null || email.isEmpty()) {
        throw new Exception("Email không được để trống.");
    }

    // Kiểm tra định dạng email theo chuẩn
    String emailRegex = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    if (!email.matches(emailRegex)) {
        throw new Exception("Định dạng email không hợp lệ. Vui lòng nhập email đúng chuẩn (ví dụ: example@domain.com).");
    }

    // Nếu vượt qua kiểm tra, gán giá trị cho thuộc tính email
    this.email = email;
}
    public String getMail(){
        return this.email;
    }
//==============================================================================

    public String getMuontainCode() {
        return muontainCode;
    }

    public void setMuontainCode(String muontainCode) {
        this.muontainCode = muontainCode;
    }
//==============================================================================
    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(String phone) {
                double tuition = 6000000;
        if (isValid(this.phone, "^(086|096|097|098|039|038|037|036|035|034|033|032)\\d{7}$")
                || isValid(this.phone, "^(081|082|083|084|085|088|091|094)\\d{7}$")) {
            tuition = 6000000 - (6000000 * 35) / 100;
        }
        this.tuitionFee = tuition;
    }
    public static boolean isValid(String input, String regex) {
        return input.matches(regex);
    }
    //========================================================================

    @Override
    public String toString() {
        return String.format("%-12s|%-25s|%-10s|%-10s|%,.0f", getStudentID().toUpperCase(),getName(),getPhone(),getMuontainCode(),getTuitionFee());
    }
    
}
