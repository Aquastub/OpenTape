package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ii1 extends FrameLayout {
    public final View A;
    public final TextView B;
    public boolean C;
    public boolean D;
    public long E;
    public final Bitmap F;
    public final RectF G;
    public final Paint H;
    public final Paint I;
    public final Paint J;
    public View K;
    public float L;
    public ViewOutlineProvider M;
    public final yf N;
    public final boolean O;
    public hi1 P;
    public boolean Q;
    public View R;
    public int S;
    public int T;
    public final float p;
    public final gi1 q;
    public final RectF r;
    public final ei1 s;
    public final RectF t;
    public final ViewGroup u;
    public final View v;
    public final View w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    /* JADX WARN: Type inference failed for: r0v1, types: [ei1] */
    public ii1(MainActivity mainActivity, ViewGroup viewGroup) {
        super(mainActivity);
        ViewGroup.LayoutParams layoutParams;
        this.r = new RectF();
        this.s = new ViewTreeObserver.OnPreDrawListener() { // from class: ei1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                ii1 ii1Var = ii1.this;
                RectF rectF = ii1Var.r;
                View view = ii1Var.R;
                if (view == null) {
                    view = ii1Var.K;
                }
                if (view == null || !view.isAttachedToWindow()) {
                    return true;
                }
                ii1Var.b(view, rectF);
                if (rectF.equals(ii1Var.t)) {
                    return true;
                }
                ii1Var.requestLayout();
                return true;
            }
        };
        this.t = new RectF();
        this.G = new RectF();
        this.H = new Paint(3);
        Paint paint = new Paint(1);
        this.I = paint;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.N = new yf(this, 4);
        this.S = 1;
        this.T = 1;
        float f = mainActivity.getResources().getDisplayMetrics().density;
        this.p = f;
        this.u = viewGroup;
        setClickable(true);
        final int i = 0;
        setClipChildren(false);
        View inflate = LayoutInflater.from(mainActivity).inflate(R.layout.view_tutorial_bubble, (ViewGroup) this, false);
        this.w = inflate;
        gi1 gi1Var = new gi1(14.0f * f, 9.0f * f, 16.0f * f, 10.0f * f);
        this.q = gi1Var;
        inflate.setBackground(gi1Var);
        this.x = (TextView) inflate.findViewById(R.id.tutorial_title);
        this.y = (TextView) inflate.findViewById(R.id.tutorial_text);
        this.z = (TextView) inflate.findViewById(R.id.tutorial_counter);
        inflate.findViewById(R.id.tutorial_skip).setOnClickListener(new View.OnClickListener(this) { // from class: fi1
            public final /* synthetic */ ii1 q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                ii1 ii1Var = this.q;
                switch (i2) {
                    case 0:
                        hi1 hi1Var = ii1Var.P;
                        if (hi1Var != null) {
                            ((bi1) ((u70) hi1Var).q).f();
                            break;
                        }
                        break;
                    default:
                        hi1 hi1Var2 = ii1Var.P;
                        if (hi1Var2 != null) {
                            ((bi1) ((u70) hi1Var2).q).f();
                            break;
                        }
                        break;
                }
            }
        });
        inflate.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        addView(inflate);
        View inflate2 = LayoutInflater.from(mainActivity).inflate(R.layout.view_tutorial_caption, (ViewGroup) this, false);
        this.A = inflate2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-535818222);
        gradientDrawable.setCornerRadius(18.0f * f);
        gradientDrawable.setStroke(Math.max(1, Math.round(f)), 704643071);
        inflate2.setBackground(gradientDrawable);
        this.B = (TextView) inflate2.findViewById(R.id.tutorial_caption_text);
        View findViewById = inflate2.findViewById(R.id.tutorial_caption_skip);
        final boolean z = true ? 1 : 0;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: fi1
            public final /* synthetic */ ii1 q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = z;
                ii1 ii1Var = this.q;
                switch (i2) {
                    case 0:
                        hi1 hi1Var = ii1Var.P;
                        if (hi1Var != null) {
                            ((bi1) ((u70) hi1Var).q).f();
                            break;
                        }
                        break;
                    default:
                        hi1 hi1Var2 = ii1Var.P;
                        if (hi1Var2 != null) {
                            ((bi1) ((u70) hi1Var2).q).f();
                            break;
                        }
                        break;
                }
            }
        });
        inflate2.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        inflate2.setVisibility(8);
        addView(inflate2);
        this.F = BitmapFactory.decodeResource(mainActivity.getResources(), R.drawable.amount_hand);
        paint.setColor(-13669377);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint2.setStrokeWidth(1.5f * f);
        setWillNotDraw(false);
        boolean z2 = Settings.Global.getFloat(mainActivity.getContentResolver(), "animator_duration_scale", 1.0f) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.O = z2;
        View view = new View(mainActivity);
        this.v = view;
        view.setBackgroundColor(mainActivity.getColor(R.color.tutorial_overlay));
        view.setElevation(f * 45.0f);
        view.setOutlineProvider(null);
        view.setImportantForAccessibility(2);
        view.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (viewGroup instanceof ConstraintLayout) {
            dm dmVar = new dm(0, 0);
            dmVar.i = 0;
            dmVar.l = 0;
            dmVar.t = 0;
            dmVar.v = 0;
            layoutParams = dmVar;
        } else {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        viewGroup.addView(view, layoutParams);
        if (z2) {
            view.animate().alpha(1.0f).setDuration(200L).start();
        } else {
            view.setAlpha(1.0f);
        }
    }

    public static float a(float f, float f2, float f3) {
        return f3 < f2 ? f2 : Math.max(f2, Math.min(f3, f));
    }

    public static float c(float f) {
        return f < 0.5f ? 4.0f * f * f * f : 1.0f - (((float) Math.pow((f * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
    }

    public final void b(View view, RectF rectF) {
        getLocationInWindow(new int[2]);
        int[] iArr = new int[2];
        Object parent = view.getParent();
        if (parent instanceof View) {
            ((View) parent).getLocationInWindow(iArr);
        }
        RectF rectF2 = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, view.getWidth(), view.getHeight());
        view.getMatrix().mapRect(rectF2);
        rectF2.offset((view.getLeft() + iArr[0]) - r1[0], (view.getTop() + iArr[1]) - r1[1]);
        float f = this.p * 2.0f;
        rectF.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
    }

    public final void d() {
        View view = this.K;
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.N);
        this.K.setTranslationZ(this.L);
        this.K.setOutlineProvider(this.M);
        this.K = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        float f;
        super.dispatchDraw(canvas);
        if (!this.D || (bitmap = this.F) == null) {
            return;
        }
        RectF rectF = this.t;
        if (rectF.isEmpty()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        boolean z = this.O;
        long j = z ? (uptimeMillis - this.E) % 1500 : 520L;
        float a = z ? a((uptimeMillis - this.E) / 220.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) : 1.0f;
        float c = (1.0f - c(a((j - 650) / 250.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f))) * c(a((j - 250) / 220.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        boolean z2 = centerY > ((float) getHeight()) / 2.0f;
        float f2 = centerX > ((float) getWidth()) / 2.0f ? -5.0f : 5.0f;
        float f3 = z2 ? f2 - 90.0f : 90.0f - f2;
        double radians = Math.toRadians(f3);
        float f4 = 1.0f - c;
        float cos = ((float) Math.cos(radians)) * 14.0f;
        float f5 = this.p;
        float f6 = cos * f5 * f4;
        float sin = ((float) Math.sin(radians)) * 14.0f * f5 * f4;
        if (c > 0.01f) {
            int round = Math.round(c * 255.0f * a);
            f = a;
            Paint paint = this.I;
            paint.setAlpha(round);
            canvas.drawCircle(centerX, centerY, ((c * 0.4f) + 0.6f) * f5 * 11.0f, paint);
        } else {
            f = a;
        }
        float a2 = a((j - 430) / 470.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        if (a2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && a2 < 1.0f) {
            float f7 = 1.0f - a2;
            int round2 = Math.round(114.75f * f7 * f7 * f);
            Paint paint2 = this.J;
            paint2.setAlpha(round2);
            canvas.drawCircle(centerX, centerY, (((1.0f - ((f7 * f7) * f7)) * 1.6f) + 1.0f) * 11.0f * f5, paint2);
        }
        float f8 = (f4 * 0.12f) + 0.95f;
        float f9 = f5 * 84.0f;
        float width = (bitmap.getWidth() * f9) / bitmap.getHeight();
        canvas.save();
        canvas.translate(centerX + f6, centerY + sin);
        canvas.rotate(f3 - 56.0f);
        canvas.scale(f8, f8);
        RectF rectF2 = this.G;
        rectF2.set((-0.2f) * width, (-0.18f) * f9, width * 0.8f, f9 * 0.82f);
        int round3 = Math.round(f * 255.0f);
        Paint paint3 = this.H;
        paint3.setAlpha(round3);
        canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint3);
        canvas.restore();
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.R != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            View view = this.C ? this.A : this.w;
            if ((x < view.getLeft() || x >= view.getRight() || y < view.getTop() || y >= view.getBottom()) && this.t.contains(x, y)) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(View view) {
        view.animate().cancel();
        view.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        view.setScaleX(0.92f);
        view.setScaleY(0.92f);
        requestLayout();
        post(new di1(0, this, view));
        invalidate();
    }

    public final void f(View view) {
        this.K = view;
        this.L = view.getTranslationZ();
        this.M = view.getOutlineProvider();
        view.setOutlineProvider(null);
        view.setTranslationZ((this.p * 50.0f) - view.getElevation());
        view.addOnLayoutChangeListener(this.N);
    }

    public final void g(View view, int i, String str, String str2, String str3) {
        d();
        f(view);
        this.S = i;
        this.C = false;
        View view2 = this.A;
        view2.animate().cancel();
        view2.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        view2.setVisibility(8);
        View view3 = this.w;
        view3.setVisibility(0);
        this.x.setText(str);
        this.y.setText(str2);
        this.z.setText(str3);
        view3.setContentDescription(((Object) str) + ". " + ((Object) str2) + ". " + ((Object) str3));
        e(view3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.s);
        this.w.animate().cancel();
        this.A.animate().cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float[] fArr;
        int i5;
        float centerY;
        float f3;
        float f4;
        View view = this.R;
        if (view == null) {
            view = this.K;
        }
        RectF rectF = this.t;
        if (view != null && view.isAttachedToWindow()) {
            b(view, rectF);
        }
        boolean z2 = this.C;
        float f5 = this.p;
        if (z2) {
            View view2 = this.A;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = view2.getMeasuredHeight();
            float f6 = f5 * 12.0f;
            int round = Math.round(a(rectF.left + f6, f6, ((i3 - i) - f6) - measuredWidth));
            int round2 = Math.round(a(rectF.top + f6, f6, ((i4 - i2) - f6) - measuredHeight));
            view2.layout(round, round2, measuredWidth + round, measuredHeight + round2);
            view2.setPivotX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            view2.setPivotY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            return;
        }
        View view3 = this.w;
        int measuredWidth2 = view3.getMeasuredWidth();
        int measuredHeight2 = view3.getMeasuredHeight();
        int i6 = i3 - i;
        int i7 = i4 - i2;
        float f7 = (9.0f * f5) + (10.0f * f5);
        float f8 = f5 * 12.0f;
        float centerX = rectF.centerX();
        float centerY2 = rectF.centerY();
        int i8 = this.S;
        if (i8 == 4) {
            this.T = 4;
            fArr = new float[]{a(rectF.left + f8, f8, (i6 - f8) - measuredWidth2), a(rectF.top + f8, f8, (i7 - f8) - measuredHeight2)};
            i5 = 1;
        } else {
            if (i8 == 1 && (rectF.top - f7) - measuredHeight2 < f8) {
                i8 = (rectF.left - f7) - ((float) measuredWidth2) >= f8 ? 2 : 3;
            }
            if (i8 == 2 && (rectF.left - f7) - measuredWidth2 < f8) {
                i8 = 3;
            }
            if (i8 == 3) {
                float f9 = measuredWidth2;
                if (rectF.right + f7 + f9 > i6 - f8) {
                    i8 = (rectF.left - f7) - f9 >= f8 ? 2 : 1;
                }
            }
            this.T = i8;
            int A = fo.A(i8);
            if (A == 1) {
                f = (rectF.left - f7) - measuredWidth2;
            } else if (A != 2) {
                f = centerX - (measuredWidth2 / 2.0f);
                f2 = (rectF.top - f7) - measuredHeight2;
                i5 = 1;
                fArr = new float[]{a(f, f8, (i6 - f8) - measuredWidth2), a(f2, f8, (i7 - f8) - measuredHeight2)};
            } else {
                f = rectF.right + f7;
            }
            f2 = centerY2 - (measuredHeight2 / 2.0f);
            i5 = 1;
            fArr = new float[]{a(f, f8, (i6 - f8) - measuredWidth2), a(f2, f8, (i7 - f8) - measuredHeight2)};
        }
        int round3 = Math.round(fArr[0]);
        int round4 = Math.round(fArr[i5]);
        view3.layout(round3, round4, round3 + measuredWidth2, round4 + measuredHeight2);
        if (this.T == i5) {
            centerY = rectF.centerX();
            f3 = round3;
        } else {
            centerY = rectF.centerY();
            f3 = round4;
        }
        float f10 = centerY - f3;
        int i9 = this.T;
        gi1 gi1Var = this.q;
        gi1Var.g = i9;
        gi1Var.h = f10;
        gi1Var.invalidateSelf();
        int i10 = this.T;
        if (i10 == 4) {
            view3.setPivotX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            view3.setPivotY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            return;
        }
        if (i10 == 1) {
            f4 = a(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, measuredWidth2);
        } else {
            if (i10 != 2) {
                measuredWidth2 = 0;
            }
            f4 = measuredWidth2;
        }
        view3.setPivotX(f4);
        view3.setPivotY(this.T == 1 ? measuredHeight2 : a(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, measuredHeight2));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f = this.p;
        int min = (int) Math.min(300.0f * f, size - ((f * 12.0f) * 2.0f));
        this.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, min), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        if (this.C && (view = this.R) != null && view.isAttachedToWindow()) {
            View view2 = this.R;
            RectF rectF = this.t;
            b(view2, rectF);
            min = (int) Math.min(min, (rectF.width() / 2.0f) - (f * 12.0f));
        }
        this.A.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, min), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hi1 hi1Var;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q = true;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked != 3) {
                return true;
            }
            this.Q = false;
            return true;
        }
        if (this.Q && (hi1Var = this.P) != null && this.R == null) {
            bi1 bi1Var = (bi1) ((u70) hi1Var).q;
            MainActivity mainActivity = bi1Var.a;
            if (bi1Var.c && !bi1Var.e && !bi1Var.f && !bi1Var.g && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                bi1Var.e(bi1Var.d + 1);
            }
        }
        this.Q = false;
        return true;
    }

    public void setListener(hi1 hi1Var) {
        this.P = hi1Var;
    }
}
