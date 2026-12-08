package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.UserManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.Range;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebView;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.EventMetadata;
import com.google.protobuf.DescriptorProtos;
import com.sun.jna.Function;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.device.MimeTypes;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class oi1 {
    public static final String[] a = {"Happy Birthday", "Merry Christmas", "Happy New Year", "Our Wedding", "Summer Vacation", "Home Video", "The End"};
    public static final String[] b = new String[0];
    public static final ap0 c = new ap0();
    public static final my d = new my("NO_VALUE", 2);
    public static Field e = null;
    public static boolean f = false;
    public static Class g = null;
    public static boolean h = false;
    public static Field i = null;
    public static boolean j = false;
    public static Field k = null;
    public static boolean l = false;
    public static int m = 2;

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.cb0 A(javax.net.ssl.SSLSession r6) {
        /*
            xy r0 = defpackage.xy.p
            java.lang.String r1 = r6.getCipherSuite()
            r2 = 0
            if (r1 == 0) goto L75
            java.lang.String r3 = "TLS_NULL_WITH_NULL_NULL"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L13
            r3 = 1
            goto L19
        L13:
            java.lang.String r3 = "SSL_NULL_WITH_NULL_NULL"
            boolean r3 = r1.equals(r3)
        L19:
            if (r3 != 0) goto L6b
            wa r3 = defpackage.ci.b
            ci r1 = r3.n(r1)
            java.lang.String r3 = r6.getProtocol()
            if (r3 == 0) goto L65
            java.lang.String r4 = "NONE"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L5f
            eg1 r2 = defpackage.zu0.R(r3)
            java.security.cert.Certificate[] r3 = r6.getPeerCertificates()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L43
            if (r3 == 0) goto L43
            int r4 = r3.length     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L43
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L43
            java.util.List r3 = defpackage.cl1.k(r3)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L43
            goto L44
        L43:
            r3 = r0
        L44:
            cb0 r4 = new cb0
            java.security.cert.Certificate[] r6 = r6.getLocalCertificates()
            if (r6 == 0) goto L55
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            java.util.List r0 = defpackage.cl1.k(r6)
        L55:
            i10 r6 = new i10
            r5 = 2
            r6.<init>(r3, r5)
            r4.<init>(r2, r1, r0, r6)
            return r4
        L5f:
            java.lang.String r6 = "tlsVersion == NONE"
            defpackage.b20.l(r6)
            return r2
        L65:
            java.lang.String r6 = "tlsVersion == null"
            defpackage.t0.o(r6)
            return r2
        L6b:
            java.lang.String r6 = "cipherSuite == "
            java.lang.String r6 = r6.concat(r1)
            defpackage.b20.l(r6)
            return r2
        L75:
            java.lang.String r6 = "cipherSuite == null"
            defpackage.t0.o(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.A(javax.net.ssl.SSLSession):cb0");
    }

    public static final ji0 B(a71 a71Var) {
        a71Var.getClass();
        if (a71Var instanceof ln) {
            return ((ln) a71Var).b;
        }
        if (a71Var instanceof b71) {
            return B(((b71) a71Var).a);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        r3 = r3.getRoundedCorner(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.c41 C(android.view.Display r3, int r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            if (r0 < r1) goto L36
            android.view.RoundedCorner r3 = defpackage.h6.p(r3, r4)
            if (r3 == 0) goto L36
            c41 r4 = new c41
            int r0 = defpackage.h6.B(r3)
            if (r0 == 0) goto L29
            r1 = 1
            if (r0 == r1) goto L2a
            r1 = 2
            if (r0 == r1) goto L2a
            r1 = 3
            if (r0 != r1) goto L1f
            goto L2a
        L1f:
            java.lang.String r3 = "Invalid position: "
            java.lang.String r3 = defpackage.ev.m(r0, r3)
            defpackage.t0.k(r3)
            return r2
        L29:
            r1 = 0
        L2a:
            int r0 = defpackage.h6.D(r3)
            android.graphics.Point r3 = defpackage.h6.h(r3)
            r4.<init>(r1, r0, r3)
            return r4
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.C(android.view.Display, int):c41");
    }

    public static rn D(rn rnVar) {
        rn intercepted;
        rnVar.getClass();
        sn snVar = rnVar instanceof sn ? (sn) rnVar : null;
        return (snVar == null || (intercepted = snVar.intercepted()) == null) ? rnVar : intercepted;
    }

    public static boolean E(int i2, Object obj) {
        if (obj instanceof a90) {
            if ((obj instanceof c90 ? ((c90) obj).getArity() : obj instanceof d80 ? 0 : obj instanceof o80 ? 1 : obj instanceof s80 ? 2 : obj instanceof t80 ? 3 : obj instanceof u80 ? 4 : obj instanceof v80 ? 5 : obj instanceof w80 ? 6 : obj instanceof y80 ? 8 : -1) == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean F(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static final boolean G(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static final ta1 H(t30 t30Var, uo uoVar) {
        return xc.H(uoVar, null, null, new yo(t30Var, null, 1), 3);
    }

    public static dj0 I(fj0 fj0Var, d80 d80Var) {
        wa waVar = wa.D;
        int ordinal = fj0Var.ordinal();
        if (ordinal == 0) {
            return new jd1(d80Var);
        }
        if (ordinal == 1) {
            y41 y41Var = new y41();
            y41Var.p = d80Var;
            y41Var.q = waVar;
            return y41Var;
        }
        if (ordinal != 2) {
            te0.b();
            return null;
        }
        lk1 lk1Var = new lk1();
        lk1Var.p = d80Var;
        lk1Var.q = waVar;
        return lk1Var;
    }

    public static jd1 J(d80 d80Var) {
        d80Var.getClass();
        return new jd1(d80Var);
    }

    public static final qg K(t30... t30VarArr) {
        int i2 = x40.a;
        return new qg(t30VarArr.length == 0 ? xy.p : new oa(t30VarArr, 0), vy.p, -2, cd.p, 1);
    }

    public static void L(String str, String str2, final Throwable th) {
        Log.e(str, str2, th);
        try {
            FirebaseApp b2 = FirebaseApp.b();
            b2.a();
            FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) b2.d.a(FirebaseCrashlytics.class);
            if (firebaseCrashlytics == null) {
                throw new NullPointerException("FirebaseCrashlytics component is not present.");
            }
            final CrashlyticsCore crashlyticsCore = firebaseCrashlytics.a;
            CrashlyticsWorkers crashlyticsWorkers = crashlyticsCore.o;
            crashlyticsWorkers.a.b(new ip(crashlyticsCore, System.currentTimeMillis() - crashlyticsCore.d, str + ": " + str2));
            if (th == null) {
                Logger.a.f("A null value was passed to recordException. Ignoring.", null);
            } else {
                Map map = Collections.EMPTY_MAP;
                crashlyticsWorkers.a.a(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.f
                    public final /* synthetic */ Map r = Collections.EMPTY_MAP;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Map map2 = Collections.EMPTY_MAP;
                        CrashlyticsController crashlyticsController = CrashlyticsCore.this.g;
                        Thread currentThread = Thread.currentThread();
                        crashlyticsController.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = crashlyticsController.n;
                        if (crashlyticsUncaughtExceptionHandler == null || !crashlyticsUncaughtExceptionHandler.e.get()) {
                            long j2 = currentTimeMillis / 1000;
                            String g2 = crashlyticsController.g();
                            Logger logger = Logger.a;
                            if (g2 == null) {
                                logger.f("Tried to write a non-fatal exception while no session was open.", null);
                                return;
                            }
                            EventMetadata eventMetadata = new EventMetadata(g2, j2, map2);
                            SessionReportingCoordinator sessionReportingCoordinator = crashlyticsController.m;
                            sessionReportingCoordinator.getClass();
                            logger.e("Persisting non-fatal event for session ".concat(g2));
                            sessionReportingCoordinator.f(th, currentThread, "error", eventMetadata, false);
                        }
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    public static final f40 M(vr0 vr0Var, s80 s80Var) {
        return new f40(vr0Var, s80Var, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.zd N(defpackage.hb0 r26) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.N(hb0):zd");
    }

    public static final List Q(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(FacebookMediationAdapter.KEY_ID);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        rk0 p = xc.p();
        while (cursor.moveToNext()) {
            int i2 = cursor.getInt(columnIndex);
            int i3 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            string.getClass();
            String string2 = cursor.getString(columnIndex4);
            string2.getClass();
            p.add(new ce1(string, i2, i3, string2));
        }
        return fj.V0(xc.k(p));
    }

    public static final de1 R(uc1 uc1Var, String str, boolean z) {
        Cursor q0 = uc1Var.q0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = q0.getColumnIndex("seqno");
            int columnIndex2 = q0.getColumnIndex("cid");
            int columnIndex3 = q0.getColumnIndex(MediationMetaData.KEY_NAME);
            int columnIndex4 = q0.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (q0.moveToNext()) {
                    if (q0.getInt(columnIndex2) >= 0) {
                        int i2 = q0.getInt(columnIndex);
                        String string = q0.getString(columnIndex3);
                        String str2 = q0.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer valueOf = Integer.valueOf(i2);
                        string.getClass();
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i2), str2);
                    }
                }
                Collection values = treeMap.values();
                values.getClass();
                List Z0 = fj.Z0(values);
                Collection values2 = treeMap2.values();
                values2.getClass();
                de1 de1Var = new de1(str, z, Z0, fj.Z0(values2));
                q0.close();
                return de1Var;
            }
            q0.close();
            return null;
        } finally {
        }
    }

    public static int S(int i2, int i3, int i4) {
        double d2 = i2 * i3;
        return (int) Math.min(Math.pow(Math.min(1.0d, 97200.0d / d2), 0.25d) * 1.0d * d2 * Math.max(i4, 40), 2.147483647E9d);
    }

    public static Set T(Object obj) {
        Set singleton = Collections.singleton(obj);
        singleton.getClass();
        return singleton;
    }

    public static void U(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    public static void V(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            u6.u(view, charSequence);
            return;
        }
        rg1 rg1Var = rg1.z;
        if (rg1Var != null && rg1Var.p == view) {
            rg1.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new rg1(view, charSequence);
            return;
        }
        rg1 rg1Var2 = rg1.A;
        if (rg1Var2 != null && rg1Var2.p == view) {
            rg1Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002f, code lost:
    
        if (r6 == 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.a01 W(defpackage.t30 r8, defpackage.uo r9, int r10) {
        /*
            lg r0 = defpackage.mg.a
            r0.getClass()
            int r0 = defpackage.lg.b
            if (r10 >= r0) goto La
            goto Lb
        La:
            r0 = r10
        Lb:
            int r0 = r0 - r10
            boolean r1 = r8 instanceof defpackage.pg
            r2 = 1
            cd r3 = defpackage.cd.p
            if (r1 == 0) goto L3c
            r1 = r8
            pg r1 = (defpackage.pg) r1
            cd r4 = r1.r
            t30 r5 = r1.e()
            if (r5 == 0) goto L3c
            yt1 r8 = new yt1
            int r6 = r1.q
            r7 = -3
            if (r6 == r7) goto L2c
            r7 = -2
            if (r6 == r7) goto L2c
            if (r6 == 0) goto L2c
            r0 = r6
            goto L36
        L2c:
            r7 = 0
            if (r4 != r3) goto L33
            if (r6 != 0) goto L36
        L31:
            r0 = r7
            goto L36
        L33:
            if (r10 != 0) goto L31
            r0 = r2
        L36:
            jo r1 = r1.p
            r8.<init>(r0, r4, r1, r5)
            goto L44
        L3c:
            yt1 r1 = new yt1
            vy r4 = defpackage.vy.p
            r1.<init>(r0, r3, r4, r8)
            r8 = r1
        L44:
            java.lang.Object r0 = r8.c
            cd r0 = (defpackage.cd) r0
            int r1 = r8.a
            q81 r10 = a(r10, r1, r0)
            java.lang.Object r0 = r8.d
            jo r0 = (defpackage.jo) r0
            java.lang.Object r8 = r8.b
            t30 r8 = (defpackage.t30) r8
            og r1 = new og
            r3 = 0
            r4 = 7
            r1.<init>(r8, r10, r3, r4)
            jo r8 = defpackage.xc.L(r9, r0)
            ta1 r9 = new ta1
            r9.<init>(r8, r2)
            xo r8 = defpackage.xo.p
            r9.d0(r8, r9, r1)
            a01 r8 = new a01
            r8.<init>(r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.W(t30, uo, int):a01");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object X(defpackage.t30 r6, defpackage.sn r7) {
        /*
            my r0 = defpackage.zu0.g
            boolean r1 = r7 instanceof defpackage.d50
            if (r1 == 0) goto L15
            r1 = r7
            d50 r1 = (defpackage.d50) r1
            int r2 = r1.r
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.r = r2
            goto L1a
        L15:
            d50 r1 = new d50
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.q
            int r2 = r1.r
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            w11 r6 = r1.p
            defpackage.kr1.K(r7)
            goto L4e
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            return r3
        L30:
            defpackage.kr1.K(r7)
            w11 r7 = new w11
            r7.<init>()
            r7.p = r0
            y40 r2 = new y40
            r5 = 2
            r2.<init>(r7, r5)
            r1.p = r7
            r1.r = r4
            java.lang.Object r6 = r6.collect(r2, r1)
            vo r1 = defpackage.vo.p
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r6 = r7
        L4e:
            java.lang.Object r6 = r6.p
            if (r6 == r0) goto L53
            return r6
        L53:
            java.lang.String r6 = "Flow is empty"
            defpackage.w31.k(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.X(t30, sn):java.lang.Object");
    }

    public static void Y(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(fo.m(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        ef0.A0(classCastException, oi1.class.getName());
        throw classCastException;
    }

    public static Object Z(s80 s80Var, Object obj, rn rnVar) {
        s80Var.getClass();
        jo context = rnVar.getContext();
        Object ff0Var = context == vy.p ? new ff0(rnVar) : new gf0(rnVar, context);
        f(2, s80Var);
        return s80Var.invoke(obj, ff0Var);
    }

    public static final q81 a(int i2, int i3, cd cdVar) {
        if (i2 < 0) {
            t0.h(ev.m(i2, "replay cannot be negative, but was "));
            return null;
        }
        if (i3 < 0) {
            t0.h(ev.m(i3, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i2 <= 0 && i3 <= 0 && cdVar != cd.p) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + cdVar).toString());
        }
        int i4 = i3 + i2;
        if (i4 < 0) {
            i4 = DescriptorProtos.Edition.EDITION_MAX_VALUE;
        }
        return new q81(i2, i4, cdVar);
    }

    public static /* synthetic */ q81 b(int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return a(i2, i3, cd.p);
    }

    public static final void c(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static int d(int i2) {
        return i2 % 16 > 0 ? ((i2 / 16) * 16) + 16 : i2;
    }

    public static Map e(LinkedHashMap linkedHashMap) {
        if (!(linkedHashMap instanceof mi0)) {
            return linkedHashMap;
        }
        Y(linkedHashMap, "kotlin.collections.MutableMap");
        throw null;
    }

    public static void f(int i2, Object obj) {
        if (obj == null || E(i2, obj)) {
            return;
        }
        Y(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static t30 g(t30 t30Var, int i2) {
        cd cdVar;
        if (i2 < 0 && i2 != -2 && i2 != -1) {
            t0.h(ev.m(i2, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i2 == -1) {
            i2 = 0;
            cdVar = cd.q;
        } else {
            cdVar = cd.p;
        }
        return t30Var instanceof f90 ? ((f90) t30Var).a(vy.p, i2, cdVar) : new sg(t30Var, i2, cdVar, 2);
    }

    public static d81 h(d81 d81Var) {
        sn0 sn0Var = d81Var.p;
        sn0Var.b();
        return sn0Var.x > 0 ? d81Var : d81.q;
    }

    public static void i(long j2, bd bdVar, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            t0.k("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((xd) arrayList4.get(i9)).e() < i8) {
                t0.k("Failed requirement.");
                return;
            }
        }
        xd xdVar = (xd) arrayList.get(i3);
        xd xdVar2 = (xd) arrayList4.get(i4 - 1);
        if (i8 == xdVar.e()) {
            int intValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            xd xdVar3 = (xd) arrayList4.get(i10);
            i5 = i10;
            i6 = intValue;
            xdVar = xdVar3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (xdVar.i(i8) == xdVar2.i(i8)) {
            int min = Math.min(xdVar.e(), xdVar2.e());
            int i11 = 0;
            for (int i12 = i8; i12 < min && xdVar.i(i12) == xdVar2.i(i12); i12++) {
                i11++;
            }
            long j4 = (bdVar.q / 4) + j2 + 2 + i11 + 1;
            bdVar.Y(-i11);
            bdVar.Y(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                bdVar.Y(xdVar.i(i8) & Function.USE_VARARGS);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((xd) arrayList4.get(i5)).e()) {
                    bdVar.Y(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    t0.o("Check failed.");
                    return;
                }
            }
            bd bdVar2 = new bd();
            bdVar.Y(((int) ((bdVar2.q / 4) + j4)) * (-1));
            i(j4, bdVar2, i13, arrayList4, i5, i4, arrayList5);
            bdVar.L(bdVar2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((xd) arrayList4.get(i15 - 1)).i(i8) != ((xd) arrayList4.get(i15)).i(i8)) {
                i14++;
            }
        }
        long j5 = (bdVar.q / 4) + j2 + 2 + (i14 * 2);
        bdVar.Y(i14);
        bdVar.Y(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int i17 = ((xd) arrayList4.get(i16)).i(i8);
            if (i16 == i5 || i17 != ((xd) arrayList4.get(i16 - 1)).i(i8)) {
                bdVar.Y(i17 & Function.USE_VARARGS);
            }
        }
        bd bdVar3 = new bd();
        int i18 = i5;
        while (i18 < i4) {
            byte i19 = ((xd) arrayList4.get(i18)).i(i8);
            int i20 = i18 + 1;
            int i21 = i20;
            while (true) {
                if (i21 >= i4) {
                    i21 = i4;
                    break;
                } else if (i19 != ((xd) arrayList4.get(i21)).i(i8)) {
                    break;
                } else {
                    i21++;
                }
            }
            if (i20 == i21 && i8 + 1 == ((xd) arrayList4.get(i18)).e()) {
                bdVar.Y(((Number) arrayList5.get(i18)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i21;
            } else {
                bdVar.Y(((int) ((bdVar3.q / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i21;
                i(j3, bdVar3, i8 + 1, arrayList, i18, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i18 = i7;
            arrayList5 = arrayList3;
        }
        bdVar.L(bdVar3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable m(defpackage.t30 r5, defpackage.v30 r6, defpackage.sn r7) {
        /*
            boolean r0 = r7 instanceof defpackage.i40
            if (r0 == 0) goto L13
            r0 = r7
            i40 r0 = (defpackage.i40) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            i40 r0 = new i40
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.q
            int r1 = r0.r
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            w11 r5 = r0.p
            defpackage.kr1.K(r7)     // Catch: java.lang.Throwable -> L28
            goto L4b
        L28:
            r6 = move-exception
            goto L4e
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r5)
            return r2
        L30:
            defpackage.kr1.K(r7)
            w11 r7 = new w11
            r7.<init>()
            k40 r1 = new k40     // Catch: java.lang.Throwable -> L4c
            r4 = 0
            r1.<init>(r4, r6, r7)     // Catch: java.lang.Throwable -> L4c
            r0.p = r7     // Catch: java.lang.Throwable -> L4c
            r0.r = r3     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r5 = r5.collect(r1, r0)     // Catch: java.lang.Throwable -> L4c
            vo r6 = defpackage.vo.p
            if (r5 != r6) goto L4b
            return r6
        L4b:
            return r2
        L4c:
            r6 = move-exception
            r5 = r7
        L4e:
            java.lang.Object r5 = r5.p
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto L5a
            boolean r7 = r5.equals(r6)
            if (r7 != 0) goto L7c
        L5a:
            jo r7 = r0.getContext()
            wa r0 = defpackage.wa.v
            ho r7 = r7.get(r0)
            dg0 r7 = (defpackage.dg0) r7
            if (r7 == 0) goto L7d
            boolean r0 = r7.isCancelled()
            if (r0 != 0) goto L6f
            goto L7d
        L6f:
            java.util.concurrent.CancellationException r7 = r7.k()
            if (r7 == 0) goto L7d
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L7c
            goto L7d
        L7c:
            throw r6
        L7d:
            if (r5 != 0) goto L80
            return r6
        L80:
            boolean r7 = r6 instanceof java.util.concurrent.CancellationException
            if (r7 == 0) goto L88
            defpackage.sc.e(r5, r6)
            throw r5
        L88:
            defpackage.sc.e(r6, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.m(t30, v30, sn):java.io.Serializable");
    }

    public static final void n(WorkDatabase workDatabase, jl jlVar, vq1 vq1Var) {
        int i2;
        workDatabase.getClass();
        jlVar.getClass();
        vq1Var.getClass();
        ArrayList s0 = gj.s0(vq1Var);
        int i3 = 0;
        while (!s0.isEmpty()) {
            List list = ((vq1) lj.A0(s0)).b;
            if (list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (!((yu0) it.next()).b.j.h.isEmpty() && (i2 = i2 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            i3 += i2;
        }
        if (i3 == 0) {
            return;
        }
        wr1 wr1Var = (wr1) workDatabase.workSpecDao();
        wr1Var.getClass();
        z31 j2 = z31.j(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = wr1Var.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j2, (CancellationSignal) null);
        try {
            int i4 = query.moveToFirst() ? query.getInt(0) : 0;
            query.close();
            j2.k();
            int i5 = jlVar.i;
            if (i4 + i3 <= i5) {
                return;
            }
            t0.k(fo.p(ev.v("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", i5, ";\nalready enqueued count: ", i4, ";\ncurrent enqueue operation count: "), i3, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        } catch (Throwable th) {
            query.close();
            j2.k();
            throw th;
        }
    }

    public static void o(Object obj) {
        if (obj != null) {
            return;
        }
        al1.g("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void p(int i2) {
        if (2 > i2 || i2 >= 37) {
            te0.n(fo.t(i2, "radix ", " was not in valid range "), new xe0(2, 36, 1));
        }
    }

    public static final Object q(t30 t30Var, s80 s80Var, hd1 hd1Var) {
        int i2 = x40.a;
        Object collect = g(new wg(new w40(s80Var, null, 0), t30Var, vy.p, -2, cd.p), 0).collect(xs0.p, hd1Var);
        ak1 ak1Var = ak1.a;
        vo voVar = vo.p;
        if (collect != voVar) {
            collect = ak1Var;
        }
        return collect == voVar ? collect : ak1Var;
    }

    public static final void r(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + i3 + ").");
    }

    public static MediaFormat s(int i2, int i3, int i4) {
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i2, i4);
        createAudioFormat.setInteger("aac-profile", 2);
        createAudioFormat.setInteger("channel-mask", i3);
        createAudioFormat.setInteger("channel-count", i4);
        createAudioFormat.setInteger("bitrate", 128000);
        createAudioFormat.setInteger("max-input-size", 262144);
        return createAudioFormat;
    }

    public static MediaFormat t(int i2, int i3, int i4, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (i4 <= 0) {
            i4 = 30;
        }
        int S = z ? S(i2, i3, i4) : (int) Math.max(i4 * 0.4f * i2 * i3, i2 * 25 * i3);
        int d2 = d(i2);
        int d3 = d(i3);
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities != null ? codecCapabilities.getVideoCapabilities() : null;
        if (videoCapabilities != null) {
            if (i2 % 2 == 0 && i3 % 2 == 0) {
                try {
                    if (!videoCapabilities.isSizeSupported(i2, i3)) {
                        i2 = d2;
                        i3 = d3;
                    }
                    d2 = i2;
                    d3 = i3;
                } catch (Exception unused) {
                }
            }
            Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
            if (bitrateRange != null) {
                S = bitrateRange.clamp(Integer.valueOf(S)).intValue();
            }
        }
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, d2, d3);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", S);
        createVideoFormat.setInteger("frame-rate", i4);
        createVideoFormat.setInteger("i-frame-interval", 2);
        if (z && codecCapabilities != null) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29) {
                createVideoFormat.setInteger("max-bframes", 0);
            }
            if (i5 >= 29 && (codecProfileLevelArr = codecCapabilities.profileLevels) != null) {
                int i6 = -1;
                int i7 = -1;
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                    int i8 = codecProfileLevel.profile;
                    if (i8 == 8) {
                        i6 = Math.max(i6, codecProfileLevel.level);
                    } else if (i8 == 2) {
                        i7 = Math.max(i7, codecProfileLevel.level);
                    }
                }
                if (i6 > 0) {
                    createVideoFormat.setInteger("profile", 8);
                    createVideoFormat.setInteger("level", i6);
                } else if (i7 > 0) {
                    createVideoFormat.setInteger("profile", 2);
                    createVideoFormat.setInteger("level", i7);
                }
            }
            MediaCodecInfo.EncoderCapabilities encoderCapabilities = codecCapabilities.getEncoderCapabilities();
            if (encoderCapabilities != null && encoderCapabilities.isBitrateModeSupported(1)) {
                createVideoFormat.setInteger("bitrate-mode", 1);
            }
        }
        return createVideoFormat;
    }

    public static final boolean u(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static InvocationHandler v() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                b20.i(e2);
                return null;
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object w(defpackage.t30 r7, defpackage.rn r8) {
        /*
            my r0 = defpackage.zu0.g
            boolean r1 = r8 instanceof defpackage.a50
            if (r1 == 0) goto L15
            r1 = r8
            a50 r1 = (defpackage.a50) r1
            int r2 = r1.s
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.s = r2
            goto L1a
        L15:
            a50 r1 = new a50
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.r
            int r2 = r1.s
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            y40 r7 = r1.q
            w11 r2 = r1.p
            defpackage.kr1.K(r8)     // Catch: defpackage.d -> L2c
            goto L62
        L2c:
            r8 = move-exception
            goto L57
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r7)
            return r3
        L34:
            defpackage.kr1.K(r8)
            w11 r2 = new w11
            r2.<init>()
            r2.p = r0
            y40 r8 = new y40
            r5 = 0
            r8.<init>(r2, r5)
            r1.p = r2     // Catch: defpackage.d -> L53
            r1.q = r8     // Catch: defpackage.d -> L53
            r1.s = r4     // Catch: defpackage.d -> L53
            java.lang.Object r7 = r7.collect(r8, r1)     // Catch: defpackage.d -> L53
            vo r8 = defpackage.vo.p
            if (r7 != r8) goto L62
            return r8
        L53:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L57:
            java.lang.Object r4 = r8.p
            if (r4 != r7) goto L6d
            jo r7 = r1.getContext()
            defpackage.fu1.o(r7)
        L62:
            java.lang.Object r7 = r2.p
            if (r7 == r0) goto L67
            return r7
        L67:
            java.lang.String r7 = "Expected at least one element"
            defpackage.w31.k(r7)
            return r3
        L6d:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.w(t30, rn):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object x(defpackage.t30 r6, defpackage.s80 r7, defpackage.rn r8) {
        /*
            my r0 = defpackage.zu0.g
            boolean r1 = r8 instanceof defpackage.b50
            if (r1 == 0) goto L15
            r1 = r8
            b50 r1 = (defpackage.b50) r1
            int r2 = r1.s
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.s = r2
            goto L1a
        L15:
            b50 r1 = new b50
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.r
            int r2 = r1.s
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            k40 r6 = r1.q
            w11 r7 = r1.p
            defpackage.kr1.K(r8)     // Catch: defpackage.d -> L2c
            goto L64
        L2c:
            r8 = move-exception
            goto L59
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            return r3
        L34:
            defpackage.kr1.K(r8)
            w11 r8 = new w11
            r8.<init>()
            r8.p = r0
            k40 r2 = new k40
            r5 = 2
            r2.<init>(r5, r7, r8)
            r1.p = r8     // Catch: defpackage.d -> L55
            r1.q = r2     // Catch: defpackage.d -> L55
            r1.s = r4     // Catch: defpackage.d -> L55
            java.lang.Object r6 = r6.collect(r2, r1)     // Catch: defpackage.d -> L55
            vo r7 = defpackage.vo.p
            if (r6 != r7) goto L53
            return r7
        L53:
            r7 = r8
            goto L64
        L55:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r2
        L59:
            java.lang.Object r2 = r8.p
            if (r2 != r6) goto L6f
            jo r6 = r1.getContext()
            defpackage.fu1.o(r6)
        L64:
            java.lang.Object r6 = r7.p
            if (r6 == r0) goto L69
            return r6
        L69:
            java.lang.String r6 = "Expected at least one element matching the predicate"
            defpackage.w31.k(r6)
            return r3
        L6f:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.x(t30, s80, rn):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object y(defpackage.t30 r5, defpackage.sn r6) {
        /*
            boolean r0 = r6 instanceof defpackage.c50
            if (r0 == 0) goto L13
            r0 = r6
            c50 r0 = (defpackage.c50) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            c50 r0 = new c50
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            y40 r5 = r0.q
            w11 r1 = r0.p
            defpackage.kr1.K(r6)     // Catch: defpackage.d -> L29
            goto L5d
        L29:
            r6 = move-exception
            goto L52
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r5)
            r5 = 0
            return r5
        L32:
            defpackage.kr1.K(r6)
            w11 r1 = new w11
            r1.<init>()
            y40 r6 = new y40
            r6.<init>(r1, r2)
            r0.p = r1     // Catch: defpackage.d -> L4e
            r0.q = r6     // Catch: defpackage.d -> L4e
            r0.s = r2     // Catch: defpackage.d -> L4e
            java.lang.Object r5 = r5.collect(r6, r0)     // Catch: defpackage.d -> L4e
            vo r6 = defpackage.vo.p
            if (r5 != r6) goto L5d
            return r6
        L4e:
            r5 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L52:
            java.lang.Object r2 = r6.p
            if (r2 != r5) goto L60
            jo r5 = r0.getContext()
            defpackage.fu1.o(r5)
        L5d:
            java.lang.Object r5 = r1.p
            return r5
        L60:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi1.y(t30, sn):java.lang.Object");
    }

    public static final t30 z(n81 n81Var, jo joVar, int i2, cd cdVar) {
        return ((i2 == 0 || i2 == -3) && cdVar == cd.p) ? n81Var : new sg(i2, cdVar, joVar, n81Var);
    }

    public abstract void O(w wVar, w wVar2);

    public abstract void P(w wVar, Thread thread);

    public abstract boolean j(x xVar, q qVar, q qVar2);

    public abstract boolean k(x xVar, Object obj, Object obj2);

    public abstract boolean l(x xVar, w wVar, w wVar2);
}
