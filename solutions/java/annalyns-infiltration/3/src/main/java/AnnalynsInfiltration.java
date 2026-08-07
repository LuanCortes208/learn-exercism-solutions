class AnnalynsInfiltration {
    public static boolean canFastAttack(boolean knightIsAwake) {
        return !knightIsAwake;
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        boolean result = knightIsAwake == true || archerIsAwake == true || prisonerIsAwake == true;
        return result;
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        boolean result = archerIsAwake == false && prisonerIsAwake == true;
        return result;
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
        if (!knightIsAwake && !archerIsAwake && !prisonerIsAwake && petDogIsPresent) {
            return true;
        } else if(!knightIsAwake && !archerIsAwake && prisonerIsAwake && petDogIsPresent) {
            return true;
        } else if (!knightIsAwake && !archerIsAwake && prisonerIsAwake && !petDogIsPresent) {
            return true;
        } else if (knightIsAwake && !archerIsAwake && !prisonerIsAwake && petDogIsPresent) {
            return true;
        } else if (knightIsAwake && !archerIsAwake && prisonerIsAwake && petDogIsPresent) {
            return true;
        }
        return false;
    }
}
