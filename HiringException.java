package laba3;

public final class HiringException extends Exception {
    private final String detail;

    public HiringException(String detail) {
        this.detail = detail;
    }

    @Override
    public String getMessage() {
        return "Невыполнимое поручение: " + detail;
    }
}