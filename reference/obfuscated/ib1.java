package defpackage;

import java.util.Arrays;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ib1 extends ef0 implements ah0 {
    public final rg0 k;
    public final gs1 l;
    public final mh m;
    public final p21 n;
    public int o;
    public my p;
    public final xg0 q;
    public final gh0 r;

    public ib1(rg0 rg0Var, gs1 gs1Var, mh mhVar, a71 a71Var, my myVar) {
        a71Var.getClass();
        this.k = rg0Var;
        this.l = gs1Var;
        this.m = mhVar;
        this.n = rg0Var.b;
        this.o = -1;
        this.p = myVar;
        xg0 xg0Var = rg0Var.a;
        this.q = xg0Var;
        this.r = xg0Var.d ? null : new gh0(a71Var);
    }

    @Override // defpackage.ef0, defpackage.zs
    public final int A(a71 a71Var) {
        a71Var.getClass();
        return xc.z(a71Var, this.k, z(), " at path ".concat(((j8) this.m.c).c()));
    }

    @Override // defpackage.ef0, defpackage.zs
    public final boolean B() {
        gh0 gh0Var = this.r;
        return ((gh0Var != null ? gh0Var.b : false) || this.m.I(true)) ? false : true;
    }

    @Override // defpackage.ef0, defpackage.zs
    public final byte D() {
        mh mhVar = this.m;
        long j = mhVar.j();
        byte b = (byte) j;
        if (j == b) {
            return b;
        }
        mh.q(mhVar, "Failed to parse byte for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.ef0, defpackage.xk
    public final void a(a71 a71Var) {
        a71Var.getClass();
        if (a71Var.d() == 0 && xc.D(this.k, a71Var)) {
            while (w(a71Var) != -1) {
            }
        }
        mh mhVar = this.m;
        if (mhVar.H()) {
            xc.F(mhVar, "");
            throw null;
        }
        mhVar.i(this.l.q);
        j8 j8Var = (j8) mhVar.c;
        int i = j8Var.b;
        int[] iArr = (int[]) j8Var.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            j8Var.b = i - 1;
        }
        int i2 = j8Var.b;
        if (i2 != -1) {
            j8Var.b = i2 - 1;
        }
    }

    @Override // defpackage.ef0, defpackage.zs
    public final xk b(a71 a71Var) {
        a71Var.getClass();
        rg0 rg0Var = this.k;
        gs1 F0 = ef0.F0(rg0Var, a71Var);
        mh mhVar = this.m;
        j8 j8Var = (j8) mhVar.c;
        int i = j8Var.b + 1;
        j8Var.b = i;
        Object[] objArr = (Object[]) j8Var.c;
        if (i == objArr.length) {
            int i2 = i * 2;
            j8Var.c = Arrays.copyOf(objArr, i2);
            j8Var.d = Arrays.copyOf((int[]) j8Var.d, i2);
        }
        ((Object[]) j8Var.c)[i] = a71Var;
        mhVar.i(F0.p);
        if (mhVar.D() != 4) {
            int ordinal = F0.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new ib1(rg0Var, F0, mhVar, a71Var, this.p) : (this.l == F0 && rg0Var.a.d) ? this : new ib1(rg0Var, F0, mhVar, a71Var, this.p);
        }
        mh.q(mhVar, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // defpackage.xk
    public final p21 c() {
        return this.n;
    }

    @Override // defpackage.ah0
    public final rg0 d() {
        return this.k;
    }

    @Override // defpackage.ah0
    public final JsonElement g() {
        return new e(this.k.a, this.m).b();
    }

    @Override // defpackage.ef0, defpackage.zs
    public final int j() {
        mh mhVar = this.m;
        long j = mhVar.j();
        int i = (int) j;
        if (j == i) {
            return i;
        }
        mh.q(mhVar, "Failed to parse int for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.ef0, defpackage.zs
    public final zs k(a71 a71Var) {
        a71Var.getClass();
        return kb1.a(a71Var) ? new bh0(this.m, this.k) : this;
    }

    @Override // defpackage.ef0, defpackage.zs
    public final long m() {
        return this.m.j();
    }

    @Override // defpackage.ef0, defpackage.zs
    public final short o() {
        mh mhVar = this.m;
        long j = mhVar.j();
        short s = (short) j;
        if (j == s) {
            return s;
        }
        mh.q(mhVar, "Failed to parse short for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.ef0, defpackage.zs
    public final float p() {
        mh mhVar = this.m;
        String l = mhVar.l();
        try {
            float parseFloat = Float.parseFloat(l);
            if (Math.abs(parseFloat) <= Float.MAX_VALUE) {
                return parseFloat;
            }
            xc.g0(mhVar, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            mh.q(mhVar, "Failed to parse type 'float' for input '" + l + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.ef0, defpackage.zs
    public final double r() {
        mh mhVar = this.m;
        String l = mhVar.l();
        try {
            double parseDouble = Double.parseDouble(l);
            if (Math.abs(parseDouble) <= Double.MAX_VALUE) {
                return parseDouble;
            }
            xc.g0(mhVar, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            mh.q(mhVar, "Failed to parse type 'double' for input '" + l + '\'', 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0122  */
    @Override // defpackage.zs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.vi0 r11) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib1.s(vi0):java.lang.Object");
    }

    @Override // defpackage.ef0, defpackage.zs
    public final boolean t() {
        boolean z;
        boolean z2;
        mh mhVar = this.m;
        int G = mhVar.G();
        String str = (String) mhVar.f;
        if (G == str.length()) {
            mh.q(mhVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(G) == '\"') {
            G++;
            z = true;
        } else {
            z = false;
        }
        int F = mhVar.F(G);
        if (F >= str.length() || F == -1) {
            mh.q(mhVar, "EOF", 0, null, 6);
            throw null;
        }
        int i = F + 1;
        int charAt = str.charAt(F) | ' ';
        if (charAt == 102) {
            mhVar.e(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                mh.q(mhVar, "Expected valid boolean literal prefix, but had '" + mhVar.l() + '\'', 0, null, 6);
                throw null;
            }
            mhVar.e(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (mhVar.b == str.length()) {
            mh.q(mhVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(mhVar.b) == '\"') {
            mhVar.b++;
            return z2;
        }
        mh.q(mhVar, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.ef0, defpackage.zs
    public final char u() {
        mh mhVar = this.m;
        String l = mhVar.l();
        if (l.length() == 1) {
            return l.charAt(0);
        }
        mh.q(mhVar, "Expected single char, but got '" + l + '\'', 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x0129, code lost:
    
        r0 = r8.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x012d, code lost:
    
        if (r13 >= 64) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x012f, code lost:
    
        r0.a |= 1 << r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0139, code lost:
    
        r1 = (r13 >>> 6) - 1;
        r0 = (long[]) r0.d;
        r0[r1] = r0[r1] | (1 << (r13 & 63));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016a, code lost:
    
        r0 = r3.b;
        r1 = (int[]) r3.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0173, code lost:
    
        if (r1[r0] != (-2)) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0175, code lost:
    
        r1[r0] = r19;
        r3.b = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017b, code lost:
    
        r0 = r3.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x017f, code lost:
    
        if (r0 == r19) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0181, code lost:
    
        r3.b = r0 + r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0184, code lost:
    
        r0 = defpackage.nb1.C0(6, r4.subSequence(0, r2.b).toString(), r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c7, code lost:
    
        throw new defpackage.ch0("Encountered an unknown key '" + r12 + "' at offset " + r0 + " at path: " + r3.c() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((java.lang.Object) defpackage.xc.J(r4, r0)));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v2, types: [fh0] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // defpackage.xk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int w(defpackage.a71 r23) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib1.w(a71):int");
    }

    @Override // defpackage.ef0, defpackage.xk
    public final Object y(a71 a71Var, int i, vi0 vi0Var, Object obj) {
        j8 j8Var = (j8) this.m.c;
        a71Var.getClass();
        vi0Var.getClass();
        boolean z = this.l == gs1.t && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) j8Var.d;
            int i2 = j8Var.b;
            if (iArr[i2] == -2) {
                ((Object[]) j8Var.c)[i2] = wa.w;
            }
        }
        Object s = s(vi0Var);
        if (z) {
            int[] iArr2 = (int[]) j8Var.d;
            int i3 = j8Var.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                j8Var.b = i4;
                Object[] objArr = (Object[]) j8Var.c;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    j8Var.c = Arrays.copyOf(objArr, i5);
                    j8Var.d = Arrays.copyOf((int[]) j8Var.d, i5);
                }
            }
            Object[] objArr2 = (Object[]) j8Var.c;
            int i6 = j8Var.b;
            objArr2[i6] = s;
            ((int[]) j8Var.d)[i6] = -2;
        }
        return s;
    }

    @Override // defpackage.ef0, defpackage.zs
    public final String z() {
        boolean z = this.q.c;
        mh mhVar = this.m;
        return z ? mhVar.m() : mhVar.k();
    }
}
