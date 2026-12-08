package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class m9 extends TextView {
    public final f4 p;
    public final i9 q;
    public final n8 r;
    public h8 s;
    public boolean t;
    public io1 u;
    public Future v;
    public h9 w;

    public m9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t = false;
        this.u = null;
        hf1.a(getContext(), this);
        f4 f4Var = new f4(this);
        this.p = f4Var;
        f4Var.l(attributeSet, i);
        i9 i9Var = new i9(this);
        this.q = i9Var;
        i9Var.h(attributeSet, i);
        i9Var.b();
        n8 n8Var = new n8(5, false);
        n8Var.q = this;
        this.r = n8Var;
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    private h8 getEmojiTextViewHelper() {
        if (this.s == null) {
            this.s = new h8(this);
        }
        return this.s;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        f4 f4Var = this.p;
        if (f4Var != null) {
            f4Var.a();
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (kn1.c) {
            return super.getAutoSizeMaxTextSize();
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            return Math.round(i9Var.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (kn1.c) {
            return super.getAutoSizeMinTextSize();
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            return Math.round(i9Var.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (kn1.c) {
            return super.getAutoSizeStepGranularity();
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            return Math.round(i9Var.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (kn1.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        i9 i9Var = this.q;
        return i9Var != null ? i9Var.i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (kn1.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            return i9Var.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return qd.I(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().e;
    }

    public h9 getFontVariationSettingsManager() {
        if (this.w == null) {
            this.w = new h9(this, new i7(this, 2));
        }
        return this.w;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public j9 getSuperCaller() {
        if (this.u == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.u = new l9(this);
            } else if (i >= 28) {
                this.u = new k9(this);
            } else if (i >= 26) {
                this.u = new io1(this, 8);
            }
        }
        return this.u;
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.q.f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.q.g();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.v;
        if (future != null) {
            try {
                this.v = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                qd.r(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        n8 n8Var;
        if (Build.VERSION.SDK_INT >= 28 || (n8Var = this.r) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) n8Var.r;
        return textClassifier == null ? u6.e((TextView) n8Var.q) : textClassifier;
    }

    public yw0 getTextMetricsParamsCompat() {
        return qd.r(this);
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.q.getClass();
        i9.j(editorInfo, onCreateInputConnection, this);
        qd.w(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        i9 i9Var = this.q;
        if (i9Var == null || kn1.c) {
            return;
        }
        i9Var.i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.v;
        if (future != null) {
            try {
                this.v = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                qd.r(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        i9 i9Var = this.q;
        if (i9Var != null) {
            p9 p9Var = i9Var.i;
            if (kn1.c || !p9Var.f()) {
                return;
            }
            p9Var.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (kn1.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.k(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (kn1.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.l(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (kn1.c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.m(i);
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

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? vs.H(context, i) : null, i2 != 0 ? vs.H(context, i2) : null, i3 != 0 ? vs.H(context, i3) : null, i4 != 0 ? vs.H(context, i4) : null);
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? vs.H(context, i) : null, i2 != 0 ? vs.H(context, i2) : null, i3 != 0 ? vs.H(context, i3) : null, i4 != 0 ? vs.H(context, i4) : null);
        i9 i9Var = this.q;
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

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().s(i);
        } else {
            qd.A(this, i);
        }
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().a(str);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i);
        } else {
            qd.B(this, i);
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().j(i, f);
        } else if (i2 >= 34) {
            i1.i(this, i, f);
        } else {
            qd.C(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(zw0 zw0Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        qd.r(this);
        throw null;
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        i9 i9Var = this.q;
        i9Var.n(colorStateList);
        i9Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        i9 i9Var = this.q;
        i9Var.o(mode);
        i9Var.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.i(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        n8 n8Var;
        if (Build.VERSION.SDK_INT >= 28 || (n8Var = this.r) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            n8Var.r = textClassifier;
        }
    }

    public void setTextFuture(Future<zw0> future) {
        this.v = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(yw0 yw0Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = yw0Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(yw0Var.a);
        setBreakStrategy(yw0Var.c);
        setHyphenationFrequency(yw0Var.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = kn1.c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        i9 i9Var = this.q;
        if (i9Var != null) {
            p9 p9Var = i9Var.i;
            if (z || p9Var.f()) {
                return;
            }
            p9Var.g(i, f);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        if (this.t) {
            return;
        }
        if (typeface != null && i > 0) {
            Context context = getContext();
            qd qdVar = pi1.a;
            if (context == null) {
                t0.k("Context cannot be null");
                return;
            }
            typeface = Typeface.create(typeface, i);
        }
        this.t = true;
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.t = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        qd.C(this, i);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT >= 26) {
            h9 fontVariationSettingsManager = getFontVariationSettingsManager();
            fontVariationSettingsManager.c = typeface;
            fontVariationSettingsManager.d = typeface;
            fontVariationSettingsManager.b.accept(typeface);
            return;
        }
        super.setTypeface(typeface);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.b();
        }
    }

    public m9(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
