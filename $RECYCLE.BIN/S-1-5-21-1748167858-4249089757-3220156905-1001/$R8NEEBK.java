
class HinhTron {
    private double r;

    public HinhTron(double r) { this.r = r; }

    public double chuVi() { return 2 * Math.PI * r; }
    public double dienTich() { return Math.PI * r * r; }

    public static void main(String[] args) {
        HinhTron ht = new HinhTron(5);
        System.out.println(ht.chuVi());
        System.out.println(ht.dienTich());
    }
}
