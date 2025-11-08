// ✅ 1️⃣ Student Result System

// Task: Create a Student class that stores marks and calculates results.
// Requirements:
// Private fields: studentId (int), name (String), marks1, marks2, marks3 (int)
// Methods:
// calculateTotal()
// calculatePercentage()
// displayStudentDetails()
// If percentage ≥ 60 → Print "Pass" else "Fail"

class Student{
    private int studentId;
    private String name;
    private int[] marks=new int[3];
    
    Student(int studentId, String name,int marks1,int marks2,int marks3){
        this.studentId=studentId;
        this.name=name;
        this.marks[0]=marks1;
        this.marks[1]=marks2;
        this.marks[2]=marks3;
    }
    public int calculateTotal(){
        return marks[0]+marks[1]+marks[2];
    }
    public double calculatePercentage(){
        return(calculateTotal()/300.0)*100;
    
    }
    public void displayStudentDetails(){
        
        System.out.println("-------------Student details---------");
        System.out.println("Student Id:"+studentId);
        System.out.println("Name:"+name);
        System.out.println("Marks:"+marks[0]+","+marks[1]+","+marks[2]);
        System.out.println("Total Marks:"+calculateTotal());
        System.out.println("Percentage:"+calculatePercentage()+"%");
        
        if(calculatePercentage()>60){
            System.out.println("Result:Pass");
        }else{
            System.out.println("Result:Fail");
        }
        
    }
    
    
}
class StudentResultSystem{
    public static void main (String[] args) {
        Student s=new Student(42,"Syhed",90,97,99);
        s.displayStudentDetails();
    }
}