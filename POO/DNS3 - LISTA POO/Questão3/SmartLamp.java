public class SmartLamp implements smartDevice{
    private boolean OnOff;
    private String color;
    private int intensity;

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
    public void changeColor(String color){
        this.color = color;
    }

    public void intesity(int intensity){
        this.intensity = intensity;
    }


}