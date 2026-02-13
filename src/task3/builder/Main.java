package task3.builder;

public class Main {
    public static void main(String[] args) {
        GamingPC simpleConfig =  new GamingPC
                .Builder("i5", "RTX 4060")
                .ram(16)
                .build();

        GamingPC topConfig = new GamingPC
                .Builder("i9", "RTX 5090")
                .ram(64)
                .ssd(true)
                .cooler(true)
                .rgbLight(true)
                .build();

        System.out.println("Simple config:\n" + simpleConfig);
        System.out.println("Top config:\n" + topConfig);

    }
}
