// ✅ 4️⃣ Rectangle Area & Perimeter Calculator

// Task: Use data types and operators for mathematical operations.
// Requirements:
// Private fields: length (double), width (double)
// Methods:
// calculateArea()
// calculatePerimeter()
// ➡️ Practice operators *, +.

class Rectangle{
    private double length;
    private double width;
    
    Rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }
    
    public double calculateArea(){
        return length*width;
    }
    public double calculatePerimeter(){
        return 2*(length+width);
    }
}

class RectangleA_PCalculator{
    public static void main (String[] args) {
        Rectangle r=new Rectangle(10.0,5.0);
        
        
        System.out.println("Area of the Rectangle:"+r.calculateArea());
        System.out.println("Perimeter of the Rectangle:"+r.calculatePerimeter());
        
    }
}