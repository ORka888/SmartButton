public class SmartScene implements Clickable
{
    private Clickable[] devices = new Clickable[3];
    private int count = 0;
    public void addDevice(Clickable device)
    {
        if(device == null || count == devices.length)
            return;
        for(int i = 0; i < count; i++)
        {
            if(devices[i] == device)
                return;
        }
        devices[count] = device;
        count++;
    }
    @Override
    public void onClick()
    {
        for(int i = 0; i < count; i++)
            devices[i].onClick();
    }
    public void connect(Button button)
    {
        button.addListener(this);
    }
    public void disconnect(Button button)
    {
        button.removeListener(this);
    }
}
