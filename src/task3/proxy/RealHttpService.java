package task3.proxy;

public class RealHttpService implements HttpService{
    @Override
    public String get(String url) {
        try {
            Thread.sleep(2000);
            return url + " service";
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
