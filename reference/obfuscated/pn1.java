package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class pn1 extends ef0 {
    public static boolean k = true;
    public static boolean l = true;
    public static boolean m = true;
    public static boolean n = true;

    public void Q0(View view, int i, int i2, int i3, int i4) {
        if (m) {
            try {
                nn1.a(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                m = false;
            }
        }
    }

    public void R0(View view, int i) {
        if (Build.VERSION.SDK_INT != 28) {
            if (n) {
                try {
                    on1.a(view, i);
                    return;
                } catch (NoSuchMethodError unused) {
                    n = false;
                    return;
                }
            }
            return;
        }
        if (!ef0.j) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                ef0.i = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            ef0.j = true;
        }
        Field field = ef0.i;
        if (field != null) {
            try {
                ef0.i.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void S0(View view, Matrix matrix) {
        if (k) {
            try {
                mn1.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                k = false;
            }
        }
    }

    public void T0(ViewGroup viewGroup, Matrix matrix) {
        if (l) {
            try {
                mn1.c(viewGroup, matrix);
            } catch (NoSuchMethodError unused) {
                l = false;
            }
        }
    }
}
