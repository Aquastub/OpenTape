package defpackage;

import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import com.owner.tapee.MainActivity;
import com.owner.tapee.TapeeApp;
import java.io.IOException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class so0 {
    public final MediaMuxer a;
    public boolean e;
    public boolean f;
    public gp0 g;
    public lo0 h;
    public kn0 j;
    public final Set i = Collections.newSetFromMap(new IdentityHashMap());
    public int c = 0;
    public int b = 0;
    public volatile boolean d = false;

    public so0(String str) {
        this.a = new MediaMuxer(str, 0);
    }

    public final synchronized int a(MediaFormat mediaFormat) {
        if (this.d) {
            throw new IllegalStateException("muxer already started");
        }
        return this.a.addTrack(mediaFormat);
    }

    public final void b() {
        String str;
        this.e = true;
        if (this.d) {
            try {
                this.a.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            this.a.release();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.d = false;
        kn0 kn0Var = this.j;
        if (kn0Var != null) {
            Log.d("Render", "Exporting completed succesfully");
            TapeeApp.u.b(null, "exporting_completed");
            synchronized (kn0Var.a.n1) {
                str = (String) kn0Var.a.n1.pollFirst();
            }
            MainActivity mainActivity = kn0Var.a;
            if (str == null) {
                str = mainActivity.m1;
            }
            mainActivity.s0(1, str);
        }
    }

    public final synchronized boolean c() {
        boolean z;
        if (!this.f) {
            z = this.e ? false : true;
        }
        return z;
    }

    public final void d() {
        gp0 gp0Var = this.g;
        if (gp0Var != null) {
            gp0Var.e();
        }
        lo0 lo0Var = this.h;
        if (lo0Var != null) {
            try {
                lo0Var.e();
            } catch (IOException e) {
                Log.w("MediaMuxerWrapper", "Audio unavailable, recording video-only: " + e.getMessage());
                lo0 lo0Var2 = this.h;
                synchronized (this) {
                    this.i.remove(lo0Var2);
                    this.h = null;
                    lo0Var2.i();
                    this.b = this.g != null ? 1 : 0;
                }
            }
        }
    }

    public final synchronized boolean e() {
        try {
            int i = this.c + 1;
            this.c = i;
            int i2 = this.b;
            if (i2 > 0 && i == i2) {
                this.a.start();
                this.d = true;
                notifyAll();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }
}
