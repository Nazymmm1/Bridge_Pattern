package remotes;
import TV.iTV;

public abstract class Remote {
    protected iTV tv;

    public Remote(iTV tv){
        this.tv=tv;
    }

    public abstract void on();
    public abstract void off();
    public abstract void setChannel(int channel);

}