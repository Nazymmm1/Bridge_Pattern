package TV;

public class LGTV implements iTV{
    @Override
    public void on(){
        System.out.println("LG TV is on");
    }
    @Override
    public void off(){
        System.out.println("LG TV is off");
    }
    @Override
    public void setChannel(int channel){
        System.out.println("LG TV is switching to the channel : "+ channel);
    }
}