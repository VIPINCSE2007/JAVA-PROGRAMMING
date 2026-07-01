// import java.util.*;

// public class FirstClass {

//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         String name = sc.nextLine();
//         System.out.println(name);

//     }

// }

import java.util.*;

public class FirstClass{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter your first name :");
        String name = sc.next();                           // next.Int  next.Float to input numbers

        System.out.print("enter your full name :");
        sc.nextLine();
        String fullname = sc.nextLine();
        
        System.out.println(name);        
        System.out.println(fullname);
    }
}