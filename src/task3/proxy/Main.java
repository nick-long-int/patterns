package task3.proxy;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HttpService service = new CachingProxy(new HashMap<>());
        System.out.println("First call: " + service.get("https://google.com"));
        System.out.println("Second call: " + service.get("https://google.com"));
    }
}
