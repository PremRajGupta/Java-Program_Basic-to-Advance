package Basic;

import java.util.*;
public class Input_User {
    public static void main(String arg[]) {

        Scanner star = new Scanner(System.in);
        
        // String name=star.next();//prem raj //output: prem

        System.out.print("Enter You Full Name: ");
        String name=star.nextLine();//full name

        System.out.println("Your Name is: " + name);

    }
}
