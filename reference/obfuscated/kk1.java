package defpackage;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kk1 implements Spannable {
    public boolean p = false;
    public Spannable q;

    public kk1(Spannable spannable) {
        this.q = spannable;
    }

    public final void a() {
        Spannable spannable = this.q;
        if (!this.p) {
            if ((Build.VERSION.SDK_INT < 28 ? new hz0(19) : new jk1(19)).b(spannable)) {
                this.q = new SpannableString(spannable);
            }
        }
        this.p = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.q.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.q.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.q.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.q.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.q.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.q.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.q.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.q.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.q.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.q.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        a();
        this.q.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.q.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.q.toString();
    }
}
