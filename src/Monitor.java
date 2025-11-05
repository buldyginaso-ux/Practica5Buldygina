public class Monitor {
    private String model;
    private double size;
    private String resolution;

    public Monitor(String model, double size, String resolution) {
        this.model = model;
        this.size = size;
        this.resolution = resolution;
    }

    public String getModel() {
        return model;
    }

    public double getSize() {
        return size;
    }

    public String getResolution() {
        return resolution;
    }

    public String getInfo() {
        return model + " " + size + "\" " + resolution;
    }
}