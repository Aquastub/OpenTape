package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class r6 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public r6(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        s6 s6Var = new s6(null);
        Drawable newDrawable = this.a.newDrawable();
        s6Var.p = newDrawable;
        newDrawable.setCallback(s6Var.u);
        return s6Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        s6 s6Var = new s6(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        s6Var.p = newDrawable;
        newDrawable.setCallback(s6Var.u);
        return s6Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        s6 s6Var = new s6(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        s6Var.p = newDrawable;
        newDrawable.setCallback(s6Var.u);
        return s6Var;
    }
}
