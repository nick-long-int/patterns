package task2.singletone;

public class OrderDao {
    private final ConnectionPool connectionPool;

    public OrderDao(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    public ConnectionPool getConnectionPool() {
        return connectionPool;
    }
}
