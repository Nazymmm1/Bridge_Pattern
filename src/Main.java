import TV.SamsungTV;
import TV.SonyTV;
import TV.iTV;
import remotes.BasicRemote;
import remotes.CoolRemote;
import remotes.Remote;

public class Main {
    public static void main(String[] args) {

        iTV samsungTV = new SamsungTV();
        iTV sonyTV= new SonyTV();

        Remote basicRemote= new BasicRemote(samsungTV);
        Remote coolremote= new CoolRemote(sonyTV);

        basicRemote.on();
        coolremote.off();

        coolremote.setChannel(5);

    }
}