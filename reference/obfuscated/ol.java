package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ol {
    public static final ol e;
    public static final ol f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        ci ciVar = ci.r;
        ci ciVar2 = ci.s;
        ci ciVar3 = ci.t;
        ci ciVar4 = ci.l;
        ci ciVar5 = ci.n;
        ci ciVar6 = ci.m;
        ci ciVar7 = ci.o;
        ci ciVar8 = ci.q;
        ci ciVar9 = ci.p;
        ci[] ciVarArr = {ciVar, ciVar2, ciVar3, ciVar4, ciVar5, ciVar6, ciVar7, ciVar8, ciVar9};
        ci[] ciVarArr2 = {ciVar, ciVar2, ciVar3, ciVar4, ciVar5, ciVar6, ciVar7, ciVar8, ciVar9, ci.j, ci.k, ci.h, ci.i, ci.f, ci.g, ci.e};
        nl nlVar = new nl();
        nlVar.b((ci[]) Arrays.copyOf(ciVarArr, 9));
        eg1 eg1Var = eg1.TLS_1_3;
        eg1 eg1Var2 = eg1.TLS_1_2;
        nlVar.d(eg1Var, eg1Var2);
        nlVar.b = true;
        nlVar.a();
        nl nlVar2 = new nl();
        nlVar2.b((ci[]) Arrays.copyOf(ciVarArr2, 16));
        nlVar2.d(eg1Var, eg1Var2);
        nlVar2.b = true;
        e = nlVar2.a();
        nl nlVar3 = new nl();
        nlVar3.b((ci[]) Arrays.copyOf(ciVarArr2, 16));
        nlVar3.d(eg1Var, eg1Var2, eg1.TLS_1_1, eg1.TLS_1_0);
        nlVar3.b = true;
        nlVar3.a();
        f = new ol(false, false, null, null);
    }

    public ol(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ci.b.n(str));
        }
        return fj.Z0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !cl1.i(strArr, sSLSocket.getEnabledProtocols(), zr0.q)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || cl1.i(strArr2, sSLSocket.getEnabledCipherSuites(), ci.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(zu0.R(str));
        }
        return fj.Z0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ol)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ol olVar = (ol) obj;
        boolean z = olVar.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, olVar.c) && Arrays.equals(this.d, olVar.d) && this.b == olVar.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
