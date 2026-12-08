package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.e;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzer;
import com.google.android.gms.internal.play_billing.zzes;
import com.google.android.gms.internal.play_billing.zzim;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.serialization.json.JsonObject;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class sc {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final my b = new my("CLOSED", 2);
    public static final my c = new my("COMPLETING_ALREADY", 2);
    public static final my d = new my("COMPLETING_WAITING_CHILDREN", 2);
    public static final my e = new my("COMPLETING_RETRY", 2);
    public static final my f = new my("TOO_LATE_TO_CANCEL", 2);
    public static final my g = new my("SEALED", 2);
    public static final ty h = new ty(false);
    public static final ty i = new ty(true);
    public static final po j = new po(26);
    public static final my k = new my("NO_THREAD_ELEMENTS", 2);
    public static final eb l = new eb(13);
    public static final eb m = new eb(14);
    public static final eb n = new eb(15);

    public static float A(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? mx.b(edgeEffect) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public static boolean D(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i2 != 130) {
                t0.k("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static int E(int i2, int i3, int i4) {
        if ((i3 & 8) != 0) {
            i2--;
        }
        if (i4 <= i2) {
            return i2 - i4;
        }
        b20.l(fo.j("PROTOCOL_ERROR padding ", i4, i2, " > remaining length "));
        return 0;
    }

    public static int F(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                t0.k("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object, java.util.Map] */
    public static final void G(Context context) {
        LinkedHashMap linkedHashMap;
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            cm0.e().a(xq1.a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(t6.a.a(context), "androidx.work.workdb");
            String[] strArr = xq1.b;
            int M = zn0.M(strArr.length);
            if (M < 16) {
                M = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(M);
            for (String str : strArr) {
                linkedHashMap2.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            if (linkedHashMap2.isEmpty()) {
                ?? singletonMap = Collections.singletonMap(databasePath2, file);
                singletonMap.getClass();
                linkedHashMap = singletonMap;
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                linkedHashMap3.put(databasePath2, file);
                linkedHashMap = linkedHashMap3;
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        cm0.e().j(xq1.a, "Over-writing contents of " + file3);
                    }
                    cm0.e().a(xq1.a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    public static int H(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        t0.k("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static jo I(ho hoVar, io ioVar) {
        ioVar.getClass();
        return ef0.J(hoVar.getKey(), ioVar) ? vy.p : hoVar;
    }

    public static void J(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static float K(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return mx.c(edgeEffect, f2, f3);
        }
        edgeEffect.onPull(f2, f3);
        return f2;
    }

    public static int P(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static jo Q(ho hoVar, jo joVar) {
        joVar.getClass();
        return joVar == vy.p ? hoVar : (jo) joVar.fold(hoVar, new eb(3));
    }

    public static final Object T(rg0 rg0Var, String str, JsonObject jsonObject, vi0 vi0Var) {
        rg0Var.getClass();
        str.getClass();
        return new bi0(rg0Var, jsonObject, str, vi0Var.getDescriptor()).s(vi0Var);
    }

    public static final void U(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static final void V(jo joVar, Object obj) {
        if (obj == k) {
            return;
        }
        if (!(obj instanceof kf1)) {
            joVar.fold(null, m).getClass();
            te0.y();
            return;
        }
        co[] coVarArr = ((kf1) obj).b;
        int length = coVarArr.length - 1;
        if (length < 0) {
            return;
        }
        co coVar = coVarArr[length];
        throw null;
    }

    public static String W(Throwable th) {
        th.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        stringWriter2.getClass();
        return stringWriter2;
    }

    public static final Object X(jo joVar) {
        Object fold = joVar.fold(0, l);
        fold.getClass();
        return fold;
    }

    public static final Object Z(Object obj) {
        td0 td0Var;
        ud0 ud0Var = obj instanceof ud0 ? (ud0) obj : null;
        return (ud0Var == null || (td0Var = ud0Var.a) == null) ? obj : td0Var;
    }

    public static final int a(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static final Object a0(jo joVar, Object obj) {
        if (obj == null) {
            obj = X(joVar);
        }
        if (obj == 0) {
            return k;
        }
        if (obj instanceof Integer) {
            return joVar.fold(new kf1(((Number) obj).intValue(), joVar), n);
        }
        te0.y();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0080 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0083 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(java.util.List r6, defpackage.xq r7, defpackage.sn r8) {
        /*
            boolean r0 = r8 instanceof defpackage.rq
            if (r0 == 0) goto L13
            r0 = r8
            rq r0 = (defpackage.rq) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            rq r0 = new rq
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.r
            int r1 = r0.s
            r2 = 0
            r3 = 2
            r4 = 1
            vo r5 = defpackage.vo.p
            if (r1 == 0) goto L41
            if (r1 == r4) goto L39
            if (r1 != r3) goto L33
            java.util.Iterator r6 = r0.q
            java.io.Serializable r7 = r0.p
            w11 r7 = (defpackage.w11) r7
            defpackage.kr1.K(r8)     // Catch: java.lang.Throwable -> L31
            goto L63
        L31:
            r8 = move-exception
            goto L7c
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            return r2
        L39:
            java.io.Serializable r6 = r0.p
            java.util.List r6 = (java.util.List) r6
            defpackage.kr1.K(r8)
            goto L5a
        L41:
            defpackage.kr1.K(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            tq r1 = new tq
            r1.<init>(r6, r8, r2)
            r0.p = r8
            r0.s = r4
            java.lang.Object r6 = r7.a(r1, r0)
            if (r6 != r5) goto L59
            goto L91
        L59:
            r6 = r8
        L5a:
            w11 r7 = new w11
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L63:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L89
            java.lang.Object r8 = r6.next()
            o80 r8 = (defpackage.o80) r8
            r0.p = r7     // Catch: java.lang.Throwable -> L31
            r0.q = r6     // Catch: java.lang.Throwable -> L31
            r0.s = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L31
            if (r8 != r5) goto L63
            goto L91
        L7c:
            java.lang.Object r1 = r7.p
            if (r1 != 0) goto L83
            r7.p = r8
            goto L63
        L83:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            e(r1, r8)
            goto L63
        L89:
            java.lang.Object r6 = r7.p
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L92
            ak1 r5 = defpackage.ak1.a
        L91:
            return r5
        L92:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc.b(java.util.List, xq, sn):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v27, types: [int] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b0(android.content.Context r18, java.util.concurrent.Executor r19, defpackage.ry0 r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc.b0(android.content.Context, java.util.concurrent.Executor, ry0, boolean):void");
    }

    public static final String c(Object[] objArr, int i2, int i3, g0 g0Var) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == g0Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static Bundle c0(zzes zzesVar, zzim zzimVar) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("REQUEST_METADATA", zzesVar.b());
        bundle.putByteArray("REQUEST_PARAMS", zzimVar.b());
        return bundle;
    }

    public static final void d(bz bzVar) {
        bzVar.getClass();
        if ((bzVar instanceof jh0 ? (jh0) bzVar : null) != null) {
            return;
        }
        w31.i(x11.a(bzVar.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
    }

    public static zzes d0(Context context, String str) {
        String str2;
        zzer r = zzes.r();
        r.d();
        zzes.v((zzes) r.q);
        r.d();
        zzes.w((zzes) r.q);
        String packageName = context.getPackageName();
        r.d();
        zzes.t((zzes) r.q, packageName);
        r.d();
        zzes.u((zzes) r.q, str);
        try {
            str2 = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            zzc.j("DelegationApiParamsBuilder", "No version code is found!");
            str2 = null;
        }
        if (str2 != null) {
            r.d();
            zzes.s((zzes) r.q, str2);
        }
        return (zzes) r.c();
    }

    public static void e(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = vf0.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = nw0.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static void f(StringBuilder sb, Object obj, o80 o80Var) {
        if (o80Var != null) {
            sb.append((CharSequence) o80Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static final ah0 g(zs zsVar) {
        zsVar.getClass();
        ah0 ah0Var = zsVar instanceof ah0 ? (ah0) zsVar : null;
        if (ah0Var != null) {
            return ah0Var;
        }
        w31.i(x11.a(zsVar.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(defpackage.py0 r4, defpackage.d80 r5, defpackage.sn r6) {
        /*
            boolean r0 = r6 instanceof defpackage.ny0
            if (r0 == 0) goto L13
            r0 = r6
            ny0 r0 = (defpackage.ny0) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            ny0 r0 = new ny0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.q
            int r1 = r0.r
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            d80 r5 = r0.p
            defpackage.kr1.K(r6)     // Catch: java.lang.Throwable -> L28
            goto L62
        L28:
            r4 = move-exception
            goto L68
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            return r2
        L30:
            defpackage.kr1.K(r6)
            jo r6 = r0.getContext()
            wa r1 = defpackage.wa.v
            ho r6 = r6.get(r1)
            if (r6 != r4) goto L6c
            r0.p = r5     // Catch: java.lang.Throwable -> L28
            r0.r = r3     // Catch: java.lang.Throwable -> L28
            tf r6 = new tf     // Catch: java.lang.Throwable -> L28
            rn r0 = defpackage.oi1.D(r0)     // Catch: java.lang.Throwable -> L28
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L28
            r6.r()     // Catch: java.lang.Throwable -> L28
            fl0 r0 = new fl0     // Catch: java.lang.Throwable -> L28
            r0.<init>(r6, r3)     // Catch: java.lang.Throwable -> L28
            oy0 r4 = (defpackage.oy0) r4     // Catch: java.lang.Throwable -> L28
            r4.e0(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r4 = r6.q()     // Catch: java.lang.Throwable -> L28
            vo r6 = defpackage.vo.p
            if (r4 != r6) goto L62
            return r6
        L62:
            r5.invoke()
            ak1 r4 = defpackage.ak1.a
            return r4
        L68:
            r5.invoke()
            throw r4
        L6c:
            java.lang.String r4 = "awaitClose() can only be invoked from the producer context"
            defpackage.t0.o(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc.h(py0, d80, sn):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r10.bottom <= r12.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0071, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r9 == 17) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (r9 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        r11 = F(r9, r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r9 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r9 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r9 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r9 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        r9 = r12.bottom;
        r10 = r10.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r11 >= java.lang.Math.max(1, r9 - r10)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        defpackage.t0.k("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r9 = r12.right;
        r10 = r10.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r9 = r10.top;
        r10 = r12.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r9 = r10.left;
        r10 = r12.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0031, code lost:
    
        if (r10.right <= r12.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0038, code lost:
    
        if (r10.top >= r12.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003f, code lost:
    
        if (r10.left >= r12.right) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean i(int r9, android.graphics.Rect r10, android.graphics.Rect r11, android.graphics.Rect r12) {
        /*
            boolean r0 = j(r9, r10, r11)
            boolean r1 = j(r9, r10, r12)
            r2 = 0
            if (r1 != 0) goto L72
            if (r0 != 0) goto Lf
            goto L72
        Lf:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r3 = 33
            r4 = 66
            r5 = 17
            r6 = 1
            if (r9 == r5) goto L3b
            if (r9 == r3) goto L34
            if (r9 == r4) goto L2d
            if (r9 != r1) goto L29
            int r7 = r10.bottom
            int r8 = r12.top
            if (r7 > r8) goto L71
            goto L41
        L29:
            defpackage.t0.k(r0)
            return r2
        L2d:
            int r7 = r10.right
            int r8 = r12.left
            if (r7 > r8) goto L71
            goto L41
        L34:
            int r7 = r10.top
            int r8 = r12.bottom
            if (r7 < r8) goto L71
            goto L41
        L3b:
            int r7 = r10.left
            int r8 = r12.right
            if (r7 < r8) goto L71
        L41:
            if (r9 == r5) goto L71
            if (r9 != r4) goto L46
            goto L71
        L46:
            int r11 = F(r9, r10, r11)
            if (r9 == r5) goto L66
            if (r9 == r3) goto L61
            if (r9 == r4) goto L5c
            if (r9 != r1) goto L58
            int r9 = r12.bottom
            int r10 = r10.bottom
        L56:
            int r9 = r9 - r10
            goto L6b
        L58:
            defpackage.t0.k(r0)
            return r2
        L5c:
            int r9 = r12.right
            int r10 = r10.right
            goto L56
        L61:
            int r9 = r10.top
            int r10 = r12.top
            goto L56
        L66:
            int r9 = r10.left
            int r10 = r12.left
            goto L56
        L6b:
            int r9 = java.lang.Math.max(r6, r9)
            if (r11 >= r9) goto L72
        L71:
            return r6
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc.i(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j(int r2, android.graphics.Rect r3, android.graphics.Rect r4) {
        /*
            r0 = 17
            r1 = 0
            if (r2 == r0) goto L25
            r0 = 33
            if (r2 == r0) goto L18
            r0 = 66
            if (r2 == r0) goto L25
            r0 = 130(0x82, float:1.82E-43)
            if (r2 != r0) goto L12
            goto L18
        L12:
            java.lang.String r2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            defpackage.t0.k(r2)
            return r1
        L18:
            int r2 = r4.right
            int r0 = r3.left
            if (r2 < r0) goto L33
            int r2 = r4.left
            int r3 = r3.right
            if (r2 > r3) goto L33
            goto L31
        L25:
            int r2 = r4.bottom
            int r0 = r3.top
            if (r2 < r0) goto L33
            int r2 = r4.top
            int r3 = r3.bottom
            if (r2 > r3) goto L33
        L31:
            r2 = 1
            return r2
        L33:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc.j(int, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static final Boolean k(boolean z) {
        return Boolean.valueOf(z);
    }

    public static int o(Context context, String str) {
        int noteProxyOpNoThrow;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) != -1) {
            String permissionToOp = AppOpsManager.permissionToOp(str);
            if (permissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int myUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (myUid2 != myUid || !Objects.equals(packageName2, packageName)) {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                } else if (Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    noteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(permissionToOp, Binder.getCallingUid(), packageName);
                    if (noteProxyOpNoThrow == 0) {
                        noteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(permissionToOp, myUid, v9.c(context)) : 1;
                    }
                } else {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                }
                if (noteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final void s(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                e(th, th2);
            }
        }
    }

    public static int t(m11 m11Var, xx xxVar, View view, View view2, e eVar, boolean z) {
        if (eVar.v() == 0 || m11Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(e.G(view) - e.G(view2)) + 1;
        }
        return Math.min(xxVar.l(), xxVar.b(view2) - xxVar.e(view));
    }

    public static int u(m11 m11Var, xx xxVar, View view, View view2, e eVar, boolean z, boolean z2) {
        if (eVar.v() == 0 || m11Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (m11Var.b() - Math.max(e.G(view), e.G(view2))) - 1) : Math.max(0, Math.min(e.G(view), e.G(view2)));
        if (z) {
            return Math.round((max * (Math.abs(xxVar.b(view2) - xxVar.e(view)) / (Math.abs(e.G(view) - e.G(view2)) + 1))) + (xxVar.k() - xxVar.e(view)));
        }
        return max;
    }

    public static int v(m11 m11Var, xx xxVar, View view, View view2, e eVar, boolean z) {
        if (eVar.v() == 0 || m11Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return m11Var.b();
        }
        return (int) (((xxVar.b(view2) - xxVar.e(view)) / (Math.abs(e.G(view) - e.G(view2)) + 1)) * m11Var.b());
    }

    public static String w(wd wdVar) {
        StringBuilder sb = new StringBuilder(wdVar.size());
        for (int i2 = 0; i2 < wdVar.size(); i2++) {
            byte b2 = wdVar.b(i2);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) b2);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final Object x(g61 g61Var, long j2, s80 s80Var) {
        while (true) {
            if (g61Var.r >= j2 && !g61Var.d()) {
                return g61Var;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = cl.p;
            Object obj = atomicReferenceFieldUpdater.get(g61Var);
            my myVar = b;
            if (obj == myVar) {
                return myVar;
            }
            g61 g61Var2 = (g61) ((cl) obj);
            if (g61Var2 == null) {
                g61Var2 = (g61) s80Var.invoke(Long.valueOf(g61Var.r + 1), g61Var);
                while (!atomicReferenceFieldUpdater.compareAndSet(g61Var, null, g61Var2)) {
                    if (atomicReferenceFieldUpdater.get(g61Var) != null) {
                        break;
                    }
                }
                if (g61Var.d()) {
                    g61Var.e();
                }
            }
            g61Var = g61Var2;
        }
    }

    public static Object y(ho hoVar, Object obj, s80 s80Var) {
        s80Var.getClass();
        return s80Var.invoke(obj, hoVar);
    }

    public static ho z(ho hoVar, io ioVar) {
        ioVar.getClass();
        if (ef0.J(hoVar.getKey(), ioVar)) {
            return hoVar;
        }
        return null;
    }

    public int B(View view) {
        return 0;
    }

    public int C() {
        return 0;
    }

    public abstract void M(int i2);

    public abstract void N(View view, int i2, int i3);

    public abstract void O(View view, float f2, float f3);

    public abstract void R(p0 p0Var, p0 p0Var2);

    public abstract void S(p0 p0Var, Thread thread);

    public abstract boolean Y(View view, int i2);

    public abstract boolean l(q0 q0Var, m0 m0Var, m0 m0Var2);

    public abstract boolean m(q0 q0Var, Object obj, Object obj2);

    public abstract boolean n(q0 q0Var, p0 p0Var, p0 p0Var2);

    public abstract int p(View view, int i2);

    public abstract int q(View view, int i2);

    public abstract List r(String str, List list);

    public void L(View view, int i2) {
    }
}
