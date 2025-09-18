package com.example.bai1_phanso

class PhanSo(private var tu: Int, private var mau: Int) {

    constructor(): this(0, 1)

    init {
        if (mau == 0) throw IllegalArgumentException("Mẫu số không được bằng 0")
        chuanHoa()
    }

    val tuSo: Int get() = tu
    val mauSo: Int get() = mau

    fun cong(ps: PhanSo): PhanSo {
        val t = tu * ps.mau + ps.tu * mau
        val m = mau * ps.mau
        return PhanSo(t, m).toiGian()
    }

    fun tru(ps: PhanSo): PhanSo {
        val t = tu * ps.mau - ps.tu * mau
        val m = mau * ps.mau
        return PhanSo(t, m).toiGian()
    }

    fun nhan(ps: PhanSo): PhanSo {
        val t = tu * ps.tu
        val m = mau * ps.mau
        return PhanSo(t, m).toiGian()
    }

    fun chia(ps: PhanSo): PhanSo {
        if (ps.tu == 0) throw ArithmeticException("Không thể chia cho 0")
        val t = tu * ps.mau
        val m = mau * ps.tu
        return PhanSo(t, m).toiGian()
    }

    fun laToiGian(): Boolean =
        gcd(kotlin.math.abs(tu), kotlin.math.abs(mau)) == 1

    fun toiGian(): PhanSo {
        val g = gcd(kotlin.math.abs(tu), kotlin.math.abs(mau))
        return PhanSo(tu / g, mau / g)
    }

    override fun toString(): String = if (mau == 1) "$tu" else "$tu/$mau"

    private fun chuanHoa() {
        if (tu == 0) {
            mau = 1
            return
        }
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    companion object {
        fun gcd(a0: Int, b0: Int): Int {
            var a = kotlin.math.abs(a0)
            var b = kotlin.math.abs(b0)
            if (a == 0) return b
            if (b == 0) return a
            while (b != 0) {
                val r = a % b
                a = b
                b = r
            }
            return a
        }
    }
}
