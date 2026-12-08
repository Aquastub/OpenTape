package defpackage;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class h8 {
    public final TextView a;
    public final io1 b;

    public h8(TextView textView) {
        this.a = textView;
        this.b = new io1(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((ef0) this.b.q).k0(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, sz0.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z) {
        ((ef0) this.b.q).B0(z);
    }

    public final void d(boolean z) {
        ((ef0) this.b.q).C0(z);
    }
}
