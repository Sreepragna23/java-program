import java.util.Scanner;

public class student {
     static void student (String name ){

         System.out.println(name);
    }
    public static int age (int age){

         return age;
    }
    public static  int marks(){
         Scanner input = new Scanner(System.in);
         System.out.println("Enter your marks m1:");
         int m1= input.nextInt();
         System.out.println("Enter your marks m2:");
         int m2= input.nextInt();
         System.out.println("Enter your marks m3:");
         int m3= input.nextInt();
         double total = m1+m2+m3;
         double average=total/3;
         double percent = (average*100)/300;
         return (int)percent;
     }


    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter your name:");
         String name = input.nextLine();
         System.out.println("Enter your age:");
         int age = input.nextInt();
         System.out.println("Enter your m1:");
         int m1 = input.nextInt();
         System.out.println("Enter your m2:");
         int m2 = input.nextInt();
         System.out.println("Enter your m3:");
         int m3 = input.nextInt();
        double total = m1+m2+m3;
        System.out.println("The total marks are:"+total);
        double average=total/3;
        System.out.println("The average marks are:"+average);
        double percent = (average*100)/300;
        System.out.println("The percent marks are:"+percent);



    }

}

