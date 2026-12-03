package solid_principle.single_responsibility_principle;

public class Notifications {

    public void sendOTP(String medium){
        if (medium.equals("email")){
            // write email related logic
            //use javaMailSenderAPI
        }
        if (medium.equals("mobile")){
            //write logic using twillio API
        }
    }
}
