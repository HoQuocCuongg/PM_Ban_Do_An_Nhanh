
class Xe {
    protected String hang;
    protected int tocDo;

    public Xe(String hang){ this.hang = hang; this.tocDo = 0; }

    public void tangToc(int v){ tocDo += v; }
    public void giamToc(int v){ tocDo = Math.max(0, tocDo - v); }
    public void diChuyen(){ System.out.println(hang + " di chuyen voi toc do " + tocDo); }
}

class XeMay extends Xe {
    public XeMay(String hang){ super(hang); }
    public void diChuyen(){ System.out.println("Xe may " + hang + " len duong voi toc do " + tocDo); }
}

class XeHoi extends Xe {
    public XeHoi(String hang){ super(hang); }
    public void diChuyen(){ System.out.println("Xe hoi " + hang + " chay voi toc do " + tocDo); }
}

public class Bai12_Xe {
    public static void main(String[] args){
        Xe x = new Xe("Generic");
        XeMay m = new XeMay("Honda");
        XeHoi h = new XeHoi("Toyota");
        x.tangToc(40); x.diChuyen();
        m.tangToc(60); m.diChuyen();
        h.tangToc(100); h.diChuyen();
    }
}
