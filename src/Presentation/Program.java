/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Presentation;
import DataObject.MountainDAO;
import DataObject.StudentDAO;
import Utilities.*;
import java.util.*;
import Presentation.Menu;
/**
 *
 * @author toila
 */
public class Program {
    public static void main(String[] args) throws Exception {
        String mountainData = "MountainList.txt";
        String studentData = "StudentList.txt";
        for(;;){
        System.out.println("*****************Main Menu*************");
        System.out.println("Click 1 to continue");
        int choice = DataInput.getIntegerNumber();
        if (choice != 1) break;
        switch(choice){
            case 1 :{
               StudentDAO studenntDAO  = new StudentDAO(studentData);
               MountainDAO mountainDAO = new MountainDAO(mountainData);
               Menu.managePro(studenntDAO, mountainDAO);
               break;
            }    
            default:
                System.out.println("Wrong");
           }
       }
    
}

}
