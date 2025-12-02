import java.util.*;
import java.io.*;

abstract class Person {
    String name, email;
    abstract void displayInfo();
}

class Student extends Person {
    int roll;
    String course;
    double marks;
    String grade;

    Student(int r,String n,String e,String c,double m){
        roll=r; name=n; email=e; course=c; marks=m;
        calculateGrade();
    }

    void calculateGrade(){
        if(marks>=90) grade="A+";
        else if(marks>=80) grade="A";
        else if(marks>=70) grade="B";
        else if(marks>=60) grade="C";
        else grade="D";
    }

    void displayInfo(){
        System.out.println(roll+" "+name+" "+email+" "+course+" "+marks+" "+grade);
    }
}

interface RecordActions{
    void addStudent(Student s);
    void viewAll();
    void delete(String name);
    void search(String name);
    void sort();
}

class StudentManager implements RecordActions {

    List<Student> list = new ArrayList<>();

    public void addStudent(Student s){
        list.add(s);
    }

    public void viewAll(){
        for(Student s:list) s.displayInfo();
    }

    public void delete(String name){
        list.removeIf(s->s.name.equalsIgnoreCase(name));
    }

    public void search(String name){
        for(Student s:list){
            if(s.name.equalsIgnoreCase(name)){
                s.displayInfo();
                return;
            }
        }
        System.out.println("Not Found");
    }

    public void sort(){
        list.sort((a,b)->Double.compare(b.marks,a.marks));
    }

    void save() throws Exception{
        BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));
        for(Student s: list){
            bw.write(s.roll+","+s.name+","+s.email+","+s.course+","+s.marks);
            bw.newLine();
        }
        bw.close();
    }
}

class Loader implements Runnable {
    public void run(){
        try{
            System.out.print("Loading");
            Thread.sleep(1000);
            System.out.println("...");
        }catch(Exception e){}
    }
}

public class StudentMain {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        StudentManager m = new StudentManager();

        while(true){
            System.out.println("\n1 Add  2 View  3 Search  4 Delete  5 Sort  6 Exit");
            int ch = sc.nextInt(); sc.nextLine();

            if(ch==1){
                System.out.print("Roll: ");
                int r = sc.nextInt(); sc.nextLine();

                System.out.print("Name: ");
                String n = sc.nextLine();

                System.out.print("Email: ");
                String e = sc.nextLine();

                System.out.print("Course: ");
                String c = sc.nextLine();

                System.out.print("Marks: ");
                double mk = sc.nextDouble();

                Thread t = new Thread(new Loader());
                t.start(); t.join();

                m.addStudent(new Student(r,n,e,c,mk));
            }

            else if(ch==2) m.viewAll();

            else if(ch==3){
                System.out.print("Name: ");
                m.search(sc.nextLine());
            }

            else if(ch==4){
                System.out.print("Name: ");
                m.delete(sc.nextLine());
            }

            else if(ch==5){
                m.sort();
                m.viewAll();
            }

            else if(ch==6){
                m.save();
                break;
            }
        }
    }
}
