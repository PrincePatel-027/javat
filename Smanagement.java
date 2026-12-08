import java.util.*;

class Student implements Comparable<Student>{
    int rollno;
    String name;
    String city;

    Student(int rollno, String name, String city){
        this.rollno = rollno;
        this.name = name;
        this.city = city;
    }

    public int compareTo(Student s){
        return this.rollno - s.rollno;
    }
}

class SMS{
    Scanner sc = new Scanner(System.in);
    ArrayList<Student> al = new ArrayList<>();

    // ADD STUDENT

    void add(){
        System.out.println("Enter the number of students: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.println("Enter Roll No: ");
            int rollno = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name: ");
            String name = sc.nextLine();

            System.out.println("Enter City: ");
            String city = sc.nextLine();

            al.add(new Student(rollno, name, city));

            System.out.println("Student Added Successfully!");
        }
    }

    // DISPLAY STUDENTS

    void display(){
        Iterator<Student> it = al.iterator();

        if(al.isEmpty()){
            System.out.println("No Student Records Found");
        }

        while(it.hasNext()){
            Student s = it.next();

            System.out.println(s.rollno + " " + s.name + " " + s.city);
        }

        System.out.println("Total Students: " + al.size());
    }

    // EDIT STUDENT

    void edit(){
        System.out.println("Enter Roll No to Edit: ");
        int rollno = sc.nextInt();

        boolean flag = true;
        Iterator<Student> it = al.iterator();

        while(it.hasNext()){
            Student s = it.next();

            if(s.rollno == rollno){

                System.out.println("1. Only Name");
                System.out.println("2. Only City");
                System.out.println("3. Both Name and City");
                System.out.println("Enter Choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice){
                    case 1:
                        System.out.println("Enter New Name: ");
                        s.name = sc.nextLine();
                        break;

                    case 2:
                        System.out.println("Enter New City: ");
                        s.city = sc.nextLine();
                        break;

                    case 3:
                        System.out.println("Enter New Name: ");
                        s.name = sc.nextLine();

                        System.out.println("Enter New City: ");
                        s.city = sc.nextLine();
                        break;

                    default:
                        System.out.println("Invalid Choice");
                        return;
                }

                System.out.println("Record Updated Successfully!");
                System.out.println(s.rollno + " " + s.name + " " + s.city);

                flag = false;
            }
        }

        if(flag == true){
            System.out.println("Record Not Found");
        }
    }

    // DELETE STUDENT

    void delete(){
        System.out.println("Enter Roll No to Delete: ");
        int rollno = sc.nextInt();

        boolean flag = true;
        Iterator<Student> it = al.iterator();

        while(it.hasNext()){
            Student s = it.next();

            if(s.rollno == rollno){
                it.remove();

                System.out.println("Student Roll No " + s.rollno + " is removed");

                flag = false;
            }
        }

        if(flag == true){
            System.out.println("Record Not Found");
        }
    }

    // SEARCH STUDENT

    void search(){
        System.out.println("1. Search by Roll No");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by City");
        System.out.println("Enter Choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        boolean flag = true;
        Iterator<Student> it = al.iterator();

        switch(choice){

            case 1:
                System.out.println("Enter Roll No to Search: ");
                int rollno = sc.nextInt();

                while(it.hasNext()){
                    Student s = it.next();

                    if(s.rollno == rollno){
                        System.out.println(s.rollno + " " + s.name + " " + s.city);
                        flag = false;
                    }
                }
                break;

            case 2:
                System.out.println("Enter Name to Search: ");
                String name = sc.nextLine();

                while(it.hasNext()){
                    Student s = it.next();

                    if(s.name.equals(name)){
                        System.out.println(s.rollno + " " + s.name + " " + s.city);
                        flag = false;
                    }
                }
                break;

            case 3:
                System.out.println("Enter City to Search: ");
                String city = sc.nextLine();

                while(it.hasNext()){
                    Student s = it.next();

                    if(s.city.equals(city)){
                        System.out.println(s.rollno + " " + s.name + " " + s.city);
                        flag = false;
                    }
                }
                break;

            default:
                System.out.println("Invalid Choice");
                return;
        }

        if(flag == true){
            System.out.println("Record Not Found");
        }
    }

    // SORT STUDENTS

    void sortData(){
        System.out.println("1. Sort by Roll No");
        System.out.println("2. Sort by Name");
        System.out.println("3. Sort by City (Reverse)");
        System.out.println("Enter Choice: ");

        int choice = sc.nextInt();

        switch(choice){

            case 1:
                Collections.sort(al);
                break;

            case 2:
                Collections.sort(al, new Sortname());
                break;

            case 3:
                Collections.sort(al, Collections.reverseOrder(new Sortcity()));
                break;

            default:
                System.out.println("Invalid Choice");
                return;
        }

        System.out.println("Records Sorted Successfully!");
        display();
    }
}

// SORT BY NAME

class Sortname implements Comparator<Student>{
    public int compare(Student s, Student s1){
        return s.name.compareTo(s1.name);
    }
}

// SORT BY CITY

class Sortcity implements Comparator<Student>{
    public int compare(Student s, Student s1){
        return s.city.compareTo(s1.city);
    }
}

// MAIN CLASS

public class P5{
    public static void main(String args[]){

        SMS sms = new SMS();

        while(true){
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Edit Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Sort Students");
            System.out.println("7. Exit");
            System.out.println("Enter Choice: ");

            int n = sms.sc.nextInt();

            switch(n){

                case 1:
                    sms.add();
                    break;

                case 2:
                    sms.display();
                    break;

                case 3:
                    sms.edit();
                    break;

                case 4:
                    sms.delete();
                    sms.display();
                    break;

                case 5:
                    sms.search();
                    break;

                case 6:
                    sms.sortData();
                    break;

                case 7:
                    System.out.println("Program Terminated");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
    }
}