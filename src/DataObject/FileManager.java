/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DataObject;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 *
 * @author toila
 */
public class FileManager {
    /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

    private String fileName;
    
    public FileManager() {
    }
    //-------------------------------------------------------
    public FileManager(String fileName) {
        this.fileName = fileName;
    }
    //-------------------------------------------------------
    public List<String> readDataFromFile() throws Exception {
            List<String> bag;
            File file = new File(fileName);
            Path path = file.toPath();
            bag = Files.readAllLines(path,Charset.forName("utf-8"));
            return bag;
    }
    //-------------------------------------------------------
    public void saveDataToFile(String data) throws IOException {
        Files.write(new File(fileName).toPath(), data.getBytes(Charset.forName("UTF-8")));
    }
    
}

