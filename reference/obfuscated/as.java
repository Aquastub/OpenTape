package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class as implements bs {
    public final bs[] p;
    public final boolean q;

    public as(ArrayList arrayList, boolean z) {
        this((bs[]) arrayList.toArray(new bs[arrayList.size()]), z);
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        ArrayList arrayList = (ArrayList) msVar.f;
        boolean z = this.q;
        bs[] bsVarArr = this.p;
        int i2 = 0;
        if (!z) {
            int length = bsVarArr.length;
            while (i2 < length) {
                i = bsVarArr[i2].d(msVar, charSequence, i);
                if (i < 0) {
                    return i;
                }
                i2++;
            }
            return i;
        }
        ls b = msVar.b();
        ls lsVar = new ls(b.A);
        lsVar.w = b.w;
        lsVar.x.putAll(b.x);
        lsVar.y = b.y;
        arrayList.add(lsVar);
        int length2 = bsVarArr.length;
        int i3 = i;
        while (i2 < length2) {
            i3 = bsVarArr[i2].d(msVar, charSequence, i3);
            if (i3 < 0) {
                arrayList.remove(arrayList.size() - 1);
                return i;
            }
            i2++;
        }
        arrayList.remove(arrayList.size() - 2);
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    @Override // defpackage.bs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(defpackage.j8 r7, java.lang.StringBuilder r8) {
        /*
            r6 = this;
            int r0 = r8.length()
            r1 = 1
            boolean r2 = r6.q
            if (r2 == 0) goto Le
            int r3 = r7.b
            int r3 = r3 + r1
            r7.b = r3
        Le:
            bs[] r6 = r6.p     // Catch: java.lang.Throwable -> L27
            int r3 = r6.length     // Catch: java.lang.Throwable -> L27
            r4 = 0
        L12:
            if (r4 >= r3) goto L2c
            r5 = r6[r4]     // Catch: java.lang.Throwable -> L27
            boolean r5 = r5.e(r7, r8)     // Catch: java.lang.Throwable -> L27
            if (r5 != 0) goto L29
            r8.setLength(r0)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L2f
        L21:
            int r6 = r7.b
            int r6 = r6 - r1
            r7.b = r6
            return r1
        L27:
            r6 = move-exception
            goto L30
        L29:
            int r4 = r4 + 1
            goto L12
        L2c:
            if (r2 == 0) goto L2f
            goto L21
        L2f:
            return r1
        L30:
            if (r2 == 0) goto L37
            int r8 = r7.b
            int r8 = r8 - r1
            r7.b = r8
        L37:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as.e(j8, java.lang.StringBuilder):boolean");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        bs[] bsVarArr = this.p;
        if (bsVarArr != null) {
            boolean z = this.q;
            sb.append(z ? "[" : "(");
            for (bs bsVar : bsVarArr) {
                sb.append(bsVar);
            }
            sb.append(z ? "]" : ")");
        }
        return sb.toString();
    }

    public as(bs[] bsVarArr, boolean z) {
        this.p = bsVarArr;
        this.q = z;
    }
}
