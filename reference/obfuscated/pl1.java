package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class pl1 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public pl1(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        ql1 ql1Var = new ql1();
        ql1Var.p = (VectorDrawable) this.a.newDrawable();
        return ql1Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        ql1 ql1Var = new ql1();
        ql1Var.p = (VectorDrawable) this.a.newDrawable(resources);
        return ql1Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        ql1 ql1Var = new ql1();
        ql1Var.p = (VectorDrawable) this.a.newDrawable(resources, theme);
        return ql1Var;
    }
}
