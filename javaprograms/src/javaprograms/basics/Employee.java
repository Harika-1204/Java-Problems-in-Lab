package javaprograms.basics;

class Employee {
    int Empid;
    String Empname;

    Employee(int Empid, String Empname) {
        this.Empid = Empid;
        this.Empname = Empname;

        System.out.println("Employee constructor is called");
    }
}

class Manager extends Employee {
    double Empph;

    Manager(int Empid, String Empname, double Empph) {
        super(Empid, Empname);
        this.Empph = Empph;
    }

    void show() {
        System.out.println("Employee id is: " + Empid);
        System.out.println("Employee name is: " + Empname);
        System.out.println("Employee phone number is: " + Empph);
    }

    public static void main(String[] args) {
        Manager m = new Manager(1, "sasi", 12345677d);
        m.show();
    }
}