package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class nl {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Serializable d;

    public ol a() {
        return new ol(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(ci... ciVarArr) {
        if (!this.a) {
            t0.k("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(ciVarArr.length);
        for (ci ciVar : ciVarArr) {
            arrayList.add(ciVar.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.a) {
            t0.k("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.c = (String[]) strArr.clone();
        } else {
            t0.k("At least one cipher suite is required");
        }
    }

    public void d(eg1... eg1VarArr) {
        if (!this.a) {
            t0.k("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(eg1VarArr.length);
        for (eg1 eg1Var : eg1VarArr) {
            arrayList.add(eg1Var.p);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Serializable, java.lang.String[]] */
    public void e(String... strArr) {
        if (!this.a) {
            t0.k("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.d = (String[]) strArr.clone();
        } else {
            t0.k("At least one TLS version is required");
        }
    }
}
