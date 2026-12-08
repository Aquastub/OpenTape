package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class r8 extends n8 {
    public PorterDuff.Mode A;
    public boolean B;
    public boolean C;
    public final q8 x;
    public Drawable y;
    public ColorStateList z;

    public r8(q8 q8Var) {
        super(q8Var);
        this.z = null;
        this.A = null;
        this.B = false;
        this.C = false;
        this.x = q8Var;
    }

    @Override // defpackage.n8
    public final void J(AttributeSet attributeSet, int i) {
        super.J(attributeSet, R.attr.seekBarStyle);
        q8 q8Var = this.x;
        Context context = q8Var.getContext();
        int[] iArr = sz0.g;
        t9 q = t9.q(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) q.a;
        pm1.l(q8Var, q8Var.getContext(), iArr, attributeSet, (TypedArray) q.a, R.attr.seekBarStyle);
        Drawable l = q.l(0);
        if (l != null) {
            q8Var.setThumb(l);
        }
        Drawable k = q.k(1);
        Drawable drawable = this.y;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.y = k;
        if (k != null) {
            k.setCallback(q8Var);
            k.setLayoutDirection(q8Var.getLayoutDirection());
            if (k.isStateful()) {
                k.setState(q8Var.getDrawableState());
            }
            b0();
        }
        q8Var.invalidate();
        if (typedArray.hasValue(3)) {
            this.A = rw.c(typedArray.getInt(3, -1), this.A);
            this.C = true;
        }
        if (typedArray.hasValue(2)) {
            this.z = q.j(2);
            this.B = true;
        }
        q.t();
        b0();
    }

    public final void b0() {
        Drawable drawable = this.y;
        if (drawable != null) {
            if (this.B || this.C) {
                Drawable mutate = drawable.mutate();
                this.y = mutate;
                if (this.B) {
                    mutate.setTintList(this.z);
                }
                if (this.C) {
                    this.y.setTintMode(this.A);
                }
                if (this.y.isStateful()) {
                    this.y.setState(this.x.getDrawableState());
                }
            }
        }
    }

    public final void c0(Canvas canvas) {
        if (this.y != null) {
            int max = this.x.getMax();
            if (max > 1) {
                int intrinsicWidth = this.y.getIntrinsicWidth();
                int intrinsicHeight = this.y.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.y.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.y.draw(canvas);
                    canvas.translate(width, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
