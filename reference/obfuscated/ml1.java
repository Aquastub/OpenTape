package defpackage;

/* JADX INFO: compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ml1 extends ll1 {
    public bw0[] a;
    public String b;
    public int c;

    public ml1(ml1 ml1Var) {
        this.a = null;
        this.c = 0;
        this.b = ml1Var.b;
        bw0[] bw0VarArr = ml1Var.a;
        bw0[] bw0VarArr2 = new bw0[bw0VarArr.length];
        for (int i = 0; i < bw0VarArr.length; i++) {
            bw0VarArr2[i] = new bw0(bw0VarArr[i]);
        }
        this.a = bw0VarArr2;
    }

    public bw0[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(bw0[] bw0VarArr) {
        bw0[] bw0VarArr2 = this.a;
        if (bw0VarArr2 != null && bw0VarArr != null && bw0VarArr2.length == bw0VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= bw0VarArr2.length) {
                    bw0[] bw0VarArr3 = this.a;
                    for (int i2 = 0; i2 < bw0VarArr.length; i2++) {
                        bw0VarArr3[i2].a = bw0VarArr[i2].a;
                        int i3 = 0;
                        while (true) {
                            float[] fArr = bw0VarArr[i2].b;
                            if (i3 < fArr.length) {
                                bw0VarArr3[i2].b[i3] = fArr[i3];
                                i3++;
                            }
                        }
                    }
                    return;
                }
                bw0 bw0Var = bw0VarArr2[i];
                char c = bw0Var.a;
                bw0 bw0Var2 = bw0VarArr[i];
                if (c != bw0Var2.a || bw0Var.b.length != bw0Var2.b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        bw0[] bw0VarArr4 = new bw0[bw0VarArr.length];
        for (int i4 = 0; i4 < bw0VarArr.length; i4++) {
            bw0VarArr4[i4] = new bw0(bw0VarArr[i4]);
        }
        this.a = bw0VarArr4;
    }

    public ml1() {
        this.a = null;
        this.c = 0;
    }
}
