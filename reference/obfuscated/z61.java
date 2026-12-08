package defpackage;

import java.io.DataInputStream;
import java.io.Externalizable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class z61 implements Externalizable {
    public static long a(DataInputStream dataInputStream) {
        if ((dataInputStream.readByte() & 255) == 255) {
            return dataInputStream.readLong();
        }
        return ((((r0 << 16) + ((dataInputStream.readByte() & 255) << 8)) + (dataInputStream.readByte() & 255)) * 900) - 4575744000L;
    }

    public static ks1 b(DataInputStream dataInputStream) {
        byte readByte = dataInputStream.readByte();
        return readByte == Byte.MAX_VALUE ? ks1.w(dataInputStream.readInt()) : ks1.w(readByte * 900);
    }
}
