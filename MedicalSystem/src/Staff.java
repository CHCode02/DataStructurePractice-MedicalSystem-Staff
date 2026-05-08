
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public class Staff {

    private int id;
    private String name;
    private String phoneNo;
    private static SetInterface<Staff> staffList = new LinkedSet();
    private static int counter = 0;

    public Staff(String name, String phoneNo) {
        this.name = name;
        this.phoneNo = phoneNo;
        this.id = 1000 + counter;
        counter ++;
    }
    
    public void generateId(){
        
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
    
    public static void addStaff(Staff staff){
        
        
        if(staffList.insert(staff)){
        
        
        }
    }
    
    public static void viewStaff(){
        Iterator it = staffList.getIterator();
        while(it.hasNext()){
            System.out.println(it.next().toString());
        }
    }
    
    public void displayStaff(){
        
        
    }
    
    public static void importStaff(String fileName){
        SetInterface<Staff> importList = new LinkedSet();
        try {
      File source = new File("src/" + fileName + ".txt");
      Scanner textReader = new Scanner(source);
      textReader.useDelimiter("-|\n");
      while (textReader.hasNext()) {
        String name = textReader.next();
        String number = textReader.next();
        
        staffList.insert(new Staff(name,number));
          System.out.println("1");
        
      }
      
      textReader.close();
    } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    }
    public static void deleteStaff(int target){
        staffList.remove(target);
    }
    
    public String toString(){
        return id + name + phoneNo;
    }
    
    public int hashCode(){
        return id;
    }
    public boolean isExist(int staffId){
        return staffList.contain(staffId);
    }
    

    
    
    
}
