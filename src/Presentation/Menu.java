/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Presentation;
import DataObject.MountainDAO;
import DataObject.StudentDAO;
import ManagerObject.Manager;

/**
 *
 * @author toila
 */
public class Menu {
    
    
    public static void managePro(StudentDAO studenntDAO, MountainDAO mountainDAO){
        Manager manager = new Manager(studenntDAO, mountainDAO);
       manager.processMenuCustomers();
    }
}
