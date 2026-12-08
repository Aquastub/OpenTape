package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public interface p91 extends Closeable, Flushable {
    void P(long j, bd bdVar);

    void close();

    @Override // java.io.Flushable
    void flush();

    sf1 o();
}
