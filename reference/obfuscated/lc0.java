package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lc0 implements ca1 {
    public final nd p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;

    public lc0(nd ndVar) {
        ndVar.getClass();
        this.p = ndVar;
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return this.p.o();
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        int i;
        int readInt;
        bdVar.getClass();
        do {
            int i2 = this.t;
            nd ndVar = this.p;
            if (i2 == 0) {
                ndVar.skip(this.u);
                this.u = 0;
                if ((this.r & 4) == 0) {
                    i = this.s;
                    int r = cl1.r(ndVar);
                    this.t = r;
                    this.q = r;
                    int readByte = ndVar.readByte() & 255;
                    this.r = ndVar.readByte() & 255;
                    Logger logger = mc0.s;
                    if (logger.isLoggable(Level.FINE)) {
                        xd xdVar = zb0.a;
                        logger.fine(zb0.a(true, this.s, this.q, readByte, this.r));
                    }
                    readInt = ndVar.readInt() & DescriptorProtos.Edition.EDITION_MAX_VALUE;
                    this.s = readInt;
                    if (readByte != 9) {
                        throw new IOException(readByte + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long s0 = ndVar.s0(Math.min(8192L, i2), bdVar);
                if (s0 != -1) {
                    this.t -= (int) s0;
                    return s0;
                }
            }
            return -1L;
        } while (readInt == i);
        b20.l("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
