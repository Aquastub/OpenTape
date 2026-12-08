package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class tq extends hd1 implements s80 {
    public Iterator p;
    public qq q;
    public Object r;
    public int s;
    public /* synthetic */ Object t;
    public final /* synthetic */ List u;
    public final /* synthetic */ ArrayList v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq(List list, ArrayList arrayList, rn rnVar) {
        super(2, rnVar);
        this.u = list;
        this.v = arrayList;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        tq tqVar = new tq(this.u, this.v, rnVar);
        tqVar.t = obj;
        return tqVar;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((tq) create(obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.s
            r1 = 2
            r2 = 1
            r3 = 0
            vo r4 = defpackage.vo.p
            if (r0 == 0) goto L2e
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L17
            java.util.Iterator r0 = r10.p
            java.lang.Object r5 = r10.t
            java.util.List r5 = (java.util.List) r5
            defpackage.kr1.K(r11)
            goto L3b
        L17:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r10)
            return r3
        L1d:
            java.lang.Object r0 = r10.r
            qq r5 = r10.q
            java.util.Iterator r6 = r10.p
            java.lang.Object r7 = r10.t
            java.util.List r7 = (java.util.List) r7
            defpackage.kr1.K(r11)
            r9 = r7
            r7 = r5
            r5 = r9
            goto L5d
        L2e:
            defpackage.kr1.K(r11)
            java.lang.Object r11 = r10.t
            java.util.List r0 = r10.u
            java.util.Iterator r0 = r0.iterator()
            java.util.ArrayList r5 = r10.v
        L3b:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L83
            java.lang.Object r6 = r0.next()
            qq r6 = (defpackage.qq) r6
            r10.t = r5
            r10.p = r0
            r10.q = r6
            r10.r = r11
            r10.s = r2
            java.lang.Object r7 = r6.shouldMigrate(r11, r10)
            if (r7 != r4) goto L58
            goto L7e
        L58:
            r9 = r0
            r0 = r11
            r11 = r7
            r7 = r6
            r6 = r9
        L5d:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L81
            sq r11 = new sq
            r8 = 0
            r11.<init>(r7, r3, r8)
            r5.add(r11)
            r10.t = r5
            r10.p = r6
            r10.q = r3
            r10.r = r3
            r10.s = r1
            java.lang.Object r11 = r7.migrate(r0, r10)
            if (r11 != r4) goto L7f
        L7e:
            return r4
        L7f:
            r0 = r6
            goto L3b
        L81:
            r11 = r0
            goto L7f
        L83:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
