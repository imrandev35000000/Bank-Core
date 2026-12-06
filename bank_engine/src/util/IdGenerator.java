package util;

import java.util.concurrent.atomic.AtomicLong;


public final class IdGenerator {

    private static final AtomicLong customerSequence = new AtomicLong(1);

    private IdGenerator() {

    }

    public static long nextCustomerId() {
        return  customerSequence.getAndIncrement();
    }

}
