class AnnalynsInfiltration {
    public static boolean canFastAttack(boolean knightIsAwake) {
        if (knightIsAwake == true){
            return false;
        } 
        return true;
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        if (knightIsAwake == true || archerIsAwake == true || prisonerIsAwake == true) {
            return true;
        }
        return false;
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        if (archerIsAwake == false && prisonerIsAwake == true) {
            return true;
        }
        return false;
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
        if (knightIsAwake == false && archerIsAwake == false && prisonerIsAwake == false && petDogIsPresent == true) {
            return true;
        } else if(knightIsAwake == false && archerIsAwake == false && prisonerIsAwake == true && petDogIsPresent == true) {
            return true;
        } else if (knightIsAwake == false && archerIsAwake == false && prisonerIsAwake == true && petDogIsPresent == false) {
            return true;
        } else if (knightIsAwake == true && archerIsAwake == false && prisonerIsAwake == false && petDogIsPresent == true) {
            return true;
        } else if (knightIsAwake == true && archerIsAwake == false && prisonerIsAwake == true && petDogIsPresent == true) {
            return true;
        }
        return false;
    }
}
