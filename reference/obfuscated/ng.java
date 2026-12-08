package defpackage;

import android.net.Uri;
import android.view.InputEvent;
import androidx.work.CoroutineWorker;
import java.io.File;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ng extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public int q;
    public Object r;
    public Object s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ng(Object obj, Object obj2, Object obj3, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.r = obj;
        this.s = obj2;
        this.t = obj3;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        Object obj2 = this.t;
        switch (i) {
            case 0:
                ng ngVar = new ng((v30) this.s, (pg) obj2, rnVar, 0);
                ngVar.r = obj;
                return ngVar;
            case 1:
                ng ngVar2 = new ng((s61) this.s, obj2, rnVar, 1);
                ngVar2.r = obj;
                return ngVar2;
            case 2:
                return new ng((hg0) this.s, (CoroutineWorker) obj2, rnVar, 2);
            case 3:
                ng ngVar3 = new ng((rr) obj2, rnVar, 3);
                ngVar3.r = obj;
                return ngVar3;
            case 4:
                ng ngVar4 = new ng((rr) this.s, (s80) obj2, rnVar, 4);
                ngVar4.r = obj;
                return ngVar4;
            case 5:
                ng ngVar5 = new ng((a40) obj2, (v30) this.s, rnVar);
                ngVar5.r = obj;
                return ngVar5;
            case 6:
                ng ngVar6 = new ng((t30) this.s, (t80) obj2, rnVar, 6);
                ngVar6.r = obj;
                return ngVar6;
            case 7:
                return new ng((io0) this.r, (Uri) this.s, (InputEvent) obj2, rnVar, 7);
            case 8:
                ng ngVar7 = new ng((File) obj2, rnVar, 8);
                ngVar7.r = obj;
                return ngVar7;
            case 9:
                ng ngVar8 = new ng((nj0) this.s, (s80) obj2, rnVar, 9);
                ngVar8.r = obj;
                return ngVar8;
            default:
                return new ng((dp1) this.r, (ur1) this.s, (lu0) obj2, rnVar, 10);
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
        }
        return ((ng) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0387, code lost:
    
        if (r1 == r8) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x033f, code lost:
    
        if ((r10 instanceof defpackage.f30) != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x030e, code lost:
    
        if (r10 == r8) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0189, code lost:
    
        if (defpackage.sc.h(r4, r5, r17) == r0) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x038b  */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1130
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ng(Object obj, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.t = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ng(Object obj, Object obj2, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.s = obj;
        this.t = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng(a40 a40Var, v30 v30Var, rn rnVar) {
        super(2, rnVar);
        this.p = 5;
        this.t = a40Var;
        this.s = v30Var;
    }
}
