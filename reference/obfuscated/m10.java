package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class m10 implements si {
    public final File a;
    public final i71 b;
    public final af0 c;
    public final i10 d;
    public final AtomicBoolean e;
    public final xr0 f;

    public m10(File file, i71 i71Var, af0 af0Var, i10 i10Var) {
        i71Var.getClass();
        af0Var.getClass();
        this.a = file;
        this.b = i71Var;
        this.c = af0Var;
        this.d = i10Var;
        this.e = new AtomicBoolean(false);
        this.f = new xr0();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|(1:(3:9|10|11)(2:42|43))(2:44|(7:46|47|48|49|50|51|(1:53)(1:54))(2:58|59))|12|13|14|(2:(1:17)|18)(2:20|21)))|60|6|(0)(0)|12|13|14|(0)(0)|(2:(0)|(1:40))) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.br r8, defpackage.sn r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.k10
            if (r0 == 0) goto L13
            r0 = r9
            k10 r0 = (defpackage.k10) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            k10 r0 = new k10
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.s
            int r1 = r0.u
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L32
            boolean r7 = r0.r
            g10 r8 = r0.q
            m10 r0 = r0.p
            defpackage.kr1.K(r9)     // Catch: java.lang.Throwable -> L2c
            goto L6b
        L2c:
            r9 = move-exception
            r6 = r9
            r9 = r7
            r7 = r0
            r0 = r6
            goto L83
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r7)
            return r3
        L38:
            defpackage.kr1.K(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.e
            boolean r9 = r9.get()
            if (r9 != 0) goto L95
            xr0 r9 = r7.f
            boolean r9 = r9.e()
            g10 r1 = new g10     // Catch: java.lang.Throwable -> L8c
            java.io.File r4 = r7.a     // Catch: java.lang.Throwable -> L8c
            i71 r5 = r7.b     // Catch: java.lang.Throwable -> L8c
            r1.<init>(r4, r5)     // Catch: java.lang.Throwable -> L8c
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L80
            r0.p = r7     // Catch: java.lang.Throwable -> L80
            r0.q = r1     // Catch: java.lang.Throwable -> L80
            r0.r = r9     // Catch: java.lang.Throwable -> L80
            r0.u = r2     // Catch: java.lang.Throwable -> L80
            java.lang.Object r8 = r8.invoke(r1, r4, r0)     // Catch: java.lang.Throwable -> L80
            vo r0 = defpackage.vo.p
            if (r8 != r0) goto L67
            return r0
        L67:
            r0 = r7
            r7 = r9
            r9 = r8
            r8 = r1
        L6b:
            r8.close()     // Catch: java.lang.Throwable -> L70
            r8 = r3
            goto L71
        L70:
            r8 = move-exception
        L71:
            if (r8 != 0) goto L7b
            if (r7 == 0) goto L7a
            xr0 r7 = r0.f
            r7.f(r3)
        L7a:
            return r9
        L7b:
            throw r8     // Catch: java.lang.Throwable -> L7c
        L7c:
            r8 = move-exception
            r9 = r7
            r7 = r0
            goto L8d
        L80:
            r8 = move-exception
            r0 = r8
            r8 = r1
        L83:
            r8.close()     // Catch: java.lang.Throwable -> L87
            goto L8b
        L87:
            r8 = move-exception
            defpackage.sc.e(r0, r8)     // Catch: java.lang.Throwable -> L8c
        L8b:
            throw r0     // Catch: java.lang.Throwable -> L8c
        L8c:
            r8 = move-exception
        L8d:
            if (r9 == 0) goto L94
            xr0 r7 = r7.f
            r7.f(r3)
        L94:
            throw r8
        L95:
            java.lang.String r7 = "StorageConnection has already been disposed."
            defpackage.t0.o(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m10.a(br, sn):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf A[Catch: all -> 0x010a, IOException -> 0x010c, TRY_ENTER, TryCatch #3 {all -> 0x010a, blocks: (B:19:0x00cf, B:21:0x00d5, B:23:0x00dd, B:26:0x00e9, B:27:0x0109, B:29:0x00e2, B:32:0x0117, B:59:0x0126, B:61:0x012c, B:62:0x012f, B:38:0x0124, B:41:0x0121, B:46:0x008d, B:48:0x00a9), top: B:45:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0117 A[Catch: all -> 0x010a, IOException -> 0x010c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x010a, blocks: (B:19:0x00cf, B:21:0x00d5, B:23:0x00dd, B:26:0x00e9, B:27:0x0109, B:29:0x00e2, B:32:0x0117, B:59:0x0126, B:61:0x012c, B:62:0x012f, B:38:0x0124, B:41:0x0121, B:46:0x008d, B:48:0x00a9), top: B:45:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.qr r10, defpackage.sn r11) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m10.b(qr, sn):java.lang.Object");
    }

    @Override // defpackage.si
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
