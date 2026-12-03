package laba3;

import java.util.Objects;

public abstract class Person {
    private final String name;
    private Status status = Status.CALM;

    protected Person(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Status getStatus() {
        return status;
    }

    protected void setStatus(Status status) {
        this.status = Objects.requireNonNull(status);
    }

    public abstract String role();

    @Override
    public String toString() {
        return role() + " " + name + ", состояние: " + status;
    }

    @Override
    public boolean equals(Object other) {
        return this == other
                || other != null
                && getClass() == other.getClass()
                && name.equals(((Person) other).name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }
}