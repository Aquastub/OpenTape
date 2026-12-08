package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class f1 {
    public static final f1 e;
    public static final f1 f;
    public static final f1 g;
    public static final f1 h;
    public static final f1 i;
    public static final f1 j;
    public static final f1 k;
    public static final f1 l;
    public static final f1 m;
    public static final f1 n;
    public static final f1 o;
    public final Object a;
    public final int b;
    public final Class c;
    public final v1 d;

    /* JADX WARN: Code restructure failed: missing block: B:48:0x025d, code lost:
    
        if ((r0 < 36 ? r0 * 100000 : android.os.Build.VERSION.SDK_INT_FULL) >= 3600001) goto L67;
     */
    static {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1.<clinit>():void");
    }

    public f1(Object obj, int i2, CharSequence charSequence, v1 v1Var, Class cls) {
        this.b = i2;
        this.d = v1Var;
        if (obj == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
        } else {
            this.a = obj;
        }
        this.c = cls;
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof f1)) {
            return false;
        }
        Object obj2 = ((f1) obj).a;
        Object obj3 = this.a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String d = l1.d(this.b);
        if (d.equals("ACTION_UNKNOWN")) {
            Object obj = this.a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                d = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(d);
        return sb.toString();
    }

    public f1(Class cls, int i2) {
        this(null, i2, null, null, cls);
    }

    public f1(int i2, String str) {
        this(null, i2, str, null, null);
    }
}
