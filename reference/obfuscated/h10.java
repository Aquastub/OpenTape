package defpackage;

import android.content.res.Resources;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class h10 extends aj0 implements o80 {
    public static final h10 q;
    public static final h10 r;
    public static final h10 s;
    public static final h10 t;
    public static final h10 u;
    public static final h10 v;
    public final /* synthetic */ int p;

    static {
        int i = 1;
        q = new h10(i, 0);
        r = new h10(i, 1);
        s = new h10(i, 2);
        t = new h10(i, 3);
        u = new h10(i, 4);
        v = new h10(i, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h10(int i, int i2) {
        super(i);
        this.p = i2;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        switch (this.p) {
            case 0:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new o91(absolutePath);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return ev.t(new StringBuilder("  "), ((fx0) entry.getKey()).a, " = ", value instanceof byte[] ? na.l0((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            case 2:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 3:
                ((Resources) obj).getClass();
                return Boolean.TRUE;
            case 4:
                ((Resources) obj).getClass();
                return Boolean.FALSE;
            default:
                am amVar = (am) obj;
                amVar.getClass();
                return amVar.getClass().getSimpleName();
        }
    }
}
