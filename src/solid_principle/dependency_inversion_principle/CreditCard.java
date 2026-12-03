package solid_principle.dependency_inversion_principle;

public class CreditCard implements BankCard{

    public void doTransaction(long amount){
        System.out.println("payment using credit card");
    }
}
