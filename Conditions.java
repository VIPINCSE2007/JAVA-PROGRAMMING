// import java.util.*;

// public class Conditions {
    
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter your age : ");
//         int age = sc.nextInt();

//         if(age>=18){
//             System.out.println("adult");
//         }else{
//             System.out.println("not adult");
//         }
//     }

// }

import java.util.*;

public class Conditions {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter A : ");
        int A = sc.nextInt();
        System.out.print("enter B : ");
        int B = sc.nextInt();

        if(A==B){
            System.out.println("A is equal to B");
        }else{
            if(A>B){
                System.out.println("A is greater than B");
            }else{
                System.out.println("B is greater than A");
            }
        }
    }

}
