package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.StreamCorruptedException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yi1 {
    public final String a;
    public final String[] b;
    public final short[] c;
    public final AtomicReferenceArray d;

    public yi1(String str, String[] strArr, short[] sArr, AtomicReferenceArray atomicReferenceArray) {
        this.d = atomicReferenceArray;
        this.a = str;
        this.b = strArr;
        this.c = sArr;
    }

    public final ps1 a(short s) {
        AtomicReferenceArray atomicReferenceArray = this.d;
        Object obj = atomicReferenceArray.get(s);
        if (obj instanceof byte[]) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            byte readByte = dataInputStream.readByte();
            if (readByte == 1) {
                int readInt = dataInputStream.readInt();
                long[] jArr = new long[readInt];
                for (int i = 0; i < readInt; i++) {
                    jArr[i] = z61.a(dataInputStream);
                }
                int i2 = readInt + 1;
                ks1[] ks1VarArr = new ks1[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    ks1VarArr[i3] = z61.b(dataInputStream);
                }
                int readInt2 = dataInputStream.readInt();
                long[] jArr2 = new long[readInt2];
                for (int i4 = 0; i4 < readInt2; i4++) {
                    jArr2[i4] = z61.a(dataInputStream);
                }
                int i5 = readInt2 + 1;
                ks1[] ks1VarArr2 = new ks1[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    ks1VarArr2[i6] = z61.b(dataInputStream);
                }
                int readByte2 = dataInputStream.readByte();
                ms1[] ms1VarArr = new ms1[readByte2];
                for (int i7 = 0; i7 < readByte2; i7++) {
                    ms1VarArr[i7] = ms1.a(dataInputStream);
                }
                obj = new wa1(jArr, ks1VarArr, jArr2, ks1VarArr2, ms1VarArr);
            } else if (readByte == 2) {
                long a = z61.a(dataInputStream);
                ks1 b = z61.b(dataInputStream);
                ks1 b2 = z61.b(dataInputStream);
                if (b.equals(b2)) {
                    t0.k("Offsets must not be equal");
                    return null;
                }
                obj = new ls1(a, b, b2);
            } else {
                if (readByte != 3) {
                    throw new StreamCorruptedException("Unknown serialized type");
                }
                obj = ms1.a(dataInputStream);
            }
            atomicReferenceArray.set(s, obj);
        }
        return (ps1) obj;
    }

    public final String toString() {
        return this.a;
    }
}
