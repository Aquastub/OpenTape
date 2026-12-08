package com.owner.tapee.Premium;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewOutlineProvider;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.owner.tapee.Controls.CamKey;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import defpackage.b91;
import defpackage.e31;
import defpackage.fo;
import defpackage.ki;
import defpackage.ue;
import defpackage.uh;
import defpackage.wb;
import defpackage.yf;
import defpackage.yx0;
import java.util.Random;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class ProCtaButton extends FrameLayout {
    public static final /* synthetic */ int U = 0;
    public final yx0[] A;
    public final float[] B;
    public final Path C;
    public final Paint D;
    public Bitmap E;
    public final RectF F;
    public final Paint G;
    public float H;
    public boolean I;
    public ValueAnimator J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public final TextView p;
    public final Paint q;
    public final Paint r;
    public final Path s;
    public uh t;
    public TextView u;
    public LinearLayout v;
    public final RectF w;
    public final Matrix x;
    public LinearGradient y;
    public final Random z;

    public ProCtaButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z;
        boolean z2;
        Paint paint = new Paint(1);
        this.q = paint;
        this.r = new Paint(1);
        this.s = new Path();
        this.w = new RectF();
        this.x = new Matrix();
        this.z = new Random();
        this.A = new yx0[12];
        this.B = new float[2];
        Path path = new Path();
        this.C = path;
        Paint paint2 = new Paint(1);
        this.D = paint2;
        this.F = new RectF();
        this.G = new Paint(2);
        this.H = 1.0f;
        this.I = true;
        this.L = -1L;
        this.M = -1L;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = true;
        if (getBackground() == null) {
            float f = 12.0f * context.getResources().getDisplayMetrics().density;
            int[] iArr = uh.n;
            float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 0.5f, 1.0f};
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
            shapeDrawable.setShaderFactory(new ki(iArr, fArr, 1));
            float f2 = context.getResources().getDisplayMetrics().density * 2.5f;
            z2 = false;
            int i = (int) (f2 / 2.0f);
            float f3 = f - i;
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(new float[]{f3, f3, f3, f3, f3, f3, f3, f3}, null, null));
            shapeDrawable2.setShaderFactory(new ki(iArr, fArr, 1));
            Paint paint3 = shapeDrawable2.getPaint();
            Paint.Style style = Paint.Style.STROKE;
            paint3.setStyle(style);
            paint3.setStrokeWidth(f2);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
            paint3.setAlpha(51);
            int ceil = (int) Math.ceil(0.75d);
            float f4 = f - ceil;
            ShapeDrawable shapeDrawable3 = new ShapeDrawable(new RoundRectShape(new float[]{f4, f4, f4, f4, f4, f4, f4, f4}, null, null));
            Paint paint4 = shapeDrawable3.getPaint();
            paint4.setStyle(style);
            paint4.setStrokeWidth(1.5f);
            paint4.setColor(1308622847);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable2, shapeDrawable3});
            layerDrawable.setLayerInset(0, i, i, i, i);
            layerDrawable.setLayerInset(1, ceil, ceil, ceil, ceil);
            z = true;
            setBackground(new LayerDrawable(new Drawable[]{shapeDrawable, layerDrawable}));
        } else {
            z = true;
            z2 = false;
        }
        setClickable(z);
        setFocusable(z);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, z);
        int i2 = typedValue.resourceId;
        if (i2 != 0) {
            setForeground(context.getDrawable(i2));
        }
        setWillNotDraw(z2);
        TextView textView = new TextView(context);
        this.p = textView;
        textView.setTextColor(context.getColor(com.owner.tapee.R.color.proInk));
        textView.setTextSize(2, 15.0f);
        textView.setTypeface(e31.a(context, com.owner.tapee.R.font.montserrat), 1);
        textView.setAllCaps(true);
        textView.setLetterSpacing(0.05f);
        textView.setGravity(17);
        int d = d(13);
        textView.setPadding(d(8), d, d(8), d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        addView(textView, layoutParams);
        paint.setStyle(Paint.Style.FILL);
        TwinkleStar.b(path);
        paint2.setShader(new RadialGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, new int[]{1728053247, 16777215}, (float[]) null, Shader.TileMode.CLAMP));
    }

    public static float e(float f) {
        return (float) ((1.0d - Math.cos(f * 3.141592653589793d)) / 2.0d);
    }

    public static int[] g(Activity activity, float f) {
        float f2 = activity.getResources().getDisplayMetrics().density;
        return new int[]{Math.round(240.0f * f * f2), Math.round(f * 58.0f * f2)};
    }

    public static float k(float f, float f2) {
        float e;
        if (f < 0.4f) {
            float f3 = 1.0f - (f / 0.4f);
            e = ((1.0f - (f3 * f3)) * (-0.060000002f)) + 1.0f;
        } else {
            e = (e((f - 0.4f) / 0.6f) * 0.060000002f) + 0.94f;
        }
        return fo.c(e, 1.0f, f2, 1.0f);
    }

    public final void a(int i, int i2) {
        if (this.t == null || !this.I || i <= 0 || i2 <= 0) {
            this.E = null;
            return;
        }
        float c = c(4.0f) * this.H;
        float f = i;
        float f2 = 2.0f * c;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round((f + f2) * 0.25f)), Math.max(1, Math.round((f2 + f3) * 0.25f)), Bitmap.Config.ALPHA_8);
        Paint paint = new Paint(1);
        float f4 = c * 0.25f;
        paint.setMaskFilter(new BlurMaskFilter(Math.max(0.5f, 0.7f * f4), BlurMaskFilter.Blur.NORMAL));
        uh uhVar = this.t;
        float max = (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, uhVar.k - (uhVar.d * 4.0f)) + f4) * 0.25f;
        float f5 = (c - f4) * 0.25f;
        float f6 = f + c;
        float f7 = f3 + c;
        new Canvas(createBitmap).drawRoundRect(new RectF(f5, f5, (f6 + f4) * 0.25f, (f4 + f7) * 0.25f), max, max, paint);
        this.E = createBitmap;
        float f8 = -c;
        this.F.set(f8, f8, f6, f7);
        this.G.setColor(-13669377);
        invalidate();
    }

    public final boolean b(long j) {
        long j2 = this.L;
        if (j2 < 0) {
            return false;
        }
        return this.N == j2 ? this.M < j && this.O >= j : this.O >= j;
    }

    public final float c(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final int d(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        float pow;
        super.dispatchDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0 || this.J == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (this.R && this.y != null) {
            long j = this.O;
            if (j >= 1420 && j < 2420) {
                float e = e((j - 1420) / 1000.0f);
                float width = getWidth() * 0.28f;
                Matrix matrix = this.x;
                matrix.setRotate(20.0f);
                matrix.postTranslate((((width * 4.0f) + getWidth()) * e) + ((-width) * 2.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.y.setLocalMatrix(matrix);
                canvas.save();
                canvas.clipPath(this.s);
                canvas.drawRect(this.w, this.r);
                canvas.restore();
            }
        }
        if (this.S) {
            yx0[] yx0VarArr = this.A;
            int length = yx0VarArr.length;
            boolean z = false;
            int i2 = 0;
            while (i2 < length) {
                yx0 yx0Var = yx0VarArr[i2];
                if (yx0Var != null && yx0Var.a) {
                    long j2 = currentTimeMillis - yx0Var.f;
                    long j3 = yx0Var.g;
                    if (j2 >= j3) {
                        if (yx0Var.b) {
                            h(yx0Var, currentTimeMillis);
                        } else {
                            yx0Var.a = z;
                        }
                    } else if (j2 >= 0) {
                        float f2 = j2;
                        float f3 = f2 / j3;
                        if (f3 < 0.18f) {
                            float f4 = 1.0f - (f3 / 0.18f);
                            f = 1.0f - (f4 * f4);
                        } else {
                            f = 1.0f;
                        }
                        if (f3 < 0.18f) {
                            i = i2;
                            pow = 1.0f;
                        } else {
                            i = i2;
                            pow = 1.0f - ((float) Math.pow((f3 - 0.18f) / 0.82f, 1.6d));
                        }
                        float f5 = (yx0Var.l / 255.0f) * f * pow;
                        float max = (1.0f - (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (f3 - 0.5f) / 0.5f) * 0.25f)) * ((f * 0.65f) + 0.35f) * yx0Var.h;
                        float f6 = (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * f2) + yx0Var.c;
                        float f7 = (yx0Var.e * f2) + yx0Var.d;
                        canvas.save();
                        canvas.translate(f6, f7);
                        canvas.rotate((yx0Var.j * f3) + yx0Var.i);
                        canvas.save();
                        float f8 = 1.9f * max;
                        canvas.scale(f8, f8);
                        int i3 = (int) (f5 * 255.0f);
                        Paint paint = this.D;
                        paint.setAlpha(i3);
                        canvas.drawCircle(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, paint);
                        canvas.restore();
                        canvas.scale(max, max);
                        int i4 = yx0Var.k;
                        Paint paint2 = this.q;
                        paint2.setColor(i4);
                        paint2.setAlpha(i3);
                        canvas.drawPath(this.C, paint2);
                        canvas.restore();
                        i2 = i + 1;
                        z = false;
                    }
                }
                i = i2;
                i2 = i + 1;
                z = false;
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.E;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.F, this.G);
        }
        super.draw(canvas);
    }

    public final void f(CharSequence charSequence) {
        this.v.removeAllViews();
        for (String str : String.valueOf(charSequence).split("\n")) {
            TextView textView = new TextView(getContext());
            textView.setText(str);
            textView.setAllCaps(false);
            TextView textView2 = this.p;
            textView.setTextSize(0, textView2.getTextSize());
            textView.setTypeface(textView2.getTypeface());
            textView.setLetterSpacing(textView2.getLetterSpacing());
            textView.setIncludeFontPadding(false);
            textView.setTextColor(-1972758);
            textView.setPadding(0, d(1), 0, d(1));
            textView.addOnLayoutChangeListener(new yf(textView, 3));
            this.v.addView(textView);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public final void h(yx0 yx0Var, long j) {
        Random random = this.z;
        float nextFloat = random.nextFloat();
        float d = d(1);
        float f = d * 2.0f;
        float width = getWidth() - f;
        float height = getHeight() - f;
        float f2 = width + height;
        float f3 = f2 * 2.0f * nextFloat;
        float[] fArr = this.B;
        if (f3 < width) {
            fArr[0] = f3 + d;
            fArr[1] = d;
        } else if (f3 < f2) {
            fArr[0] = d + width;
            fArr[1] = (f3 - width) + d;
        } else {
            float f4 = 2.0f * width;
            if (f3 < f4 + height) {
                fArr[0] = (d + width) - ((f3 - width) - height);
                fArr[1] = d + height;
            } else {
                fArr[0] = d;
                fArr[1] = (d + height) - ((f3 - f4) - height);
            }
        }
        yx0Var.a = true;
        yx0Var.b = true;
        yx0Var.c = fArr[0];
        yx0Var.d = fArr[1];
        yx0Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        yx0Var.f = j + random.nextInt(CommonGatewayClient.CODE_400);
        yx0Var.g = random.nextInt(800) + 1400;
        yx0Var.h = (c(1.5f) * random.nextFloat()) + c(2.5f);
        yx0Var.i = random.nextFloat() * 45.0f;
        yx0Var.j = 20.0f;
        yx0Var.k = -1;
        yx0Var.l = 150;
    }

    public final void i() {
        if (this.J == null && this.A[0] != null && this.P && b91.a()) {
            this.K = System.currentTimeMillis();
            this.L = -1L;
            this.M = -1L;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            this.J = ofFloat;
            ofFloat.setDuration(1000L);
            this.J.setRepeatCount(-1);
            this.J.setInterpolator(new LinearInterpolator());
            this.J.addUpdateListener(new wb(this, 3));
            this.J.start();
        }
    }

    public final void j() {
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    public final void l(long j, float f) {
        yx0 yx0Var;
        int i = 3;
        while (true) {
            if (i >= 12) {
                yx0Var = null;
                break;
            }
            yx0Var = this.A[i];
            if (yx0Var != null && !yx0Var.a) {
                break;
            } else {
                i++;
            }
        }
        if (yx0Var == null) {
            return;
        }
        float width = getWidth() * 0.28f;
        float width2 = getWidth() * 0.28f * 0.5f;
        float width3 = width2 + (((width * 4.0f) + getWidth()) * e(f)) + ((-width) * 2.0f);
        yx0Var.a = true;
        yx0Var.b = false;
        yx0Var.c = Math.max(d(4), Math.min(getWidth() - d(4), width3));
        float height = getHeight();
        Random random = this.z;
        yx0Var.d = ((random.nextFloat() * 0.5f) + 0.25f) * height;
        yx0Var.e = -c(0.01f);
        yx0Var.f = j;
        yx0Var.g = 650L;
        yx0Var.h = (c(2.0f) * random.nextFloat()) + c(3.5f);
        yx0Var.i = random.nextFloat() * 45.0f;
        yx0Var.j = 25.0f;
        yx0Var.k = -1;
        yx0Var.l = 235;
    }

    public final void m(float f) {
        float f2 = 13.0f * f;
        uh uhVar = new uh(getContext(), uh.l, uh.m, -12828343);
        this.t = uhVar;
        setBackground(uhVar);
        setForeground(null);
        setElevation(d(8));
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineSpotShadowColor(-16777216);
            setOutlineAmbientShadowColor(-2235930);
        }
        TextView textView = this.p;
        textView.setTextColor(-1972758);
        textView.setTextSize(0, CamKey.d(getContext(), f2));
        textView.setTypeface(e31.a(getContext(), com.owner.tapee.R.font.montserrat_black));
        textView.setLetterSpacing(0.02f);
        textView.setLineSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.9f);
        textView.setShadowLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        textView.setSingleLine(false);
        textView.addOnLayoutChangeListener(new yf(textView, 3));
        requestLayout();
        setText("Unlock all\nfeatures");
        float f3 = 22.0f * f;
        uh uhVar2 = this.t;
        if (uhVar2 != null) {
            uhVar2.d = uhVar2.a * f;
            uhVar2.onBoundsChange(uhVar2.getBounds());
            uhVar2.invalidateSelf();
        }
        this.H = f;
        a(getWidth(), getHeight());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView2 = new TextView(getContext());
        this.u = textView2;
        textView2.setText("PRO");
        this.u.setTextSize(0, CamKey.d(getContext(), f3));
        this.u.setTypeface(e31.a(getContext(), com.owner.tapee.R.font.montserrat_black));
        this.u.setLetterSpacing(0.02f);
        this.u.setIncludeFontPadding(false);
        this.u.setTextColor(-1972758);
        this.u.getPaint().setTextSkewX(-0.22f);
        TextView textView3 = this.u;
        textView3.setPadding(0, 0, Math.round(textView3.getTextSize() * 0.22f), 0);
        TextView textView4 = this.u;
        textView4.addOnLayoutChangeListener(new yf(textView4, 3));
        linearLayout.addView(this.u);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.v = linearLayout2;
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(Math.round(d(6) * f));
        linearLayout.addView(this.v, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 8388627);
        layoutParams2.setMarginStart(Math.round(d(18) * f));
        addView(linearLayout, layoutParams2);
        textView.setVisibility(8);
        f(textView.getText());
        setContentDescription("Unlock all features with Tapee Pro");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        yx0[] yx0VarArr;
        super.onAttachedToWindow();
        this.K = System.currentTimeMillis();
        this.L = -1L;
        this.M = -1L;
        int i = 0;
        while (true) {
            yx0VarArr = this.A;
            if (i >= 12) {
                break;
            }
            if (yx0VarArr[i] == null) {
                yx0VarArr[i] = new yx0();
            }
            yx0VarArr[i].a = false;
            i++;
        }
        long j = this.K;
        for (int i2 = 0; i2 < 3; i2++) {
            yx0 yx0Var = yx0VarArr[i2];
            h(yx0Var, j);
            yx0Var.f = j - ((long) (this.z.nextFloat() * yx0Var.g));
        }
        if (isShown()) {
            i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        j();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float d;
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        float f2 = i2;
        RectF rectF = this.w;
        rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2);
        Path path = this.s;
        path.reset();
        uh uhVar = this.t;
        if (uhVar != null) {
            uhVar.setBounds(0, 0, i, i2);
            uh uhVar2 = this.t;
            d = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, uhVar2.k - (uhVar2.d * 4.0f));
            a(i, i2);
            int round = Math.round((getResources().getDisplayMetrics().density * 20.0f) + (f2 * 0.3f * 0.6f));
            if (this.p.getPaddingLeft() != round) {
                post(new ue(round, 2, this));
            }
        } else {
            d = d(12);
        }
        path.addRoundRect(rectF, d, d, Path.Direction.CW);
        LinearGradient linearGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.max(1.0f, f * 0.28f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{16777215, 1728053247, 16777215}, (float[]) null, Shader.TileMode.CLAMP);
        this.y = linearGradient;
        this.r.setShader(linearGradient);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            i();
        } else {
            j();
        }
    }

    public void setAnimated(boolean z) {
        if (this.P == z) {
            return;
        }
        this.P = z;
        if (!z) {
            j();
            invalidate();
        } else if (isShown()) {
            i();
        }
    }

    public void setText(CharSequence charSequence) {
        this.p.setText(charSequence);
        if (this.v != null) {
            f(charSequence);
        }
    }
}
