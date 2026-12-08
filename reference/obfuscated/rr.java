package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class rr implements uq {
    public final j10 a;
    public final dp b;
    public final uo c;
    public final er d;
    public final xr0 e;
    public int f;
    public ta1 g;
    public final io1 h;
    public final y4 i;
    public final jd1 j;
    public final jd1 k;
    public final y4 l;

    public rr(j10 j10Var, List list, dp dpVar, uo uoVar) {
        uoVar.getClass();
        this.a = j10Var;
        this.b = dpVar;
        this.c = uoVar;
        rn rnVar = null;
        this.d = new er(new ng(this, rnVar, 3), 2);
        this.e = new xr0();
        this.h = new io1(21);
        y4 y4Var = new y4();
        y4Var.s = this;
        y4Var.p = new xr0();
        y4Var.q = vs.v();
        y4Var.r = fj.Z0(list);
        this.i = y4Var;
        this.j = new jd1(new zq(this, 1));
        int i = 0;
        this.k = new jd1(new zq(this, i));
        or orVar = new or(this, i);
        og ogVar = new og(this, rnVar, 6);
        uoVar.getClass();
        y4 y4Var2 = new y4();
        y4Var2.p = uoVar;
        y4Var2.q = ogVar;
        y4Var2.r = ef0.F(DescriptorProtos.Edition.EDITION_MAX_VALUE, 6, null);
        y4Var2.s = new io1(11);
        dg0 dg0Var = (dg0) uoVar.getCoroutineContext().get(wa.v);
        if (dg0Var != null) {
            dg0Var.y(new go(3, orVar, y4Var2));
        }
        this.l = y4Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0058), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.rr r4, defpackage.sn r5) {
        /*
            boolean r0 = r5 instanceof defpackage.fr
            if (r0 == 0) goto L13
            r0 = r5
            fr r0 = (defpackage.fr) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            fr r0 = new fr
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.r
            int r1 = r0.t
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            xr0 r4 = r0.q
            rr r0 = r0.p
            defpackage.kr1.K(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            return r3
        L32:
            defpackage.kr1.K(r5)
            xr0 r5 = r4.e
            r0.p = r4
            r0.q = r5
            r0.t = r2
            java.lang.Object r0 = r5.d(r0)
            vo r1 = defpackage.vo.p
            if (r0 != r1) goto L46
            return r1
        L46:
            int r0 = r4.f     // Catch: java.lang.Throwable -> L56
            int r0 = r0 + (-1)
            r4.f = r0     // Catch: java.lang.Throwable -> L56
            if (r0 != 0) goto L5a
            ta1 r0 = r4.g     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L58
            r0.g(r3)     // Catch: java.lang.Throwable -> L56
            goto L58
        L56:
            r4 = move-exception
            goto L60
        L58:
            r4.g = r3     // Catch: java.lang.Throwable -> L56
        L5a:
            r5.f(r3)
            ak1 r4 = defpackage.ak1.a
            return r4
        L60:
            r5.f(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr.b(rr, sn):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|(8:55|(1:(1:(2:59|60))(3:61|62|63))|64|65|17|(1:19)(1:23)|20|21)(5:8|9|10|(3:12|13|14)(3:30|(1:32)(1:53)|(2:34|(2:36|(1:38))(2:45|46))(2:47|(2:49|50)(2:51|52)))|24)|39|40|41))|67|6|(0)(0)|39|40|41|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:
    
        if (r9 == r6) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b3, code lost:
    
        if (r9 != r6) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b6, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004b  */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.rr r9, defpackage.iq0 r10, defpackage.sn r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr.c(rr, iq0, sn):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {all -> 0x005c, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(defpackage.rr r4, defpackage.sn r5) {
        /*
            boolean r0 = r5 instanceof defpackage.hr
            if (r0 == 0) goto L13
            r0 = r5
            hr r0 = (defpackage.hr) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            hr r0 = new hr
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.r
            int r1 = r0.t
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            xr0 r4 = r0.q
            rr r0 = r0.p
            defpackage.kr1.K(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            return r3
        L32:
            defpackage.kr1.K(r5)
            xr0 r5 = r4.e
            r0.p = r4
            r0.q = r5
            r0.t = r2
            java.lang.Object r0 = r5.d(r0)
            vo r1 = defpackage.vo.p
            if (r0 != r1) goto L46
            return r1
        L46:
            int r0 = r4.f     // Catch: java.lang.Throwable -> L5c
            int r0 = r0 + r2
            r4.f = r0     // Catch: java.lang.Throwable -> L5c
            if (r0 != r2) goto L5e
            uo r0 = r4.c     // Catch: java.lang.Throwable -> L5c
            ar r1 = new ar     // Catch: java.lang.Throwable -> L5c
            r1.<init>(r4, r3, r2)     // Catch: java.lang.Throwable -> L5c
            r2 = 3
            ta1 r0 = defpackage.xc.H(r0, r3, r3, r1, r2)     // Catch: java.lang.Throwable -> L5c
            r4.g = r0     // Catch: java.lang.Throwable -> L5c
            goto L5e
        L5c:
            r4 = move-exception
            goto L64
        L5e:
            r5.f(r3)
            ak1 r4 = defpackage.ak1.a
            return r4
        L64:
            r5.f(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr.d(rr, sn):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(defpackage.rr r9, boolean r10, defpackage.rn r11) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr.e(rr, boolean, rn):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|72|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x005e, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0139 A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:27:0x0127, B:29:0x0139, B:32:0x0141), top: B:26:0x0127 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0141 A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #1 {all -> 0x0165, blocks: (B:27:0x0127, B:29:0x0139, B:32:0x0141), top: B:26:0x0127 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d A[Catch: cp -> 0x005e, TryCatch #0 {cp -> 0x005e, blocks: (B:36:0x0059, B:37:0x00fc, B:40:0x0067, B:41:0x00de, B:56:0x0084, B:58:0x009d, B:59:0x00a3, B:65:0x008d, B:68:0x00cb), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(defpackage.rr r10, boolean r11, defpackage.sn r12) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr.f(rr, boolean, sn):java.lang.Object");
    }

    @Override // defpackage.uq
    public final Object a(s80 s80Var, rn rnVar) {
        sk1 sk1Var = (sk1) rnVar.getContext().get(wa.E);
        if (sk1Var != null) {
            sk1Var.a(this);
        }
        return xc.m0(new sk1(sk1Var, this), new ng(this, s80Var, null, 4), rnVar);
    }

    public final af0 g() {
        return (af0) this.k.getValue();
    }

    @Override // defpackage.uq
    public final t30 getData() {
        return this.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        if (r1.B(r0) != r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        if (r7 == r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.sn r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.ir
            if (r0 == 0) goto L13
            r0 = r7
            ir r0 = (defpackage.ir) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            ir r0 = new ir
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            vo r4 = defpackage.vo.p
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L37
            if (r1 != r2) goto L30
            int r6 = r0.q
            rr r0 = r0.p
            defpackage.kr1.K(r7)     // Catch: java.lang.Throwable -> L2e
            goto L64
        L2e:
            r7 = move-exception
            goto L6c
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            r6 = 0
            return r6
        L37:
            rr r6 = r0.p
            defpackage.kr1.K(r7)
            goto L4f
        L3d:
            defpackage.kr1.K(r7)
            af0 r7 = r6.g()
            r0.p = r6
            r0.t = r3
            java.lang.Object r7 = r7.e(r0)
            if (r7 != r4) goto L4f
            goto L63
        L4f:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            y4 r1 = r6.i     // Catch: java.lang.Throwable -> L67
            r0.p = r6     // Catch: java.lang.Throwable -> L67
            r0.q = r7     // Catch: java.lang.Throwable -> L67
            r0.t = r2     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = r1.B(r0)     // Catch: java.lang.Throwable -> L67
            if (r6 != r4) goto L64
        L63:
            return r4
        L64:
            ak1 r6 = defpackage.ak1.a
            return r6
        L67:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L6c:
            io1 r0 = r0.h
            zz0 r1 = new zz0
            r1.<init>(r7, r6)
            r0.S(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr.h(sn):java.lang.Object");
    }

    public final Object i(sn snVar) {
        return ((m10) this.j.getValue()).a(new br(3, (rn) null), snVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.Object r10, boolean r11, defpackage.sn r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.pr
            if (r0 == 0) goto L13
            r0 = r12
            pr r0 = (defpackage.pr) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            pr r0 = new pr
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.q
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            u11 r9 = r0.p
            defpackage.kr1.K(r12)
            goto L55
        L27:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r9)
            r9 = 0
            return r9
        L2e:
            defpackage.kr1.K(r12)
            u11 r4 = new u11
            r4.<init>()
            jd1 r12 = r9.j
            java.lang.Object r12 = r12.getValue()
            m10 r12 = (defpackage.m10) r12
            qr r3 = new qr
            r8 = 0
            r5 = r9
            r6 = r10
            r7 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r0.p = r4
            r0.s = r2
            java.lang.Object r9 = r12.b(r3, r0)
            vo r10 = defpackage.vo.p
            if (r9 != r10) goto L54
            return r10
        L54:
            r9 = r4
        L55:
            int r9 = r9.p
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr.j(java.lang.Object, boolean, sn):java.lang.Object");
    }
}
