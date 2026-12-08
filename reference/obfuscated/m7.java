package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class m7 extends CheckedTextView {
    public final n7 p;
    public final f4 q;
    public final i9 r;
    public h8 s;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:3:0x0049, B:5:0x0050, B:8:0x0056, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {all -> 0x0062, blocks: (B:3:0x0049, B:5:0x0050, B:8:0x0056, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x0049 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m7(android.content.Context r8, android.util.AttributeSet r9) {
        /*
            r7 = this;
            r5 = 2130968777(0x7f0400c9, float:1.7546217E38)
            r7.<init>(r8, r9, r5)
            android.content.Context r8 = r7.getContext()
            defpackage.hf1.a(r8, r7)
            i9 r8 = new i9
            r8.<init>(r7)
            r7.r = r8
            r8.h(r9, r5)
            r8.b()
            f4 r8 = new f4
            r8.<init>(r7)
            r7.q = r8
            r8.l(r9, r5)
            n7 r8 = new n7
            r8.<init>(r7)
            r7.p = r8
            android.content.Context r8 = r7.getContext()
            int[] r2 = defpackage.sz0.l
            t9 r8 = defpackage.t9.q(r8, r9, r2, r5)
            java.lang.Object r0 = r8.a
            r6 = r0
            android.content.res.TypedArray r6 = (android.content.res.TypedArray) r6
            android.content.Context r1 = r7.getContext()
            java.lang.Object r0 = r8.a
            r4 = r0
            android.content.res.TypedArray r4 = (android.content.res.TypedArray) r4
            r0 = r7
            r3 = r9
            defpackage.pm1.l(r0, r1, r2, r3, r4, r5)
            r7 = 1
            boolean r9 = r6.hasValue(r7)     // Catch: java.lang.Throwable -> L62
            r1 = 0
            if (r9 == 0) goto L65
            int r7 = r6.getResourceId(r7, r1)     // Catch: java.lang.Throwable -> L62
            if (r7 == 0) goto L65
            android.content.Context r9 = r0.getContext()     // Catch: java.lang.Throwable -> L62 android.content.res.Resources.NotFoundException -> L65
            android.graphics.drawable.Drawable r7 = defpackage.vs.H(r9, r7)     // Catch: java.lang.Throwable -> L62 android.content.res.Resources.NotFoundException -> L65
            r0.setCheckMarkDrawable(r7)     // Catch: java.lang.Throwable -> L62 android.content.res.Resources.NotFoundException -> L65
            goto L7c
        L62:
            r0 = move-exception
            r7 = r0
            goto La9
        L65:
            boolean r7 = r6.hasValue(r1)     // Catch: java.lang.Throwable -> L62
            if (r7 == 0) goto L7c
            int r7 = r6.getResourceId(r1, r1)     // Catch: java.lang.Throwable -> L62
            if (r7 == 0) goto L7c
            android.content.Context r9 = r0.getContext()     // Catch: java.lang.Throwable -> L62
            android.graphics.drawable.Drawable r7 = defpackage.vs.H(r9, r7)     // Catch: java.lang.Throwable -> L62
            r0.setCheckMarkDrawable(r7)     // Catch: java.lang.Throwable -> L62
        L7c:
            r7 = 2
            boolean r9 = r6.hasValue(r7)     // Catch: java.lang.Throwable -> L62
            if (r9 == 0) goto L8a
            android.content.res.ColorStateList r7 = r8.j(r7)     // Catch: java.lang.Throwable -> L62
            r0.setCheckMarkTintList(r7)     // Catch: java.lang.Throwable -> L62
        L8a:
            r7 = 3
            boolean r9 = r6.hasValue(r7)     // Catch: java.lang.Throwable -> L62
            if (r9 == 0) goto L9e
            r9 = -1
            int r7 = r6.getInt(r7, r9)     // Catch: java.lang.Throwable -> L62
            r9 = 0
            android.graphics.PorterDuff$Mode r7 = defpackage.rw.c(r7, r9)     // Catch: java.lang.Throwable -> L62
            r0.setCheckMarkTintMode(r7)     // Catch: java.lang.Throwable -> L62
        L9e:
            r8.t()
            h8 r7 = r0.getEmojiTextViewHelper()
            r7.b(r3, r5)
            return
        La9:
            r8.t()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private h8 getEmojiTextViewHelper() {
        if (this.s == null) {
            this.s = new h8(this);
        }
        return this.s;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i9 i9Var = this.r;
        if (i9Var != null) {
            i9Var.b();
        }
        f4 f4Var = this.q;
        if (f4Var != null) {
            f4Var.a();
        }
        n7 n7Var = this.p;
        if (n7Var != null) {
            n7Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return qd.I(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        n7 n7Var = this.p;
        if (n7Var != null) {
            return n7Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        qd.w(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        n7 n7Var = this.p;
        if (n7Var != null) {
            if (n7Var.e) {
                n7Var.e = false;
            } else {
                n7Var.e = true;
                n7Var.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(qd.J(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        n7 n7Var = this.p;
        if (n7Var != null) {
            n7Var.a = colorStateList;
            n7Var.c = true;
            n7Var.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        n7 n7Var = this.p;
        if (n7Var != null) {
            n7Var.b = mode;
            n7Var.d = true;
            n7Var.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        i9 i9Var = this.r;
        if (i9Var != null) {
            i9Var.i(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(vs.H(getContext(), i));
    }
}
