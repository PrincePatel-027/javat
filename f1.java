import java.util.*;

class emp {
    int id;
    String name;
    int salary;

    emp(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class f1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<emp> al = new ArrayList<>();

        while (true) {

            System.out.println("\n1. Add");
            System.out.println("2. Display");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Search");
            System.out.println("6. Sort");
            System.out.println("7. Exit");

            System.out.println("Enter choice");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter id");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.println("Enter name");
                    String name = sc.nextLine();

                    System.out.println("Enter salary");
                    int salary = sc.nextInt();

                    al.add(new emp(id, name, salary));

                    System.out.println("Added successfully");
                    break;

                case 2:
                    System.out.println("==== Details ====");

                    if (al.isEmpty()) {
                        System.out.println("Not found");
                    } else {
                        for (emp e : al) {
                            System.out.println(
                                e.id + " " + e.name + " " + e.salary
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.println("Enter id for update");
                    int r = sc.nextInt();

                    boolean flag = true;

                    Iterator<emp> it = al.iterator();

                    while (it.hasNext()) {
                        emp e = it.next();

                        if (e.id == r) {

                            System.out.println("1. Only name");
                            System.out.println("2. Only salary");
                            System.out.println("3. Both");

                            System.out.println("Enter choice");
                            int ch = sc.nextInt();

                            switch (ch) {

                                case 1:
                                    sc.nextLine();
                                    System.out.println("Enter name");
                                    e.name = sc.nextLine();
                                    break;

                                case 2:
                                    System.out.println("Enter salary");
                                    e.salary = sc.nextInt();
                                    break;

                                case 3:
                                    sc.nextLine();
                                    System.out.println("Enter name");
                                    e.name = sc.nextLine();

                                    System.out.println("Enter salary");
                                    e.salary = sc.nextInt();
                                    break;

                                default:
                                    System.out.println("Invalid choice");
                                    break;
                            }

                            System.out.println("Updated successfully");
                            System.out.println(
                                e.id + " " + e.name + " " + e.salary
                            );

                            flag = false;
                            break;
                        }
                    }

                    if (flag) {
                        System.out.println("Employee not found");
                    }
                    break;

                case 4:
                    System.out.println("Enter id for delete");
                    int idd = sc.nextInt();

                    boolean found = false;

                    Iterator<emp> itr = al.iterator();

                    while (itr.hasNext()) {
                        emp e = itr.next();

                        if (e.id == idd) {
                            itr.remove();
                            System.out.println("Deleted successfully");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee not found");
                    }
                    break;

                case 5:
                    System.out.println("----- Select -----");

                    System.out.println("1. ID");
                    System.out.println("2. Name");
                    System.out.println("3. Salary");

                    System.out.println("Enter choice");
                    int ch = sc.nextInt();

                    boolean search = false;

                    Iterator<emp> its = al.iterator();

                    switch (ch) {

                        case 1:
                            System.out.println("Enter id");
                            int eid = sc.nextInt();

                            while (its.hasNext()) {
                                emp e = its.next();

                                if (e.id == eid) {
                                    System.out.println(
                                        e.id + " " + e.name + " " + e.salary
                                    );
                                    search = true;
                                }
                            }
                            break;

                        case 2:
                            sc.nextLine();
                            System.out.println("Enter name");
                            String ename = sc.nextLine();

                            while (its.hasNext()) {
                                emp e = its.next();

                                if (e.name.equalsIgnoreCase(ename)) {
                                    System.out.println(
                                        e.id + " " + e.name + " " + e.salary
                                    );
                                    search = true;
                                }
                            }
                            break;

                        case 3:
                            System.out.println("Enter salary");
                            int esalary = sc.nextInt();

                            while (its.hasNext()) {
                                emp e = its.next();

                                if (e.salary == esalary) {
                                    System.out.println(
                                        e.id + " " + e.name + " " + e.salary
                                    );
                                    search = true;
                                }
                            }
                            break;

                        default:
                            System.out.println("Invalid choice");
                            break;
                    }

                    if (!search && ch >= 1 && ch <= 3) {
                        System.out.println("Employee not found");
                    }
                    break;

                case 6:
                    System.out.println("Select sorting");
                    System.out.println("1. ID");
                    System.out.println("2. Name");
                    System.out.println("3. Salary");

                    System.out.println("Enter choice");
                    int choi = sc.nextInt();

                    Comparator<emp> comp = null;

                    if (choi == 1) {
                        comp = Comparator.comparingInt(e -> e.id);
                    }
                    else if (choi == 2) {
                        comp = Comparator.comparing(
                            e -> e.name,
                            String.CASE_INSENSITIVE_ORDER
                        );
                    }
                    else if (choi == 3) {
                        comp = Comparator.comparingInt(e -> e.salary);
                    }
                    else {
                        System.out.println("Invalid choice");
                        break;
                    }

                    System.out.println("1. Ascending");
                    System.out.println("2. Descending");

                    System.out.println("Enter order");
                    int order = sc.nextInt();

                    if (order == 2) {
                        comp = comp.reversed();
                    }
                    else if (order != 1) {
                        System.out.println("Invalid order");
                        break;
                    }

                    Collections.sort(al, comp);

                    System.out.println("Sorted successfully");

                    for (emp e : al) {
                        System.out.println(
                            e.id + " " + e.name + " " + e.salary
                        );
                    }
                    break;

                case 7:
                    System.out.println("Exited");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}