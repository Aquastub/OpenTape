package defpackage;

import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ox0 extends y90 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final ox0 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile zv0 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        ox0 ox0Var = new ox0();
        DEFAULT_INSTANCE = ox0Var;
        y90.j(ox0.class, ox0Var);
    }

    public static nx0 D() {
        return (nx0) ((w90) DEFAULT_INSTANCE.c(5));
    }

    public static void l(ox0 ox0Var, long j) {
        ox0Var.valueCase_ = 4;
        ox0Var.value_ = Long.valueOf(j);
    }

    public static void m(ox0 ox0Var, String str) {
        ox0Var.getClass();
        ox0Var.valueCase_ = 5;
        ox0Var.value_ = str;
    }

    public static void n(ox0 ox0Var, mx0 mx0Var) {
        ox0Var.getClass();
        ox0Var.value_ = mx0Var;
        ox0Var.valueCase_ = 6;
    }

    public static void o(ox0 ox0Var, double d) {
        ox0Var.valueCase_ = 7;
        ox0Var.value_ = Double.valueOf(d);
    }

    public static void p(ox0 ox0Var, wd wdVar) {
        ox0Var.getClass();
        ox0Var.valueCase_ = 8;
        ox0Var.value_ = wdVar;
    }

    public static void q(ox0 ox0Var, boolean z) {
        ox0Var.valueCase_ = 1;
        ox0Var.value_ = Boolean.valueOf(z);
    }

    public static void r(ox0 ox0Var, float f) {
        ox0Var.valueCase_ = 2;
        ox0Var.value_ = Float.valueOf(f);
    }

    public static void s(ox0 ox0Var, int i) {
        ox0Var.valueCase_ = 3;
        ox0Var.value_ = Integer.valueOf(i);
    }

    public static ox0 v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final mx0 B() {
        return this.valueCase_ == 6 ? (mx0) this.value_ : mx0.m();
    }

    public final int C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // defpackage.y90
    public final Object c(int i) {
        zv0 zv0Var;
        switch (fo.A(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new vz0(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", mx0.class});
            case 3:
                return new ox0();
            case 4:
                return new nx0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                zv0 zv0Var2 = PARSER;
                if (zv0Var2 != null) {
                    return zv0Var2;
                }
                synchronized (ox0.class) {
                    try {
                        zv0Var = PARSER;
                        if (zv0Var == null) {
                            zv0Var = new x90();
                            PARSER = zv0Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zv0Var;
            default:
                te0.u();
                return null;
        }
    }

    public final boolean t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final wd u() {
        return this.valueCase_ == 8 ? (wd) this.value_ : wd.r;
    }

    public final double w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float x() {
        return this.valueCase_ == 2 ? ((Float) this.value_).floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final int y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
