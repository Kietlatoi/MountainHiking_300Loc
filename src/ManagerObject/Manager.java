/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ManagerObject;


import Core.Entities.*;
import DataObject.MountainDAO;
import DataObject.StudentDAO;
import Utilities.DataInput;
import Utilities.DataValidation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author toila
 */
public class Manager {
    StudentDAO studenntDAO ;
    MountainDAO mountainDAO;
    public Manager (StudentDAO studenntDAO, MountainDAO mountainDAO) {
        this.studenntDAO = studenntDAO;
        this.mountainDAO = mountainDAO;
    }
    public void processMenuCustomers () {
        
        try {boolean stop = true;
        do {            
            System.out.println("******Management******");
            System.out.println("1.New Registration\n"
                    + "2.Update Registration Information\n"
                    + "3.Display Registered List\n"
                    + "4.Delete Registration Information\n"
                    + "5.Search Participants by Name\n"
                    + "6.Filter Data by Campus\n"
                    + "7.Statistics of Registration Numbers by Location"
                    + "\n8.Save Data to File"
                    + "\n9.Exit the Program\n10.Search By Name And Sort Fee");
            int choice = DataInput.getIntegerNumber();
            switch(choice){
                case 1 : {
                    newRegistration();
                    break;
                }
                case 2 : {
                    updateRegistration();
                    break;
                }
                case 3 : {
                    displayRegisteredList();
                    break;
                }
                case 4 : {
                    deleteRegistrationInformation();
                    break;
                }
                case 5 : {
                    searchParticipantsbyName();
                    break;
                }
                case 6: {
                    filterDatabyCampus();
                    break;
                }
                case 7 : {
                    statisticsofRegistrationNumbersbyLocation();
                    break;
                }
                case 8 : {
                    saveDatatoFile();
                    break;
                }
                case 9 : {
                    stop = false;
                    break;
                }
                case 10 : {
                    searchNameAndSortByFee();
                    break;
                }
                default:
                    System.out.println("Wrong choice"); 
                }
            
        } while (stop);        
        } 
            catch (Exception e) {
    System.out.println("An error occurred: " + e.getMessage());
    e.printStackTrace();
}

    }
    
//-----------------------------------------------------------------------------

    private Student inputStudent () throws Exception{
        mountainDAO.showFullMountain();
        System.out.print("Nhap Student ID:");
        String studentID = DataInput.getString().trim();
        for (Student student : studenntDAO.listStudent) {
            if(student.getStudentID().toUpperCase().equals(studentID.toUpperCase())){
                throw new Exception("Da ton tai ID nay");
            }
        }
        System.out.print("Nhap name của Student:");
        String name = DataInput.getString().trim();
        System.out.print("Nhap phone:");
        String phone = DataInput.getString().trim();
        System.out.print("Email:");
        String email = DataInput.getString().trim();
        System.out.print("Mountain Code:");
        String muontainCode = DataInput.getString().trim();
        if (mountainDAO.getMountainByCode(muontainCode) == null){
            throw new Exception("Khong ton tai Mountain Code nay");
        }
        return new Student(studentID, name, phone, email, muontainCode);        
    }
    private void newRegistration() {
        try {
            Student newStudent = inputStudent();
            if (studenntDAO.listStudent.contains(newStudent)){
                System.out.println("Đã tồn tại register với học sinh này");
                return;
            }
            studenntDAO.listStudent.add(newStudent);
            System.out.println("Them thanh cong");
        } catch (Exception e) {
            System.out.println("Thông tin nhập vào không chính xác");
            System.out.println(e.getMessage());
        }
    }
//------------------------------------------------------------------------------
     private void updateRegistration() throws Exception {
         try{
             System.out.print("Student ID:");
         String studentCode = DataInput.getString().trim();
         if(studentCode.length() != 8) {
             throw new Exception("Chi duoc nhap 8 ki tu thoi");
         }
         if(studenntDAO.getStudentByID(studentCode.toUpperCase()) == null){
             throw new Exception("This student has not registered yet.");
         }
         boolean stop = true;
             while (stop) {                 
                 System.out.print("Ban muon update dieu gi:\n1.Name\n2.Phone\n3.Email\n4.Mountain Peak Code\n5.quit");
                 int choice = DataInput.getIntegerNumber();
                 switch(choice){
                     case 1:{
                         System.out.print("New Name:");
                         String newName = DataInput.getString();
                         studenntDAO.getStudentByID(studentCode.toUpperCase()).setName(newName);
                         System.out.println("Update thanh cong");
                         break;
                     }
                     case 2: {
                         System.out.print("New Phone:");
                         String newName = DataInput.getString();
                         studenntDAO.getStudentByID(studentCode.toUpperCase()).setPhone(newName);
                         System.out.println("Update thanh cong");
                         break;
                     }
                     case 3:{
                         System.out.print("New Email:");
                         String newName = DataInput.getString();
                         studenntDAO.getStudentByID(studentCode.toUpperCase()).setEmail(newName);
                         System.out.println("Update thanh cong");
                         break;
                     
                     }
                     case 4 : {
                         mountainDAO.showFullMountain();
                         System.out.print("New mountain Code:");
                         String newMouCode = DataInput.getString().trim();
                         newMouCode = newMouCode.toUpperCase();
                         if (mountainDAO.getMountainByCode(newMouCode) == null){
                             throw new Exception("Khong ton tai mountain Code nay");
                         }
                         studenntDAO.getStudentByID(studentCode).setMuontainCode(newMouCode);
                         System.out.println("Update thanh cong");
                     }
                     case 5:{
                         stop = false;
                         break;
                     }
                     default:{
                         System.out.println("ban chi co the nhap tu 1 den 4");
                     }
                 }
             }
         
         }catch (Exception e){
             System.out.println(e.getMessage());
         }
         
     }
//-------------------------------------------------------------------------
   private void displayRegisteredList() throws Exception {
     try{
       if(studenntDAO.listStudent.isEmpty()){
           throw new Exception("No students have registered yet.");
       }
         System.out.printf("----------------------------------------------------------------\n" +
"%-12s|%-25s|%-10s|%-10s|%10s \n" +
"----------------------------------------------------------------\n","Student ID "," Name ","Phone ","Peak Code","Fee");
         for (Student student : studenntDAO.listStudent) {
             System.out.println(student.toString());
         }
     }catch(Exception e){
         System.out.println(e.getMessage());
     } 
   }
//--------------------------------------------------------------------------
       private void deleteRegistrationInformation() {
           try {
               System.out.print("Student ID:");
         String studentCode = DataInput.getString().trim();
         if(studentCode.length() != 8) {
             throw new Exception("Chi duoc nhap 8 ki tu thoi");
         }
         if(studenntDAO.getStudentByID(studentCode.toUpperCase()) == null){
             throw new Exception("This student has not registered yet.");
         }
               System.out.println("-----------------------------------------------------\n" +
"Student ID: " + studenntDAO.getStudentByID(studentCode).getStudentID().toUpperCase()+
"\nName : " + studenntDAO.getStudentByID(studentCode).getName()+
"\nPhone : " + studenntDAO.getStudentByID(studentCode).getPhone() +
"\nMountain : " + studenntDAO.getStudentByID(studentCode).getMuontainCode()+
"\nFee : " + String.format("%,.0f", studenntDAO.getStudentByID(studentCode).getTuitionFee())+
"\n-----------------------------------------------------");
               System.out.print("Are you sure you want to delete this registration? (Y/N):");
               String choice = DataInput.getString();
               if(choice.toUpperCase().equals("Y")){
         studenntDAO.listStudent.remove(studenntDAO.getStudentByID(studentCode));
          System.out.println("The registration has been successfully deleted.");
               }
               else{
                   return;
               }
           } catch (Exception e) {
               System.out.println(e.getMessage());
           }
       }
//-------------------------------------------------------------------------
    private void searchParticipantsbyName() throws Exception {
        System.out.print("Name: ");
        String nameFind = DataInput.getString().trim().toLowerCase();
        ArrayList<Student> studentSameName = new ArrayList<>();
        for (Student student : studenntDAO.listStudent) {
            if(student.getName().toLowerCase().contains(nameFind)){
                studentSameName.add(student);
            }
        }
        if(studentSameName.isEmpty()){
            throw new Exception("Khong ton tai hoc sinh co ten vua nhap");
        }
        System.out.printf("----------------------------------------------------------------\n" +
"%-12s|%-25s|%-10s|%-10s|%10s \n" +
"----------------------------------------------------------------\n","Student ID "," Name ","Phone ","Peak Code","Fee");
         for (Student student : studentSameName) {
             System.out.println(student.toString());
         }
        
    }
//------------------------------------------------------------------------------
    private void inCamPus(String MaSV) throws Exception{
        ArrayList<Student> studentSameCampus = new ArrayList<>();
        for (Student student : studenntDAO.listStudent) {
            if (student.getStudentID().toLowerCase().contains(MaSV.toLowerCase()))
            {
                studentSameCampus.add(student);
            }
        }
                if(studentSameCampus.isEmpty()){
            throw new Exception("No students have registered under this campus.");
        }
        System.out.printf("----------------------------------------------------------------\n" +
"%-12s|%-25s|%-10s|%-10s|%10s \n" +
"----------------------------------------------------------------\n","Student ID "," Name ","Phone ","Peak Code","Fee");
         for (Student student : studentSameCampus) {
             System.out.println(student.toString());
         }
        
    }
    private void filterDatabyCampus() throws Exception {
        try {
            boolean stop = true;
            while (stop){
                System.out.println("1.CE: Can Tho\n"
                        +          "2.DE: Da Nang\n"
                        +          "3.HE: Ha Noi\n"
                        +          "4.SE: Ho Chi Minh\n"
                        +          "5.QE: Quy Nhon\n6.quit");
                int choice = DataInput.getIntegerNumber();
                switch(choice){
                    case 1:{
                        inCamPus("CE");
                        break;
                    }
                    case 2:{
                        inCamPus("DE");
                        break;
                    }
                    case 3:{
                        inCamPus("HE");
                        break;
                    }
                    case 4:{
                        inCamPus("SE");
                        break;
                    }
                    case 5:{
                        inCamPus("QE");
                        break;
                    }
                    case 6:{
                        stop = false;
                        break;
                    }
                    default:{
                        
                    }
                }
                
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
    }
//----------------------------------------------------------------------------------------
    private ArrayList StudentSameMountBYMounID(String mountainID){
        ArrayList<Student> sameMount = new ArrayList<>();
        for (Student student : studenntDAO.listStudent) {
            if(student.getMuontainCode().equals(mountainID)){
                sameMount.add(student);
            }
        }
        return sameMount;
    }
    private double totalCost(ArrayList<Student> sameMount){
        double total = 0;
        for (Student student : sameMount) {
            total += student.getTuitionFee();
        }
        return total;
    }
    private void statisticsofRegistrationNumbersbyLocation() {
        
        System.out.printf("-----------------------------------------------------------------\n" +
"%-15s|%-30s|%-15s \n","Peak Name "," Number of Participants ","Total Cost" +
"\n-----------------------------------------------------------------\n");
        for (Mountain mountain : mountainDAO.listMountain) {
                System.out.printf("%-15s|%-30s|%-15s \n",mountain.getCode(),StudentSameMountBYMounID(mountain.getCode()).size(),String.format("%,.0f", totalCost(StudentSameMountBYMounID(mountain.getCode()))));
        }
    }
//---------------------------------------------------------------------------------
    private void saveDatatoFile() throws Exception {

        studenntDAO.saveDataCustomer();
        System.out.println("Save thanh cong");
    }
//--------------------------------------------------------------------------------
    private void searchByPhoneAndSortName(){
        System.out.print("Name:");
        String nameFind = DataInput.getString().trim().toUpperCase();
        ArrayList<Student> studentSameName = new ArrayList<>();
        for (Student student : studenntDAO.listStudent) {
            if (student.getName().toUpperCase().contains(nameFind)){
                studentSameName.add(student);
            }
        }
        studentSameName.sort((o1, o2) -> {
            return o1.getName().toUpperCase().compareTo(o2.getName().toUpperCase()); //To change body of generated lambdas, choose Tools | Templates.
        });
        for (Student student : studentSameName) {
            System.out.println(student.toString());student.toString();
        }
    }
//-----------------------------------------------------------------------------
/*    private void searchByPhoneAndSortByPhone(){
      try {  
        System.out.print("Phone: ");
        String phone = DataInput.getString().trim();
        ArrayList<Student> samePhone = new ArrayList<>();
          for (Student student : studenntDAO.listStudent) {
              if (student.getPhone().contains(phone)){
                  samePhone.add(student);
              }
          }
          samePhone.sort((o1, o2) -> {
              return o1.getPhone().compareTo(o2.getPhone()); //To change body of generated lambdas, choose Tools | Templates.
          });
          for (Student student : samePhone) {
              System.out.println(student.toString());
          }
      }catch (Exception e){
          System.out.println(e.getMessage());
      }
    }
*/
    
//-----------------------------------------------------------------------------
    private void searchNameAndSortByFee () throws Exception{
        try{
        ArrayList<Student> sameName = new ArrayList<>();
        System.out.print("Name: ");
        String nameFind = DataInput.getString().trim().toLowerCase();
        for (Student student : studenntDAO.listStudent) {
            if (student.getName().toLowerCase().contains(nameFind)){
                sameName.add(student);
            }
        }
        sameName.sort((o1, o2) -> {
            if (o1.getName().toLowerCase().equals(o2.getName().toLowerCase())){
                if (o1.getTuitionFee() > o2.getTuitionFee()){
                    return -1;
                }else if (o1.getTuitionFee() == o2.getTuitionFee()){
                    return 0;
                }else{
                    return 1;
                }
            }
            return - (o1.getName().toLowerCase().compareTo(o2.getName().toLowerCase())); 
        });
        if (sameName.isEmpty()){
            throw  new Exception("Khong ton tai student nao co ten nhu vay");
        }
        for (Student student : sameName) {
            System.out.println(student.toString());
        }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
//-----------------------------------------------------------------------------
   
}