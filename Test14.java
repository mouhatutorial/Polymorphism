class Payment{
    Payment getPayment(){
        System.out.println("Tis is Payment");
        return this;
    }
}
class UPI extends Payment{
    UPI getPayment(){
        System.out.println("This is UPI class");
        return this;
    }
}
class CreditCard extends Payment{
    CreditCard getPayment(){
        System.out.println("This is CreditCard class");
        return this;
    }
}

public class Test14 {
  public static void main(String[] args) {
    
    Payment p;

    p = new UPI();
    p.getPayment();

    p= new CreditCard();
    p.getPayment();

   
  }  
}
