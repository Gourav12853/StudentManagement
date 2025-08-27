
import java.io.*;
import java.util.*;
import java.util.Scanner;
public class StudentMangement {
    private static List<Student> students=new ArrayList<>();

    public static void main(String[] args) {
        String fileName="StudentData.txt";
        readStudentData(fileName);

        Scanner sc=new Scanner(System.in);
        boolean exit=false;
        while(!exit){
            System.out.println("-----Student Management System -------");
            System.out.println("1. Add Student ");
            System.out.println("2.Remove Student ");
            System.out.println("3.Update Student ");
            System.out.println("Display Student by (Ascending) ");
            System.out.println("Display Student by Gpa (Descending )");
            System.out.println("exit");
            System.out.println("Enter your choice ");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                addStudent(sc);
                break;
                case 2:
                removeStudent(sc);
                break;
                case 3:
                updateStudent(sc);
                break;
                case 4:
                displayStudentsByName();
                break;
                case 5: 
                displayStudentsByGPA();
                break;
                case 6:
                exit=true;
                System.out.println("Thank you for using Student Management System ");
                break;
                default:
                System.out.println("Invalid choice : Please try again");
                break;
            }
        }
    }
    public static void readStudentData(String fileName){
        try(BufferedReader br=new BufferedReader(new FileReader(fileName)))
        {
            String line;
            while((line=br.readLine())!=null){
                String[] data=line.split(" ,");
                int id=Integer.parseInt(data[0].trim());
                String name=data[1].trim();
                double gpa=Double.parseDouble(data[2].trim());
                String city=data[3].trim();
                String university="MIT";

                Student student=new Student(id, name, gpa, city, university);
                students.add(student);
            }
            System.out.println("Student data loaded succesfully ");
        }catch(IOException e){
            System.out.println("An error occured while reading the student data "+e.getMessage());

        }catch(NumberFormatException e){
            System.out.println("Invalid number format in student data "+e.getMessage());
        }
    }
    public  static void addStudent(Scanner sc){
        System.out.println("---Add Student datails---");
        System.out.println("Enter ID ");
        int id=sc.nextInt();
        sc.nextLine();//consume newline character
        System.out.println("Enter Name ");
        String name=sc.next();
        sc.nextLine();
        System.out.println("Enter GPA ");
        double gpa=sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter City ");
        String city=sc.next();
        sc.nextLine();
        Student student=new Student(id, name, gpa, city, "MIT");
        students.add(student);
    
        System.out.println("Student added Succesfully");

    }
    public static void removeStudent(Scanner sc){
        System.out.println("----Remove Student----");
        System.out.println("Enter the ID of the student to remove ");
        int id=sc.nextInt();
        boolean found=false;
        Iterator<Student> itr=students.iterator();
        while(itr.hasNext()){
            Student student=itr.next();
            if(student.getId()==id){
                itr.remove();
                found=true;
                break;
            }
        }
        if(found){
            System.out.println("Student removed successfully ");
        }
        else{
            System.out.println("Student not found ");
        }
    }
    public static void updateStudent(Scanner sc){
        System.out.println("-----Update Student----");
        System.out.println("Enter Id of Student ");
        int id=sc.nextInt();
        sc.nextLine();
        boolean found=false;
        for(Student student:students)
        {
            if(student.getId()==id){
                
            System.out.println("Enter Name : ");
            String name=sc.next();
            if(!name.isEmpty()){
        
                student.setName(name);
            }
            System.out.println("Enter GPA : ");
            String gpaInput =sc.next();
            if(!gpaInput.isEmpty())
            {
                double gpa=Double.parseDouble(gpaInput);
                student.setGpa(gpa);
            }
            System.out.println("Enter city : ");
            String city=sc.next();
            if(!city.isEmpty()){
                student.setCity(city);
            }
            found=true;
            break;

        }
    }
    if(found){
        System.out.println("Student updated succesfully ");

    }
    else{
        System.out.println("Student not found ");
    }
}
public static void displayStudentsByName() {
        System.out.println("----- Students by Name (Ascending) -----");
        List<Student> sortedStudents = new ArrayList<>(students);
        Collections.sort(sortedStudents, Comparator.comparing(Student::getName));
        System.out.println("ID\tName\tGPA\tCity\tUniverity");
        System.out.println("******************************************");
        displayStudents(sortedStudents);
    }

    public static void displayStudentsByGPA() {
        System.out.println("----- Students by GPA (Descending) -----");
        List<Student> sortedStudents = new ArrayList<>(students);
        Collections.sort(sortedStudents, Comparator.comparingDouble(Student::getGpa).reversed());
        System.out.println("ID\tName\tGPA\tCity\tUniverity");
        System.out.println("******************************************");
        displayStudents(sortedStudents);
    }

    public static void displayStudents(List<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}

