package remotes;
import TV.iTV;
public class BasicRemote extends Remote {
    public BasicRemote(iTV tv) {
        super(tv);
    }

    public void on() { tv.on(); }
    public void off() { tv.off(); }
    public void setChannel(int channel) { tv.setChannel(channel); }
}