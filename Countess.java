package laba3;

import java.util.Objects;

public final class Countess extends Person implements Observer {
    public Countess(String name) {
        super(name);
    }

    @Override
    public String role() {
        return "Графиня";
    }

    @Override
    public void observe(Person person) {
        Objects.requireNonNull(person);
        setStatus(Status.SURPRISED);

        if (person instanceof Baron baron && baron.isRemarkablyLarge()) {
            setStatus(Status.CRYING);
            History.countessCries();
        }
    }

    public Assignment hire(Servant servant, Baron baron)
            throws HiringException {
        if (servant == null || baron == null) {
            throw new HiringException("Для поручения нужны слуга и барон.");
        }

        // По истории барону всегда нужен слуга, чтобы возить его живот.
        return servant.assignTo(baron, this);
    }
}