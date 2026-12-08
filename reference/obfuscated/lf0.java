package defpackage;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lf0 {
    public static final String[] m = {"UPDATE", "DELETE", "INSERT"};
    public final v31 a;
    public final HashMap b;
    public final LinkedHashMap c;
    public final String[] d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public volatile boolean f;
    public volatile zc1 g;
    public final jf0 h;
    public final x41 i;
    public final Object j;
    public final Object k;
    public final ab l;

    public lf0(v31 v31Var, HashMap hashMap, HashMap hashMap2, String... strArr) {
        String str;
        this.a = v31Var;
        this.b = hashMap;
        this.h = new jf0(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.i = new x41();
        this.j = new Object();
        this.k = new Object();
        this.c = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr[i];
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
            this.c.put(lowerCase, Integer.valueOf(i));
            String str3 = (String) this.b.get(strArr[i]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                str.getClass();
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i] = lowerCase;
        }
        this.d = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            locale2.getClass();
            String lowerCase2 = str4.toLowerCase(locale2);
            lowerCase2.getClass();
            if (this.c.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase3.getClass();
                LinkedHashMap linkedHashMap = this.c;
                linkedHashMap.put(lowerCase3, zn0.K(lowerCase2, linkedHashMap));
            }
        }
        this.l = new ab(this, 7);
    }

    public final boolean a() {
        if (!this.a.isOpenInternal()) {
            return false;
        }
        if (!this.f) {
            ((y70) this.a.getOpenHelper()).g();
        }
        if (this.f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void b(uc1 uc1Var, int i) {
        uc1Var.u("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.d[i];
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = m[i2];
            uc1Var.u("CREATE TEMP TRIGGER IF NOT EXISTS " + kr1.z(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i + " AND invalidated = 0; END");
        }
    }

    public final void c(uc1 uc1Var) {
        uc1Var.getClass();
        if (uc1Var.A0()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.a.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.j) {
                    int[] a = this.h.a();
                    if (a != null) {
                        if (uc1Var.F0()) {
                            uc1Var.E();
                        } else {
                            uc1Var.r();
                        }
                        try {
                            int length = a.length;
                            int i = 0;
                            int i2 = 0;
                            while (i < length) {
                                int i3 = a[i];
                                int i4 = i2 + 1;
                                if (i3 == 1) {
                                    b(uc1Var, i2);
                                } else if (i3 == 2) {
                                    String str = this.d[i2];
                                    String[] strArr = m;
                                    for (int i5 = 0; i5 < 3; i5++) {
                                        uc1Var.u("DROP TRIGGER IF EXISTS ".concat(kr1.z(str, strArr[i5])));
                                    }
                                }
                                i++;
                                i2 = i4;
                            }
                            uc1Var.D();
                            uc1Var.H();
                        } catch (Throwable th) {
                            uc1Var.H();
                            throw th;
                        }
                    }
                }
            } finally {
                closeLock$room_runtime_release.unlock();
            }
        } catch (SQLiteException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        } catch (IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        }
    }
}
