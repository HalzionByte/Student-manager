
package com.mycompany.studenrgrade;

import java.util.*;
public class Student {
    String rollno;
    String name;
    int[] marks;
    double avg;
    int high , low;
    static Scanner sc = new Scanner(System.in);
    
    Student (){
    rollno = "000";
    name = "Test";
    high = 0;
    low = 0;
    avg = 0.0;
    
}
    Student (String n, String rn, int c  ){
        this.name = n;
        this.rollno = rn;
        this.marks = new int[c];
    }
   
    
    public void EnterMarks( String[] subject){
        for( int i = 0; i < this.marks.length ; i++){
            System.out.println("Enter marks for "+subject[i]+"\n");
            int m = sc.nextInt();
            marks[i] = m;
        }
        this.Average();
        this.High();
        this.Low();
    }
    
    public void Average(){
        int total = 0;
        for ( int i = 0; i < marks.length;i++){
            total = total + marks[i];
        }
        this.avg = total / marks.length;
        
    }
    public void High(){
        this.high = marks[0];
         for ( int m : this.marks){
            if ( m > this.high){
                this.high = m;
            }
        }
         
    }
    public void Low(){
        this.low = marks[0];
         for ( int l : marks){
            if (l < this.low){
                this.low = l;
            }
        }
         
    }
    
    public void Details(){
        System.out.println("Name : "+this.name+
                "\nRoll NO : "+ this.rollno +"\nAverage marks : "+this.avg+"\nHighest marks : "+this.high+"\nLowest marks : "+this.low);
    }

    public void ExtraDetails(String [] sub){
        this.Details();
        for (int i=0; i < this.marks.length ; i++){
            System.out.println(sub[i]+" : "+this.marks[i]);
        }
    }
}
