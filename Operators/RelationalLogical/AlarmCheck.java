package Operators.RelationalLogical;
public class AlarmCheck {
    public static void main(String[] args)
    {
        boolean isDoorOpen = true,  isWindowOpen = true, isSystemArmed = true;
        if(isSystemArmed && (isDoorOpen || isWindowOpen))
        {
            System.out.println("Alarm triggered!");
        }
        else{
            System.out.println("All secure.");
        }
    }
}
