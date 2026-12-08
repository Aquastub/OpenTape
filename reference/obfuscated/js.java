package defpackage;

import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class js {
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();

    public js(int i) {
        this.a = i;
    }

    public final void a(String str) {
        int length = str.length();
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        int i = this.a;
        if (length == i) {
            hashMap2.put(str, null);
            hashMap.put(str.toLowerCase(Locale.ENGLISH), null);
        } else if (length > i) {
            String substring = str.substring(0, i);
            js jsVar = (js) hashMap2.get(substring);
            if (jsVar == null) {
                jsVar = new js(length);
                hashMap2.put(substring, jsVar);
                hashMap.put(substring.toLowerCase(Locale.ENGLISH), jsVar);
            }
            jsVar.a(str);
        }
    }
}
