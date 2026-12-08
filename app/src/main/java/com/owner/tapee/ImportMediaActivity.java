package com.owner.tapee;

import android.app.Activity;
import android.content.Intent;
import android.widget.Toast;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class ImportMediaActivity extends Activity {
    public final void a(String str) {
        if (str != null) {
            Toast.makeText(getApplicationContext(), str, 1).show();
        }
        startActivity(new Intent(this, (Class<?>) SplashActivity.class).setAction("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").addFlags(270532608));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            super.onCreate(r4)
            com.google.android.gms.internal.ads.zzbtp r4 = defpackage.z4.a
            long r0 = android.os.SystemClock.elapsedRealtime()
            defpackage.z4.o = r0
            android.content.Intent r4 = r3.getIntent()
            r0 = 0
            if (r4 != 0) goto L14
        L12:
            r1 = r0
            goto L45
        L14:
            java.lang.String r1 = "android.intent.action.SEND"
            java.lang.String r2 = r4.getAction()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L41
            java.lang.String r1 = "android.intent.extra.STREAM"
            android.os.Parcelable r1 = r4.getParcelableExtra(r1)
            android.net.Uri r1 = (android.net.Uri) r1
            if (r1 == 0) goto L2b
            goto L45
        L2b:
            android.content.ClipData r4 = r4.getClipData()
            if (r4 == 0) goto L12
            int r1 = r4.getItemCount()
            if (r1 <= 0) goto L12
            r1 = 0
            android.content.ClipData$Item r4 = r4.getItemAt(r1)
            android.net.Uri r1 = r4.getUri()
            goto L45
        L41:
            android.net.Uri r1 = r4.getData()
        L45:
            if (r1 != 0) goto L4b
            r3.a(r0)
            goto L8c
        L4b:
            io1 r4 = com.owner.tapee.TapeeApp.v
            boolean r4 = r4.G()
            if (r4 != 0) goto L87
            java.lang.String r4 = "android.permission.CAMERA"
            int r4 = defpackage.kr1.k(r3, r4)
            if (r4 != 0) goto L87
            java.lang.String r4 = "android.permission.RECORD_AUDIO"
            int r4 = defpackage.kr1.k(r3, r4)
            if (r4 != 0) goto L87
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<com.owner.tapee.MainActivity> r0 = com.owner.tapee.MainActivity.class
            r4.<init>(r3, r0)
            java.lang.String r0 = "com.owner.tapee.action.IMPORT_MEDIA"
            android.content.Intent r4 = r4.setAction(r0)
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r0 = r0.getType()
            android.content.Intent r4 = r4.setDataAndType(r1, r0)
            r0 = 872415233(0x34000001, float:1.192093E-7)
            android.content.Intent r4 = r4.addFlags(r0)
            r3.startActivity(r4)
            goto L8c
        L87:
            java.lang.String r4 = "Finish setting up Tapee, then share again"
            r3.a(r4)
        L8c:
            r3.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.owner.tapee.ImportMediaActivity.onCreate(android.os.Bundle):void");
    }
}
