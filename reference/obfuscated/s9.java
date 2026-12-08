package defpackage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class s9 {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final int[] d = {R.attr.accessibilityHeading};
    public static final int[] e = {R.attr.accessibilityPaneTitle};
    public static final int[] f = {R.attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};
    public static final j91 h = new j91(0);
    public final Object[] a = new Object[2];

    public h7 a(Context context, AttributeSet attributeSet) {
        return new h7(context, attributeSet);
    }

    public j7 b(Context context, AttributeSet attributeSet) {
        return new j7(context, attributeSet, com.owner.tapee.R.attr.buttonStyle);
    }

    public l7 c(Context context, AttributeSet attributeSet) {
        return new l7(context, attributeSet, com.owner.tapee.R.attr.checkboxStyle);
    }

    public o8 d(Context context, AttributeSet attributeSet) {
        return new o8(context, attributeSet, 0);
    }

    public m9 e(Context context, AttributeSet attributeSet) {
        return new m9(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String concat;
        j91 j91Var = h;
        Constructor constructor = (Constructor) j91Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            j91Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }
}
