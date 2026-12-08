package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ul0 {
    public static final ul0 b = new ul0(new vl0(new LocaleList(new Locale[0])));
    public final vl0 a;

    public ul0(vl0 vl0Var) {
        this.a = vl0Var;
    }

    public static ul0 a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(split[i]);
        }
        return new ul0(new vl0(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ul0) {
            return this.a.equals(((ul0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
