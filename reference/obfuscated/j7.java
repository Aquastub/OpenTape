package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class j7 extends Button {
    public final f4 p;
    public final i9 q;
    public h8 r;
    public h9 s;

    public j7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        hf1.a(getContext(), this);
        f4 f4Var = new f4(this);
        this.p = f4Var;
        f4Var.l(attributeSet, i);
        i9 i9Var = new i9(this);
        this.q = i9Var;
        i9Var.h(attributeSet, i);
        i9Var.b();
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    private h8 getEmojiTextViewHelper() {
        if (this.r == null) {
            this.r = new h8(this);
        }
        return this.r;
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
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().e;
    }

    public h9 getFontVariationSettingsManager() {
        if (this.s == null) {
            this.s = new h9(this, new i7(this, 0));
        }
        return this.s;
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
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c : super.getTypeface();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        i9 i9Var = this.q;
        if (i9Var == null || kn1.c) {
            return;
        }
        i9Var.i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().a(str);
    }

    public void setSupportAllCaps(boolean z) {
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.a.setAllCaps(z);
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        i9 i9Var = this.q;
        if (i9Var != null) {
            i9Var.i(context, i);
        }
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
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT < 26) {
            super.setTypeface(typeface);
            return;
        }
        h9 fontVariationSettingsManager = getFontVariationSettingsManager();
        fontVariationSettingsManager.c = typeface;
        fontVariationSettingsManager.d = typeface;
        fontVariationSettingsManager.b.accept(typeface);
    }
}
