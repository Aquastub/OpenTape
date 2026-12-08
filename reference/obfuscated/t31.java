package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t31 {
    public final Context a;
    public final Class b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public Executor g;
    public Executor h;
    public n4 i;
    public boolean j;
    public final int k;
    public boolean l;
    public boolean m;
    public final long n;
    public final uh0 o;
    public final LinkedHashSet p;
    public HashSet q;

    public t31(Context context, Class cls, String str) {
        context.getClass();
        this.a = context;
        this.b = cls;
        this.c = str;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.k = 1;
        this.l = true;
        this.n = -1L;
        this.o = new uh0(2);
        this.p = new LinkedHashSet();
    }

    public final void a(rq0... rq0VarArr) {
        if (this.q == null) {
            this.q = new HashSet();
        }
        for (rq0 rq0Var : rq0VarArr) {
            HashSet hashSet = this.q;
            hashSet.getClass();
            hashSet.add(Integer.valueOf(rq0Var.a));
            HashSet hashSet2 = this.q;
            hashSet2.getClass();
            hashSet2.add(Integer.valueOf(rq0Var.b));
        }
        this.o.a((rq0[]) Arrays.copyOf(rq0VarArr, rq0VarArr.length));
    }

    public final v31 b() {
        v31 v31Var;
        String str;
        Class<?> cls;
        Executor executor = this.g;
        if (executor == null && this.h == null) {
            x9 x9Var = y9.i;
            this.h = x9Var;
            this.g = x9Var;
        } else if (executor != null && this.h == null) {
            this.h = executor;
        } else if (executor == null) {
            this.g = this.h;
        }
        HashSet hashSet = this.q;
        LinkedHashSet linkedHashSet = this.p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(intValue))) {
                    t0.h(ev.m(intValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: "));
                    return null;
                }
            }
        }
        vc1 vc1Var = this.i;
        if (vc1Var == null) {
            vc1Var = new po(13);
        }
        vc1 vc1Var2 = vc1Var;
        if (this.n > 0) {
            if (this.c != null) {
                t0.k("Required value was null.");
                return null;
            }
            t0.k("Cannot create auto-closing database for an in-memory database.");
            return null;
        }
        boolean z = this.j;
        int i = this.k;
        if (i == 0) {
            throw null;
        }
        Context context = this.a;
        context.getClass();
        if (i == 1) {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            i = (activityManager == null || activityManager.isLowRamDevice()) ? 2 : 3;
        }
        int i2 = i;
        Executor executor2 = this.g;
        if (executor2 == null) {
            t0.k("Required value was null.");
            return null;
        }
        Executor executor3 = this.h;
        if (executor3 == null) {
            t0.k("Required value was null.");
            return null;
        }
        sr srVar = new sr(context, this.c, vc1Var2, this.o, this.d, z, i2, executor2, executor3, this.l, this.m, linkedHashSet, this.e, this.f);
        Class cls2 = this.b;
        Package r3 = cls2.getPackage();
        r3.getClass();
        String name = r3.getName();
        String canonicalName = cls2.getCanonicalName();
        canonicalName.getClass();
        name.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String replace = canonicalName.replace('.', '_');
        replace.getClass();
        String concat = replace.concat("_Impl");
        try {
            try {
                if (name.length() == 0) {
                    str = concat;
                } else {
                    str = name + '.' + concat;
                }
                cls = Class.forName(str, true, cls2.getClassLoader());
                cls.getClass();
                v31Var = null;
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("Cannot find implementation for " + cls2.getCanonicalName() + ". " + concat + " does not exist");
            }
        } catch (IllegalAccessException unused2) {
            v31Var = null;
        } catch (InstantiationException unused3) {
            v31Var = null;
        }
        try {
            v31 v31Var2 = (v31) cls.getDeclaredConstructor(null).newInstance(null);
            v31Var2.init(srVar);
            return v31Var2;
        } catch (IllegalAccessException unused4) {
            te0.C(cls2.getCanonicalName(), "Cannot access the constructor ");
            return v31Var;
        } catch (InstantiationException unused5) {
            te0.C(cls2.getCanonicalName(), "Failed to create an instance of ");
            return v31Var;
        }
    }
}
