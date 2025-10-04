package remotes;

import TV.iTV;

public class CoolRemote extends Remote {
    public CoolRemote(iTV tv) {
        super(tv);
    }

    public void on() {
        tv.on();
        System.out.println("That's the cool remote turned on the TV");}
    public void off() {
        tv.off();
        System.out.println("That's the cool remote turned off the TV");
    }
    public void setChannel(int channel) {
        tv.setChannel(channel);
        System.out.println("That's the cool remote changed the channel");
    }

}