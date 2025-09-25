/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DataObject;

import Core.Entities.Mountain;
import DataObject.FileManager;
import java.util.*;
/**
 *
 * @author toila
 */
public class MountainDAO {
     public final ArrayList<Mountain> listMountain = new ArrayList<>();
    private final FileManager fileManager; 
    
     public MountainDAO (String fileName) throws Exception{
        this.fileManager = new FileManager(fileName);
        loadDataFromFile();
    }
    private void loadDataFromFile() throws Exception {
       String Code, Mountain, Province, Description;
               try{ 
            listMountain.clear();
        List<String> empData = fileManager.readDataFromFile();
            for (String string : empData) {
                List<String> tungChu = Arrays.asList(string.split(","));
                Code = tungChu.get(0).trim();
                Mountain = tungChu.get(1).trim();
                Province = tungChu.get(2).trim();
                Description = "" + tungChu.get(3);
                Mountain newMoun = new Mountain(Code, Mountain, Province,Description);
                listMountain.add(newMoun);
                if(listMountain.isEmpty()) throw new Exception("list customer is empty");
            }
        }catch (Exception e){
            System.out.println(">>Error: " + e.getMessage());
            throw new Exception("Can not read data from file.Please check file again");
        }
       }
    
    public void saveDataMountain() throws Exception{
            try {
                 String s = "";
        for (Mountain moun : listMountain) {
            String newDescription = moun.getDescription().replaceAll(", ", "; ");
            s = s + moun.getCode()+","+moun.getMountainName()+","+moun.getProvince()+","+newDescription;
        }
        s = s.substring(0, s.length());
                    fileManager.saveDataToFile(s);
            } catch (Exception e) {
                System.out.println("Nhap du lieu Mountain Khong thanh cong");
            }

    }
    public Mountain getMountainByCode(String code){
        for (Mountain mountain : listMountain) {
            if (mountain.getCode().toUpperCase().equals(code)){
                return mountain;
            }
        }
        return null;
    }
    public void showFullMountain(){
                    System.out.printf("-------------List Mountain------------\n");

        for (Mountain mountain : listMountain) {
                    System.out.printf("%s|%s|%s|%s\n",mountain.getCode(),mountain.getMountainName(),mountain.getProvince(),mountain.getDescription());
        }
    }
}
