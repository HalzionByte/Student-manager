package com.mycompany.studenrgrade;
import java.util.*;
public class Studenrgrade {
       static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        
         ArrayList<Student> arl = new ArrayList<>();
         int c;
         System.out.println("Welcome to the Student Grade Manager");
         System.out.println("Please enter the no of subjects to continue");
         c = sc.nextInt();
         String[] subject = new String[c];
         for( int i = 0; i < subject.length ; i++){
             System.out.println("Enter Sub "+(i+1)+" name : ");
             String st = sc.next();
             subject[i] = st;
        }
        while (true){
            System.out.println("What would you like to access\n1 register student\n2 Get summary for student\n3 list all students \n");
            int a = sc.nextInt();
            sc.nextLine();
            switch(a){
                case 1:
                    System.out.println("Enter Name of Student: ");
                    String n1 = sc.nextLine();
                    System.out.println("Enter Roll no of Student: ");
                    String n2 = sc.nextLine();
                    Student temp = new Student(n1, n2, c);
                    temp.EnterMarks(subject);
                    arl.add(temp);
                    break;
                case 2:
                    System.out.println("Enter Roll No to search:");
                    String searchRoll = sc.next();
                    Student foundStudent = null;

                for (Student s : arl) {
                if (s.rollno.equalsIgnoreCase(searchRoll)) {
                    foundStudent = s;
                    break; 
                }
                }

                if (foundStudent != null) {
                     foundStudent.Details();
                } else {
                    System.out.println("Student not found.");
                }
                break;
                case 3:
                    System.out.println("All Registered Students");
                    if (arl.isEmpty()){
                        System.out.println("No Registered Students Found");
                    } else {
                        for (Student s : arl ){
                            s.ExtraDetails(subject);
                            System.out.println("\n");
                        }
                    }
                    break;
                }
        }
    }

}
