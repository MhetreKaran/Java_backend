public class Employee{
    private int id;
    private String name;
    private int salary;
    private String designation;

    Employee(int i, String n, int s, String d){
        id=i;
        name=n;
        salary=s;
        designation=d;
    }

    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSalary(int salary){
        this.salary = salary;
    }
    public void setDesignation(String designation){
        this.designation = designation;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getSalary(){
        return salary;
    }
    public String getDesignation(){
        return designation;
    }
    
    public void displayEmployee(){
        System.out.println("----- EMPLOYEE DETAILS -----");
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
        System.out.println("Designation: "+designation);
    }
    public static void main(String []args){
        Employee emp1 = new Employee(101,"Karan",25000,"IT");
        Employee emp2 = new Employee(102,"Rahul",35000,"HR");
        emp1.displayEmployee();
        emp1.setSalary(30000);
        System.out.println("Karan's updated salary "+emp1.getSalary());
        emp1.displayEmployee();
        emp2.displayEmployee();
    }
}