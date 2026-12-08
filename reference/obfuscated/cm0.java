package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cm0 {
    public static final Object b = new Object();
    public static volatile cm0 c;
    public int a;

    public cm0(int i) {
        this.a = i == 0 ? 305419896 : i;
    }

    public static cm0 e() {
        cm0 cm0Var;
        synchronized (b) {
            try {
                if (c == null) {
                    c = new cm0(3, false);
                }
                cm0Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cm0Var;
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public void a(String str, String str2) {
        if (this.a <= 3) {
            Log.d(str, str2);
        }
    }

    public void b(String str, String str2) {
        if (this.a <= 6) {
            Log.e(str, str2);
        }
    }

    public void c(String str, String str2, Throwable th) {
        if (this.a <= 6) {
            Log.e(str, str2, th);
        }
    }

    public double d() {
        return Math.cos(g() * 6.283185307179586d) * Math.sqrt(Math.log(1.0d - g()) * (-2.0d));
    }

    public void f(String str, String str2) {
        if (this.a <= 4) {
            Log.i(str, str2);
        }
    }

    public double g() {
        int i = this.a;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >> 17);
        this.a = i3 ^ (i3 << 5);
        return (r0 & 4294967295L) / 4.294967296E9d;
    }

    public float h() {
        int i = this.a;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        int i4 = i3 ^ (i3 << 5);
        this.a = i4;
        return i4 * 4.656613E-10f;
    }

    public void j(String str, String str2) {
        if (this.a <= 5) {
            Log.w(str, str2);
        }
    }

    public /* synthetic */ cm0(int i, boolean z) {
        this.a = i;
    }
}
