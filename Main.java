public class Main
{
    public static void start()
    {
        System.out.println(" - - -Lesson11Main- - - ");

        Smartwatch smartwatch = new Smartwatch("Avi");
        smartwatch.on();

        Smartwatch smartwatch2 = new Smartwatch("Tom");
        smartwatch2.on();

        Smartring smartring = new Smartring("Avi");
        smartring.on();
    }
    public static void partA()
    {
        System.out.println("part A:");
        Button b1 = new Button();
        Button b2 = new Button();
        SmartLight light = new SmartLight();
        SmartAlarm alarm = new SmartAlarm();

        light.connect(b1);
        alarm.connect(b2);

        b1.click();
        b2.click();
        b1.click();
        b2.click();
        b2.click();
        new Button().click();
    }
    public static void partB()
    {
        System.out.println("part B:");
        Button button = new Button();
        SmartLight light = new SmartLight();
        SmartAlarm alarm = new SmartAlarm();

        light.connect(button);
        alarm.connect(button);

        button.click();
        button.click();
    }
    public static void bonus()
    {
        System.out.println("bonus:");
        Button button = new Button();
        new SmartLight().connect(button);
        new SmartAlarm().connect(button);
        new SmartDoor().connect(button);

        button.click();
        button.click();
    }
    public static void partC()
    {
        System.out.println("part C:");
        Button b1 = new Button();
        Button b2 = new Button();
        SmartLight light = new SmartLight();
        SmartAlarm alarm = new SmartAlarm();

        light.connect(b1);
        alarm.connect(b1);
        light.connect(b2);
        light.connect(b1);

        b1.click();
        b2.click();

        light.disconnect(b1);
        b1.click();
        b2.click();

        light.connect(b1);
        b1.click();

        alarm.disconnect(b1);
        alarm.disconnect(b1);
        b1.click();
    }
    public static void fullButton()
    {
        System.out.println("full button:");
        Button button = new Button();
        SmartLight light = new SmartLight();
        light.connect(button);
        for(int i = 0; i < 4; i++)
            new SmartAlarm().connect(button);

        SmartDoor door = new SmartDoor();
        door.connect(button);
        light.disconnect(button);
        door.connect(button);
        button.click();
    }
    public static void scene()
    {
        System.out.println("scene:");
        Button button = new Button();
        SmartScene scene = new SmartScene();
        scene.addDevice(new SmartLight());
        scene.addDevice(new SmartAlarm());
        scene.connect(button);

        button.click();
        button.click();
        scene.disconnect(button);
        button.click();
    }
    public static void main(String[] args)
    {
        partA();
        partB();
        bonus();
        partC();
        fullButton();
        scene();
    }
}
