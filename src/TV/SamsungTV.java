package TV;

public class SamsungTV implements iTV{
    @Override
    public void on(){
        System.out.println("Samsung TV is on");
    }
    @Override
    public void off(){
        System.out.println("Samsung TV is off");
    }
    @Override
    public void setChannel(int channel){
        System.out.println("Samsung TV is switching to the channel : "+ channel);
    }
}