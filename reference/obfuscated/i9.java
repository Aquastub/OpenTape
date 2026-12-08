package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i9 {
    public final TextView a;
    public nl b;
    public nl c;
    public nl d;
    public nl e;
    public nl f;
    public nl g;
    public nl h;
    public final p9 i;
    public Typeface l;
    public boolean n;
    public int j = 0;
    public int k = -1;
    public String m = null;

    public i9(TextView textView) {
        this.a = textView;
        this.i = new p9(textView);
    }

    public static void d(TextView textView, Typeface typeface, int i) {
        int i2 = Build.VERSION.SDK_INT;
        String str = null;
        if (i2 >= 26) {
            String c = f9.c(textView);
            if (!TextUtils.isEmpty(c)) {
                f9.f(textView, null);
            }
            str = c;
        }
        textView.setTypeface(typeface, i);
        if (i2 < 26 || TextUtils.isEmpty(str)) {
            return;
        }
        f9.f(textView, str);
    }

    public static nl e(Context context, e8 e8Var, int i) {
        ColorStateList f;
        synchronized (e8Var) {
            f = e8Var.a.f(context, i);
        }
        if (f == null) {
            return null;
        }
        nl nlVar = new nl();
        nlVar.b = true;
        nlVar.c = f;
        return nlVar;
    }

    public static void j(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            g1.g(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            g1.g(editorInfo, text);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = text.length();
        if (i4 < 0 || i2 > length) {
            oi1.U(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            oi1.U(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            oi1.U(editorInfo, text, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int min = Math.min(text.length() - i2, i8 - Math.min(i4, (int) (i8 * 0.8d)));
        int min2 = Math.min(i4, i8 - min);
        int i9 = i4 - min2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            min2--;
        }
        if (Character.isHighSurrogate(text.charAt((i2 + min) - 1))) {
            min--;
        }
        int i10 = min2 + i7;
        oi1.U(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + min2), text.subSequence(i2, min + i2)) : text.subSequence(i9, i10 + min + i9), min2, i10);
    }

    public final void a(Drawable drawable, nl nlVar) {
        if (drawable == null || nlVar == null) {
            return;
        }
        e8.e(drawable, nlVar, this.a.getDrawableState());
    }

    public final void b() {
        nl nlVar = this.b;
        TextView textView = this.a;
        if (nlVar != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final void c(boolean z) {
        Typeface typeface = this.l;
        TextView textView = this.a;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        } else if (z) {
            textView.setTypeface(null);
        }
        String str = this.m;
        if (str == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        f9.f(textView, str);
    }

    public final ColorStateList f() {
        nl nlVar = this.h;
        if (nlVar != null) {
            return (ColorStateList) nlVar.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        nl nlVar = this.h;
        if (nlVar != null) {
            return (PorterDuff.Mode) nlVar.d;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i9.h(android.util.AttributeSet, int):void");
    }

    public final void i(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, sz0.w);
        t9 t9Var = new t9(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        boolean p = p(context, t9Var);
        t9Var.t();
        c(p);
    }

    public final void k(int i, int i2, int i3, int i4) {
        p9 p9Var = this.i;
        if (p9Var.j()) {
            DisplayMetrics displayMetrics = p9Var.j.getResources().getDisplayMetrics();
            p9Var.k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (p9Var.h()) {
                p9Var.a();
            }
        }
    }

    public final void l(int[] iArr, int i) {
        p9 p9Var = this.i;
        if (p9Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = p9Var.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                p9Var.f = p9.b(iArr2);
                if (!p9Var.i()) {
                    b20.k(Arrays.toString(iArr), "None of the preset sizes is valid: ");
                    return;
                }
            } else {
                p9Var.g = false;
            }
            if (p9Var.h()) {
                p9Var.a();
            }
        }
    }

    public final void m(int i) {
        p9 p9Var = this.i;
        if (p9Var.j()) {
            if (i == 0) {
                p9Var.a = 0;
                p9Var.d = -1.0f;
                p9Var.e = -1.0f;
                p9Var.c = -1.0f;
                p9Var.f = new int[0];
                p9Var.b = false;
                return;
            }
            if (i != 1) {
                t0.k(ev.m(i, "Unknown auto-size text type: "));
                return;
            }
            DisplayMetrics displayMetrics = p9Var.j.getResources().getDisplayMetrics();
            p9Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (p9Var.h()) {
                p9Var.a();
            }
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new nl();
        }
        nl nlVar = this.h;
        nlVar.c = colorStateList;
        nlVar.b = colorStateList != null;
        this.b = nlVar;
        this.c = nlVar;
        this.d = nlVar;
        this.e = nlVar;
        this.f = nlVar;
        this.g = nlVar;
    }

    public final void o(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new nl();
        }
        nl nlVar = this.h;
        nlVar.d = mode;
        nlVar.a = mode != null;
        this.b = nlVar;
        this.c = nlVar;
        this.d = nlVar;
        this.e = nlVar;
        this.f = nlVar;
        this.g = nlVar;
    }

    public final boolean p(Context context, t9 t9Var) {
        String string;
        int i;
        Typeface typeface;
        int i2 = this.j;
        TypedArray typedArray = (TypedArray) t9Var.a;
        this.j = typedArray.getInt(2, i2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int i4 = typedArray.getInt(11, -1);
            this.k = i4;
            if (i4 != -1) {
                this.j &= 2;
            }
        }
        if (i3 >= 26 && typedArray.hasValue(13)) {
            this.m = typedArray.getString(13);
        }
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.l = null;
            int i5 = typedArray.hasValue(12) ? 12 : 10;
            int i6 = this.k;
            int i7 = this.j;
            if (!context.isRestricted()) {
                try {
                    Typeface m = t9Var.m(i5, this.j, new c9(this, i6, i7, new WeakReference(this.a)));
                    if (m != null) {
                        if (i3 < 28 || this.k == -1) {
                            this.l = m;
                        } else {
                            this.l = g9.a(Typeface.create(m, 0), this.k, (this.j & 2) != 0);
                        }
                    }
                    this.n = this.l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.l == null && (string = typedArray.getString(i5)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
                    this.l = Typeface.create(string, this.j);
                } else {
                    this.l = g9.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
                }
            }
        } else {
            if (!typedArray.hasValue(1)) {
                if (i3 < 28 || (i = this.k) == -1 || (typeface = this.l) == null) {
                    return false;
                }
                this.l = g9.a(typeface, i, (this.j & 2) != 0);
                return true;
            }
            this.n = false;
            int i8 = typedArray.getInt(1, 1);
            if (i8 == 1) {
                this.l = Typeface.SANS_SERIF;
                return true;
            }
            if (i8 == 2) {
                this.l = Typeface.SERIF;
                return true;
            }
            if (i8 == 3) {
                this.l = Typeface.MONOSPACE;
                return true;
            }
        }
        return true;
    }
}
