package prototypeDesignPattern;

public class NetworkConnection implements Cloneable{
    private String ip;
    private String importantData;





    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getImportantData() {
        return importantData;
    }

    public void setImportantData(String importantData) {
        this.importantData = importantData;
    }


    public void loadVeryImportantData() throws InterruptedException {
        this.importantData = "very very important data";
        //it will takes time 5 min create objects;
        Thread.sleep(5000);


    }


    @Override
    public String toString() {
        return "NetworkConnection{" +
                "ip='" + ip + '\'' +
                ", importantData='" + importantData + '\'' +
                '}';
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
