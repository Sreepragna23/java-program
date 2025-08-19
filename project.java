import java.util.Scanner;

public class project {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your name:");
        String name=sc.nextLine();
        System.out.println("enter your class:");
        String classrm=sc.nextLine();
        System.out.println("enter your age:");
        int age=sc.nextInt();
        System.out.println("enter your gender:");
        char gender=sc.next().charAt(0);
        System.out.println("enter marks of sub1:");
        int sub1=sc.nextInt();
        System.out.println("enter marks of sub2:");
        int sub2=sc.nextInt();
        System.out.println("enter marks of sub3:");
        int sub3=sc.nextInt();
        double total=sub1+sub2+sub3;
        double average=total/3;
        double percent =total/300*100;
        String check=(total>=180)?"pass":"fail";
        System.out.println("Name of student:"+name);
        System.out.println("class os student:"+classrm);
        System.out.println("age of student:"+age);
        System.out.println("gender of student:"+gender);
        System.out.println("marks of student:"+sub1);
        System.out.println("marks of student:"+sub2);
        System.out.println("marks of student:"+sub3);
        System.out.println("total of student:"+total);
        System.out.println("average of student:"+average);
        System.out.println("percentage of student:"+ percent);
        System.out.println("Result of a student is:"+check);

    }
}
