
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
public class SetClient {
    public static void main(String[] args) {
        int choice;
        Scanner sc = new Scanner(System.in);
        
        do{
        System.out.println("1. View Staff");
        System.out.println("2. Add Staff");
        System.out.println("3. Import Staff List");
        System.out.println("4. Delete Staff");
        System.out.println("5. Get front");
        
        choice = sc.nextInt();
        
        if(choice == 1){
            Staff.viewStaff();
        }
        
        else if(choice == 2){
            System.out.println("Enter staff name : ");
            String name = sc.next();
            System.out.println("Enter staff phone number : ");
            String phone = sc.next();
            
            Staff.addStaff(new Staff(name, phone));
        }
        
         else if(choice == 3){
            System.out.print("Enter file name : ");
            String fileName = sc.next();
            
            Staff.importStaff(fileName);
        }
        
        
        else if(choice == 4){
            Staff.viewStaff();
            System.out.println("Enter the staff to delete : ");
            int id = sc.nextInt();
            Staff.deleteStaff(id);
        }

        }while(choice != -1);
    }
}
