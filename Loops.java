// print hello world 10 times 
// public class Loops {
//     public static void main(String[] args){
//         for(int i=0 ; i < 10 ; i = i+1){
//             System.out.println("hello world");
//         }
//     }
// }


// print number from 1 to 10
// public class Loops {
//     public static void main(String[] args){
//         for(int i=1 ; i <= 10 ;i++){
//             System.out.println(i);
//         }
//     }
// }

// print number from 1 to 10 using while loop 
// public class Loops{
//     public static void main(String[] args){
//         int i = 0;
//         while(i<11){                           // if the statement is wrong then nothing will be printed
//             System.out.println(i);
//             i++;
//         }

//     }
// }

// print numbers from 1 to 10 using do while loop
public class Loops{
    public static void main(String[] args){
        int i = 12;
        do{
            
            System.out.println(i);           // difference between do-while / while loop is if the below statement is wrong 
            i++;                             // then atleast print statement is printed once
        }
        while(i<10);
    }
}

