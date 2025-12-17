
abstract class Shape {
    public abstract double dienTich();
    public abstract double chuVi();
}

class HinhChuNhat extends Shape {
    private double a,b;
    public HinhChuNhat(double a,double b){ this.a=a;this.b=b; }
    public double dienTich(){ return a*b; }
    public double chuVi(){ return 2*(a+b); }
}

class HinhVuong extends HinhChuNhat {
    public HinhVuong(double a){ super(a,a); }
}

class HinhTron2 extends Shape {
    private double r;
    public HinhTron2(double r){ this.r=r; }
    public double dienTich(){ return Math.PI*r*r; }
    public double chuVi(){ return 2*Math.PI*r; }
}

public class Bai10_Shape {
    public static void main(String[] args){
        Shape[] shapes = { new HinhChuNhat(2,3), new HinhVuong(4), new HinhTron2(2) };
        for(Shape s: shapes){
            System.out.println("Dien tich: " + s.dienTich() + " - Chu vi: " + s.chuVi());
        }
    }
}
