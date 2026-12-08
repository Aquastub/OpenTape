package defpackage;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class pm0 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;

    public pm0(int i) {
        this.a = 0;
        this.b = i;
        if (i <= 0) {
            t0.k("maxSize <= 0");
            throw null;
        }
        this.f = new uh0(1);
        this.g = new po(19);
    }

    public void a() {
        View view = (View) fo.g(1, (ArrayList) this.f);
        pa1 pa1Var = (pa1) view.getLayoutParams();
        this.c = ((StaggeredGridLayoutManager) this.g).r.b(view);
        pa1Var.getClass();
    }

    public void b() {
        ((ArrayList) this.f).clear();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public Object c(Object obj) {
        obj.getClass();
        return null;
    }

    public int d() {
        return ((StaggeredGridLayoutManager) this.g).w ? f(r1.size() - 1, -1) : f(0, ((ArrayList) this.f).size());
    }

    public int e() {
        return ((StaggeredGridLayoutManager) this.g).w ? f(0, ((ArrayList) this.f).size()) : f(r1.size() - 1, -1);
    }

    public int f(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        int k = staggeredGridLayoutManager.r.k();
        int g = staggeredGridLayoutManager.r.g();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) ((ArrayList) this.f).get(i);
            int e = staggeredGridLayoutManager.r.e(view);
            int b = staggeredGridLayoutManager.r.b(view);
            boolean z = e <= g;
            boolean z2 = b >= k;
            if (z && z2 && (e < k || b > g)) {
                return e.G(view);
            }
            i += i3;
        }
        return -1;
    }

    public Object g(Object obj) {
        Object put;
        obj.getClass();
        synchronized (((po) this.g)) {
            uh0 uh0Var = (uh0) this.f;
            uh0Var.getClass();
            Object obj2 = uh0Var.a.get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            Object c = c(obj);
            if (c == null) {
                return null;
            }
            synchronized (((po) this.g)) {
                uh0 uh0Var2 = (uh0) this.f;
                uh0Var2.getClass();
                put = uh0Var2.a.put(obj, c);
                if (put != null) {
                    uh0 uh0Var3 = (uh0) this.f;
                    uh0Var3.getClass();
                    uh0Var3.a.put(obj, put);
                } else {
                    this.c++;
                }
            }
            if (put != null) {
                return put;
            }
            l(this.b);
            return c;
        }
    }

    public int h(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (((ArrayList) this.f).size() == 0) {
            return i;
        }
        a();
        return this.c;
    }

    public View i(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        ArrayList arrayList = (ArrayList) this.f;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.w && e.G(view2) >= i) || ((!staggeredGridLayoutManager.w && e.G(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            View view3 = (View) arrayList.get(i3);
            if ((staggeredGridLayoutManager.w && e.G(view3) <= i) || ((!staggeredGridLayoutManager.w && e.G(view3) >= i) || !view3.hasFocusable())) {
                break;
            }
            i3++;
            view = view3;
        }
        return view;
    }

    public int j(int i) {
        ArrayList arrayList = (ArrayList) this.f;
        int i2 = this.b;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (arrayList.size() == 0) {
            return i;
        }
        View view = (View) arrayList.get(0);
        pa1 pa1Var = (pa1) view.getLayoutParams();
        this.b = ((StaggeredGridLayoutManager) this.g).r.e(view);
        pa1Var.getClass();
        return this.b;
    }

    public Object k(Object obj, Object obj2) {
        Object put;
        obj.getClass();
        obj2.getClass();
        synchronized (((po) this.g)) {
            this.c++;
            uh0 uh0Var = (uh0) this.f;
            uh0Var.getClass();
            put = uh0Var.a.put(obj, obj2);
            if (put != null) {
                this.c--;
            }
        }
        l(this.b);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006f, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l(int r5) {
        /*
            r4 = this;
        L0:
            java.lang.Object r0 = r4.g
            po r0 = (defpackage.po) r0
            monitor-enter(r0)
            int r1 = r4.c     // Catch: java.lang.Throwable -> L1a
            if (r1 < 0) goto L68
            java.lang.Object r1 = r4.f     // Catch: java.lang.Throwable -> L1a
            uh0 r1 = (defpackage.uh0) r1     // Catch: java.lang.Throwable -> L1a
            java.util.LinkedHashMap r1 = r1.a     // Catch: java.lang.Throwable -> L1a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L1c
            int r1 = r4.c     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L68
            goto L1c
        L1a:
            r4 = move-exception
            goto L70
        L1c:
            int r1 = r4.c     // Catch: java.lang.Throwable -> L1a
            if (r1 <= r5) goto L66
            java.lang.Object r1 = r4.f     // Catch: java.lang.Throwable -> L1a
            uh0 r1 = (defpackage.uh0) r1     // Catch: java.lang.Throwable -> L1a
            java.util.LinkedHashMap r1 = r1.a     // Catch: java.lang.Throwable -> L1a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L2d
            goto L66
        L2d:
            java.lang.Object r1 = r4.f     // Catch: java.lang.Throwable -> L1a
            uh0 r1 = (defpackage.uh0) r1     // Catch: java.lang.Throwable -> L1a
            java.util.LinkedHashMap r1 = r1.a     // Catch: java.lang.Throwable -> L1a
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L1a
            r1.getClass()     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r1 = defpackage.fj.H0(r1)     // Catch: java.lang.Throwable -> L1a
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L44
            monitor-exit(r0)
            return
        L44:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r3 = r4.f     // Catch: java.lang.Throwable -> L1a
            uh0 r3 = (defpackage.uh0) r3     // Catch: java.lang.Throwable -> L1a
            r3.getClass()     // Catch: java.lang.Throwable -> L1a
            r2.getClass()     // Catch: java.lang.Throwable -> L1a
            java.util.LinkedHashMap r3 = r3.a     // Catch: java.lang.Throwable -> L1a
            r3.remove(r2)     // Catch: java.lang.Throwable -> L1a
            int r2 = r4.c     // Catch: java.lang.Throwable -> L1a
            r1.getClass()     // Catch: java.lang.Throwable -> L1a
            int r2 = r2 + (-1)
            r4.c = r2     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            goto L0
        L66:
            monitor-exit(r0)
            return
        L68:
            java.lang.String r4 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L1a
            throw r5     // Catch: java.lang.Throwable -> L1a
        L70:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm0.l(int):void");
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 0:
                synchronized (((po) this.g)) {
                    try {
                        int i = this.d;
                        int i2 = this.e + i;
                        str = "LruCache[maxSize=" + this.b + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public pm0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.a = 1;
        this.g = staggeredGridLayoutManager;
        this.f = new ArrayList();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
        this.e = i;
    }
}
