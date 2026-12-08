package defpackage;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.owner.tapee.MainActivity;
import com.owner.tapee.TapeeApp;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m6 implements View.OnTouchListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ m6(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean _init_$lambda$1;
        bi1 bi1Var;
        boolean z;
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                _init_$lambda$1 = AndroidWebViewContainer._init_$lambda$1((AndroidWebViewContainer) obj, view, motionEvent);
                return _init_$lambda$1;
            default:
                MainActivity mainActivity = (MainActivity) obj;
                bf bfVar = mainActivity.x;
                Handler handler = mainActivity.r1;
                if ((mainActivity.b1 != null || mainActivity.c1 != null) && (!(z = (bi1Var = mainActivity.G0).c) || (z && bi1Var.e))) {
                    f20 c = j20.c(mainActivity.V0);
                    int i2 = c == null ? 1 : c.m;
                    if (i2 == 2) {
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked == 0) {
                            mainActivity.q = motionEvent.getX();
                            mainActivity.r = motionEvent.getY();
                            mainActivity.T();
                            if (MainActivity.G(mainActivity.V0) == 1) {
                                handler.postDelayed(mainActivity.c0, 300L);
                            }
                            mainActivity.w = false;
                            handler.removeCallbacks(bfVar);
                            handler.postDelayed(bfVar, 250L);
                        } else if (actionMasked == 1) {
                            mainActivity.U();
                            handler.removeCallbacks(bfVar);
                            if (mainActivity.w) {
                                mainActivity.w = false;
                                j20.j(mainActivity.V0, mainActivity.b1, mainActivity.c1, mainActivity.d1);
                            } else {
                                mainActivity.F();
                                mainActivity.w0.m();
                                mainActivity.Q(motionEvent.getX(), motionEvent.getY(), view.getWidth(), view.getHeight());
                            }
                        } else if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                mainActivity.U();
                                handler.removeCallbacks(bfVar);
                                if (mainActivity.w) {
                                    mainActivity.w = false;
                                    j20.j(mainActivity.V0, mainActivity.b1, mainActivity.c1, mainActivity.d1);
                                }
                            }
                        } else if (!mainActivity.w && Math.hypot(motionEvent.getX() - mainActivity.q, motionEvent.getY() - mainActivity.r) > mainActivity.t) {
                            mainActivity.q0();
                        }
                        mainActivity.b0();
                    } else {
                        boolean z2 = i2 == 1;
                        if (mainActivity.z1 && motionEvent.getActionMasked() == 0) {
                            float width = view.getWidth();
                            if (width <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                mainActivity.u = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                mainActivity.v = 1.0f;
                            } else {
                                View view2 = mainActivity.t0;
                                float scaleX = view2 != null ? view2.getScaleX() : 1.0f;
                                if (scaleX <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    scaleX = 1.0f;
                                }
                                int[] iArr = new int[2];
                                view.getLocationOnScreen(iArr);
                                float f = width * scaleX;
                                float f2 = iArr[0] + f;
                                View decorView = mainActivity.getWindow().getDecorView();
                                decorView.getLocationOnScreen(iArr);
                                float width2 = decorView.getWidth() + iArr[0];
                                DisplayMetrics displayMetrics = mainActivity.getResources().getDisplayMetrics();
                                float f3 = (displayMetrics.xdpi + displayMetrics.ydpi) * 0.5f;
                                float f4 = displayMetrics.densityDpi;
                                if (f3 < 0.6f * f4 || f3 > 1.6f * f4) {
                                    f3 = f4;
                                }
                                float max = Math.max(Math.min(Math.max((f3 * 2.7559056f) - Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width2 - f2), displayMetrics.density * 120.0f), f) / scaleX, 1.0f);
                                mainActivity.v = max;
                                mainActivity.u = width - max;
                            }
                        }
                        float height = mainActivity.z1 ? mainActivity.v : view.getHeight();
                        float x = mainActivity.z1 ? motionEvent.getX() - mainActivity.u : motionEvent.getY();
                        int actionMasked2 = motionEvent.getActionMasked();
                        if (actionMasked2 == 0) {
                            mainActivity.q = motionEvent.getX();
                            mainActivity.r = motionEvent.getY();
                            mainActivity.s = false;
                            mainActivity.Y = mainActivity.f1;
                            mainActivity.T();
                        } else if (actionMasked2 != 1) {
                            if (actionMasked2 == 2) {
                                if (!mainActivity.s) {
                                    if (Math.hypot(motionEvent.getX() - mainActivity.q, motionEvent.getY() - mainActivity.r) > mainActivity.t) {
                                        mainActivity.s = true;
                                    }
                                }
                                if (mainActivity.s && z2) {
                                    int w = MainActivity.w(x, height);
                                    ValueAnimator valueAnimator = mainActivity.j1;
                                    if (valueAnimator != null) {
                                        mainActivity.j1 = null;
                                        valueAnimator.cancel();
                                    }
                                    mainActivity.f1 = w;
                                    mainActivity.k();
                                    mainActivity.b0();
                                    int i3 = mainActivity.Y;
                                    if (w - i3 >= 45 || (w >= 85 && w > i3)) {
                                        if (mainActivity.M()) {
                                            if (!mainActivity.V) {
                                                mainActivity.V = true;
                                                if (!TapeeApp.v.F(mainActivity.V0)) {
                                                    TapeeApp.v.I(mainActivity.V0);
                                                }
                                                mainActivity.H(view);
                                            }
                                        } else if (!TapeeApp.v.F(mainActivity.V0)) {
                                            TapeeApp.v.I(mainActivity.V0);
                                            mainActivity.H(view);
                                            mainActivity.q();
                                        }
                                    }
                                }
                            } else if (actionMasked2 == 3 && !mainActivity.A()) {
                                mainActivity.U();
                                mainActivity.s = false;
                            }
                        } else if (!mainActivity.A()) {
                            mainActivity.U();
                            if (!mainActivity.s) {
                                mainActivity.F();
                                mainActivity.w0.m();
                                mainActivity.Q(motionEvent.getX(), motionEvent.getY(), view.getWidth(), view.getHeight());
                            } else if (z2) {
                                int w2 = MainActivity.w(x, height);
                                ValueAnimator valueAnimator2 = mainActivity.j1;
                                if (valueAnimator2 != null) {
                                    mainActivity.j1 = null;
                                    valueAnimator2.cancel();
                                }
                                mainActivity.f1 = w2;
                                mainActivity.k();
                                mainActivity.b0();
                                Bundle bundle = new Bundle();
                                bundle.putInt("amount", w2);
                                TapeeApp.u.b(bundle, "amount");
                            }
                        }
                    }
                }
                return true;
        }
    }
}
