package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class xf extends FrameLayout {
    public static final int[] u = {R.attr.colorBackground};
    public boolean p;
    public boolean q;
    public final Rect r;
    public final Rect s;
    public final n8 t;

    public xf(Context context) {
        super(context, null, com.owner.tapee.R.attr.materialCardViewStyle);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.r = rect;
        this.s = new Rect();
        n8 n8Var = new n8(this, 8);
        this.t = n8Var;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, kz0.a, com.owner.tapee.R.attr.materialCardViewStyle, com.owner.tapee.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(u);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.owner.tapee.R.color.cardview_light_background) : getResources().getColor(com.owner.tapee.R.color.cardview_dark_background));
        }
        float dimension = obtainStyledAttributes.getDimension(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float dimension2 = obtainStyledAttributes.getDimension(4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float dimension3 = obtainStyledAttributes.getDimension(5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.p = obtainStyledAttributes.getBoolean(7, false);
        this.q = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        a41 a41Var = new a41(valueOf, dimension);
        n8Var.q = a41Var;
        setBackgroundDrawable(a41Var);
        setClipToOutline(true);
        setElevation(dimension2);
        fu1.E(n8Var, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((a41) this.t.q).h;
    }

    public float getCardElevation() {
        return ((xf) this.t.r).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.r.bottom;
    }

    public int getContentPaddingLeft() {
        return this.r.left;
    }

    public int getContentPaddingRight() {
        return this.r.right;
    }

    public int getContentPaddingTop() {
        return this.r.top;
    }

    public float getMaxCardElevation() {
        return ((a41) this.t.q).e;
    }

    public boolean getPreventCornerOverlap() {
        return this.q;
    }

    public float getRadius() {
        return ((a41) this.t.q).a;
    }

    public boolean getUseCompatPadding() {
        return this.p;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList valueOf = ColorStateList.valueOf(i);
        a41 a41Var = (a41) this.t.q;
        if (valueOf == null) {
            a41Var.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        a41Var.h = valueOf;
        a41Var.b.setColor(valueOf.getColorForState(a41Var.getState(), a41Var.h.getDefaultColor()));
        a41Var.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((xf) this.t.r).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        fu1.E(this.t, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.q) {
            this.q = z;
            n8 n8Var = this.t;
            fu1.E(n8Var, ((a41) n8Var.q).e);
        }
    }

    public void setRadius(float f) {
        a41 a41Var = (a41) this.t.q;
        if (f == a41Var.a) {
            return;
        }
        a41Var.a = f;
        a41Var.b(null);
        a41Var.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.p != z) {
            this.p = z;
            n8 n8Var = this.t;
            fu1.E(n8Var, ((a41) n8Var.q).e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        a41 a41Var = (a41) this.t.q;
        if (colorStateList == null) {
            a41Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        a41Var.h = colorStateList;
        a41Var.b.setColor(colorStateList.getColorForState(a41Var.getState(), a41Var.h.getDefaultColor()));
        a41Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }
}
