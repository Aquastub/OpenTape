package defpackage;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qb0 {
    public final bd a;
    public boolean c;
    public int g;
    public int h;
    public int b = DescriptorProtos.Edition.EDITION_MAX_VALUE;
    public int d = CodedOutputStream.DEFAULT_BUFFER_SIZE;
    public eb0[] e = new eb0[8];
    public int f = 7;

    public qb0(bd bdVar) {
        this.a = bdVar;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                eb0 eb0Var = this.e[length];
                eb0Var.getClass();
                i -= eb0Var.c;
                int i4 = this.h;
                eb0 eb0Var2 = this.e[length];
                eb0Var2.getClass();
                this.h = i4 - eb0Var2.c;
                this.g--;
                i3++;
                length--;
            }
            eb0[] eb0VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(eb0VarArr, i5, eb0VarArr, i5 + i3, this.g);
            eb0[] eb0VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(eb0VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(eb0 eb0Var) {
        int i = eb0Var.c;
        int i2 = this.d;
        if (i > i2) {
            eb0[] eb0VarArr = this.e;
            na.f0(eb0VarArr, null, 0, eb0VarArr.length);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        eb0[] eb0VarArr2 = this.e;
        if (i3 > eb0VarArr2.length) {
            eb0[] eb0VarArr3 = new eb0[eb0VarArr2.length * 2];
            System.arraycopy(eb0VarArr2, 0, eb0VarArr3, eb0VarArr2.length, eb0VarArr2.length);
            this.f = this.e.length - 1;
            this.e = eb0VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = eb0Var;
        this.g++;
        this.h += i;
    }

    public final void c(xd xdVar) {
        xdVar.getClass();
        int[] iArr = vc0.a;
        int e = xdVar.e();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < e; i++) {
            byte i2 = xdVar.i(i);
            byte[] bArr = cl1.a;
            j2 += vc0.b[i2 & 255];
        }
        int i3 = (int) ((j2 + 7) >> 3);
        int e2 = xdVar.e();
        bd bdVar = this.a;
        if (i3 >= e2) {
            e(xdVar.e(), 127, 0);
            xdVar.n(bdVar, xdVar.e());
            return;
        }
        bd bdVar2 = new bd();
        int[] iArr2 = vc0.a;
        int e3 = xdVar.e();
        int i4 = 0;
        for (int i5 = 0; i5 < e3; i5++) {
            byte i6 = xdVar.i(i5);
            byte[] bArr2 = cl1.a;
            int i7 = i6 & 255;
            int i8 = vc0.a[i7];
            byte b = vc0.b[i7];
            j = (j << b) | i8;
            i4 += b;
            while (i4 >= 8) {
                i4 -= 8;
                bdVar2.O((int) (j >> i4));
            }
        }
        if (i4 > 0) {
            bdVar2.O((int) ((j << (8 - i4)) | (255 >>> i4)));
        }
        xd Z = bdVar2.Z(bdVar2.q);
        e(Z.e(), 127, 128);
        Z.n(bdVar, Z.e());
    }

    public final void d(ArrayList arrayList) {
        int i;
        int i2;
        if (this.c) {
            int i3 = this.b;
            if (i3 < this.d) {
                e(i3, 31, 32);
            }
            this.c = false;
            this.b = DescriptorProtos.Edition.EDITION_MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            eb0 eb0Var = (eb0) arrayList.get(i4);
            xd l = eb0Var.a.l();
            xd xdVar = eb0Var.b;
            Integer num = (Integer) rb0.b.get(l);
            if (num != null) {
                int intValue = num.intValue();
                i2 = intValue + 1;
                if (2 <= i2 && i2 < 8) {
                    eb0[] eb0VarArr = rb0.a;
                    if (ef0.J(eb0VarArr[intValue].b, xdVar)) {
                        i = i2;
                    } else if (ef0.J(eb0VarArr[i2].b, xdVar)) {
                        i2 = intValue + 2;
                        i = i2;
                    }
                }
                i = i2;
                i2 = -1;
            } else {
                i = -1;
                i2 = -1;
            }
            if (i2 == -1) {
                int i5 = this.f + 1;
                int length = this.e.length;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    eb0 eb0Var2 = this.e[i5];
                    eb0Var2.getClass();
                    if (ef0.J(eb0Var2.a, l)) {
                        eb0 eb0Var3 = this.e[i5];
                        eb0Var3.getClass();
                        if (ef0.J(eb0Var3.b, xdVar)) {
                            i2 = rb0.a.length + (i5 - this.f);
                            break;
                        } else if (i == -1) {
                            i = (i5 - this.f) + rb0.a.length;
                        }
                    }
                    i5++;
                }
            }
            if (i2 != -1) {
                e(i2, 127, 128);
            } else if (i == -1) {
                this.a.O(64);
                c(l);
                c(xdVar);
                b(eb0Var);
            } else {
                xd xdVar2 = eb0.d;
                l.getClass();
                xdVar2.getClass();
                if (!l.k(xdVar2, xdVar2.e()) || ef0.J(eb0.i, l)) {
                    e(i, 63, 64);
                    c(xdVar);
                    b(eb0Var);
                } else {
                    e(i, 15, 0);
                    c(xdVar);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        bd bdVar = this.a;
        if (i < i2) {
            bdVar.O(i | i3);
            return;
        }
        bdVar.O(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            bdVar.O(128 | (i4 & 127));
            i4 >>>= 7;
        }
        bdVar.O(i4);
    }
}
