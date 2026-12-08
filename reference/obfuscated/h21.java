package defpackage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class h21 implements i21 {
    public volatile boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public t00 g;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final float n = 0.11764706f;
    public final float o = 0.9372549f;

    public final synchronized void a(g90 g90Var) {
        synchronized (this.i) {
            try {
                if (!this.i.contains(g90Var) && this.g != null) {
                    if (g90Var.r % 2 == 1) {
                        g90Var.r = 0;
                    } else {
                        g90Var.r = 0;
                    }
                    g90Var.n(this.d);
                    if (this.h.isEmpty()) {
                        this.g.o(g90Var);
                    } else {
                        ArrayList arrayList = this.h;
                        ((t00) arrayList.get(arrayList.size() - 1)).o(g90Var);
                    }
                    this.i.add(g90Var);
                    n();
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00be A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #1 {, blocks: (B:11:0x0006, B:13:0x000e, B:15:0x0012, B:17:0x001e, B:18:0x0025, B:26:0x00b2, B:29:0x00be, B:30:0x00c5, B:31:0x00c7, B:46:0x00e7, B:47:0x00c2, B:52:0x0044, B:55:0x004c, B:56:0x0060, B:59:0x006a, B:60:0x007b, B:72:0x0098, B:73:0x0099, B:6:0x00e8, B:62:0x007c, B:64:0x0084, B:66:0x0095, B:33:0x00c8, B:35:0x00d4, B:37:0x00d8, B:40:0x00df, B:41:0x00e0, B:42:0x00e5, B:20:0x0026, B:22:0x002e, B:24:0x0041), top: B:10:0x0006, outer: #3, inners: #0, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2 A[Catch: all -> 0x0045, TryCatch #1 {, blocks: (B:11:0x0006, B:13:0x000e, B:15:0x0012, B:17:0x001e, B:18:0x0025, B:26:0x00b2, B:29:0x00be, B:30:0x00c5, B:31:0x00c7, B:46:0x00e7, B:47:0x00c2, B:52:0x0044, B:55:0x004c, B:56:0x0060, B:59:0x006a, B:60:0x007b, B:72:0x0098, B:73:0x0099, B:6:0x00e8, B:62:0x007c, B:64:0x0084, B:66:0x0095, B:33:0x00c8, B:35:0x00d4, B:37:0x00d8, B:40:0x00df, B:41:0x00e0, B:42:0x00e5, B:20:0x0026, B:22:0x002e, B:24:0x0041), top: B:10:0x0006, outer: #3, inners: #0, #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void b(int r8, defpackage.t00 r9) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h21.b(int, t00):void");
    }

    public final synchronized void c(t00 t00Var) {
        b(this.h.size(), t00Var);
    }

    public final void d(g90 g90Var) {
        synchronized (this.k) {
            this.k.add(g90Var);
        }
    }

    public final synchronized void e() {
        synchronized (this.i) {
            try {
                if (this.g != null && !this.i.isEmpty()) {
                    int i = 0;
                    if (this.h.isEmpty()) {
                        ArrayList arrayList = this.i;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            this.g.B((g90) obj);
                        }
                    } else {
                        t00 t00Var = (t00) this.h.get(r1.size() - 1);
                        ArrayList arrayList2 = this.i;
                        int size2 = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            t00Var.B((g90) obj2);
                        }
                    }
                    ArrayList arrayList3 = this.i;
                    int size3 = arrayList3.size();
                    while (i < size3) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        d((g90) obj3);
                    }
                    this.i.clear();
                }
            } finally {
            }
        }
    }

    public final int f() {
        return this.d % 2 == 1 ? this.b : this.c;
    }

    public final int g() {
        return this.d % 2 == 1 ? this.c : this.b;
    }

    public final void h(GL10 gl10) {
        if (gl10 != null) {
            GLES20.glClearColor(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.n, this.o, 1.0f);
            GLES20.glClear(16384);
        }
        if (this.a) {
            t00 t00Var = this.g;
            if (t00Var != null) {
                t00Var.i();
                t00 t00Var2 = this.g;
                if (t00Var2 != null) {
                    int i = t00Var2.B;
                    int i2 = t00Var2.C;
                    if (i > 0 && i2 > 0 && (i != this.e || i2 != this.f)) {
                        n();
                    }
                }
            }
            if (this.k.isEmpty()) {
                return;
            }
            synchronized (this.k) {
                try {
                    int size = this.k.size();
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList = this.k;
                        if (i3 < size) {
                            g90 g90Var = (g90) arrayList.get(i3);
                            if (g90Var != null) {
                                g90Var.d();
                            }
                            i3++;
                        } else {
                            arrayList.clear();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void i(int i, int i2) {
        this.b = i;
        this.c = i2;
        n();
        synchronized (this.l) {
            try {
                Iterator it = this.l.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.l) {
            try {
                Iterator it = this.l.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        int i;
        t00 t00Var = this.g;
        if (t00Var != null) {
            t00Var.p();
            this.g.d();
        }
        this.g = null;
        synchronized (this.h) {
            try {
                ArrayList arrayList = this.h;
                int size = arrayList.size();
                i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((t00) obj).d();
                }
                this.h.clear();
            } finally {
            }
        }
        synchronized (this.j) {
            try {
                ArrayList arrayList2 = this.j;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ((lc) obj2).d();
                }
                this.j.clear();
            } finally {
            }
        }
        synchronized (this.i) {
            try {
                ArrayList arrayList3 = this.i;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    ((g90) obj3).d();
                }
                this.i.clear();
            } finally {
            }
        }
        synchronized (this.l) {
            try {
                Iterator it = this.l.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } finally {
            }
        }
    }

    public final int[] l() {
        t00 t00Var = this.g;
        if (t00Var == null) {
            return null;
        }
        int i = t00Var.B;
        int i2 = t00Var.C;
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        return new int[]{i, i2};
    }

    public final void m(zm0 zm0Var, int i, int i2) {
        t00 t00Var = !this.h.isEmpty() ? (t00) fo.g(1, this.h) : this.g;
        lc lcVar = new lc();
        lcVar.Y = Bitmap.Config.ARGB_8888;
        lcVar.m(i, i2);
        lcVar.X = new j4(this, zm0Var, t00Var, lcVar);
        synchronized (this) {
            synchronized (this.j) {
                try {
                    if (!this.j.contains(lcVar) && this.g != null) {
                        lcVar.p();
                        if (lcVar.r % 2 == 1) {
                            lcVar.r = 0;
                        } else {
                            lcVar.r = 0;
                        }
                        t00Var.o(lcVar);
                        this.j.add(lcVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void n() {
        int[] l = l();
        if (l != null) {
            this.e = l[0];
            this.f = l[1];
        }
        synchronized (this.i) {
            try {
                ArrayList arrayList = this.i;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    g90 g90Var = (g90) obj;
                    if (!(g90Var instanceof t00)) {
                        g90Var.m(this.b, this.c);
                    } else if (l != null) {
                        g90Var.m(l[0], l[1]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
