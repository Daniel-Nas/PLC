public class SmartTv implements smartDevice{
    private boolean OnOff;
    private int channel;
    @Override
    public void turnOn(){
        OnOff = true;
    }
    @Override
    public void turnOff(){
        OnOff = false;
    }
    @Override
    public String getStatus(){
        if (OnOff == true){
            return "Ligado";
        }else{
            return "Desligado";
        }
    }
    @Override
    public boolean isOn(){
        if (OnOff == true){
            return true;
        }else{
            return false;
        }
    }
    public void changeChannel(int channel){
        this.channel = channel;
    }
}