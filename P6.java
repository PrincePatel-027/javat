import java.util.*;

class Books implements Comparable<Books>{
    int bid;
    String name;
    String aname;
    double price;

    Books(int bid, String name, String aname, double price){
        this.bid = bid;
        this.name = name;
        this.aname = aname;
        this.price = price;
    }

    public int compareTo(Books b){
        return this.bid - b.bid;
    }
}

class bcrud{
    Scanner sc = new Scanner(System.in);
    ArrayList<Books> al = new ArrayList<>();

    // ADD BOOK

    void add(){
        System.out.println("Enter number of books: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){

            System.out.println("Enter Book ID: ");
            int bid = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Book Name: ");
            String name = sc.nextLine();

            System.out.println("Enter Author Name: ");
            String aname = sc.nextLine();

            System.out.println("Enter Book Price: ");
            double price = sc.nextDouble();

            al.add(new Books(bid, name, aname, price));

            System.out.println("Book Added Successfully!");
        }
    }

    // DISPLAY BOOKS

    void display(){
        Iterator<Books> it = al.iterator();

        if(al.isEmpty()){
            System.out.println("No Records Found");
        }

        while(it.hasNext()){
            Books b = it.next();

            System.out.println(b.bid + " " + b.name + " " + b.aname + " " + b.price);
        }

        System.out.println("Total Books: " + al.size());
    }

    // EDIT BOOK

    void edit(){
        System.out.println("Enter Book ID to Update: ");
        int bid = sc.nextInt();

        boolean flag = true;
        Iterator<Books> it = al.iterator();

        while(it.hasNext()){
            Books b = it.next();

            if(b.bid == bid){

                System.out.println("1. Update Book Name");
                System.out.println("2. Update Author Name");
                System.out.println("3. Update Price");
                System.out.println("4. Update All Information");
                System.out.println("Enter Choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice){

                    case 1:
                        System.out.println("Enter New Book Name: ");
                        b.name = sc.nextLine();
                        break;

                    case 2:
                        System.out.println("Enter New Author Name: ");
                        b.aname = sc.nextLine();
                        break;

                    case 3:
                        System.out.println("Enter New Price: ");
                        b.price = sc.nextDouble();
                        break;

                    case 4:
                        System.out.println("Enter New Book Name: ");
                        b.name = sc.nextLine();

                        System.out.println("Enter New Author Name: ");
                        b.aname = sc.nextLine();

                        System.out.println("Enter New Price: ");
                        b.price = sc.nextDouble();
                        break;

                    default:
                        System.out.println("Invalid Choice");
                        return;
                }

                System.out.println("Book Updated Successfully!");
                System.out.println(b.bid + " " + b.name + " " + b.aname + " " + b.price);

                flag = false;
            }
        }

        if(flag == true){
            System.out.println("Record Not Found");
        }
    }

    // DELETE BOOK

    void delete(){
        System.out.println("Enter Book ID to Delete: ");
        int bid = sc.nextInt();

        boolean flag = true;
        Iterator<Books> it = al.iterator();

        while(it.hasNext()){
            Books b = it.next();

            if(b.bid == bid){
                it.remove();

                System.out.println("Book ID " + bid + " is removed");

                flag = false;
            }
        }

        if(flag == true){
            System.out.println("Record Not Found");
        }
    }

    // SEARCH BOOK

    void search(){
        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by Book Name");
        System.out.println("3. Search by Author Name");
        System.out.println("4. Search by Price");
        System.out.println("Enter Choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        boolean flag = true;
        Iterator<Books> it = al.iterator();

        switch(choice){

            case 1:
                System.out.println("Enter Book ID: ");
                int bid = sc.nextInt();

                while(it.hasNext()){
                    Books b = it.next();

                    if(b.bid == bid){
                        System.out.println(b.bid + " " + b.name + " " + b.aname + " " + b.price);
                        flag = false;
                    }
                }
                break;

            case 2:
                System.out.println("Enter Book Name: ");
                String name = sc.nextLine();

                while(it.hasNext()){
                    Books b = it.next();

                    if(b.name.equals(name)){
                        System.out.println(b.bid + " " + b.name + " " + b.aname + " " + b.price);
                        flag = false;
                    }
                }
                break;

            case 3:
                System.out.println("Enter Author Name: ");
                String aname = sc.nextLine();

                while(it.hasNext()){
                    Books b = it.next();

                    if(b.aname.equals(aname)){
                        System.out.println(b.bid + " " + b.name + " " + b.aname + " " + b.price);
                        flag = false;
                    }
                }
                break;

            case 4:
                System.out.println("Enter Book Price: ");
                double price = sc.nextDouble();

                while(it.hasNext()){
                    Books b = it.next();

                    if(b.price == price){
                        System.out.println(b.bid + " " + b.name + " " + b.aname + " " + b.price);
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

    // SORT BOOKS

    void sortData(){
        System.out.println("1. Sort by Book ID");
        System.out.println("2. Sort by Book Name");
        System.out.println("3. Sort by Author Name (Reverse)");
        System.out.println("4. Sort by Price");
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
                Collections.sort(al, Collections.reverseOrder(new Sortauthor()));
                break;

            case 4:
                Collections.sort(al, new Sortprice());
                break;

            default:
                System.out.println("Invalid Choice");
                return;
        }

        System.out.println("Books Sorted Successfully!");
        display();
    }
}

// SORT BY BOOK NAME

class Sortname implements Comparator<Books>{
    public int compare(Books b, Books b1){
        return b.name.compareTo(b1.name);
    }
}

// SORT BY AUTHOR NAME

class Sortauthor implements Comparator<Books>{
    public int compare(Books b, Books b1){
        return b.aname.compareTo(b1.aname);
    }
}

// SORT BY PRICE

class Sortprice implements Comparator<Books>{
    public int compare(Books b, Books b1){
        return Double.compare(b.price, b1.price);
    }
}

// MAIN CLASS

public class P6{
    public static void main(String args[]){

        bcrud bc = new bcrud();

        while(true){
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Edit Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Search Book");
            System.out.println("6. Sort Books");
            System.out.println("7. Exit");
            System.out.println("Enter Choice: ");

            int n = bc.sc.nextInt();

            switch(n){

                case 1:
                    bc.add();
                    break;

                case 2:
                    bc.display();
                    break;

                case 3:
                    bc.edit();
                    break;

                case 4:
                    bc.delete();
                    bc.display();
                    break;

                case 5:
                    bc.search();
                    break;

                case 6:
                    bc.sortData();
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