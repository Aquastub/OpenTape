package defpackage;

import com.superwall.sdk.paywall.view.PaywallView$present$2$invokeSuspend$$inlined$map$1;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class a40 extends hd1 implements t80 {
    public long p;
    public int q;
    public /* synthetic */ Object r;
    public /* synthetic */ Object s;
    public final /* synthetic */ long t;
    public final /* synthetic */ PaywallView$present$2$invokeSuspend$$inlined$map$1 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a40(long j, PaywallView$present$2$invokeSuspend$$inlined$map$1 paywallView$present$2$invokeSuspend$$inlined$map$1, rn rnVar) {
        super(3, rnVar);
        this.t = j;
        this.u = paywallView$present$2$invokeSuspend$$inlined$map$1;
    }

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        a40 a40Var = new a40(this.t, this.u, (rn) obj3);
        a40Var.r = (uo) obj;
        a40Var.s = (v30) obj2;
        return a40Var.invokeSuspend(ak1.a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x00a9 -> B:5:0x00ac). Please report as a decompilation issue!!! */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            int r1 = r0.q
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L22
            if (r1 != r3) goto L1c
            long r5 = r0.p
            java.lang.Object r1 = r0.s
            mg r1 = (defpackage.mg) r1
            java.lang.Object r7 = r0.r
            v30 r7 = (defpackage.v30) r7
            defpackage.kr1.K(r17)
            r8 = r17
            goto Lac
        L1c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r0)
            return r4
        L22:
            defpackage.kr1.K(r17)
            java.lang.Object r1 = r0.r
            uo r1 = (defpackage.uo) r1
            java.lang.Object r5 = r0.s
            v30 r5 = (defpackage.v30) r5
            r6 = 0
            long r8 = r0.t
            int r6 = defpackage.cx.g(r8, r6)
            if (r6 <= 0) goto Lb7
            com.superwall.sdk.paywall.view.PaywallView$present$2$invokeSuspend$$inlined$map$1 r6 = r0.u
            t30 r6 = defpackage.oi1.g(r6, r2)
            boolean r7 = r6 instanceof defpackage.pg
            if (r7 == 0) goto L45
            r7 = r6
            pg r7 = (defpackage.pg) r7
            goto L46
        L45:
            r7 = r4
        L46:
            if (r7 != 0) goto L4f
            sg r7 = new sg
            r10 = 14
            r7.<init>(r6, r2, r4, r10)
        L4f:
            oy0 r1 = r7.f(r1)
            r7 = r5
            r5 = r8
        L55:
            l61 r9 = new l61
            jo r8 = r0.getContext()
            r9.<init>(r8)
            y4 r8 = r1.l()
            y30 r10 = new y30
            r10.<init>(r7, r4, r2)
            r9.f(r8, r10)
            z30 r14 = new z30
            r14.<init>(r5, r4)
            long r10 = defpackage.ef0.K0(r5)
            pu0 r8 = new pu0
            r8.<init>(r10)
            ou0 r11 = defpackage.ou0.p
            r10 = 3
            defpackage.oi1.f(r10, r11)
            r10 = r8
            j61 r8 = new j61
            my r13 = defpackage.zu0.m
            m61 r12 = defpackage.m61.p
            r15 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r9.g(r8, r2)
            r0.r = r7
            r0.s = r1
            r0.p = r5
            r0.q = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = defpackage.l61.u
            java.lang.Object r8 = r8.get(r9)
            boolean r8 = r8 instanceof defpackage.j61
            if (r8 == 0) goto La3
            java.lang.Object r8 = r9.c(r0)
            goto La7
        La3:
            java.lang.Object r8 = r9.d(r0)
        La7:
            vo r9 = defpackage.vo.p
            if (r8 != r9) goto Lac
            return r9
        Lac:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L55
            ak1 r0 = defpackage.ak1.a
            return r0
        Lb7:
            tf1 r0 = new tf1
            java.lang.String r1 = "Timed out immediately"
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a40.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
