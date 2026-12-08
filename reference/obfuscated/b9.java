package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class b9 extends Spinner {
    public static final int[] x = {R.attr.spinnerMode};
    public final f4 p;
    public final Context q;
    public final s8 r;
    public SpinnerAdapter s;
    public final boolean t;
    public final a9 u;
    public int v;
    public final Rect w;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if (r7 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b9(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r12 = this;
            r0 = 2130969630(0x7f04041e, float:1.7547947E38)
            r12.<init>(r13, r14, r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r12.w = r1
            android.content.Context r1 = r12.getContext()
            defpackage.hf1.a(r1, r12)
            int[] r1 = defpackage.sz0.u
            t9 r2 = defpackage.t9.q(r13, r14, r1, r0)
            java.lang.Object r3 = r2.a
            android.content.res.TypedArray r3 = (android.content.res.TypedArray) r3
            f4 r4 = new f4
            r4.<init>(r12)
            r12.p = r4
            r4 = 4
            r5 = 0
            int r4 = r3.getResourceId(r4, r5)
            if (r4 == 0) goto L35
            nn r6 = new nn
            r6.<init>(r13, r4)
            r12.q = r6
            goto L37
        L35:
            r12.q = r13
        L37:
            r4 = -1
            r6 = 0
            int[] r7 = defpackage.b9.x     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            android.content.res.TypedArray r7 = r13.obtainStyledAttributes(r14, r7, r0, r5)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            boolean r8 = r7.hasValue(r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4e
            if (r8 == 0) goto L50
            int r4 = r7.getInt(r5, r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4e
            goto L50
        L4a:
            r12 = move-exception
            r6 = r7
            goto Ld5
        L4e:
            r8 = move-exception
            goto L59
        L50:
            r7.recycle()
            goto L63
        L54:
            r12 = move-exception
            goto Ld5
        L57:
            r8 = move-exception
            r7 = r6
        L59:
            java.lang.String r9 = "AppCompatSpinner"
            java.lang.String r10 = "Could not read android:spinnerMode"
            android.util.Log.i(r9, r10, r8)     // Catch: java.lang.Throwable -> L4a
            if (r7 == 0) goto L63
            goto L50
        L63:
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L9d
            if (r4 == r8) goto L6a
            goto Laa
        L6a:
            y8 r4 = new y8
            android.content.Context r9 = r12.q
            r4.<init>(r12, r9, r14)
            android.content.Context r9 = r12.q
            t9 r1 = defpackage.t9.q(r9, r14, r1, r0)
            java.lang.Object r9 = r1.a
            android.content.res.TypedArray r9 = (android.content.res.TypedArray) r9
            r10 = 3
            r11 = -2
            int r9 = r9.getLayoutDimension(r10, r11)
            r12.v = r9
            android.graphics.drawable.Drawable r9 = r1.k(r8)
            r4.o(r9)
            java.lang.String r7 = r3.getString(r7)
            r4.R = r7
            r1.t()
            r12.u = r4
            s8 r1 = new s8
            r1.<init>(r12, r12, r4)
            r12.r = r1
            goto Laa
        L9d:
            u8 r1 = new u8
            r1.<init>(r12)
            r12.u = r1
            java.lang.String r4 = r3.getString(r7)
            r1.r = r4
        Laa:
            java.lang.CharSequence[] r1 = r3.getTextArray(r5)
            if (r1 == 0) goto Lc1
            android.widget.ArrayAdapter r3 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r3.<init>(r13, r4, r1)
            r13 = 2131558556(0x7f0d009c, float:1.8742431E38)
            r3.setDropDownViewResource(r13)
            r12.setAdapter(r3)
        Lc1:
            r2.t()
            r12.t = r8
            android.widget.SpinnerAdapter r13 = r12.s
            if (r13 == 0) goto Lcf
            r12.setAdapter(r13)
            r12.s = r6
        Lcf:
            f4 r12 = r12.p
            r12.l(r14, r0)
            return
        Ld5:
            if (r6 == 0) goto Lda
            r6.recycle()
        Lda:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i2 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i2;
        }
        Rect rect = this.w;
        drawable.getPadding(rect);
        return rect.left + rect.right + i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        f4 f4Var = this.p;
        if (f4Var != null) {
            f4Var.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        a9 a9Var = this.u;
        return a9Var != null ? a9Var.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        a9 a9Var = this.u;
        return a9Var != null ? a9Var.l() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.u != null ? this.v : super.getDropDownWidth();
    }

    public final a9 getInternalPopup() {
        return this.u;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        a9 a9Var = this.u;
        return a9Var != null ? a9Var.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.q;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        a9 a9Var = this.u;
        return a9Var != null ? a9Var.e() : super.getPrompt();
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

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a9 a9Var = this.u;
        if (a9Var == null || !a9Var.a()) {
            return;
        }
        a9Var.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.u == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        z8 z8Var = (z8) parcelable;
        super.onRestoreInstanceState(z8Var.getSuperState());
        if (!z8Var.p || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new t8(this, 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        z8 z8Var = new z8(super.onSaveInstanceState());
        a9 a9Var = this.u;
        z8Var.p = a9Var != null && a9Var.a();
        return z8Var;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s8 s8Var = this.r;
        if (s8Var == null || !s8Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        a9 a9Var = this.u;
        if (a9Var == null) {
            return super.performClick();
        }
        if (a9Var.a()) {
            return true;
        }
        a9Var.k(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.t) {
            this.s = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        a9 a9Var = this.u;
        if (a9Var != null) {
            Context context = this.q;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            v8 v8Var = new v8();
            v8Var.a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                v8Var.b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (!Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            }
            a9Var.m(v8Var);
        }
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

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        a9 a9Var = this.u;
        if (a9Var == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            a9Var.j(i);
            a9Var.d(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        a9 a9Var = this.u;
        if (a9Var != null) {
            a9Var.i(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.u != null) {
            this.v = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        a9 a9Var = this.u;
        if (a9Var != null) {
            a9Var.o(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(vs.H(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        a9 a9Var = this.u;
        if (a9Var != null) {
            a9Var.g(charSequence);
        } else {
            super.setPrompt(charSequence);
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
}
