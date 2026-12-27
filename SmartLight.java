public class SmartLight implements Clickable
{
    private boolean mode = false;
    @Override
    public void onClick()
    {
        mode = !mode;
        if(mode)
            System.out.println("Light is ON");
        else
            System.out.println("Light is OFF");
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
