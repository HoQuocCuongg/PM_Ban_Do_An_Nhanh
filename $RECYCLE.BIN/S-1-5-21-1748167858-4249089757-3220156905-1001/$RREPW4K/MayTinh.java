public class MayTinh {
    private String cpu;
    private int ram;    // GB
    private int rom;    // GB
    private double price;
    private String hangSX;

    public MayTinh(String cpu, int ram, int rom, double price, String hangSX) {
        this.cpu = cpu;
        this.ram = ram;
        this.rom = rom;
        setPrice(price);
        this.hangSX = hangSX;
    }

    public void setPrice(double price) {
        if (price >= 0) this.price = price;
    }

    public void nangCapRAM(int tangThem) {
        if (tangThem > 0) ram += tangThem;
    }

    public void nangCapROM(int tangThem) {
        if (tangThem > 0) rom += tangThem;
    }

    public void inThongTin() {
        System.out.println("CPU: " + cpu);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("ROM: " + rom + " GB");
        System.out.println("Price: " + price);
        System.out.println("Hãng SX: " + hangSX);
    }
}
