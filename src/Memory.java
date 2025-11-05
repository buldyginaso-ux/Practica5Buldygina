public class Memory {
    private String type;
    private int size;
    private double frequency;

    public Memory(String type, int size, double frequency) {
        this.type = type;
        this.size = size;
        this.frequency = frequency;
    }

    public String getType() {
        return type;
    }

    public int getSize() {
        return size;
    }

    public double getFrequency() {
        return frequency;
    }

    public String getInfo() {
        return type + " " + size + "GB " + frequency + "MHz";
    }
}