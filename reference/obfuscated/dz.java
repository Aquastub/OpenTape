package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class dz {
    public final /* synthetic */ int a;
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public Object g;
    public Serializable h;
    public Object i;

    public dz(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.c = "";
                this.d = "";
                this.f = -1;
                ArrayList arrayList = new ArrayList();
                this.g = arrayList;
                arrayList.add("");
                break;
        }
    }

    public tc0 a() {
        ArrayList arrayList;
        String str = this.b;
        if (str == null) {
            t0.o("scheme == null");
            return null;
        }
        String p = po.p(0, 0, 7, this.c);
        String p2 = po.p(0, 0, 7, this.d);
        String str2 = this.e;
        if (str2 == null) {
            t0.o("host == null");
            return null;
        }
        int b = b();
        ArrayList arrayList2 = (ArrayList) this.g;
        ArrayList arrayList3 = new ArrayList(hj.v0(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList3.add(po.p(0, 0, 7, (String) obj));
        }
        ArrayList arrayList4 = (ArrayList) this.h;
        if (arrayList4 != null) {
            arrayList = new ArrayList(hj.v0(arrayList4, 10));
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? po.p(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = (String) this.i;
        return new tc0(str, p, p2, str2, b, arrayList3, arrayList, str4 != null ? po.p(0, 0, 7, str4) : null, toString());
    }

    public int b() {
        int i = this.f;
        if (i != -1) {
            return i;
        }
        String str = this.b;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x01f3, code lost:
    
        if (r8 < 65536) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (r13 == ':') goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(defpackage.tc0 r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz.c(tc0, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        if (r1 != r3) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz.toString():java.lang.String");
    }
}
