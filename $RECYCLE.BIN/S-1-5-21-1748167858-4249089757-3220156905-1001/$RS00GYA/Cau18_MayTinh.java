package Lab06_QuocCuong;

public class Cau18_MayTinh {
    private String cpu;
    private int ram; // GB
    private int rom; // GB
    private double price;
    private String hangSX;

    public Cau18_MayTinh(String cpu, int ram, int rom, double price, String hangSX) {
        this.cpu = cpu; this.ram = ram; this.rom = rom; setPrice(price); this.hangSX = hangSX;
    }

    public String getCpu(){return cpu;}
    public int getRam(){return ram;}
    public int getRom(){return rom;}
    public double getPrice(){return price;}
    public String getHangSX(){return hangSX;}

    public void setPrice(double price){
        if(price > 0) this.price = price;
        else System.out.println("Giá phải > 0");
    }

    public void nangCapRAM(int tang) { if(tang>0) ram += tang; }
    public void nangCapROM(int tang) { if(tang>0) rom += tang; }

    public void inThongTin() {
        System.out.printf("%s | CPU: %s | RAM: %dGB | ROM: %dGB | Giá: %.0f%n", hangSX, cpu, ram, rom, price);
    }

    public static void main(String[] args) {
    	Cau18_MayTinh m = new Cau18_MayTinh("Intel i5",8,256,15000000,"Dell");
        m.inThongTin();
        m.nangCapRAM(8);
        m.inThongTin();
    }
}