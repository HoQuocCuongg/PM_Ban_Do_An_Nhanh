
public class Bai18_MayTinh {
    private String model;
    private int ramGB;
    private double price;

    public Bai18_MayTinh(String model,int ramGB,double price){
        this.model=model; setRamGB(ramGB); setPrice(price);
    }

    public void setRamGB(int ramGB){ if(ramGB>0) this.ramGB=ramGB; }
    public void setPrice(double price){ if(price>=0) this.price=price; }

    public void nangCapRam(int tang){ setRamGB(this.ramGB + tang); }

    @Override public String toString(){ return model + " - RAM: " + ramGB + "GB - Price: " + price; }

    public static void main(String[] args){
        Bai18_MayTinh m = new Bai18_MayTinh("Dell",8,15000000);
        System.out.println(m);
        m.nangCapRam(8);
        System.out.println(m);
    }
}
