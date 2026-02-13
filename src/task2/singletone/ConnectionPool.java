package task2.singletone;

import java.util.UUID;

public class ConnectionPool {

    private ConnectionPool() {
        System.out.println("conn-" + UUID.randomUUID());
    }

    private static class Holder {
        private static final ConnectionPool INSTANCE = new ConnectionPool();
    }

    public static ConnectionPool getConnection() {
        return Holder.INSTANCE;
    }
}
