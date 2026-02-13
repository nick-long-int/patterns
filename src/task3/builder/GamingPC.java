package task3.builder;

public class GamingPC {
    private String cpu;
    private String gpu;
    private int ram;
    private boolean ssd;
    private boolean cooler;
    private boolean rgbLight;

    private GamingPC(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.ram = builder.ram;
        this.ssd = builder.ssd;
        this.cooler = builder.cooler;
        this.rgbLight = builder.rgbLight;
    }

    @Override
    public String toString() {
        return "GamingPC{" +
                "cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", ram=" + ram +
                ", ssd=" + ssd +
                ", cooler=" + cooler +
                ", rgbLight=" + rgbLight +
                '}';
    }

    public static class Builder{
        private String cpu;
        private String gpu;
        private int ram;
        private boolean ssd;
        private boolean cooler;
        private boolean rgbLight;

        public Builder(String cpu, String gpu) {
            this.cpu = cpu;
            this.gpu = gpu;
        }

        public Builder ram(int value){
            this.ram = value;
            return this;
        }

        public Builder ssd(boolean value){
            this.ssd = value;
            return this;
        }

        public Builder cooler(boolean value){
            this.cooler = value;
            return this;
        }

        public Builder rgbLight(boolean value){
            this.rgbLight = value;
            return this;
        }

        public GamingPC build(){
            return new GamingPC(this);
        }
    }
}
