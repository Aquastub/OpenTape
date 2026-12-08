package defpackage;

import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public interface md extends p91, WritableByteChannel {
    md F(String str);

    md I(xd xdVar);

    @Override // defpackage.p91, java.io.Flushable
    void flush();

    md m0(int i, byte[] bArr);

    md u0(long j);

    md write(byte[] bArr);

    md writeByte(int i);

    md writeInt(int i);

    md writeShort(int i);
}
