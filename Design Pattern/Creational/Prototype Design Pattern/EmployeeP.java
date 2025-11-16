public class EmployeeP implements EmployeePrototype{
    private String name;
    private String department;
    private double salary;

    public EmployeeP(String name, String department,double salary){
        this.name=name;
        this.department= department;
        this.salary = salary;
    }
    @Override
    public EmployeeP clone(){
        return new EmployeeP(this.name,this.department,this.salary);
    }
    public String toString(){
        return "{Employee Name: "+name+",Department: "+department+", Salary: "+salary+"}";
    }





}
