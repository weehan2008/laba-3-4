package laba3;

public final class History {
    private History() {
    }

    public static void morning(int day, Weather weather, Mood mood) {
        System.out.println();
        System.out.println("День " + day + ".");
        System.out.println("Ранним утром принцесса проснулась, когда первые лучи солнца коснулись дворцовых окон.");
        System.out.println(weatherDescription(weather));
        System.out.println("Принцесса выглянула в сад и поняла, что настроение у неё сегодня "
                + moodText(mood) + ".");
        System.out.println("Во дворце готовились к поездке: слуги проверяли экипаж, а кучер ждал решения барона.");
        System.out.println();
    }

    public static void weatherStops(Weather weather) {
        System.out.println("Барон первым делом оценил погоду: на улице "
                + weather.getTitle() + ", и для поездки это слишком скверные условия.");
        System.out.println("Он решил сегодня не выезжать. Слуги укрыли экипаж, а барон отложил дорогу до следующего дня.");
    }

    public static void waitUntilTomorrow() {
        System.out.println("Барон ждёт до следующего дня.");
        System.out.println();
    }

    public static void clearWeatherDecision() {
        System.out.println("Погода ясная. Барон решил, что поездку можно готовить.");
        System.out.println();
    }

    public static void countessCries() {
        System.out.println("Синьора графиня Старшая увидела барона и заплакала: он был такой видной особой, что за версту казался целой горой.");
    }

    public static void assignment(Assignment assignment) {
        System.out.println(assignment.description());
        System.out.println("Слуга поклонился и приготовился к нелёгкой работе.");
    }

    public static void push(Baron baron, int distance) {
        System.out.println("Слуга упёрся ногами в землю и приналёг на повозку с внушительным животом барона "
                + baron.getName() + ".");
        System.out.println("Колёса медленно покатились по дорожке. Слуга сделал несколько шагов, остановился перевести дух и продолжил путь на "
                + distance + " " + distanceWord(distance) + ".");
        System.out.println("Работа давалась ему тяжело, но он старался не подвести графиню.");
    }

    public static void injury(String message) {
        System.out.println(message);
    }

    public static void hospital(Servant servant) {
        System.out.println(servant.getName() + " доставлен в больницу. Доктор велел ему лежать и беречь спину.");
    }

    public static void replacement() {
        System.out.println("Узнав о происшествии, графиня поспешила нанять слугу на замену.");
    }

    public static void failed(String message) {
        String reason = message
                .replaceFirst("^Невыполнимое поручение: ", "")
                .replaceFirst("^Несчастный случай: ", "");
        System.out.println("Не удалось выполнить поручение: " + reason);
    }

    public static void comfort(Princess princess, Mood previousMood) {
        System.out.println("Барон Апельсин очень дорожил принцессой и не хотел видеть её "
                + moodForSentence(previousMood) + ".");
        System.out.println("Он решил отложить поездку и сначала утешить её. Только когда принцессе станет легче, он будет готов отправиться в путь, если погода позволит.");

        if (previousMood == Mood.SAD) {
            System.out.println("Барон сказал: Не грусти, принцесса. Я останусь рядом и постараюсь вернуть тебе улыбку.");
        } else {
            System.out.println("Я понимаю, что ты сердишься, - мягко сказал барон. Расскажи мне, что случилось. Я рядом.");
        }

        System.out.println("Барон говорил с ней ласково, вспоминал добрые и смешные истории. Постепенно принцесса успокоилась и улыбнулась.");
    }

    public static void moodStops() {
        System.out.println("Принцесса всё ещё тревожилась. Барон решил остаться во дворце и поддержать её, а поездку перенести.");
    }

    public static void travel(Weather weather) {
        System.out.println("Принцесса уже спокойна, а погода ясная. Барон уселся в экипаж и отправился в путь.");
    }

    public static void participants() {
        System.out.println();
        System.out.println("Состояние участников после событий:");
    }

    public static void validationCheckStarted() {
        System.out.println();
        System.out.println("--- Отдельная проверка ограничения веса ---");
    }

    public static void invalidWeightRejected() {
        System.out.println("Проверка пройдена: программа отклонила попытку задать отрицательный вес. Вес барона не изменился.");
    }

    private static String weatherDescription(Weather weather) {
        return switch (weather) {
            case SUNNY -> "За окном было солнечно: сад сиял после росы, и день обещал быть ясным.";
            case CLOUDY -> "За окном было пасмурно: облака закрыли солнце, и поездка в такую погоду не сулила ничего хорошего.";
            case RAIN -> "За окном шёл дождь. Капли барабанили по стёклам, а дорожки во дворе быстро размокали.";
            case SNOW -> "За окном шёл снег. Двор и дорогу укрыло белым покрывалом.";
        };
    }

    private static String moodText(Mood mood) {
        return switch (mood) {
            case CALM -> "спокойное";
            case HAPPY -> "радостное";
            case SAD -> "грустное";
            case ANGRY -> "сердитое";
        };
    }

    private static String moodForSentence(Mood mood) {
        return switch (mood) {
            case SAD -> "грустной";
            case ANGRY -> "сердитой";
            case CALM, HAPPY -> "в таком настроении";
        };
    }

    private static String distanceWord(int distance) {
        int lastTwo = distance % 100;
        int last = distance % 10;
        if (lastTwo >= 11 && lastTwo <= 14) return "вёрст";
        if (last == 1) return "версту";
        if (last >= 2 && last <= 4) return "версты";
        return "вёрст";
    }
}