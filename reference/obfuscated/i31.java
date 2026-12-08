package defpackage;

import java.io.Closeable;
import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class i31 implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        cl1.d(k());
    }

    public final byte[] g() {
        long i = i();
        if (i > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + i);
        }
        nd k = k();
        try {
            byte[] h0 = k.h0();
            k.close();
            int length = h0.length;
            if (i == -1 || i == length) {
                return h0;
            }
            throw new IOException("Content-Length (" + i + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public abstract long i();

    public abstract dp0 j();

    public abstract nd k();
}
