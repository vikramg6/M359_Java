package U3.Notes.FRQReview;

public class Thermostat {
    private int initialT, validT;
    private static int lowT, highT;

    public Thermostat(int initialT, int validT) {
        this.initialT = initialT;
        this.validT = validT;
        lowT = initialT - validT;
        highT = initialT + validT;
    }
    public static int getHighestTemp(){
        return highT;
    }
    public static int getLowestTemp(){
        return lowT;
    }
    public boolean adjust(int change){
        if(change <= validT || change * -1 <= validT){
            initialT += change;
            return true;
        }
        else{
            return false;
        }
    }
}
