
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int [] countLastWeek = {0,2,5,3,7,8,4};
        return countLastWeek;
    }

    public int getToday() {
        int ultimateElement = birdsPerDay.length - 1;
        return birdsPerDay[ultimateElement];
    }

    public void incrementTodaysCount() {
        int ultimatePosition = birdsPerDay.length - 1;
        birdsPerDay[ultimatePosition] += 1; 
    }

    public boolean hasDayWithoutBirds() {
        for(int i = 0; i < birdsPerDay.length; i++) {
            if (birdsPerDay[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int numberOfBirds = 0;
        for (int i = 0; i < numberOfDays; i++) {
            if (i > birdsPerDay.length - 1){
                break;
            }
            numberOfBirds += birdsPerDay[i];
        }
        return numberOfBirds;
    }

    public int getBusyDays() {
        int busyDays = 0;
        for(int i = 0; i < birdsPerDay.length; i++) {
            if (birdsPerDay[i] >= 5) {
                busyDays += 1;
            }
        }
        return busyDays;
    }
}
