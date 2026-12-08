package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bi implements Comparator {
    public final /* synthetic */ int p;

    public /* synthetic */ bi(int i) {
        this.p = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.p) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int min = Math.min(str.length(), str2.length());
                int i3 = 4;
                while (true) {
                    if (i3 >= min) {
                        int length = str.length();
                        int length2 = str2.length();
                        if (length == length2) {
                            return 0;
                        }
                        if (length >= length2) {
                            return 1;
                        }
                    } else {
                        char charAt = str.charAt(i3);
                        char charAt2 = str2.charAt(i3);
                        if (charAt == charAt2) {
                            i3++;
                        } else if (ef0.X(charAt, charAt2) >= 0) {
                            return 1;
                        }
                    }
                }
                return -1;
            case 1:
                WeakHashMap weakHashMap = pm1.a;
                float z = ((View) obj).getZ();
                float z2 = ((View) obj2).getZ();
                if (z > z2) {
                    return -1;
                }
                return z < z2 ? 1 : 0;
            case 2:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                return str3.length() == str4.length() ? str3.compareTo(str4) : str3.length() - str4.length();
            case 3:
                s90 s90Var = (s90) obj;
                s90 s90Var2 = (s90) obj2;
                RecyclerView recyclerView = s90Var.d;
                if ((recyclerView == null) == (s90Var2.d == null)) {
                    boolean z3 = s90Var.a;
                    if (z3 == s90Var2.a) {
                        int i4 = s90Var2.b - s90Var.b;
                        if (i4 != 0) {
                            return i4;
                        }
                        int i5 = s90Var.c - s90Var2.c;
                        if (i5 != 0) {
                            return i5;
                        }
                        return 0;
                    }
                    if (!z3) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 4:
                i = ((ba1) obj).q;
                i2 = ((ba1) obj2).q;
                break;
            default:
                i = ((String) ((Map.Entry) obj2).getKey()).length();
                i2 = ((String) ((Map.Entry) obj).getKey()).length();
                break;
        }
        return i - i2;
    }
}
