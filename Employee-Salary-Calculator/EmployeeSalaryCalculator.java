// ✅ 3️⃣ Employee Salary Calculator

// Task: Calculate salary based on overtime pay.
// Requirements:
// Private fields: employeeId (int), name (String), baseSalary (double), overtimeHours (int)
// Method:
// calculateSalary() → total salary = baseSalary + (overtimeHours * 200)
// Use arithmetic operators and return total salary.

class Employee{
    private int employeeId;
    private String name;
    private double baseSalary;
    private int overtimeHours;
    
    Employee(int employeeId,String name,double baseSalary,int overtimeHours){
        this.employeeId=employeeId;
        this.name=name;
        this.baseSalary=baseSalary;
        this.overtimeHours=overtimeHours;
    }
    
    public double calculateSalary(){
        return baseSalary+(overtimeHours*200);
    }
    
    public void displayEmployeeSalary(){
        System.out.println("========================");
        System.out.println("Employee Id:"+employeeId);
        System.out.println("Employee Name:"+name);
        System.out.println("Employee Base salary:"+baseSalary);
        System.out.println("Employee OverTime Hours:"+overtimeHours);
        System.out.println("Total Salary:"+calculateSalary());
        System.out.println("========================");
    }
}

class EmployeeSalaryCalculator{
    public static void main (String[] args) {
        Employee e=new Employee(22,"Imran",15000.0,10);
        e.displayEmployeeSalary();
    }
}