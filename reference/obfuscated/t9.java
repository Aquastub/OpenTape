package defpackage;

import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t9 implements he0, bo0 {
    public static volatile t9 d;
    public static final Object e = new Object();
    public static t9 f;
    public Object a;
    public Object b;
    public Object c;

    public t9(Class cls) {
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        this.a = randomUUID;
        String uuid = ((UUID) this.a).toString();
        uuid.getClass();
        this.b = new ur1(uuid, 0, cls.getName(), (String) null, (oq) null, (oq) null, 0L, 0L, 0L, (ym) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(zn0.M(1));
        linkedHashSet.add(strArr[0]);
        this.c = linkedHashSet;
    }

    public static boolean g(Editable editable, KeyEvent keyEvent, boolean z) {
        xi1[] xi1VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (xi1VarArr = (xi1[]) editable.getSpans(selectionStart, selectionEnd, xi1.class)) != null && xi1VarArr.length > 0) {
                for (xi1 xi1Var : xi1VarArr) {
                    int spanStart = editable.getSpanStart(xi1Var);
                    int spanEnd = editable.getSpanEnd(xi1Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static t9 n(Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        t9 t9Var = new t9();
                        t9Var.c = context.getApplicationContext();
                        t9Var.b = new HashSet();
                        t9Var.a = new HashMap();
                        d = t9Var;
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public static t9 q(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new t9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    @Override // defpackage.he0
    public Object a() {
        return null;
    }

    @Override // defpackage.he0
    public Uri b() {
        return (Uri) this.a;
    }

    @Override // defpackage.he0
    public Uri d() {
        return (Uri) this.c;
    }

    public void e() {
        dt1 dt1Var = (dt1) ((ArrayDeque) this.b).poll();
        this.c = dt1Var;
        if (dt1Var != null) {
            dt1Var.executeOnExecutor((ThreadPoolExecutor) this.a, new Object[0]);
        }
    }

    public yu0 f() {
        yu0 yu0Var = new yu0((UUID) this.a, (ur1) this.b, (LinkedHashSet) this.c);
        ym ymVar = ((ur1) this.b).j;
        boolean z = !ymVar.h.isEmpty() || ymVar.d || ymVar.b || ymVar.c;
        ur1 ur1Var = (ur1) this.b;
        if (ur1Var.q) {
            if (z) {
                t0.k("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (ur1Var.g > 0) {
                t0.k("Expedited jobs cannot be delayed");
                return null;
            }
        }
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        this.a = randomUUID;
        String uuid = randomUUID.toString();
        uuid.getClass();
        ur1 ur1Var2 = (ur1) this.b;
        ur1Var2.getClass();
        this.b = new ur1(uuid, ur1Var2.b, ur1Var2.c, ur1Var2.d, new oq(ur1Var2.e), new oq(ur1Var2.f), ur1Var2.g, ur1Var2.h, ur1Var2.i, new ym(ur1Var2.j), ur1Var2.k, ur1Var2.l, ur1Var2.m, ur1Var2.n, ur1Var2.o, ur1Var2.p, ur1Var2.q, ur1Var2.r, ur1Var2.s, ur1Var2.u, ur1Var2.v, ur1Var2.w, 524288);
        return yu0Var;
    }

    @Override // defpackage.he0
    public ClipDescription getDescription() {
        return (ClipDescription) this.b;
    }

    public void h(Bundle bundle) {
        HashSet hashSet = (HashSet) this.b;
        String string = ((Context) this.c).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (be0.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    i((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new ck(e2);
            }
        }
    }

    public Object i(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.a;
        if (us1.F()) {
            try {
                us1.h(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                be0 be0Var = (be0) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> dependencies = be0Var.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!hashMap.containsKey(cls2)) {
                            i(cls2, hashSet);
                        }
                    }
                }
                obj = be0Var.create((Context) this.c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new ck(th);
            }
        }
        return obj;
    }

    public ColorStateList j(int i) {
        int resourceId;
        ColorStateList u;
        TypedArray typedArray = (TypedArray) this.a;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (u = kr1.u((Context) this.c, resourceId)) == null) ? typedArray.getColorStateList(i) : u;
    }

    public Drawable k(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.a;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : vs.H((Context) this.c, resourceId);
    }

    public Drawable l(int i) {
        int resourceId;
        Drawable d2;
        if (!((TypedArray) this.a).hasValue(i) || (resourceId = ((TypedArray) this.a).getResourceId(i, 0)) == 0) {
            return null;
        }
        e8 a = e8.a();
        Context context = (Context) this.c;
        synchronized (a) {
            d2 = a.a.d(context, resourceId, true);
        }
        return d2;
    }

    public Typeface m(int i, int i2, c9 c9Var) {
        int resourceId = ((TypedArray) this.a).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.b) == null) {
            this.b = new TypedValue();
        }
        Context context = (Context) this.c;
        TypedValue typedValue = (TypedValue) this.b;
        ThreadLocal threadLocal = e31.a;
        if (context.isRestricted()) {
            return null;
        }
        return e31.b(context, resourceId, typedValue, i2, c9Var, true, false);
    }

    public boolean o(CharSequence charSequence, int i, int i2, wi1 wi1Var) {
        if ((wi1Var.c & 3) == 0) {
            ht htVar = (ht) this.c;
            nq0 b = wi1Var.b();
            int a = b.a(8);
            if (a != 0) {
                ((ByteBuffer) b.s).getShort(a + b.p);
            }
            htVar.getClass();
            ThreadLocal threadLocal = ht.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean hasGlyph = htVar.a.hasGlyph(sb.toString());
            int i3 = wi1Var.c & 4;
            wi1Var.c = hasGlyph ? i3 | 2 : i3 | 1;
        }
        return (wi1Var.c & 3) == 2;
    }

    public boolean p(int i, em emVar, vm vmVar) {
        qb qbVar = (qb) this.b;
        int[] iArr = vmVar.p0;
        int[] iArr2 = vmVar.t;
        qbVar.a = iArr[0];
        qbVar.b = iArr[1];
        qbVar.c = vmVar.q();
        qbVar.d = vmVar.k();
        qbVar.i = false;
        qbVar.j = i;
        boolean z = qbVar.a == 3;
        boolean z2 = qbVar.b == 3;
        boolean z3 = z && vmVar.W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        boolean z4 = z2 && vmVar.W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z3 && iArr2[0] == 4) {
            qbVar.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            qbVar.b = 1;
        }
        emVar.b(vmVar, qbVar);
        vmVar.O(qbVar.e);
        vmVar.L(qbVar.f);
        vmVar.E = qbVar.h;
        vmVar.I(qbVar.g);
        qbVar.j = 0;
        return qbVar.i;
    }

    public void r(lj0 lj0Var) {
        m71 m71Var = (m71) this.c;
        if (m71Var != null) {
            m71Var.run();
        }
        m71 m71Var2 = new m71((xj0) this.a, lj0Var);
        this.c = m71Var2;
        ((Handler) this.b).postAtFrontOfQueue(m71Var2);
    }

    public Object s(CharSequence charSequence, int i, int i2, int i3, boolean z, ly lyVar) {
        int i4;
        char c;
        ny nyVar = new ny((pq0) ((y4) this.b).r);
        int codePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean z2 = true;
        int i6 = i;
        loop0: while (true) {
            i4 = i6;
            while (i6 < i2 && i5 < i3 && z2) {
                SparseArray sparseArray = nyVar.c.a;
                pq0 pq0Var = sparseArray == null ? null : (pq0) sparseArray.get(codePointAt);
                if (nyVar.a == 2) {
                    if (pq0Var != null) {
                        nyVar.c = pq0Var;
                        nyVar.f++;
                    } else {
                        if (codePointAt == 65038) {
                            nyVar.a();
                        } else if (codePointAt != 65039) {
                            pq0 pq0Var2 = nyVar.c;
                            if (pq0Var2.b != null) {
                                if (nyVar.f != 1) {
                                    nyVar.d = pq0Var2;
                                    nyVar.a();
                                } else if (nyVar.b()) {
                                    nyVar.d = nyVar.c;
                                    nyVar.a();
                                } else {
                                    nyVar.a();
                                }
                                c = 3;
                            } else {
                                nyVar.a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (pq0Var == null) {
                    nyVar.a();
                    c = 1;
                } else {
                    nyVar.a = 2;
                    nyVar.c = pq0Var;
                    nyVar.f = 1;
                    c = 2;
                }
                nyVar.e = codePointAt;
                if (c == 1) {
                    i6 = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (i6 < i2) {
                        codePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (c == 2) {
                    int charCount = Character.charCount(codePointAt) + i6;
                    if (charCount < i2) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i6 = charCount;
                } else if (c == 3) {
                    if (z || !o(charSequence, i4, i6, nyVar.d.b)) {
                        z2 = lyVar.f(charSequence, i4, i6, nyVar.d.b);
                        i5++;
                    }
                }
            }
        }
        if (nyVar.a == 2 && nyVar.c.b != null && ((nyVar.f > 1 || nyVar.b()) && i5 < i3 && z2 && (z || !o(charSequence, i4, i6, nyVar.c.b)))) {
            lyVar.f(charSequence, i4, i6, nyVar.c.b);
        }
        return lyVar.c();
    }

    public void t() {
        ((TypedArray) this.a).recycle();
    }

    public void u(wm wmVar, int i, int i2, int i3) {
        int i4 = wmVar.b0;
        int i5 = wmVar.c0;
        wmVar.b0 = 0;
        wmVar.c0 = 0;
        wmVar.O(i2);
        wmVar.L(i3);
        if (i4 < 0) {
            wmVar.b0 = 0;
        } else {
            wmVar.b0 = i4;
        }
        if (i5 < 0) {
            wmVar.c0 = 0;
        } else {
            wmVar.c0 = i5;
        }
        wm wmVar2 = (wm) this.c;
        wmVar2.t0 = i;
        wmVar2.U();
    }

    public void v(wm wmVar) {
        ArrayList arrayList = (ArrayList) this.a;
        arrayList.clear();
        int size = wmVar.q0.size();
        for (int i = 0; i < size; i++) {
            vm vmVar = (vm) wmVar.q0.get(i);
            int[] iArr = vmVar.p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(vmVar);
            }
        }
        wmVar.s0.b = true;
    }

    @Override // defpackage.he0
    public void c() {
    }

    public t9(int i) {
        switch (i) {
            case 12:
                List list = Collections.EMPTY_LIST;
                this.a = list;
                this.b = list;
                break;
            case 13:
                this.b = new ArrayDeque();
                this.c = null;
                this.a = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
            default:
                this.a = new tr0(6);
                break;
        }
    }

    public t9(Context context, TypedArray typedArray) {
        this.c = context;
        this.a = typedArray;
    }

    public /* synthetic */ t9(Comparable comparable, Object obj, Object obj2) {
        this.a = comparable;
        this.b = obj;
        this.c = obj2;
    }

    public t9(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new co0(this);
    }
}
