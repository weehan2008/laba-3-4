package laba3;

public final class InjuryException extends Exception {
    private final String detail;

    public InjuryException(String detail) {
        this.detail = detail;
    }

    @Override
    public String getMessage() {
        return "Несчастный случай: " + detail;
    }
}