package laba3;

public enum Weather {
    SUNNY("солнечно"),
    CLOUDY("пасмурно"),
    RAIN("дождь"),
    SNOW("снег");

    private final String title;

    Weather(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBad() {
        return this != SUNNY;
    }
}