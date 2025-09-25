/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DataObject;
import java.util.*;
import Core.Entities.Student;
/**
 *
 * @author toila
 */
public class StudentDAO {
    public final ArrayList<Student> listStudent = new ArrayList();
    private final FileManager fileManager;
    
    public StudentDAO (String fileName) throws Exception{
        this.fileManager = new FileManager(fileName);
        loadDataFromFile();
    }



    private void loadDataFromFile() throws Exception {
    String studentID;
    String name;
    String phone;
    String email;
    String muontainCode;  
    String fee;
    try{ 
            listStudent.clear();
        List<String> empData = fileManager.readDataFromFile();
            for (String string : empData) {
                List<String> tungChu = Arrays.asList(string.split(","));
                studentID = tungChu.get(0).trim();
                name = tungChu.get(1).trim();
                phone = tungChu.get(2).trim();
                email = tungChu.get(3).trim();
                muontainCode = tungChu.get(4).trim();
                fee = tungChu.get(5).trim();
                Student newStudent = new Student(studentID, name, phone, email, muontainCode,fee);
                listStudent.add(newStudent);
                if(listStudent.isEmpty()) throw new Exception("list customer is empty");
            }
        }catch (Exception e){
            System.out.println(">>Error: " + e.getMessage());
            throw new Exception("Can not read data from file.Please check file again");
        }
       }
    public void saveDataCustomer() throws Exception{
       try{
        String s = "";
        for (Student student : listStudent) {
            s = s + student.getStudentID()+","+ student.getName()+
                    ","+student.getPhone()+","+student.getMail()+","+student.getMuontainCode()+","+String.format("%.0f", student.getTuitionFee())+"\n";
        }
        s = s.substring(0, s.length());
                    fileManager.saveDataToFile(s);
       }
       catch (Exception e){
           System.out.println(e.getMessage());
       }
    }
    
    public Student getStudentByID (String studentID){
        for (Student student : listStudent) {
            if(student.getStudentID().toUpperCase().equals(studentID.toUpperCase())){
                return student;
            }
        }
        return null;
    }

    
}
