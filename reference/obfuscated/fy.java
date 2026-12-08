package defpackage;

import android.text.Editable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fy extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile fy b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new fa1(cls, charSequence) : super.newEditable(charSequence);
    }
}
