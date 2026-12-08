package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tq0 extends h71 {
    public final List p;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public tq0(java.lang.String r5, java.util.ArrayList r6) {
        /*
            r4 = this;
            r5.getClass()
            int r0 = r6.size()
            r1 = 1
            if (r0 != r1) goto L21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Field '"
            r0.<init>(r1)
            r1 = 0
            java.lang.Object r1 = r6.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "' is required for type with serial name '"
            java.lang.String r3 = "', but it was missing"
            java.lang.String r5 = defpackage.ev.u(r0, r1, r2, r5, r3)
            goto L3c
        L21:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Fields "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = " are required for type with serial name '"
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = "', but they were missing"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
        L3c:
            r0 = 0
            r4.<init>(r5, r0)
            r4.p = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq0.<init>(java.lang.String, java.util.ArrayList):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq0(List list, String str, tq0 tq0Var) {
        super(str, tq0Var);
        list.getClass();
        this.p = list;
    }
}
