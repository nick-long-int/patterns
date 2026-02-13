package task3.proxy;

import java.util.Map;

public class CachingProxy implements HttpService{

    private final Map<String, String> cachingUrl;
    private RealHttpService service;

    public CachingProxy(Map<String, String> cachingUrl) {
        this.cachingUrl = cachingUrl;
    }

    @Override
    public String get(String url) {
        if (cachingUrl.containsKey(url)){
            return cachingUrl.get(url);
        } else {
            service = new RealHttpService();
            String urlToSave = service.get(url);
            cachingUrl.put(url, urlToSave);
            return urlToSave;
        }
    }
}
