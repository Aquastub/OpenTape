package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mx0 extends y90 {
    private static final mx0 DEFAULT_INSTANCE;
    private static volatile zv0 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private cf0 strings_ = bz0.s;

    static {
        mx0 mx0Var = new mx0();
        DEFAULT_INSTANCE = mx0Var;
        y90.j(mx0.class, mx0Var);
    }

    public static void l(mx0 mx0Var, Set set) {
        cf0 cf0Var = mx0Var.strings_;
        if (!((bz0) cf0Var).p) {
            bz0 bz0Var = (bz0) cf0Var;
            int i = bz0Var.r;
            mx0Var.strings_ = bz0Var.e(i == 0 ? 10 : i * 2);
        }
        RandomAccess randomAccess = mx0Var.strings_;
        Charset charset = df0.a;
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((bz0) randomAccess).r);
        }
        bz0 bz0Var2 = (bz0) randomAccess;
        int i2 = bz0Var2.r;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (bz0Var2.r - i2) + " is null.";
                for (int i3 = bz0Var2.r - 1; i3 >= i2; i3--) {
                    bz0Var2.remove(i3);
                }
                al1.g(str);
                return;
            }
            bz0Var2.add(obj);
        }
    }

    public static mx0 m() {
        return DEFAULT_INSTANCE;
    }

    public static lx0 o() {
        return (lx0) ((w90) DEFAULT_INSTANCE.c(5));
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
                return new vz0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new mx0();
            case 4:
                return new lx0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                zv0 zv0Var2 = PARSER;
                if (zv0Var2 != null) {
                    return zv0Var2;
                }
                synchronized (mx0.class) {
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

    public final cf0 n() {
        return this.strings_;
    }
}
