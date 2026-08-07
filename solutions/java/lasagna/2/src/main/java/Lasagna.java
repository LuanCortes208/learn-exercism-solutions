public class Lasagna {
    
    public static int expectedMinutesInOven(){
        return 40;
    }

    public int remainingMinutesInOven(int actualMinutes){
        return Lasagna.expectedMinutesInOven() - actualMinutes;
    }
        
    public static int preparationTimeInMinutes(int layers) {
        return layers * 2;
    }
    
    public int totalTimeInMinutes(int layers, int actualMinutes){
        return Lasagna.preparationTimeInMinutes(layers) + actualMinutes;
    }
}
