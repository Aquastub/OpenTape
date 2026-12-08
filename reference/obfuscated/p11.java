package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.facebook.ads.AdError;
import com.google.protobuf.DescriptorProtos;
import java.util.Arrays;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class p11 implements Runnable {
    public int p;
    public int q;
    public OverScroller r;
    public Interpolator s;
    public boolean t;
    public boolean u;
    public final /* synthetic */ RecyclerView v;

    public p11(RecyclerView recyclerView) {
        this.v = recyclerView;
        r01 r01Var = RecyclerView.X0;
        this.s = r01Var;
        this.t = false;
        this.u = false;
        this.r = new OverScroller(recyclerView.getContext(), r01Var);
    }

    public final void a(int i, int i2) {
        RecyclerView recyclerView = this.v;
        recyclerView.setScrollState(2);
        this.q = 0;
        this.p = 0;
        Interpolator interpolator = this.s;
        r01 r01Var = RecyclerView.X0;
        if (interpolator != r01Var) {
            this.s = r01Var;
            this.r = new OverScroller(recyclerView.getContext(), r01Var);
        }
        this.r.fling(0, 0, i, i2, Integer.MIN_VALUE, DescriptorProtos.Edition.EDITION_MAX_VALUE, Integer.MIN_VALUE, DescriptorProtos.Edition.EDITION_MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.t) {
            this.u = true;
            return;
        }
        RecyclerView recyclerView = this.v;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = pm1.a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i, int i2, int i3, Interpolator interpolator) {
        RecyclerView recyclerView = this.v;
        if (i3 == Integer.MIN_VALUE) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                abs = abs2;
            }
            i3 = Math.min((int) (((abs / width) + 1.0f) * 300.0f), AdError.SERVER_ERROR_CODE);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.X0;
        }
        if (this.s != interpolator) {
            this.s = interpolator;
            this.r = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.q = 0;
        this.p = 0;
        recyclerView.setScrollState(2);
        this.r.startScroll(0, 0, i, i2, i4);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.v;
        int[] iArr = recyclerView.H0;
        if (recyclerView.C == null) {
            recyclerView.removeCallbacks(this);
            this.r.abortAnimation();
            return;
        }
        this.u = false;
        this.t = true;
        recyclerView.p();
        OverScroller overScroller = this.r;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i5 = currX - this.p;
            int i6 = currY - this.q;
            this.p = currX;
            this.q = currY;
            int o = RecyclerView.o(i5, recyclerView.W, recyclerView.b0, recyclerView.getWidth());
            int o2 = RecyclerView.o(i6, recyclerView.a0, recyclerView.c0, recyclerView.getHeight());
            int[] iArr2 = recyclerView.H0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.u(o, o2, 1, iArr2, null)) {
                o -= iArr[0];
                o2 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.n(o, o2);
            }
            if (recyclerView.B != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.f0(o, o2, iArr);
                int i7 = iArr[0];
                int i8 = iArr[1];
                int i9 = o - i7;
                int i10 = o2 - i8;
                jk0 jk0Var = recyclerView.C.e;
                if (jk0Var != null && !jk0Var.d && jk0Var.e) {
                    int b = recyclerView.v0.b();
                    if (b == 0) {
                        jk0Var.i();
                    } else if (jk0Var.a >= b) {
                        jk0Var.a = b - 1;
                        jk0Var.g(i7, i8);
                    } else {
                        jk0Var.g(i7, i8);
                    }
                }
                i = i9;
                i3 = i7;
                i2 = i10;
                i4 = i8;
            } else {
                i = o;
                i2 = o2;
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.E.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.H0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.v(i3, i4, i, i2, null, 1, iArr3);
            int i11 = i - iArr[0];
            int i12 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.w(i3, i4);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i11 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i12 != 0));
            jk0 jk0Var2 = recyclerView.C.e;
            if ((jk0Var2 == null || !jk0Var2.d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i13 = i11 < 0 ? -currVelocity : i11 > 0 ? currVelocity : 0;
                    if (i12 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i12 <= 0) {
                        currVelocity = 0;
                    }
                    if (i13 < 0) {
                        recyclerView.y();
                        if (recyclerView.W.isFinished()) {
                            recyclerView.W.onAbsorb(-i13);
                        }
                    } else if (i13 > 0) {
                        recyclerView.z();
                        if (recyclerView.b0.isFinished()) {
                            recyclerView.b0.onAbsorb(i13);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.A();
                        if (recyclerView.a0.isFinished()) {
                            recyclerView.a0.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.x();
                        if (recyclerView.c0.isFinished()) {
                            recyclerView.c0.onAbsorb(currVelocity);
                        }
                    }
                    if (i13 != 0 || currVelocity != 0) {
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.V0) {
                    yi yiVar = recyclerView.u0;
                    int[] iArr4 = (int[]) yiVar.d;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    yiVar.c = 0;
                }
            } else {
                b();
                a aVar = recyclerView.t0;
                if (aVar != null) {
                    aVar.a(recyclerView, i3, i4);
                }
            }
            if (Build.VERSION.SDK_INT >= 35) {
                w01.a(recyclerView, Math.abs(overScroller.getCurrVelocity()));
            }
        }
        jk0 jk0Var3 = recyclerView.C.e;
        if (jk0Var3 != null && jk0Var3.d) {
            jk0Var3.g(0, 0);
        }
        this.t = false;
        if (!this.u) {
            recyclerView.setScrollState(0);
            recyclerView.n0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = pm1.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
