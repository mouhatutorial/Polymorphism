class Payment{
    void pay(){
        System.out.println("General Payment method");
    }
}
class UPI extends Payment{
    void pay(){
        System.out.println("Payment  using UPI");

    }
}
class CreditCard extends Payment{
    void pay(){
        System.out.println("Payment using CreditCard");
    }
}

public class Test13 {
  public static void main(String[] args) {
    
    Payment p;

    p = new UPI();
    p.pay();

    p= new CreditCard();
    p.pay();

   
  }  
}
