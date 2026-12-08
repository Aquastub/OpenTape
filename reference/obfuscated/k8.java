package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class k8 extends ImageView {
    public final f4 p;
    public final j8 q;
    public boolean r;

    public k8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = false;
        hf1.a(getContext(), this);
        f4 f4Var = new f4(this);
        this.p = f4Var;
        f4Var.l(attributeSet, i);
        j8 j8Var = new j8(this);
        this.q = j8Var;
        j8Var.f(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        f4 f4Var = this.p;
        if (f4Var != null) {
            f4Var.a();
        }
        j8 j8Var = this.q;
        if (j8Var != null) {
            j8Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        f4 f4Var = this.p;
        if (f4Var != null) {
            return f4Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        f4 f4Var = this.p;
        if (f4Var != null) {
            return f4Var.i();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        nl nlVar;
        j8 j8Var = this.q;
        if (j8Var == null || (nlVar = (nl) j8Var.d) == null) {
            return null;
        }
        return (ColorStateList) nlVar.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        nl nlVar;
        j8 j8Var = this.q;
        if (j8Var == null || (nlVar = (nl) j8Var.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) nlVar.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.q.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        f4 f4Var = this.p;
        if (f4Var != null) {
            f4Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        f4 f4Var = this.p;
        if (f4Var != null) {
            f4Var.o(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        j8 j8Var = this.q;
        if (j8Var != null) {
            j8Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        j8 j8Var = this.q;
        if (j8Var != null && drawable != null && !this.r) {
            j8Var.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (j8Var != null) {
            j8Var.a();
            if (this.r) {
                return;
            }
            ImageView imageView = (ImageView) j8Var.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(j8Var.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.r = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        j8 j8Var = this.q;
        if (j8Var != null) {
            ImageView imageView = (ImageView) j8Var.c;
            if (i != 0) {
                Drawable H = vs.H(imageView.getContext(), i);
                if (H != null) {
                    rw.a(H);
                }
                imageView.setImageDrawable(H);
            } else {
                imageView.setImageDrawable(null);
            }
            j8Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        j8 j8Var = this.q;
        if (j8Var != null) {
            j8Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        f4 f4Var = this.p;
        if (f4Var != null) {
            f4Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        f4 f4Var = this.p;
        if (f4Var != null) {
            f4Var.u(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        j8 j8Var = this.q;
        if (j8Var != null) {
            if (((nl) j8Var.d) == null) {
                j8Var.d = new nl();
            }
            nl nlVar = (nl) j8Var.d;
            nlVar.c = colorStateList;
            nlVar.b = true;
            j8Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        j8 j8Var = this.q;
        if (j8Var != null) {
            if (((nl) j8Var.d) == null) {
                j8Var.d = new nl();
            }
            nl nlVar = (nl) j8Var.d;
            nlVar.d = mode;
            nlVar.a = true;
            j8Var.a();
        }
    }
}
