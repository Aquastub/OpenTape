package defpackage;

import android.net.Uri;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class og extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public int q;
    public Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ og(Object obj, Object obj2, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.r = obj;
        this.s = obj2;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        Object obj2 = this.s;
        switch (i) {
            case 0:
                og ogVar = new og((pg) obj2, rnVar, 0);
                ogVar.r = obj;
                return ogVar;
            case 1:
                og ogVar2 = new og((rg) obj2, rnVar, 1);
                ogVar2.r = obj;
                return ogVar2;
            case 2:
                return new og((t30) this.r, (t61) obj2, rnVar, 2);
            case 3:
                og ogVar3 = new og((am) obj2, rnVar, 3);
                ogVar3.r = obj;
                return ogVar3;
            case 4:
                og ogVar4 = new og((List) obj2, rnVar, 4);
                ogVar4.r = obj;
                return ogVar4;
            case 5:
                return new og((s80) this.r, (pq) obj2, rnVar, 5);
            case 6:
                og ogVar5 = new og((rr) obj2, rnVar, 6);
                ogVar5.r = obj;
                return ogVar5;
            case 7:
                return new og((t30) this.r, (q81) obj2, rnVar, 7);
            case 8:
                return new og((io0) this.r, (Uri) obj2, rnVar, 8);
            case 9:
                return new og((y4) obj2, rnVar, 9);
            default:
                return new og((wg1) this.r, (fa0) obj2, rnVar, 10);
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
        }
        return ((og) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x020e, code lost:
    
        if (r1.collect(r2, r17) == r3) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x021b, code lost:
    
        if (r1.collect(r2, r17) == r3) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0178, code lost:
    
        if (r2 == r3) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0184, code lost:
    
        if (r6.invoke(r2, r17) == r3) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0184 -> B:18:0x0188). Please report as a decompilation issue!!! */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ og(Object obj, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.s = obj;
    }
}
