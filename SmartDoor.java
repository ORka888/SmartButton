public class SmartDoor implements Clickable
{
    private boolean open = false;
    @Override
    public void onClick()
    {
        open = !open;
        if(open)
            System.out.println("Door is OPEN");
        else
            System.out.println("Door is CLOSED");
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
