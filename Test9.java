public class Test9 {
public static void main(String[] args) {
  Bank b;
  
  b = new Bank();
  System.out.println("Bank Interest Rate: " + b.interest() + "%");
  b = new SBI();
  System.out.println("SBI Interest Rate: "+b.interest() + "%");
  b = new ICICI();
  System.out.println("ICICI Interest Rate: " +b.interest() + "%");
   b = new HDFC();
   System.out.println("HDFC Interest Rate: "+b.interest() + "%");
    }
}
class Bank{
    double interest(){
        return 5.0;
    }
}
class SBI extends Bank{
    double interestRate(){
      return 6.5;
    }
}
class ICICI extends Bank{
    double interestRate(){
        return 7.0;
    }
}

class HDFC extends Bank{
    double interestRate(){
        return 7.5;
    }
}