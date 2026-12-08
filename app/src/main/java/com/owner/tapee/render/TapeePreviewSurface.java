package com.owner.tapee.render;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import defpackage.g90;
import defpackage.h21;
import defpackage.m30;
import defpackage.n30;
import defpackage.r90;
import defpackage.t00;
import defpackage.w31;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* JADX INFO: loaded from: classes.dex */
public class TapeePreviewSurface extends r90 {
    public final h21 B;
    public final n30 C;

    public TapeePreviewSurface(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setEGLContextClientVersion(2);
        getHolder().setFormat(-1);
        n30 n30Var = new n30();
        n30Var.a = 1.0f;
        n30Var.e = m30.p;
        this.C = n30Var;
        h21 h21Var = new h21();
        this.B = h21Var;
        setRenderer(h21Var);
        setRenderMode(0);
    }

    public final void d(t00 t00Var) {
        if (t00Var != null) {
            h21 h21Var = this.B;
            synchronized (h21Var) {
                t00 t00Var2 = h21Var.g;
                if (t00Var2 != t00Var) {
                    int i = 0;
                    h21Var.e = 0;
                    h21Var.f = 0;
                    if (t00Var2 != null) {
                        synchronized (t00Var2.N) {
                            try {
                                ArrayList arrayList = h21Var.g.N;
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    t00Var.o((g90) obj);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        h21Var.g.p();
                        h21Var.d(h21Var.g);
                        h21Var.g = t00Var;
                    } else {
                        h21Var.g = t00Var;
                        synchronized (h21Var.i) {
                            try {
                                ArrayList arrayList2 = h21Var.i;
                                int size2 = arrayList2.size();
                                while (i < size2) {
                                    Object obj2 = arrayList2.get(i);
                                    i++;
                                    h21Var.g.o((g90) obj2);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean e(float f) {
        n30 n30Var = this.C;
        n30Var.getClass();
        if (f <= 0.0d) {
            w31.o();
            return false;
        }
        if (n30Var.a == f) {
            return false;
        }
        n30Var.a = f;
        return n30Var.a(0, 0);
    }

    public final void f(int i) {
        n30 n30Var = this.C;
        if (n30Var.b != i * 90) {
            while (i < 0) {
                i += 4;
            }
            n30Var.b = i * 90;
            n30Var.a(0, 0);
        }
        h21 h21Var = this.B;
        if (h21Var != null) {
            int i2 = this.C.b / 90;
            h21Var.d = i2;
            synchronized (h21Var.i) {
                try {
                    ArrayList arrayList = h21Var.i;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        g90 g90Var = (g90) obj;
                        if (g90Var.r % 2 == 1) {
                            g90Var.r = 0;
                        } else {
                            g90Var.r = 0;
                        }
                        g90Var.n(i2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public float getAspectRatio() {
        return this.C.a;
    }

    public int getPreviewHeight() {
        return this.C.d;
    }

    public int getPreviewWidth() {
        return this.C.c;
    }

    public h21 getRenderPipeline() {
        return this.B;
    }

    public int getRotation90Degrees() {
        return this.C.b / 90;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        n30 n30Var = this.C;
        n30Var.a(size, size2);
        int i3 = n30Var.c;
        int i4 = n30Var.d;
        h21 h21Var = this.B;
        if (h21Var != null && i3 > 0 && i4 > 0) {
            h21Var.b = i3;
            h21Var.c = i4;
            h21Var.n();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    public void setScaleType(m30 m30Var) {
        this.C.e = m30Var;
    }
}
