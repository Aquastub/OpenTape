package defpackage;

import com.google.protobuf.CodedOutputStream;
import com.sun.jna.Function;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pb0 {
    public final d01 c;
    public int f;
    public int g;
    public int a = CodedOutputStream.DEFAULT_BUFFER_SIZE;
    public final ArrayList b = new ArrayList();
    public eb0[] d = new eb0[8];
    public int e = 7;

    public pb0(lc0 lc0Var) {
        this.c = new d01(lc0Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                eb0 eb0Var = this.d[length];
                eb0Var.getClass();
                int i4 = eb0Var.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            eb0[] eb0VarArr = this.d;
            System.arraycopy(eb0VarArr, i2 + 1, eb0VarArr, i2 + 1 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final xd b(int i) {
        if (i >= 0) {
            eb0[] eb0VarArr = rb0.a;
            if (i <= eb0VarArr.length - 1) {
                return eb0VarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - rb0.a.length);
        if (length >= 0) {
            eb0[] eb0VarArr2 = this.d;
            if (length < eb0VarArr2.length) {
                eb0 eb0Var = eb0VarArr2[length];
                eb0Var.getClass();
                return eb0Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void c(eb0 eb0Var) {
        this.b.add(eb0Var);
        int i = eb0Var.c;
        int i2 = this.a;
        if (i > i2) {
            na.f0(r7, null, 0, this.d.length);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        eb0[] eb0VarArr = this.d;
        if (i3 > eb0VarArr.length) {
            eb0[] eb0VarArr2 = new eb0[eb0VarArr.length * 2];
            System.arraycopy(eb0VarArr, 0, eb0VarArr2, eb0VarArr.length, eb0VarArr.length);
            this.e = this.d.length - 1;
            this.d = eb0VarArr2;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = eb0Var;
        this.f++;
        this.g += i;
    }

    public final xd d() {
        d01 d01Var = this.c;
        byte readByte = d01Var.readByte();
        byte[] bArr = cl1.a;
        int i = readByte & 255;
        int i2 = 0;
        boolean z = (readByte & 128) == 128;
        long e = e(i, 127);
        if (!z) {
            return d01Var.Z(e);
        }
        bd bdVar = new bd();
        int[] iArr = vc0.a;
        d01Var.getClass();
        uc0 uc0Var = vc0.c;
        uc0 uc0Var2 = uc0Var;
        int i3 = 0;
        for (long j = 0; j < e; j++) {
            byte readByte2 = d01Var.readByte();
            byte[] bArr2 = cl1.a;
            i2 = (i2 << 8) | (readByte2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                int i4 = (i2 >>> (i3 - 8)) & Function.USE_VARARGS;
                uc0[] uc0VarArr = uc0Var2.a;
                uc0VarArr.getClass();
                uc0Var2 = uc0VarArr[i4];
                uc0Var2.getClass();
                if (uc0Var2.a == null) {
                    bdVar.O(uc0Var2.b);
                    i3 -= uc0Var2.c;
                    uc0Var2 = uc0Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            int i5 = (i2 << (8 - i3)) & Function.USE_VARARGS;
            uc0[] uc0VarArr2 = uc0Var2.a;
            uc0VarArr2.getClass();
            uc0 uc0Var3 = uc0VarArr2[i5];
            uc0Var3.getClass();
            int i6 = uc0Var3.c;
            if (uc0Var3.a != null || i6 > i3) {
                break;
            }
            bdVar.O(uc0Var3.b);
            i3 -= i6;
            uc0Var2 = uc0Var;
        }
        return bdVar.Z(bdVar.q);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte readByte = this.c.readByte();
            byte[] bArr = cl1.a;
            int i5 = readByte & 255;
            if ((readByte & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (readByte & Byte.MAX_VALUE) << i4;
            i4 += 7;
        }
    }
}
