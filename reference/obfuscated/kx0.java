package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kx0 extends y90 {
    private static final kx0 DEFAULT_INSTANCE;
    private static volatile zv0 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private wn0 preferences_ = wn0.q;

    static {
        kx0 kx0Var = new kx0();
        DEFAULT_INSTANCE = kx0Var;
        y90.j(kx0.class, kx0Var);
    }

    public static wn0 l(kx0 kx0Var) {
        wn0 wn0Var = kx0Var.preferences_;
        if (!wn0Var.p) {
            kx0Var.preferences_ = wn0Var.b();
        }
        return kx0Var.preferences_;
    }

    public static ix0 n() {
        return (ix0) ((w90) DEFAULT_INSTANCE.c(5));
    }

    public static kx0 o(FileInputStream fileInputStream) {
        kx0 kx0Var = DEFAULT_INSTANCE;
        wi wiVar = new wi(fileInputStream);
        q00 a = q00.a();
        y90 i = kx0Var.i();
        try {
            az0 az0Var = az0.c;
            az0Var.getClass();
            r51 a2 = az0Var.a(i.getClass());
            yi yiVar = wiVar.b;
            if (yiVar == null) {
                yiVar = new yi(wiVar);
            }
            a2.g(i, yiVar, a);
            a2.b(i);
            if (y90.f(i, true)) {
                return (kx0) i;
            }
            throw new if0(new zj1().getMessage());
        } catch (if0 e) {
            if (e.p) {
                throw new if0(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof if0) {
                throw ((if0) e2.getCause());
            }
            throw new if0(e2.getMessage(), e2);
        } catch (zj1 e3) {
            throw new if0(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof if0) {
                throw ((if0) e4.getCause());
            }
            throw e4;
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
                return new vz0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", jx0.a});
            case 3:
                return new kx0();
            case 4:
                return new ix0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                zv0 zv0Var2 = PARSER;
                if (zv0Var2 != null) {
                    return zv0Var2;
                }
                synchronized (kx0.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
