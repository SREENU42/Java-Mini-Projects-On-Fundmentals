// ✅ 6️⃣ Electricity Bill Generator

// Task: Calculate bill based on units.

// Requirements:
// Private fields: customerName (String), unitsConsumed (int)
// Bill Rules:
// If units < 100 → 3₹ per unit
// 100-300 → 4₹ per unit
// > 300 → 5₹ per unit
// Method: generateBill()
// ➡️ Practice relational and logical operators.


class Bill{
    private String customerName;
    private int unitsConsumed;
    
    Bill(String customerName, int unitsConsumed){
        this.customerName=customerName;
        this.unitsConsumed=unitsConsumed;
    }
    
    public double generateBill(){
        
        double bill=0;
        
        if(unitsConsumed<=100){
            bill=unitsConsumed*3;
        }else if(unitsConsumed<=300){
            bill=unitsConsumed*4;
        }else{
            bill=unitsConsumed*5;
        }
        
        System.out.println("=====Electricity Bill==========");
        System.out.println("Name of the customer:"+customerName);
        System.out.println("Units consumed:"+unitsConsumed);
        System.out.println("Bill:"+bill);
        return bill;
        
    }
}

class ElectricityBillGenerator{
    public static void main (String[] args) {
        Bill b=new Bill("Malik",200);
        
        b.generateBill();
    }
}