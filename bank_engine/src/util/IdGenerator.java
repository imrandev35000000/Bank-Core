package util;

import java.util.concurrent.atomic.AtomicLong;


public final class IdGenerator {

    private static final AtomicLong customerSequence = new AtomicLong(1);
    private static final AtomicLong transactionSequence = new AtomicLong(1);
    private static final AtomicLong accountSequence = new AtomicLong(1);


    private IdGenerator() {

    }



    public static long nextCustomerId() {
        return  customerSequence.getAndIncrement();
    }

    public static long nextTransactionId() {
        return transactionSequence.getAndIncrement();
    }

    public static String nextAccountNumver() {
        return String.format("ACC-%06d", accountSequence.getAndIncrement());
    }

}
