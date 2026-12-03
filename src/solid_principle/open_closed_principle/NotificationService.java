package solid_principle.open_closed_principle;

//
public interface NotificationService {

    public void sendOTP(String medium);

    public void sendTransactionalReport(String medium);
}
