package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class o8 extends RadioButton implements xf1 {
    public final n7 p;
    public final f4 q;
    public final i9 r;
    public h8 s;

    public o8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        hf1.a(getContext(), this);
        n7 n7Var = new n7(this);
        this.p = n7Var;
        n7Var.c(attributeSet, R.attr.radioButtonStyle);
        f4 f4Var = new f4(this);
        this.q = f4Var;
        f4Var.l(attributeSet, R.attr.radioButtonStyle);
        i9 i9Var = new i9(this);
        this.r = i9Var;
        i9Var.h(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private h8 getEmojiTextViewHelper() {
        if (this.s == null) {
            this.s = new h8(this);
        }
        return this.s;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        f4 f4Var = this.q;
        if (f4Var != null) {
            f4Var.a();
        }
        i9 i9Var = this.r;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        f4 f4Var = this.q;
        if (f4Var != null) {
            return f4Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        f4 f4Var = this.q;
        if (f4Var != null) {
            return f4Var.i();
        }
        return null;
    }

    @Override // defpackage.xf1
    public ColorStateList getSupportButtonTintList() {
        n7 n7Var = this.p;
        if (n7Var != null) {
            return n7Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        n7 n7Var = this.p;
        if (n7Var != null) {
            return n7Var.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.r.f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.r.g();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        f4 f4Var = this.q;
        if (f4Var != null) {
            f4Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        f4 f4Var = this.q;
        if (f4Var != null) {
            f4Var.o(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        n7 n7Var = this.p;
        if (n7Var != null) {
            if (n7Var.e) {
                n7Var.e = false;
            } else {
                n7Var.e = true;
                n7Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        i9 i9Var = this.r;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        i9 i9Var = this.r;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        f4 f4Var = this.q;
        if (f4Var != null) {
            f4Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        f4 f4Var = this.q;
        if (f4Var != null) {
            f4Var.u(mode);
        }
    }

    @Override // defpackage.xf1
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        n7 n7Var = this.p;
        if (n7Var != null) {
            n7Var.a = colorStateList;
            n7Var.c = true;
            n7Var.a();
        }
    }

    @Override // defpackage.xf1
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        n7 n7Var = this.p;
        if (n7Var != null) {
            n7Var.b = mode;
            n7Var.d = true;
            n7Var.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        i9 i9Var = this.r;
        i9Var.n(colorStateList);
        i9Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        i9 i9Var = this.r;
        i9Var.o(mode);
        i9Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(vs.H(getContext(), i));
    }
}
