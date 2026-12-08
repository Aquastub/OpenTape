package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gv {
    public final Executor a;
    public final ry0 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public hv[] g;
    public byte[] h;

    public gv(AssetManager assetManager, Executor executor, ry0 ry0Var, String str, File file) {
        byte[] bArr;
        this.a = executor;
        this.b = ry0Var;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 24:
                case 25:
                    bArr = qd.m;
                    break;
                case 26:
                    bArr = qd.l;
                    break;
                case 27:
                    bArr = qd.k;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = qd.j;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = qd.i;
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.b.a();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new mk(this, i, serializable, 2));
    }
}
