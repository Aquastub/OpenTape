package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wi1 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final y4 b;
    public volatile int c = 0;

    public wi1(y4 y4Var, int i) {
        this.b = y4Var;
        this.a = i;
    }

    public final int a(int i) {
        nq0 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) b.s;
        int i2 = a + b.p;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final nq0 b() {
        ThreadLocal threadLocal = d;
        nq0 nq0Var = (nq0) threadLocal.get();
        if (nq0Var == null) {
            nq0Var = new nq0();
            threadLocal.set(nq0Var);
        }
        oq0 oq0Var = (oq0) this.b.p;
        int a = oq0Var.a(6);
        if (a != 0) {
            int i = a + oq0Var.p;
            int i2 = (this.a * 4) + ((ByteBuffer) oq0Var.s).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) oq0Var.s).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) oq0Var.s;
            nq0Var.s = byteBuffer;
            if (byteBuffer != null) {
                nq0Var.p = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                nq0Var.q = i4;
                nq0Var.r = ((ByteBuffer) nq0Var.s).getShort(i4);
                return nq0Var;
            }
            nq0Var.p = 0;
            nq0Var.q = 0;
            nq0Var.r = 0;
        }
        return nq0Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        nq0 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? ((ByteBuffer) b.s).getInt(a + b.p) : 0));
        sb.append(", codepoints:");
        nq0 b2 = b();
        int a2 = b2.a(16);
        if (a2 != 0) {
            int i2 = a2 + b2.p;
            i = ((ByteBuffer) b2.s).getInt(((ByteBuffer) b2.s).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
