import java.util.ArrayList;

public class SmartHomeHub {   
    ArrayList<smartDevice> Hub = new ArrayList<smartDevice>();
    
    public void addDevice(smartDevice eletro){
        Hub.add(eletro);
    }
    public void turnAllOn(){
        for(int i = 0;i<Hub.size();i++){
            Hub.get(i).turnOn();
        }
    }
    public void turnAllOff(){
        for(int i = 0;i<Hub.size();i++){
            Hub.get(i).turnOff();
        }
    }
    public void showStatus(){
        for(int i = 0;i<Hub.size();i++){
            System.out.println(Hub.get(i).getStatus());
        }
    }
}
