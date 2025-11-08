// ✅ 7️⃣ BMI Calculator

// Task: Determine health category.

// Requirements:
// Fields: height (double), weight (double)
// BMI Formula: weight / (height * height)
// Categorize:
// BMI < 18.5 → "Underweight"
// Between 18.5–24.9 → "Normal"
// ≥ 25 → "Overweight"


import java.util.Scanner;
class BMICalculator{
  public static void main (String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your weight(in Kg):");
    double weight=sc.nextDouble();
    
    System.out.println("Enter your height(in meters):");
    double height=sc.nextDouble();
    
    double bmi=weight / (height * height);
    
    if(bmi<18.5){
      System.out.println("Underweight");
    }else if(bmi>18.5&&bmi<24.9){
      System.out.println("Normal");
    }else {
      System.out.println("Category: Overweight");
    }
  }
}