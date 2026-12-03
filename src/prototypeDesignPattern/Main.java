package prototypeDesignPattern;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Creating Prototype Design pattern");

        NetworkConnection networkConnection1 = new NetworkConnection();
        networkConnection1.setIp("192.168.4.4");
        networkConnection1.loadVeryImportantData();
        System.out.println(networkConnection1);

        // we want new object of network connection

        try {
           NetworkConnection networkConnection2 = (NetworkConnection) networkConnection1.clone();
            System.out.println(networkConnection2);
            NetworkConnection networkConnection3 = (NetworkConnection) networkConnection1.clone();
            System.out.println(networkConnection3);
        }catch (CloneNotSupportedException ex){
            ex.printStackTrace();
        }
    }
}
