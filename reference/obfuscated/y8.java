package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class y8 extends dl0 implements a9 {
    public CharSequence R;
    public v8 S;
    public final Rect T;
    public int U;
    public final /* synthetic */ b9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.V = b9Var;
        this.T = new Rect();
        this.D = b9Var;
        this.N = true;
        this.O.setFocusable(true);
        this.E = new w8(this);
    }

    @Override // defpackage.a9
    public final CharSequence e() {
        return this.R;
    }

    @Override // defpackage.a9
    public final void g(CharSequence charSequence) {
        this.R = charSequence;
    }

    @Override // defpackage.a9
    public final void j(int i) {
        this.U = i;
    }

    @Override // defpackage.a9
    public final void k(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        m8 m8Var = this.O;
        boolean isShowing = m8Var.isShowing();
        r();
        m8Var.setInputMethodMode(2);
        show();
        ww wwVar = this.r;
        wwVar.setChoiceMode(1);
        wwVar.setTextDirection(i);
        wwVar.setTextAlignment(i2);
        b9 b9Var = this.V;
        int selectedItemPosition = b9Var.getSelectedItemPosition();
        ww wwVar2 = this.r;
        if (m8Var.isShowing() && wwVar2 != null) {
            wwVar2.setListSelectionHidden(false);
            wwVar2.setSelection(selectedItemPosition);
            if (wwVar2.getChoiceMode() != 0) {
                wwVar2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = b9Var.getViewTreeObserver()) == null) {
            return;
        }
        t8 t8Var = new t8(this, 1);
        viewTreeObserver.addOnGlobalLayoutListener(t8Var);
        m8Var.setOnDismissListener(new x8(this, t8Var));
    }

    @Override // defpackage.dl0, defpackage.a9
    public final void m(ListAdapter listAdapter) {
        super.m(listAdapter);
        this.S = (v8) listAdapter;
    }

    public final void r() {
        int i;
        m8 m8Var = this.O;
        Drawable background = m8Var.getBackground();
        b9 b9Var = this.V;
        Rect rect = b9Var.w;
        if (background != null) {
            background.getPadding(rect);
            boolean z = kn1.a;
            i = b9Var.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = b9Var.getPaddingLeft();
        int paddingRight = b9Var.getPaddingRight();
        int width = b9Var.getWidth();
        int i2 = b9Var.v;
        if (i2 == -2) {
            int a = b9Var.a(this.S, m8Var.getBackground());
            int i3 = (b9Var.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        boolean z2 = kn1.a;
        this.u = b9Var.getLayoutDirection() == 1 ? (((width - paddingRight) - this.t) - this.U) + i : paddingLeft + this.U + i;
    }
}
