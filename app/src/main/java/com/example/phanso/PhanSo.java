package com.example.phanso;

public class PhanSo {
    private int tu;
    private int mau;

    public PhanSo() {
        this.tu = 0;
        this.mau = 1;
    }

    public PhanSo(int tu, int mau) {
        if (mau == 0) throw new IllegalArgumentException("Mẫu số không được bằng 0");
        this.tu = tu;
        this.mau = mau;
        toiGian();
    }

    public int getTu() { return tu; }
    public int getMau() { return mau; }

    public static int ucln(int a, int b) {
        a = Math.abs(a); b = Math.abs(b);
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public boolean laToiGian() {
        return ucln(tu, mau) == 1;
    }

    public void toiGian() {
        int g = ucln(tu, mau);
        tu /= g;
        mau /= g;
        if (mau < 0) { tu = -tu; mau = -mau; }
    }

    public PhanSo cong(PhanSo p) {
        return new PhanSo(this.tu * p.mau + p.tu * this.mau, this.mau * p.mau);
    }

    public PhanSo tru(PhanSo p) {
        return new PhanSo(this.tu * p.mau - p.tu * this.mau, this.mau * p.mau);
    }

    public PhanSo nhan(PhanSo p) {
        return new PhanSo(this.tu * p.tu, this.mau * p.mau);
    }

    public PhanSo chia(PhanSo p) {
        if (p.tu == 0) throw new IllegalArgumentException("Không thể chia cho phân số 0");
        return new PhanSo(this.tu * p.mau, this.mau * p.tu);
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}
