package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public interface nd extends ca1, ReadableByteChannel {
    String C(long j);

    long K0();

    InputStream L0();

    String N();

    void V(long j);

    xd Z(long j);

    byte[] h0();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j);
}
