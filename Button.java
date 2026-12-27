public class Button
{
    private Clickable[] listeners = new Clickable[5];
    private int count = 0;
    private int findListener(Clickable listener)
    {
        for(int i = 0; i < count; i++)
        {
            if(listeners[i] == listener)
                return i;
        }
        return -1;
    }
    public void addListener(Clickable listener)
    {
        if(listener == null || findListener(listener) != -1)
            return;
        if(count == listeners.length)
        {
            System.out.println("Button is full");
            return;
        }
        listeners[count] = listener;
        count++;
    }
    public void removeListener(Clickable listener)
    {
        int index = findListener(listener);
        if(index == -1)
            return;
        for(int i = index; i < count - 1; i++)
            listeners[i] = listeners[i + 1];
        count--;
        listeners[count] = null;
    }
    public void click()
    {
        for(int i = 0; i < count; i++)
            listeners[i].onClick();
    }
}
