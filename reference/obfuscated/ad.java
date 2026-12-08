package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ad extends InputStream {
    public final /* synthetic */ int p;
    public final /* synthetic */ nd q;

    public /* synthetic */ ad(nd ndVar, int i) {
        this.p = i;
        this.q = ndVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        int i = this.p;
        nd ndVar = this.q;
        switch (i) {
            case 0:
                return (int) Math.min(((bd) ndVar).q, 2147483647L);
            default:
                d01 d01Var = (d01) ndVar;
                if (!d01Var.r) {
                    return (int) Math.min(d01Var.q.q, 2147483647L);
                }
                b20.l("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.p) {
            case 0:
                break;
            default:
                ((d01) this.q).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        int i = this.p;
        nd ndVar = this.q;
        switch (i) {
            case 0:
                bd bdVar = (bd) ndVar;
                if (bdVar.q > 0) {
                    return bdVar.readByte() & 255;
                }
                return -1;
            default:
                d01 d01Var = (d01) ndVar;
                bd bdVar2 = d01Var.q;
                if (d01Var.r) {
                    b20.l("closed");
                    return 0;
                }
                if (bdVar2.q == 0 && d01Var.p.s0(8192L, bdVar2) == -1) {
                    return -1;
                }
                return bdVar2.readByte() & 255;
        }
    }

    public final String toString() {
        int i = this.p;
        nd ndVar = this.q;
        switch (i) {
            case 0:
                return ((bd) ndVar) + ".inputStream()";
            default:
                return ((d01) ndVar) + ".inputStream()";
        }
    }

    private final void g() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.p;
        nd ndVar = this.q;
        bArr.getClass();
        switch (i3) {
            case 0:
                return ((bd) ndVar).read(bArr, i, i2);
            default:
                d01 d01Var = (d01) ndVar;
                bd bdVar = d01Var.q;
                if (!d01Var.r) {
                    vs.C(bArr.length, i, i2);
                    if (bdVar.q == 0 && d01Var.p.s0(8192L, bdVar) == -1) {
                        return -1;
                    }
                    return bdVar.read(bArr, i, i2);
                }
                b20.l("closed");
                return 0;
        }
    }
}
