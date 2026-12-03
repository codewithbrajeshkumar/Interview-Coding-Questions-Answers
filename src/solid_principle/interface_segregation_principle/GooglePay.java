package solid_principle.interface_segregation_principle;

public class GooglePay implements UPIPayments, CashBackManager{

    @Override
    public void payMoney() {

    }

    @Override
    public void getScratchedCard() {

    }

    @Override
    public void getCashBackCreditBalance() {
        //This feature is there in gpay

    }
}
