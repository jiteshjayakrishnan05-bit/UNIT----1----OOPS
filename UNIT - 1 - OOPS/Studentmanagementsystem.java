import java.util.*;

class Student{
    
    String name;
    String dept;
    String deg ;
    int age;
    int rno;
    
    void display(){
        
            System.out.println("Name: "+name);
            System.out.println("Register number: "+rno);
            System.out.println("Department: "+dept);
            System.out.println("Degree: "+deg);
            System.out.println("Age: "+age);
        
    }
    
}

public class Studentmanagementsystem {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the total number of Students: ");
        int n = sc.nextInt();
        sc.nextLine();
        Student[] s = new Student[n];
        for(int i = 0; i<n ; i++){ 
            s[i] = new Student();
        System.out.println("Enter the details of student "+(i+1));
        System.out.print("Enter Name: ");
            s[i].name = sc.nextLine();

            System.out.print("Enter Register number: ");
            s[i].rno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Department: ");
            s[i].dept = sc.nextLine();

            System.out.print("Enter Degree: ");
            s[i].deg = sc.nextLine();

            System.out.print("Enter Age: ");
            s[i].age = sc.nextInt();
            sc.nextLine();
        }
        System.out.println("Student Details");
        for(int i=0 ; i<n ; i++){
            s[i].display();
        }
        sc.close();
    }
}