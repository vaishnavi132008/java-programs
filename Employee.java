import java.util.Scanner;

class Employee {
    String Emp_name, Add, Mailid, Mobno;
    int Emp_id;
    double bp, da, hra, pf, sc, gs, ns;
    Scanner input = new Scanner(System.in);

    void getdetails() {
        System.out.println("Employee Name:");
        Emp_name = input.nextLine();
        System.out.println("Employee address:");
        Add = input.nextLine();
        System.out.println("Employee Mail id:");
        Mailid = input.nextLine(); 
        System.out.println("Employee Mobile no:");
        Mobno = input.nextLine();
        System.out.println("Employee Basic pay:");
        bp = input.nextDouble();
    }

    void display(String designation) {
        System.out.println("============PAY SLIP===========");
        System.out.println("Designation:" + designation);
        System.out.println("Emp Id:" + Emp_id);
        System.out.println("Emp Name:" + Emp_name);
        System.out.println("Emp Mail id:" + Mailid);
        System.out.println("Address:" + Add);
        System.out.println("Mobile no:" + Mobno);
        System.out.println("Basic pay:" + bp);
        System.out.println("DA:" + da);             
        System.out.println("HRA:" + hra);
        System.out.println("PF:" + pf);             
        System.out.println("Staff club:" + sc);
        System.out.println("===========================");
        System.out.println("Gross salary:" + gs);
        System.out.println("Net salary:" + ns);
        System.out.println("==========*******==========");
    }
}

class Programmer extends Employee {
    void calculatesalary() {
        da = bp * 90 / 100;
        pf = bp * 10 / 100;
        hra = bp * 12 / 100;
        sc = bp * 2 / 100;
        gs = bp + da + hra;
        ns = gs - pf - sc;
    }
}

class Assistantprofessor extends Employee {
    void calculatesalary() {
        da = bp * 95 / 100;
        pf = bp * 12 / 100;
        hra = bp * 15 / 100;
        sc = bp * 4 / 100;
        gs = bp + da + hra;
        ns = gs - pf - sc;
    }
}

class Associativeprofessor extends Employee {
    void calculatesalary() {
        da = bp * 80 / 100;
        pf = bp * 20 / 100;
        hra = bp * 5 / 100;
        sc = bp * 1 / 100;
        gs = bp + da + hra;
        ns = gs - pf - sc;
    }
}

class Professor extends Employee {
    void calculatesalary() {
        da = bp * 85 / 100;
        pf = bp * 15 / 100;
        hra = bp * 10 / 100;
        sc = bp * 5 / 100;
        gs = bp + da + hra;
        ns = gs - pf - sc;
    }
}

class Emplo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("1. Programmer");
        System.out.println("2. Assistant professor");
        System.out.println("3. Associative professor");
        System.out.println("4. Professor");
        System.out.println("Enter your choice:");
        
        int choice = scanner.nextInt(); 

        switch (choice) {
            case 1:
                Programmer p = new Programmer();
                p.getdetails();
                p.calculatesalary();
                p.display("Programmer");
                break;
            case 2:
                Assistantprofessor ap = new Assistantprofessor();
                ap.getdetails();
                ap.calculatesalary();
                ap.display("Assistantprofessor");
                break;
            case 3:
                Associativeprofessor asp = new Associativeprofessor();
                asp.getdetails();
                asp.calculatesalary();
                asp.display("Associativeprofessor");
                break;
            case 4:
                Professor pro = new Professor();
                pro.getdetails();
                pro.calculatesalary();
                pro.display("Professor");
                break;
            default:
                System.out.println("Invalid choice");
        }
        
        scanner.close();
    }
}
