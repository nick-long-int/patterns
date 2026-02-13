package task2.singletone;

public class Main {
    public static void main(String[] args) {

        UserDao userDao = new UserDao(ConnectionPool.getConnection());
        OrderDao orderDao = new OrderDao(ConnectionPool.getConnection());
        System.out.println("Pool for UserDao: " + System.identityHashCode(userDao.getConnectionPool()));
        System.out.println("Pool for OrderDao: " + System.identityHashCode(orderDao.getConnectionPool()));

    }
}
