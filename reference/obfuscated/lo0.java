package defpackage;

import android.media.MediaCodec;
import android.util.Log;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageHandlerKt;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class lo0 implements Runnable {
    public long A;
    public final Object p;
    public volatile boolean q;
    public int r;
    public volatile boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public MediaCodec w;
    public final WeakReference x;
    public MediaCodec.BufferInfo y;
    public final u70 z;

    public lo0(so0 so0Var, u70 u70Var) {
        Object obj = new Object();
        this.p = obj;
        this.A = 0L;
        if (u70Var == null) {
            al1.g("MediaEncoderListener is null");
            throw null;
        }
        if (so0Var == null) {
            al1.g("MediaMuxerWrapper is null");
            throw null;
        }
        this.x = new WeakReference(so0Var);
        if (this instanceof gp0) {
            if (so0Var.g != null) {
                t0.k("Video encoder already added.");
                throw null;
            }
            so0Var.g = (gp0) this;
        } else {
            if (!(this instanceof ko0) && !(this instanceof fp0)) {
                t0.k("unsupported encoder");
                throw null;
            }
            if (so0Var.h != null) {
                t0.k("Audio encoder already added.");
                throw null;
            }
            so0Var.h = this;
        }
        so0Var.b = (so0Var.g != null ? 1 : 0) + (so0Var.h != null ? 1 : 0);
        synchronized (so0Var) {
            so0Var.i.add(this);
        }
        this.z = u70Var;
        synchronized (obj) {
            this.y = new MediaCodec.BufferInfo();
            new Thread(this, getClass().getSimpleName()).start();
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x001e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo0.b():void");
    }

    public final void c(int i, long j, ByteBuffer byteBuffer) {
        int i2 = i;
        MediaCodec mediaCodec = this.w;
        if (!this.q || mediaCodec == null) {
            return;
        }
        long j2 = PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS;
        if (byteBuffer == null || i2 <= 0) {
            while (this.q) {
                int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS);
                if (dequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                    inputBuffer.clear();
                    if (byteBuffer == null && i2 <= 0) {
                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, j, 4);
                        this.t = true;
                        return;
                    } else {
                        if (byteBuffer != null) {
                            inputBuffer.put(byteBuffer);
                        }
                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, i2, j, 0);
                        return;
                    }
                }
                i2 = i;
            }
            return;
        }
        int position = byteBuffer.position();
        int min = Math.min(i2, byteBuffer.remaining()) + position;
        int a = a();
        int i3 = position;
        while (this.q && i3 < min) {
            int dequeueInputBuffer2 = mediaCodec.dequeueInputBuffer(j2);
            if (dequeueInputBuffer2 >= 0) {
                ByteBuffer inputBuffer2 = mediaCodec.getInputBuffer(dequeueInputBuffer2);
                inputBuffer2.clear();
                int min2 = Math.min(min - i3, inputBuffer2.remaining());
                ByteBuffer duplicate = byteBuffer.duplicate();
                duplicate.position(i3);
                int i4 = i3 + min2;
                duplicate.limit(i4);
                inputBuffer2.put(duplicate);
                mediaCodec.queueInputBuffer(dequeueInputBuffer2, 0, min2, a > 0 ? (((i3 - position) * 1000000) / a) + j : j, 0);
                i3 = i4;
                j2 = PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS;
            }
        }
    }

    public final boolean d() {
        synchronized (this.p) {
            try {
                if (this.q && !this.s) {
                    this.r++;
                    this.p.notifyAll();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public abstract void e();

    public void f() {
        try {
            u70 u70Var = this.z;
            if (this instanceof gp0) {
                ((o01) u70Var.q).W = null;
            } else {
                u70Var.getClass();
            }
        } catch (Exception e) {
            Log.e("MediaEncoder", "failed onStopped", e);
        }
        this.q = false;
        MediaCodec mediaCodec = this.w;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception e2) {
                Log.e("MediaEncoder", "failed stopping MediaCodec", e2);
            }
            try {
                this.w.release();
            } catch (Exception e3) {
                Log.e("MediaEncoder", "failed releasing MediaCodec", e3);
            }
            this.w = null;
        }
        WeakReference weakReference = this.x;
        so0 so0Var = weakReference != null ? (so0) weakReference.get() : null;
        if (so0Var != null) {
            if (this.u) {
                synchronized (so0Var) {
                    int i = so0Var.c - 1;
                    so0Var.c = i;
                    if (so0Var.b > 0 && i <= 0 && !so0Var.e) {
                        so0Var.b();
                    }
                }
            }
            synchronized (so0Var) {
                if (so0Var.i.remove(this) && so0Var.i.isEmpty() && !so0Var.e) {
                    so0Var.b();
                }
            }
        }
        this.y = null;
    }

    public void g() {
        long nanoTime = System.nanoTime() / 1000;
        long j = this.A;
        if (nanoTime < j) {
            nanoTime += j - nanoTime;
        }
        c(0, nanoTime, null);
    }

    public boolean h() {
        synchronized (this.p) {
            this.q = true;
            this.s = false;
            this.p.notifyAll();
        }
        return true;
    }

    public void i() {
        synchronized (this.p) {
            try {
                if (this.s) {
                    return;
                }
                this.s = true;
                this.p.notifyAll();
                WeakReference weakReference = this.x;
                so0 so0Var = weakReference != null ? (so0) weakReference.get() : null;
                if (so0Var != null) {
                    synchronized (so0Var) {
                        so0Var.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|2|(8:7|8|9|11|(1:51)(2:(3:48|49|50)(5:20|21|42|26|27)|28)|32|77|37)|52|53|54|32|77|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0034, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0035, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0052, code lost:
    
        android.util.Log.e("MediaEncoder", "encoder thread failed", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0059, code lost:
    
        if (r3 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0067, code lost:
    
        r6.z.l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x006d, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x006e, code lost:
    
        android.util.Log.e("MediaEncoder", "onInterrupted", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x005b, code lost:
    
        f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x005f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0060, code lost:
    
        android.util.Log.e("MediaEncoder", "release after failure", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.p
            monitor-enter(r0)
            r1 = 0
            r6.s = r1     // Catch: java.lang.Throwable -> L81
            r6.r = r1     // Catch: java.lang.Throwable -> L81
            java.lang.Object r2 = r6.p     // Catch: java.lang.Throwable -> L81
            r2.notify()     // Catch: java.lang.Throwable -> L81
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L81
        Le:
            r0 = 1
            java.lang.Object r2 = r6.p     // Catch: java.lang.Throwable -> L37
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L37
            boolean r3 = r6.s     // Catch: java.lang.Throwable -> L22
            int r4 = r6.r     // Catch: java.lang.Throwable -> L22
            if (r4 <= 0) goto L1a
            r5 = r0
            goto L1b
        L1a:
            r5 = r1
        L1b:
            if (r5 == 0) goto L24
            int r4 = r4 + (-1)
            r6.r = r4     // Catch: java.lang.Throwable -> L22
            goto L24
        L22:
            r3 = move-exception
            goto L50
        L24:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L3a
            r6.b()     // Catch: java.lang.Throwable -> L37
            r6.g()     // Catch: java.lang.Throwable -> L37
            r6.b()     // Catch: java.lang.Throwable -> L37
            r6.f()     // Catch: java.lang.Throwable -> L34
            goto L75
        L34:
            r2 = move-exception
            r3 = r0
            goto L52
        L37:
            r2 = move-exception
            r3 = r1
            goto L52
        L3a:
            if (r5 == 0) goto L40
            r6.b()     // Catch: java.lang.Throwable -> L37
            goto Le
        L40:
            java.lang.Object r2 = r6.p     // Catch: java.lang.Throwable -> L37
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L37
            java.lang.Object r3 = r6.p     // Catch: java.lang.Throwable -> L4a java.lang.InterruptedException -> L4c
            r3.wait()     // Catch: java.lang.Throwable -> L4a java.lang.InterruptedException -> L4c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4a
            goto Le
        L4a:
            r3 = move-exception
            goto L4e
        L4c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4a
            goto L75
        L4e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4a
            throw r3     // Catch: java.lang.Throwable -> L37
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            throw r3     // Catch: java.lang.Throwable -> L37
        L52:
            java.lang.String r4 = "MediaEncoder"
            java.lang.String r5 = "encoder thread failed"
            android.util.Log.e(r4, r5, r2)
            if (r3 != 0) goto L67
            r6.f()     // Catch: java.lang.Throwable -> L5f
            goto L67
        L5f:
            r2 = move-exception
            java.lang.String r3 = "MediaEncoder"
            java.lang.String r4 = "release after failure"
            android.util.Log.e(r3, r4, r2)
        L67:
            u70 r2 = r6.z     // Catch: java.lang.Throwable -> L6d
            r2.l()     // Catch: java.lang.Throwable -> L6d
            goto L75
        L6d:
            r2 = move-exception
            java.lang.String r3 = "MediaEncoder"
            java.lang.String r4 = "onInterrupted"
            android.util.Log.e(r3, r4, r2)
        L75:
            java.lang.Object r2 = r6.p
            monitor-enter(r2)
            r6.s = r0     // Catch: java.lang.Throwable -> L7e
            r6.q = r1     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7e
            return
        L7e:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7e
            throw r6
        L81:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L81
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo0.run():void");
    }
}
