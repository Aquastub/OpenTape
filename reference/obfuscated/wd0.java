package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wd0 implements ca1 {
    public final d01 p;
    public final Inflater q;
    public int r;
    public boolean s;

    public wd0(d01 d01Var, Inflater inflater) {
        this.p = d01Var;
        this.q = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.s) {
            return;
        }
        this.q.end();
        this.s = true;
        this.p.close();
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return this.p.p.o();
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        long j2;
        Inflater inflater = this.q;
        bdVar.getClass();
        while (!this.s) {
            try {
                f61 A = bdVar.A(1);
                int min = (int) Math.min(8192L, 8192 - A.c);
                boolean needsInput = inflater.needsInput();
                d01 d01Var = this.p;
                if (needsInput && !d01Var.g()) {
                    f61 f61Var = d01Var.q.p;
                    f61Var.getClass();
                    int i = f61Var.c;
                    int i2 = f61Var.b;
                    int i3 = i - i2;
                    this.r = i3;
                    inflater.setInput(f61Var.a, i2, i3);
                }
                int inflate = inflater.inflate(A.a, A.c, min);
                int i4 = this.r;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.r -= remaining;
                    d01Var.skip(remaining);
                }
                if (inflate > 0) {
                    A.c += inflate;
                    j2 = inflate;
                    bdVar.q += j2;
                } else {
                    if (A.b == A.c) {
                        bdVar.p = A.a();
                        h61.a(A);
                    }
                    j2 = 0;
                }
                if (j2 > 0) {
                    return j2;
                }
                if (inflater.finished() || inflater.needsDictionary()) {
                    return -1L;
                }
                if (d01Var.g()) {
                    throw new EOFException("source exhausted prematurely");
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        t0.o("closed");
        return 0L;
    }
}
