package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.CancellationSignal;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.work.impl.WorkDatabase_Impl;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class y4 implements uf, q2, rd1, pr1 {
    public Object p;
    public Object q;
    public Object r;
    public Object s;

    public y4(Typeface typeface, oq0 oq0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.s = typeface;
        this.p = oq0Var;
        this.r = new pq0(1024);
        int a = oq0Var.a(6);
        if (a != 0) {
            int i5 = a + oq0Var.p;
            i = ((ByteBuffer) oq0Var.s).getInt(((ByteBuffer) oq0Var.s).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.q = new char[i * 2];
        int a2 = oq0Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + oq0Var.p;
            i2 = ((ByteBuffer) oq0Var.s).getInt(((ByteBuffer) oq0Var.s).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            wi1 wi1Var = new wi1(this, i7);
            nq0 b = wi1Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? ((ByteBuffer) b.s).getInt(a3 + b.p) : 0, (char[]) this.q, i7 * 2);
            nq0 b2 = wi1Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.p;
                i3 = ((ByteBuffer) b2.s).getInt(((ByteBuffer) b2.s).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            kr1.f("invalid metadata codepoint length", i3 > 0);
            pq0 pq0Var = (pq0) this.r;
            nq0 b3 = wi1Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.p;
                i4 = ((ByteBuffer) b3.s).getInt(((ByteBuffer) b3.s).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            pq0Var.a(wi1Var, 0, i4 - 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A() {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4.A():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) == r6) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072 A[Catch: all -> 0x008e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008e, blocks: (B:25:0x0062, B:29:0x0072), top: B:24:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r8v10, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(defpackage.sn r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.h41
            if (r0 == 0) goto L13
            r0 = r9
            h41 r0 = (defpackage.h41) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            h41 r0 = new h41
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            ak1 r4 = defpackage.ak1.a
            r5 = 0
            vo r6 = defpackage.vo.p
            if (r1 == 0) goto L43
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            kotlinx.coroutines.sync.Mutex r8 = r0.q
            y4 r0 = r0.p
            defpackage.kr1.K(r9)     // Catch: java.lang.Throwable -> L31
            goto L81
        L31:
            r9 = move-exception
            goto L92
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r8)
            return r5
        L39:
            kotlinx.coroutines.sync.Mutex r8 = r0.q
            y4 r1 = r0.p
            defpackage.kr1.K(r9)
            r9 = r8
            r8 = r1
            goto L62
        L43:
            defpackage.kr1.K(r9)
            java.lang.Object r9 = r8.q
            xj r9 = (defpackage.xj) r9
            boolean r9 = r9.M()
            if (r9 == 0) goto L51
            return r4
        L51:
            java.lang.Object r9 = r8.p
            xr0 r9 = (defpackage.xr0) r9
            r0.p = r8
            r0.q = r9
            r0.t = r3
            java.lang.Object r1 = r9.d(r0)
            if (r1 != r6) goto L62
            goto L7e
        L62:
            java.lang.Object r1 = r8.q     // Catch: java.lang.Throwable -> L8e
            xj r1 = (defpackage.xj) r1     // Catch: java.lang.Throwable -> L8e
            boolean r1 = r1.M()     // Catch: java.lang.Throwable -> L8e
            if (r1 == 0) goto L72
            xr0 r9 = (defpackage.xr0) r9
            r9.f(r5)
            return r4
        L72:
            r0.p = r8     // Catch: java.lang.Throwable -> L8e
            r0.q = r9     // Catch: java.lang.Throwable -> L8e
            r0.t = r2     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r0 = r8.j(r0)     // Catch: java.lang.Throwable -> L8e
            if (r0 != r6) goto L7f
        L7e:
            return r6
        L7f:
            r0 = r8
            r8 = r9
        L81:
            java.lang.Object r9 = r0.q     // Catch: java.lang.Throwable -> L31
            xj r9 = (defpackage.xj) r9     // Catch: java.lang.Throwable -> L31
            r9.O(r4)     // Catch: java.lang.Throwable -> L31
            xr0 r8 = (defpackage.xr0) r8
            r8.f(r5)
            return r4
        L8e:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L92:
            xr0 r8 = (defpackage.xr0) r8
            r8.f(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4.B(sn):java.lang.Object");
    }

    public void C(xa1 xa1Var) {
        p4 p4Var = new p4(28, this, xa1Var);
        synchronized (this.r) {
        }
        ((Handler) ((io1) this.p).q).postDelayed(p4Var, 5400000L);
    }

    public float D(String str, String str2) {
        String str3 = (String) this.p;
        k20 k20Var = (k20) ((LinkedHashMap) this.q).get(str);
        if (k20Var != null) {
            ((LinkedHashSet) this.r).add(str);
            ((LinkedHashMap) this.s).put(str, str2);
            return us1.h0(str3, k20Var);
        }
        StringBuilder w = fo.w("opzione '", str, "' usata dal filtro '", str3, "' ma mai dichiarata: manca .option(");
        w.append(str);
        w.append(", min, max, def) PRIMA dell'addXxx nella ricetta in FilterManager");
        Log.e("FilterOptions", w.toString());
        return 1.0f;
    }

    public boolean E(String str) {
        String str2;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.q;
        k20 k20Var = (k20) linkedHashMap.get(str);
        if (k20Var == null) {
            str2 = str;
            k20 k20Var2 = new k20(str2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true);
            linkedHashMap.put(str2, k20Var2);
            k20Var = k20Var2;
        } else {
            str2 = str;
        }
        ((LinkedHashSet) this.r).add(str2);
        return us1.G((String) this.p, k20Var);
    }

    @Override // defpackage.q2
    public boolean a(r2 r2Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.p).onActionItemClicked(p(r2Var), new wp0((Context) this.q, (tc1) menuItem));
    }

    @Override // defpackage.q2
    public void b(r2 r2Var) {
        ((ActionMode.Callback) this.p).onDestroyActionMode(p(r2Var));
    }

    public void c(h60 h60Var) {
        if (((ArrayList) this.p).contains(h60Var)) {
            b20.g(h60Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.p)) {
            ((ArrayList) this.p).add(h60Var);
        }
        h60Var.A = true;
    }

    @Override // defpackage.q2
    public boolean d(r2 r2Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.p;
        pc1 p = p(r2Var);
        j91 j91Var = (j91) this.s;
        Menu menu2 = (Menu) j91Var.get(menu);
        if (menu2 == null) {
            menu2 = new hq0((Context) this.q, (mp0) menu);
            j91Var.put(menu, menu2);
        }
        return callback.onCreateActionMode(p, menu2);
    }

    @Override // defpackage.q2
    public boolean e(r2 r2Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.p;
        pc1 p = p(r2Var);
        j91 j91Var = (j91) this.s;
        Menu menu2 = (Menu) j91Var.get(menu);
        if (menu2 == null) {
            menu2 = new hq0((Context) this.q, (mp0) menu);
            j91Var.put(menu, menu2);
        }
        return callback.onPrepareActionMode(p, menu2);
    }

    public void f(xa1 xa1Var) {
        Runnable runnable;
        xa1Var.getClass();
        synchronized (this.r) {
            runnable = (Runnable) ((LinkedHashMap) this.s).remove(xa1Var);
        }
        if (runnable != null) {
            ((Handler) ((io1) this.p).q).removeCallbacks(runnable);
        }
    }

    public void g(k20 k20Var) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.r;
        String str = k20Var.a;
        if (linkedHashSet.contains(str)) {
            Log.e("FilterOptions", ev.u(fo.v("opzione '", str, "' del filtro '"), (String) this.p, "' dichiarata DOPO l'addXxx che la consuma: spostare .option(", str, ", ...) PRIMA nella ricetta in FilterManager"));
        }
        ((LinkedHashMap) this.q).put(str, k20Var);
    }

    public void h(k20 k20Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.q;
        String str = k20Var.a;
        if (linkedHashMap.containsKey(str)) {
            return;
        }
        linkedHashMap.put(str, k20Var);
    }

    public void i(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            t0.r("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((j91) this.q).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                i(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(defpackage.sn r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.s
            rr r0 = (defpackage.rr) r0
            boolean r1 = r7 instanceof defpackage.vq
            if (r1 == 0) goto L17
            r1 = r7
            vq r1 = (defpackage.vq) r1
            int r2 = r1.s
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.s = r2
            goto L1c
        L17:
            vq r1 = new vq
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.q
            int r2 = r1.s
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            y4 r6 = r1.p
            defpackage.kr1.K(r7)
            goto L61
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            return r3
        L35:
            y4 r6 = r1.p
            defpackage.kr1.K(r7)
            goto L70
        L3b:
            defpackage.kr1.K(r7)
            java.lang.Object r7 = r6.r
            java.util.List r7 = (java.util.List) r7
            vo r2 = defpackage.vo.p
            if (r7 == 0) goto L64
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4d
            goto L64
        L4d:
            af0 r7 = r0.g()
            yq r5 = new yq
            r5.<init>(r0, r6, r3)
            r1.p = r6
            r1.s = r4
            java.lang.Object r7 = r7.a(r5, r1)
            if (r7 != r2) goto L61
            goto L6f
        L61:
            pq r7 = (defpackage.pq) r7
            goto L72
        L64:
            r1.p = r6
            r1.s = r5
            r7 = 0
            java.lang.Object r7 = defpackage.rr.f(r0, r7, r1)
            if (r7 != r2) goto L70
        L6f:
            return r2
        L70:
            pq r7 = (defpackage.pq) r7
        L72:
            java.lang.Object r6 = r6.s
            rr r6 = (defpackage.rr) r6
            io1 r6 = r6.h
            r6.S(r7)
            ak1 r6 = defpackage.ak1.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4.j(sn):java.lang.Object");
    }

    public h60 k(String str) {
        k70 k70Var = (k70) ((HashMap) this.q).get(str);
        if (k70Var != null) {
            return k70Var.c;
        }
        return null;
    }

    public h60 l(String str) {
        for (k70 k70Var : ((HashMap) this.q).values()) {
            if (k70Var != null) {
                h60 h60Var = k70Var.c;
                if (!str.equals(h60Var.u)) {
                    h60Var = h60Var.J.c.l(str);
                }
                if (h60Var != null) {
                    return h60Var;
                }
            }
        }
        return null;
    }

    public void m(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        A();
    }

    public void n(e01 e01Var) {
        e01Var.q.decrementAndGet();
        m((ArrayDeque) this.r, e01Var);
    }

    public ArrayList o() {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.r;
        ArrayList arrayList = new ArrayList(linkedHashSet.size());
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add((k20) ((LinkedHashMap) this.q).get((String) it.next()));
        }
        return us1.e0(arrayList);
    }

    @Override // defpackage.uf
    public void onCancel() {
        View view = (View) this.p;
        view.clearAnimation();
        ((ViewGroup) this.q).endViewTransition(view);
        ((du) this.r).d();
        if (c70.G(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((ja1) this.s) + " has been cancelled.");
        }
    }

    public pc1 p(r2 r2Var) {
        ArrayList arrayList = (ArrayList) this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pc1 pc1Var = (pc1) arrayList.get(i);
            if (pc1Var != null && pc1Var.b == r2Var) {
                return pc1Var;
            }
        }
        pc1 pc1Var2 = new pc1((Context) this.q, r2Var);
        arrayList.add(pc1Var2);
        return pc1Var2;
    }

    public ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (k70 k70Var : ((HashMap) this.q).values()) {
            if (k70Var != null) {
                arrayList.add(k70Var);
            }
        }
        return arrayList;
    }

    public ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (k70 k70Var : ((HashMap) this.q).values()) {
            if (k70Var != null) {
                arrayList.add(k70Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public EGLConfig s(boolean z) {
        int[] iArr = new int[15];
        iArr[0] = 12352;
        iArr[1] = 4;
        iArr[2] = 12324;
        iArr[3] = 8;
        iArr[4] = 12323;
        iArr[5] = 8;
        iArr[6] = 12322;
        iArr[7] = 8;
        iArr[8] = 12321;
        iArr[9] = 8;
        int i = 10;
        iArr[10] = 12344;
        iArr[11] = 12344;
        iArr[12] = 12344;
        iArr[13] = 12344;
        iArr[14] = 12344;
        if (z) {
            iArr[10] = 12610;
            iArr[11] = 1;
            i = 12;
        }
        for (int i2 = 14; i2 >= i; i2--) {
            iArr[i2] = 12344;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig((EGLDisplay) this.r, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0) || iArr2[0] <= 0) {
            return null;
        }
        return eGLConfigArr[0];
    }

    public List t() {
        ArrayList arrayList;
        if (((ArrayList) this.p).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.p)) {
            arrayList = new ArrayList((ArrayList) this.p);
        }
        return arrayList;
    }

    public qd1 u(cr1 cr1Var) {
        String str = cr1Var.a;
        int i = cr1Var.b;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.p;
        z31 j = z31.j(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            j.y0(1);
        } else {
            j.a0(1, str);
        }
        j.j0(2, i);
        workDatabase_Impl.assertNotSuspendingTransaction();
        qd1 qd1Var = null;
        String string = null;
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            int w = kr1.w(query, "work_spec_id");
            int w2 = kr1.w(query, "generation");
            int w3 = kr1.w(query, "system_id");
            if (query.moveToFirst()) {
                if (!query.isNull(w)) {
                    string = query.getString(w);
                }
                qd1Var = new qd1(string, query.getInt(w2), query.getInt(w3));
            }
            return qd1Var;
        } finally {
            query.close();
            j.k();
        }
    }

    public xm1 v(fi fiVar, String str) {
        xm1 xm1Var;
        xm1 create;
        synchronized (((hz0) this.s)) {
            try {
                xm1Var = (xm1) ((dn1) this.p).a.get(str);
                if (fiVar.d(xm1Var)) {
                    an1 an1Var = (an1) this.q;
                    if (an1Var instanceof l51) {
                        l51 l51Var = (l51) an1Var;
                        xm1Var.getClass();
                        nj0 nj0Var = l51Var.d;
                        if (nj0Var != null) {
                            h51 h51Var = l51Var.e;
                            h51Var.getClass();
                            kr1.c(xm1Var, h51Var, nj0Var);
                        }
                    }
                    xm1Var.getClass();
                } else {
                    nr0 nr0Var = new nr0((qp) this.r);
                    nr0Var.a.put(cn1.b, str);
                    an1 an1Var2 = (an1) this.q;
                    try {
                        try {
                            create = an1Var2.create(fiVar, nr0Var);
                        } catch (AbstractMethodError unused) {
                            create = an1Var2.create(vs.K(fiVar));
                        }
                    } catch (AbstractMethodError unused2) {
                        create = an1Var2.create(vs.K(fiVar), nr0Var);
                    }
                    xm1Var = create;
                    dn1 dn1Var = (dn1) this.p;
                    dn1Var.getClass();
                    xm1Var.getClass();
                    xm1 xm1Var2 = (xm1) dn1Var.a.put(str, xm1Var);
                    if (xm1Var2 != null) {
                        xm1Var2.clear$lifecycle_viewmodel();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xm1Var;
    }

    public void w(qd1 qd1Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.p;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((av) this.q).insert(qd1Var);
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
        }
    }

    public void x(k70 k70Var) {
        h60 h60Var = k70Var.c;
        String str = h60Var.u;
        HashMap hashMap = (HashMap) this.q;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(h60Var.u, k70Var);
        if (h60Var.R) {
            boolean z = h60Var.Q;
            g70 g70Var = (g70) this.s;
            if (z) {
                g70Var.a(h60Var);
            } else {
                g70Var.d(h60Var);
            }
            h60Var.R = false;
        }
        if (c70.G(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + h60Var);
        }
    }

    public void y() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.r;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
            return;
        }
        Log.w("TAG", "makeDefault" + EGL14.eglGetError());
    }

    public void z(k70 k70Var) {
        h60 h60Var = k70Var.c;
        if (h60Var.Q) {
            ((g70) this.s).d(h60Var);
        }
        if (((k70) ((HashMap) this.q).put(h60Var.u, null)) != null && c70.G(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + h60Var);
        }
    }

    public y4(WorkDatabase_Impl workDatabase_Impl, int i) {
        int i2 = 2;
        switch (i) {
            case 17:
                this.p = workDatabase_Impl;
                this.q = new av(workDatabase_Impl, 4);
                this.r = new sd1(workDatabase_Impl, i2);
                this.s = new sd1(workDatabase_Impl, 3);
                break;
            default:
                this.p = workDatabase_Impl;
                this.q = new av(workDatabase_Impl, i2);
                this.r = new sd1(workDatabase_Impl, 0);
                this.s = new sd1(workDatabase_Impl, 1);
                break;
        }
    }

    public y4(dn1 dn1Var, an1 an1Var, qp qpVar) {
        dn1Var.getClass();
        qpVar.getClass();
        this.p = dn1Var;
        this.q = an1Var;
        this.r = qpVar;
        this.s = new hz0(8);
    }

    public y4(int i) {
        switch (i) {
            case 4:
                this.q = new ArrayDeque();
                this.r = new ArrayDeque();
                this.s = new ArrayDeque();
                break;
            case 7:
                this.p = new ArrayList();
                this.q = new HashMap();
                this.r = new HashMap();
                break;
            case 15:
                this.p = new ja(0);
                this.q = new SparseArray();
                this.r = new im0();
                this.s = new ja(0);
                break;
            default:
                this.p = new vw0(10);
                this.q = new j91(0);
                this.r = new ArrayList();
                this.s = new HashSet();
                break;
        }
    }

    public /* synthetic */ y4(Object obj, Object obj2, Object obj3, Object obj4) {
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }

    public y4(String str) {
        this.q = new LinkedHashMap(4);
        this.r = new LinkedHashSet(4);
        this.s = new LinkedHashMap(2);
        this.p = str;
    }
}
