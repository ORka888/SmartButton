public class SmartAlarm implements Clickable
{
    private int clicks = 0;
    @Override
    public void onClick()
    {
        clicks++;
        System.out.println("Alarm! Count: " + clicks);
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
