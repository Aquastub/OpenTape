package defpackage;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tc0 {
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final String g;
    public final String h;
    public final boolean i;

    public tc0(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList2;
        this.g = str5;
        this.h = str6;
        this.i = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(nb1.x0(str, ':', length, 4) + 1, nb1.x0(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.h;
        int x0 = nb1.x0(str, '/', length, 4);
        return str.substring(x0, cl1.g(str, x0, str.length(), "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.h;
        int x0 = nb1.x0(str, '/', length, 4);
        int g = cl1.g(str, x0, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (x0 < g) {
            int i = x0 + 1;
            int f = cl1.f(str, '/', i, g);
            arrayList.add(str.substring(i, f));
            x0 = f;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f == null) {
            return null;
        }
        String str = this.h;
        int x0 = nb1.x0(str, '?', 0, 6) + 1;
        return str.substring(x0, cl1.f(str, '#', x0, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(length, cl1.g(str, length, str.length(), ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tc0) && ((tc0) obj).h.equals(this.h);
    }

    public final dz f() {
        dz dzVar = new dz(1);
        ArrayList arrayList = (ArrayList) dzVar.g;
        String str = this.a;
        dzVar.b = str;
        dzVar.c = e();
        dzVar.d = a();
        dzVar.e = this.d;
        str.getClass();
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.e;
        dzVar.f = i2 != i ? i2 : -1;
        arrayList.clear();
        arrayList.addAll(c());
        String d = d();
        String str2 = null;
        dzVar.h = d != null ? po.s(po.h(0, 0, 211, d, " \"'<>#")) : null;
        if (this.g != null) {
            String str3 = this.h;
            str2 = str3.substring(nb1.x0(str3, '#', 0, 6) + 1);
        }
        dzVar.i = str2;
        return dzVar;
    }

    public final URI g() {
        String str;
        dz f = f();
        ArrayList arrayList = (ArrayList) f.g;
        String str2 = f.e;
        if (str2 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            compile.getClass();
            str = compile.matcher(str2).replaceAll("");
            str.getClass();
        } else {
            str = null;
        }
        f.e = str;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, po.h(0, 0, 227, (String) arrayList.get(i), "[]"));
        }
        ArrayList arrayList2 = (ArrayList) f.h;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str3 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str3 != null ? po.h(0, 0, 195, str3, "\\^`{|}") : null);
            }
        }
        String str4 = (String) f.i;
        f.i = str4 != null ? po.h(0, 0, 163, str4, " \"#<>\\^`{|}") : null;
        String dzVar = f.toString();
        try {
            return new URI(dzVar);
        } catch (URISyntaxException e) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                compile2.getClass();
                String replaceAll = compile2.matcher(dzVar).replaceAll("");
                replaceAll.getClass();
                URI create = URI.create(replaceAll);
                create.getClass();
                return create;
            } catch (Exception unused) {
                b20.i(e);
                return null;
            }
        }
    }

    public final URL h() {
        try {
            return new URL(this.h);
        } catch (MalformedURLException e) {
            b20.i(e);
            return null;
        }
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return this.h;
    }
}
