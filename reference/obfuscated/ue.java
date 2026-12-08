package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.owner.tapee.Premium.ProCtaButton;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;

    public /* synthetic */ ue(int i, int i2, Object obj) {
        this.p = i2;
        this.r = obj;
        this.q = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final int i;
        final int i2;
        int i3 = this.p;
        int i4 = this.q;
        Object obj = this.r;
        switch (i3) {
            case 0:
                af afVar = (af) obj;
                if (afVar.i0 != i4) {
                    afVar.i0 = i4;
                    afVar.R();
                    afVar.H();
                    afVar.F();
                    if (afVar.F) {
                        afVar.u();
                        afVar.F = false;
                        break;
                    }
                }
                break;
            case 1:
                final wm0 wm0Var = (wm0) obj;
                h21 h21Var = wm0Var.a.o1;
                Bitmap bitmap = null;
                t00 t00Var = h21Var != null ? h21Var.g : null;
                if (t00Var == null || t00Var.B <= 0 || t00Var.C <= 0 || t00Var.K <= 0) {
                    i = 0;
                    i2 = 0;
                } else {
                    bitmap = t00Var.z();
                    int i5 = t00Var.B;
                    i2 = t00Var.C;
                    i = i5;
                }
                final Bitmap bitmap2 = bitmap;
                Handler handler = wm0Var.c;
                final int i6 = this.q;
                handler.post(new Runnable() { // from class: vm0
                    @Override // java.lang.Runnable
                    public final void run() {
                        wm0 wm0Var2 = wm0.this;
                        int i7 = i6;
                        Bitmap bitmap3 = bitmap2;
                        int i8 = i;
                        int i9 = i2;
                        wm0Var2.h = false;
                        if (i7 != wm0Var2.j) {
                            if (bitmap3 != null) {
                                bitmap3.recycle();
                            }
                            if (wm0Var2.g && wm0Var2.f == null) {
                                wm0Var2.d();
                                return;
                            }
                            return;
                        }
                        if (!wm0Var2.g) {
                            if (bitmap3 != null) {
                                bitmap3.recycle();
                                return;
                            }
                            return;
                        }
                        if (bitmap3 == null || i8 <= 0 || i9 <= 0) {
                            wm0Var2.c.postDelayed(wm0Var2.k, 150L);
                            return;
                        }
                        int width = bitmap3.getWidth();
                        int height = bitmap3.getHeight();
                        float min = Math.min(i8, i9);
                        float f = width;
                        float f2 = (min * f) / i8;
                        float f3 = height;
                        float f4 = (min * f3) / i9;
                        int round = Math.round((f - f2) / 2.0f);
                        int round2 = Math.round((f3 - f4) / 2.0f);
                        Rect rect = new Rect(round, round2, Math.round(round + f2), Math.round(round2 + f4));
                        Bitmap createBitmap = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
                        new Canvas(createBitmap).drawBitmap(bitmap3, rect, new Rect(0, 0, 192, 192), new Paint(2));
                        wm0Var2.f = createBitmap;
                        bitmap3.recycle();
                        wm0Var2.d.clear();
                        wm0Var2.b();
                    }
                });
                break;
            case 2:
                ((ProCtaButton) obj).p.setPadding(i4, 0, i4, 0);
                break;
            case 3:
                ((zu0) obj).Z(i4);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.E.get();
                if (view != null) {
                    sideSheetBehavior.A(view, i4, false);
                    break;
                }
                break;
        }
    }
}
