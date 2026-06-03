import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class StudentSaver {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Your Name");
         String name = input.nextLine();
         System.out.println("Enter Your Age");
         int age = input.nextInt();
         try{
             FileWriter writer = new FileWriter("student.txt");
             writer.write(name + "\n");
             writer.write(age + "\n");
                     writer.close();
                     System.out.println("Saved Successfully");
         }
         catch (IOException e){
             System.out.println("Error occurred");
         }
    }
}
