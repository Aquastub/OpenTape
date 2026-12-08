package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u4 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Context q;

    public /* synthetic */ u4(Context context, int i) {
        this.p = i;
        this.q = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        if (r2 != null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r10 = this;
            int r0 = r10.p
            r1 = 1
            android.content.Context r10 = r10.q
            switch(r0) {
                case 0: goto Lb4;
                case 1: goto Lb0;
                case 2: goto L2e;
                case 3: goto L14;
                default: goto L8;
            }
        L8:
            x9 r0 = new x9
            r0.<init>(r1)
            po r1 = defpackage.sc.j
            r2 = 0
            defpackage.sc.b0(r10, r0, r1, r2)
            return
        L14:
            java.util.concurrent.ThreadPoolExecutor r3 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.LinkedBlockingQueue r9 = new java.util.concurrent.LinkedBlockingQueue
            r9.<init>()
            r4 = 0
            r5 = 1
            r6 = 0
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS
            r3.<init>(r4, r5, r6, r8, r9)
            u4 r0 = new u4
            r1 = 4
            r0.<init>(r10, r1)
            r3.execute(r0)
            return
        L2e:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r0 < r2) goto Lad
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.String r4 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            r3.<init>(r10, r4)
            android.content.pm.PackageManager r4 = r10.getPackageManager()
            int r4 = r4.getComponentEnabledSetting(r3)
            if (r4 == r1) goto Lad
            java.lang.String r4 = "locale"
            if (r0 < r2) goto L84
            ma r0 = defpackage.o7.v
            r0.getClass()
            fa r2 = new fa
            r2.<init>(r0)
        L53:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r2.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            o7 r0 = (defpackage.o7) r0
            if (r0 == 0) goto L53
            z7 r0 = (defpackage.z7) r0
            android.content.Context r0 = r0.z
            if (r0 == 0) goto L53
            java.lang.Object r0 = r0.getSystemService(r4)
            goto L73
        L72:
            r0 = 0
        L73:
            if (r0 == 0) goto L89
            android.os.LocaleList r0 = defpackage.h1.i(r0)
            ul0 r2 = new ul0
            vl0 r5 = new vl0
            r5.<init>(r0)
            r2.<init>(r5)
            goto L8b
        L84:
            ul0 r2 = defpackage.o7.r
            if (r2 == 0) goto L89
            goto L8b
        L89:
            ul0 r2 = defpackage.ul0.b
        L8b:
            vl0 r0 = r2.a
            android.os.LocaleList r0 = r0.a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La6
            java.lang.String r0 = defpackage.vs.b0(r10)
            java.lang.Object r2 = r10.getSystemService(r4)
            if (r2 == 0) goto La6
            android.os.LocaleList r0 = android.os.LocaleList.forLanguageTags(r0)
            defpackage.h1.j(r2, r0)
        La6:
            android.content.pm.PackageManager r10 = r10.getPackageManager()
            r10.setComponentEnabledSetting(r3, r1, r1)
        Lad:
            defpackage.o7.u = r1
            return
        Lb0:
            defpackage.z4.g(r10)
            return
        Lb4:
            defpackage.z4.h(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4.run():void");
    }
}
