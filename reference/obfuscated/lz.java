package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lz extends e0 implements kz, Serializable {
    public final Enum[] p;

    public lz(Enum[] enumArr) {
        enumArr.getClass();
        this.p = enumArr;
    }

    @Override // defpackage.i
    public final int b() {
        return this.p.length;
    }

    @Override // defpackage.i, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) na.j0(r3.ordinal(), this.p)) == r3;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.p;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        t0.s(fo.j("index: ", i, length, ", size: "));
        return null;
    }

    @Override // defpackage.e0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int ordinal = r3.ordinal();
        if (((Enum) na.j0(ordinal, this.p)) == r3) {
            return ordinal;
        }
        return -1;
    }

    @Override // defpackage.e0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int ordinal = r3.ordinal();
        if (((Enum) na.j0(ordinal, this.p)) == r3) {
            return ordinal;
        }
        return -1;
    }
}
