package laba3;

public final class Baron extends Person {
    private int weightKg;

    public Baron(String name, int weightKg) {
        super(name);
        setWeightKg(weightKg);
    }

    @Override
    public String role() {
        return "Барон";
    }

    public int getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(int weightKg) {
        if (weightKg < 1) {
            throw new IllegalArgumentException("Вес должен быть положительным.");
        }
        this.weightKg = weightKg;
    }

    public boolean isRemarkablyLarge() {
        return weightKg >= 180;
    }

    public void comfort(Princess princess) {
        Mood previousMood = princess.getMood();
        princess.comfort();
        setStatus(Status.CALM);
        History.comfort(princess, previousMood);
    }

    public void travel(Weather weather) {
        setStatus(Status.TRAVELLING);
        History.travel(weather);
    }

    @Override
    public String toString() {
        return super.toString() + ", вес: " + weightKg + " кг";
    }
}