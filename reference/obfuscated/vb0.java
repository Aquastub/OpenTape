package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class vb0 extends sb0 {
    public long s;
    public final /* synthetic */ yb0 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb0(yb0 yb0Var, long j) {
        super(yb0Var);
        this.t = yb0Var;
        this.s = j;
        if (j == 0) {
            g();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.q) {
            return;
        }
        if (this.s != 0) {
            byte[] bArr = cl1.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = cl1.s(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.t.b.k();
                g();
            }
        }
        this.q = true;
    }

    @Override // defpackage.sb0, defpackage.ca1
    public final long s0(long j, bd bdVar) {
        bdVar.getClass();
        if (this.q) {
            t0.o("closed");
            return 0L;
        }
        long j2 = this.s;
        if (j2 == 0) {
            return -1L;
        }
        long s0 = super.s0(Math.min(j2, 8192L), bdVar);
        if (s0 == -1) {
            this.t.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            g();
            throw protocolException;
        }
        long j3 = this.s - s0;
        this.s = j3;
        if (j3 == 0) {
            g();
        }
        return s0;
    }
}
