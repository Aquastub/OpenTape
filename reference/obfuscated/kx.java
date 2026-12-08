package defpackage;

import android.os.Handler;
import android.os.Looper;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class kx {
    public boolean b;
    public boolean c;
    public String d;
    public final ArrayList a = new ArrayList();
    public final Handler e = new Handler(Looper.getMainLooper());

    public abstract float a(SurfaceFitView surfaceFitView);

    public abstract t00 b(SurfaceFitView surfaceFitView);

    public final h21 c(SurfaceFitView surfaceFitView) {
        h21 renderPipeline = surfaceFitView.getRenderPipeline();
        int i = 0;
        if (renderPipeline != null) {
            synchronized (renderPipeline) {
                try {
                    renderPipeline.d = 0;
                    renderPipeline.e = 0;
                    renderPipeline.f = 0;
                    t00 t00Var = renderPipeline.g;
                    if (t00Var != null) {
                        t00Var.p();
                        renderPipeline.d(renderPipeline.g);
                    }
                    renderPipeline.g = null;
                    synchronized (renderPipeline.h) {
                        try {
                            ArrayList arrayList = renderPipeline.h;
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                renderPipeline.d((t00) obj);
                            }
                            renderPipeline.h.clear();
                        } finally {
                        }
                    }
                    synchronized (renderPipeline.j) {
                        try {
                            ArrayList arrayList2 = renderPipeline.j;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                renderPipeline.d((lc) obj2);
                            }
                            renderPipeline.j.clear();
                        } finally {
                        }
                    }
                    synchronized (renderPipeline.i) {
                        try {
                            ArrayList arrayList3 = renderPipeline.i;
                            int size3 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                Object obj3 = arrayList3.get(i4);
                                i4++;
                                renderPipeline.d((g90) obj3);
                            }
                            renderPipeline.i.clear();
                        } finally {
                        }
                    }
                    synchronized (renderPipeline.m) {
                        Iterator it = renderPipeline.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        surfaceFitView.d(b(surfaceFitView));
        h21 renderPipeline2 = surfaceFitView.getRenderPipeline();
        boolean e = surfaceFitView.e(a(surfaceFitView));
        surfaceFitView.c();
        if (renderPipeline2 != null) {
            renderPipeline2.e();
            renderPipeline2.a(new g90());
            boolean z = this.b;
            if (z || this.c) {
                renderPipeline2.a(new o01(z, this.c, this.d));
            }
            ArrayList arrayList4 = this.a;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                renderPipeline2.c((b30) obj4);
            }
            renderPipeline2.a = true;
        }
        if (e) {
            this.e.post(new o4(surfaceFitView, 13));
        }
        return renderPipeline2;
    }
}
