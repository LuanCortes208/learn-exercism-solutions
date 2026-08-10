public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double productionPerHour = speed * 221;
        if (speed >= 1 && speed <= 4) {
            return productionPerHour;
        } else if (speed <= 8) {
            return productionPerHour * 0.9;
        } else if (speed == 9) {
            return productionPerHour * 0.8;
        } else {
            return productionPerHour * 0.77;
        }
    }

    public int workingItemsPerMinute(int speed) {
        int productionPerMinute = (int) productionRatePerHour(speed)/60;
        return productionPerMinute;
    }
}
