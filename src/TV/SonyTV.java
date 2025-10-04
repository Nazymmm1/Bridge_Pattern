package TV;

public class SonyTV implements iTV{
    @Override
    public void on(){
        System.out.println("Sony TV is on");
    }
    @Override
    public void off(){
        System.out.println("Sony TV is off");
    }
    @Override
    public void setChannel(int channel){
        System.out.println("Sony TV is switching to the channel : "+ channel);
    }
}