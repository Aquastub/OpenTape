package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class u81 implements qq {
    public final bp a;
    public final v81 b;
    public final Context c;
    public final String d;
    public final jd1 e;
    public final Set f;

    public u81(Context context, String str, Set set, bp bpVar, v81 v81Var) {
        context.getClass();
        set.getClass();
        yl ylVar = new yl(2, context, str);
        this.a = bpVar;
        this.b = v81Var;
        this.c = context;
        this.d = str;
        this.e = new jd1(ylVar);
        this.f = set == x81.a ? null : fj.b1(set);
    }

    @Override // defpackage.qq
    public final Object cleanUp(rn rnVar) {
        Context context;
        jd1 jd1Var = this.e;
        SharedPreferences.Editor edit = ((SharedPreferences) jd1Var.getValue()).edit();
        Set set = this.f;
        if (set == null) {
            edit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                edit.remove((String) it.next());
            }
        }
        if (!edit.commit()) {
            b20.l("Unable to delete migrated keys from SharedPreferences.");
            return null;
        }
        if (((SharedPreferences) jd1Var.getValue()).getAll().isEmpty() && (context = this.c) != null) {
            s81.a(context, this.d);
        }
        if (set != null) {
            set.clear();
        }
        return ak1.a;
    }

    @Override // defpackage.qq
    public final Object migrate(Object obj, rn rnVar) {
        return this.b.invoke(new y81((SharedPreferences) this.e.getValue(), this.f), obj, rnVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (r4.isEmpty() == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.qq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object shouldMigrate(java.lang.Object r5, defpackage.rn r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.t81
            if (r0 == 0) goto L13
            r0 = r6
            t81 r0 = (defpackage.t81) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L1a
        L13:
            t81 r0 = new t81
            sn r6 = (defpackage.sn) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.q
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            u81 r4 = r0.p
            defpackage.kr1.K(r6)
            goto L42
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            r4 = 0
            return r4
        L30:
            defpackage.kr1.K(r6)
            r0.p = r4
            r0.s = r2
            bp r6 = r4.a
            java.lang.Object r6 = r6.invoke(r5, r0)
            vo r5 = defpackage.vo.p
            if (r6 != r5) goto L42
            return r5
        L42:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 != 0) goto L4d
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4d:
            java.util.Set r5 = r4.f
            jd1 r4 = r4.e
            r6 = 0
            if (r5 != 0) goto L6a
            java.lang.Object r4 = r4.getValue()
            android.content.SharedPreferences r4 = (android.content.SharedPreferences) r4
            java.util.Map r4 = r4.getAll()
            r4.getClass()
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L68
            goto L8d
        L68:
            r2 = r6
            goto L8d
        L6a:
            java.lang.Object r4 = r4.getValue()
            android.content.SharedPreferences r4 = (android.content.SharedPreferences) r4
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L77
            goto L68
        L77:
            java.util.Iterator r5 = r5.iterator()
        L7b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L7b
        L8d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u81.shouldMigrate(java.lang.Object, rn):java.lang.Object");
    }
}
