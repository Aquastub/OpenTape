package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class g10 implements si {
    public final File a;
    public final i71 b;
    public final AtomicBoolean c;

    public g10(File file, i71 i71Var) {
        i71Var.getClass();
        this.a = file;
        this.b = i71Var;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|46|47|(1:49)|50)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:36)|(1:21)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x006e, code lost:
    
        r7 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [g10] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(defpackage.g10 r7, defpackage.sn r8) {
        /*
            boolean r0 = r8 instanceof defpackage.f10
            if (r0 == 0) goto L13
            r0 = r8
            f10 r0 = (defpackage.f10) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            f10 r0 = new f10
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            r4 = 0
            vo r5 = defpackage.vo.p
            if (r1 == 0) goto L45
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            java.lang.Object r7 = r0.p
            java.io.Closeable r7 = (java.io.Closeable) r7
            defpackage.kr1.K(r8)     // Catch: java.lang.Throwable -> L30
            goto L9c
        L30:
            r8 = move-exception
            goto La4
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r7)
            return r4
        L39:
            java.io.FileInputStream r7 = r0.q
            java.lang.Object r1 = r0.p
            g10 r1 = (defpackage.g10) r1
            defpackage.kr1.K(r8)     // Catch: java.lang.Throwable -> L43
            goto L6a
        L43:
            r8 = move-exception
            goto L75
        L45:
            defpackage.kr1.K(r8)
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.c
            boolean r8 = r8.get()
            if (r8 != 0) goto Laf
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L7b
            java.io.File r1 = r7.a     // Catch: java.io.FileNotFoundException -> L7b
            r8.<init>(r1)     // Catch: java.io.FileNotFoundException -> L7b
            i71 r1 = r7.b     // Catch: java.lang.Throwable -> L70
            r0.p = r7     // Catch: java.lang.Throwable -> L70
            r0.q = r8     // Catch: java.lang.Throwable -> L70
            r0.t = r3     // Catch: java.lang.Throwable -> L70
            java.lang.Object r1 = r1.readFrom(r8, r0)     // Catch: java.lang.Throwable -> L70
            if (r1 != r5) goto L66
            goto L98
        L66:
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L6a:
            defpackage.sc.s(r7, r4)     // Catch: java.io.FileNotFoundException -> L6e
            return r8
        L6e:
            r7 = r1
            goto L7b
        L70:
            r1 = move-exception
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L75:
            throw r8     // Catch: java.lang.Throwable -> L76
        L76:
            r3 = move-exception
            defpackage.sc.s(r7, r8)     // Catch: java.io.FileNotFoundException -> L6e
            throw r3     // Catch: java.io.FileNotFoundException -> L6e
        L7b:
            java.io.File r8 = r7.a
            i71 r1 = r7.b
            boolean r8 = r8.exists()
            if (r8 == 0) goto Laa
            java.io.FileInputStream r8 = new java.io.FileInputStream
            java.io.File r7 = r7.a
            r8.<init>(r7)
            r0.p = r8     // Catch: java.lang.Throwable -> La0
            r0.q = r4     // Catch: java.lang.Throwable -> La0
            r0.t = r2     // Catch: java.lang.Throwable -> La0
            java.lang.Object r7 = r1.readFrom(r8, r0)     // Catch: java.lang.Throwable -> La0
            if (r7 != r5) goto L99
        L98:
            return r5
        L99:
            r6 = r8
            r8 = r7
            r7 = r6
        L9c:
            defpackage.sc.s(r7, r4)
            return r8
        La0:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        La4:
            throw r8     // Catch: java.lang.Throwable -> La5
        La5:
            r0 = move-exception
            defpackage.sc.s(r7, r8)
            throw r0
        Laa:
            java.lang.Object r7 = r1.getDefaultValue()
            return r7
        Laf:
            java.lang.String r7 = "This scope has already been closed."
            defpackage.t0.o(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g10.a(g10, sn):java.lang.Object");
    }

    @Override // defpackage.si
    public final void close() {
        this.c.set(true);
    }
}
