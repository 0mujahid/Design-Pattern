public class MainPrototype {

    public static void main(String[] args) {
       EmployeeP base = new EmployeeP("Mujahid","Senior Software Engineer",170000);

       EmployeeP emp1 = base.clone();
       emp1=new EmployeeP("Logno","Manager",90000);
       EmployeeP emp2 =base.clone();
       emp2=new EmployeeP("Arafat","Intern",30000);
       
       System.out.println("Base Employee:"+base);
       System.out.println("Employee 1:"+emp1);
       System.out.println("Employee 2 :"+emp2);
    }
    
}
 