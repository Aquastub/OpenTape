package defpackage;

import android.app.UiModeManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import com.owner.tapee.R;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class zu0 implements bz, yk {
    public static final float[][] b = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] c = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] d = {95.047f, 100.0f, 108.883f};
    public static final float[][] e = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final String[] f = {"standard", "accelerate", "decelerate", "linear"};
    public static final my g = new my("NULL", 2);
    public static final my h = new my("UNINITIALIZED", 2);
    public static final my i = new my("STATE_REG", 2);
    public static final my j = new my("STATE_COMPLETED", 2);
    public static final my k = new my("STATE_CANCELLED", 2);
    public static final my l = new my("NO_RESULT", 2);
    public static final my m = new my("PARAM_CLAUSE_0", 2);
    public static boolean n = false;
    public static Method o = null;
    public static boolean p = false;
    public static Field q;
    public static UiModeManager r;
    public final /* synthetic */ int a;

    public /* synthetic */ zu0(int i2) {
        this.a = i2;
    }

    public static final ExecutorService F(boolean z) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new kl(z));
        newFixedThreadPool.getClass();
        return newFixedThreadPool;
    }

    public static final void G(View view) {
        view.getClass();
        v61 V = vs.V(new wm1(view, null));
        while (V.hasNext()) {
            View view2 = (View) V.next();
            uw0 uw0Var = (uw0) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (uw0Var == null) {
                uw0Var = new uw0();
                view2.setTag(R.id.pooling_container_listener_holder_tag, uw0Var);
            }
            ArrayList arrayList = uw0Var.a;
            arrayList.getClass();
            int size = arrayList.size() - 1;
            if (-1 < size) {
                arrayList.get(size).getClass();
                te0.y();
                return;
            }
        }
    }

    public static byte[] I(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static boolean J(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char charAt = str.charAt(i2);
                    int i5 = i4 + 1;
                    if (i4 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i3 - 1 == 0 && i4 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i3++;
                    }
                    i2++;
                    i4 = i5;
                } else if (i3 == 0) {
                    return ef0.J(nb1.R0(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static boolean K(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = pm1.a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = om1.d;
            om1 om1Var = (om1) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (om1Var == null) {
                om1Var = new om1();
                om1Var.a = null;
                om1Var.b = null;
                om1Var.c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, om1Var);
            }
            WeakReference weakReference2 = om1Var.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                om1Var.c = new WeakReference(keyEvent);
                if (om1Var.b == null) {
                    om1Var.b = new SparseArray();
                }
                SparseArray sparseArray = om1Var.b;
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    te0.y();
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean L(defpackage.yi0 r6, android.view.View r7, android.view.Window.Callback r8, android.view.KeyEvent r9) {
        /*
            r0 = 0
            if (r6 != 0) goto L5
            goto Le4
        L5:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L10
            boolean r6 = r6.superDispatchKeyEvent(r9)
            return r6
        L10:
            boolean r1 = r8 instanceof android.app.Activity
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L82
            android.app.Activity r8 = (android.app.Activity) r8
            r8.onUserInteraction()
            android.view.Window r6 = r8.getWindow()
            r7 = 8
            boolean r7 = r6.hasFeature(r7)
            if (r7 == 0) goto L65
            android.app.ActionBar r7 = r8.getActionBar()
            int r1 = r9.getKeyCode()
            r4 = 82
            if (r1 != r4) goto L65
            if (r7 == 0) goto L65
            boolean r1 = defpackage.zu0.n
            if (r1 != 0) goto L4d
            java.lang.Class r1 = r7.getClass()     // Catch: java.lang.NoSuchMethodException -> L4b
            java.lang.String r4 = "onMenuKeyEvent"
            java.lang.Class<android.view.KeyEvent> r5 = android.view.KeyEvent.class
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch: java.lang.NoSuchMethodException -> L4b
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L4b
            defpackage.zu0.o = r1     // Catch: java.lang.NoSuchMethodException -> L4b
        L4b:
            defpackage.zu0.n = r3
        L4d:
            java.lang.reflect.Method r1 = defpackage.zu0.o
            if (r1 == 0) goto L62
            java.lang.Object[] r4 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L62
            java.lang.Object r7 = r1.invoke(r7, r4)     // Catch: java.lang.Throwable -> L62
            if (r7 != 0) goto L5c
            goto L62
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L62
            boolean r0 = r7.booleanValue()     // Catch: java.lang.Throwable -> L62
        L62:
            if (r0 == 0) goto L65
            goto L81
        L65:
            boolean r7 = r6.superDispatchKeyEvent(r9)
            if (r7 == 0) goto L6c
            goto L81
        L6c:
            android.view.View r6 = r6.getDecorView()
            boolean r7 = defpackage.pm1.c(r6, r9)
            if (r7 == 0) goto L77
            goto L81
        L77:
            if (r6 == 0) goto L7d
            android.view.KeyEvent$DispatcherState r2 = r6.getKeyDispatcherState()
        L7d:
            boolean r3 = r9.dispatch(r8, r2, r8)
        L81:
            return r3
        L82:
            boolean r1 = r8 instanceof android.app.Dialog
            if (r1 == 0) goto Ld5
            android.app.Dialog r8 = (android.app.Dialog) r8
            boolean r6 = defpackage.zu0.p
            if (r6 != 0) goto L9b
            java.lang.Class<android.app.Dialog> r6 = android.app.Dialog.class
            java.lang.String r7 = "mOnKeyListener"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L99
            defpackage.zu0.q = r6     // Catch: java.lang.NoSuchFieldException -> L99
            r6.setAccessible(r3)     // Catch: java.lang.NoSuchFieldException -> L99
        L99:
            defpackage.zu0.p = r3
        L9b:
            java.lang.reflect.Field r6 = defpackage.zu0.q
            if (r6 == 0) goto La6
            java.lang.Object r6 = r6.get(r8)     // Catch: java.lang.IllegalAccessException -> La6
            android.content.DialogInterface$OnKeyListener r6 = (android.content.DialogInterface.OnKeyListener) r6     // Catch: java.lang.IllegalAccessException -> La6
            goto La7
        La6:
            r6 = r2
        La7:
            if (r6 == 0) goto Lb4
            int r7 = r9.getKeyCode()
            boolean r6 = r6.onKey(r8, r7, r9)
            if (r6 == 0) goto Lb4
            goto Ld4
        Lb4:
            android.view.Window r6 = r8.getWindow()
            boolean r7 = r6.superDispatchKeyEvent(r9)
            if (r7 == 0) goto Lbf
            goto Ld4
        Lbf:
            android.view.View r6 = r6.getDecorView()
            boolean r7 = defpackage.pm1.c(r6, r9)
            if (r7 == 0) goto Lca
            goto Ld4
        Lca:
            if (r6 == 0) goto Ld0
            android.view.KeyEvent$DispatcherState r2 = r6.getKeyDispatcherState()
        Ld0:
            boolean r3 = r9.dispatch(r8, r2, r8)
        Ld4:
            return r3
        Ld5:
            if (r7 == 0) goto Ldd
            boolean r7 = defpackage.pm1.c(r7, r9)
            if (r7 != 0) goto Le3
        Ldd:
            boolean r6 = r6.superDispatchKeyEvent(r9)
            if (r6 == 0) goto Le4
        Le3:
            return r3
        Le4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu0.L(yi0, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    public static final Object O(v31 v31Var, Callable callable, rn rnVar) {
        if (v31Var.isOpenInternal() && v31Var.inTransaction()) {
            return callable.call();
        }
        if (rnVar.getContext().get(fh1.p) != null) {
            te0.y();
            return null;
        }
        Map<String, Object> backingFieldMap = v31Var.getBackingFieldMap();
        Object obj = backingFieldMap.get("TransactionDispatcher");
        if (obj == null) {
            obj = xc.u(v31Var.getTransactionExecutor());
            backingFieldMap.put("TransactionDispatcher", obj);
        }
        return xc.m0((lo) obj, new ap(callable, (rn) null), rnVar);
    }

    public static final Object P(v31 v31Var, boolean z, CancellationSignal cancellationSignal, Callable callable, rn rnVar) {
        lo loVar;
        if (v31Var.isOpenInternal() && v31Var.inTransaction()) {
            return callable.call();
        }
        if (rnVar.getContext().get(fh1.p) != null) {
            te0.y();
            return null;
        }
        if (z) {
            Map<String, Object> backingFieldMap = v31Var.getBackingFieldMap();
            Object obj = backingFieldMap.get("TransactionDispatcher");
            if (obj == null) {
                obj = xc.u(v31Var.getTransactionExecutor());
                backingFieldMap.put("TransactionDispatcher", obj);
            }
            loVar = (lo) obj;
        } else {
            Map<String, Object> backingFieldMap2 = v31Var.getBackingFieldMap();
            Object obj2 = backingFieldMap2.get("QueryDispatcher");
            if (obj2 == null) {
                obj2 = xc.u(v31Var.getQueryExecutor());
                backingFieldMap2.put("QueryDispatcher", obj2);
            }
            loVar = (lo) obj2;
        }
        tf tfVar = new tf(1, oi1.D(rnVar));
        tfVar.r();
        tfVar.t(new go(1, cancellationSignal, xc.H(ia0.p, loVar, null, new bp(callable, tfVar, (rn) null), 2)));
        return tfVar.q();
    }

    public static ap1 Q(vm vmVar, int i2, ArrayList arrayList, ap1 ap1Var) {
        int i3;
        int i4 = i2 == 0 ? vmVar.n0 : vmVar.o0;
        if (i4 != -1 && (ap1Var == null || i4 != ap1Var.b)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                ap1 ap1Var2 = (ap1) arrayList.get(i5);
                if (ap1Var2.b == i4) {
                    if (ap1Var != null) {
                        ap1Var.c(i2, ap1Var2);
                        arrayList.remove(ap1Var);
                    }
                    ap1Var = ap1Var2;
                } else {
                    i5++;
                }
            }
        } else if (i4 != -1) {
            return ap1Var;
        }
        if (ap1Var == null) {
            if (vmVar instanceof jb0) {
                jb0 jb0Var = (jb0) vmVar;
                int i6 = 0;
                while (true) {
                    if (i6 >= jb0Var.r0) {
                        i3 = -1;
                        break;
                    }
                    vm vmVar2 = jb0Var.q0[i6];
                    if ((i2 == 0 && (i3 = vmVar2.n0) != -1) || (i2 == 1 && (i3 = vmVar2.o0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        ap1 ap1Var3 = (ap1) arrayList.get(i7);
                        if (ap1Var3.b == i3) {
                            ap1Var = ap1Var3;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (ap1Var == null) {
                ap1Var = new ap1();
                ap1Var.a = new ArrayList();
                ap1Var.d = null;
                ap1Var.e = -1;
                int i8 = ap1.f;
                ap1.f = i8 + 1;
                ap1Var.b = i8;
                ap1Var.c = i2;
            }
            arrayList.add(ap1Var);
        }
        ArrayList arrayList2 = ap1Var.a;
        if (arrayList2.contains(vmVar)) {
            return ap1Var;
        }
        arrayList2.add(vmVar);
        if (vmVar instanceof ta0) {
            ta0 ta0Var = (ta0) vmVar;
            ta0Var.t0.c(ta0Var.u0 == 0 ? 1 : 0, ap1Var, arrayList);
        }
        int i9 = ap1Var.b;
        if (i2 == 0) {
            vmVar.n0 = i9;
            vmVar.I.c(i2, ap1Var, arrayList);
            vmVar.K.c(i2, ap1Var, arrayList);
        } else {
            vmVar.o0 = i9;
            vmVar.J.c(i2, ap1Var, arrayList);
            vmVar.M.c(i2, ap1Var, arrayList);
            vmVar.L.c(i2, ap1Var, arrayList);
        }
        vmVar.P.c(i2, ap1Var, arrayList);
        return ap1Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static eg1 R(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return eg1.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return eg1.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return eg1.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return eg1.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return eg1.SSL_3_0;
        }
        t0.k("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static dp0 S(String str) {
        str.getClass();
        Matcher matcher = dp0.c.matcher(str);
        if (!matcher.lookingAt()) {
            b20.m(str, "No subtype found for: \"");
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        group.toLowerCase(locale).getClass();
        String group2 = matcher.group(2);
        group2.getClass();
        group2.toLowerCase(locale).getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = dp0.d.matcher(str);
        int end = matcher.end();
        while (end < str.length()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(end) + "\" for: \"" + str + '\"').toString());
            }
            String group3 = matcher2.group(1);
            if (group3 == null) {
                end = matcher2.end();
            } else {
                String group4 = matcher2.group(2);
                if (group4 == null) {
                    group4 = matcher2.group(3);
                } else if (vb1.r0(group4, "'", false) && group4.endsWith("'") && group4.length() > 2) {
                    group4 = group4.substring(1, group4.length() - 1);
                }
                arrayList.add(group3);
                arrayList.add(group4);
                end = matcher2.end();
            }
        }
        return new dp0(str, (String[]) arrayList.toArray(new String[0]));
    }

    public static final int T(ma maVar, Object obj, int i2) {
        int i3 = maVar.r;
        if (i3 == 0) {
            return -1;
        }
        try {
            int i4 = xc.i(i3, i2, maVar.p);
            if (i4 < 0 || ef0.J(obj, maVar.q[i4])) {
                return i4;
            }
            int i5 = i4 + 1;
            while (i5 < i3 && maVar.p[i5] == i2) {
                if (ef0.J(obj, maVar.q[i5])) {
                    return i5;
                }
                i5++;
            }
            for (int i6 = i4 - 1; i6 >= 0 && maVar.p[i6] == i2; i6--) {
                if (ef0.J(obj, maVar.q[i6])) {
                    return i6;
                }
            }
            return ~i5;
        } catch (IndexOutOfBoundsException unused) {
            t0.f();
            return 0;
        }
    }

    public static int U(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = d;
        return pj.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static boolean V(String str) {
        x6 x6Var = vo1.a;
        Set<y6> unmodifiableSet = Collections.unmodifiableSet(y6.c);
        HashSet hashSet = new HashSet();
        for (y6 y6Var : unmodifiableSet) {
            if (y6Var.a.equals(str)) {
                hashSet.add(y6Var);
            }
        }
        if (hashSet.isEmpty()) {
            t0.r("Unknown feature ".concat(str));
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            y6 y6Var2 = (y6) it.next();
            if (y6Var2.a() || y6Var2.b()) {
                return true;
            }
        }
        return false;
    }

    public static float W(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static void X(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    public static void Y(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    public static dp0 b0(String str) {
        str.getClass();
        try {
            return S(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static byte[] c0(InputStream inputStream, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read < 0) {
                t0.o(ev.m(i2, "Not enough bytes to read: "));
                return null;
            }
            i3 += read;
        }
        return bArr;
    }

    public static final byte[] d0(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        while (read >= 0) {
            byteArrayOutputStream.write(bArr, 0, read);
            read = inputStream.read(bArr);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] e0(java.io.FileInputStream r8, int r9, int r10) {
        /*
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>()
            byte[] r1 = new byte[r10]     // Catch: java.lang.Throwable -> L2e
            r2 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            boolean r6 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            boolean r6 = r0.needsDictionary()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            if (r4 >= r9) goto L57
            int r6 = r8.read(r2)     // Catch: java.lang.Throwable -> L2e
            if (r6 < 0) goto L3b
            r0.setInput(r2, r3, r6)     // Catch: java.lang.Throwable -> L2e
            int r7 = r10 - r5
            int r7 = r0.inflate(r1, r5, r7)     // Catch: java.lang.Throwable -> L2e java.util.zip.DataFormatException -> L30
            int r5 = r5 + r7
            int r4 = r4 + r6
            goto Le
        L2e:
            r8 = move-exception
            goto L8a
        L30:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L3b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected "
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " bytes"
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L57:
            if (r4 != r9) goto L6b
            boolean r8 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L63
            r0.end()
            return r1
        L63:
            java.lang.String r8 = "Inflater did not finish"
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L6b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Didn't read enough bytes during decompression. expected="
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " actual="
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            r8.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L8a:
            r0.end()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu0.e0(java.io.FileInputStream, int, int):byte[]");
    }

    public static long f0(InputStream inputStream, int i2) {
        byte[] c0 = c0(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += (c0[i3] & 255) << (i3 * 8);
        }
        return j2;
    }

    public static final void g0(tf tfVar, rn rnVar, boolean z) {
        Object obj = tf.v.get(tfVar);
        Throwable g2 = tfVar.g(obj);
        Object l31Var = g2 != null ? new l31(g2) : tfVar.h(obj);
        if (!z) {
            rnVar.resumeWith(l31Var);
            return;
        }
        rnVar.getClass();
        wv wvVar = (wv) rnVar;
        sn snVar = wvVar.t;
        Object obj2 = wvVar.v;
        jo context = snVar.getContext();
        Object a0 = sc.a0(context, obj2);
        xj1 k0 = a0 != sc.k ? xc.k0(snVar, context, a0) : null;
        try {
            snVar.resumeWith(l31Var);
            if (k0 == null || k0.f0()) {
                sc.V(context, a0);
            }
        } catch (Throwable th) {
            if (k0 == null || k0.f0()) {
                sc.V(context, a0);
            }
            throw th;
        }
    }

    public static final Object h0(t51 t51Var, boolean z, t51 t51Var2, s80 s80Var) {
        Object bkVar;
        Object P;
        try {
            if (s80Var instanceof nb) {
                oi1.f(2, s80Var);
                bkVar = s80Var.invoke(t51Var2, t51Var);
            } else {
                bkVar = oi1.Z(s80Var, t51Var2, t51Var);
            }
        } catch (vv e2) {
            Throwable th = e2.p;
            t51Var.O(new bk(th, false));
            throw th;
        } catch (Throwable th2) {
            bkVar = new bk(th2, false);
        }
        vo voVar = vo.p;
        if (bkVar == voVar || (P = t51Var.P(bkVar)) == sc.d) {
            return voVar;
        }
        t51Var.e0();
        if (!(P instanceof bk)) {
            return sc.Z(P);
        }
        if (!z) {
            Throwable th3 = ((bk) P).a;
            if ((th3 instanceof tf1) && ((tf1) th3).p == t51Var) {
                if (bkVar instanceof bk) {
                    throw ((bk) bkVar).a;
                }
                return bkVar;
            }
        }
        throw ((bk) P).a;
    }

    public static final void i0(s61 s61Var, Object obj) {
        Object b2 = s61Var.b(obj);
        if (!(b2 instanceof yg)) {
            return;
        }
        Object obj2 = ((zg) xc.Y(vy.p, new ng(s61Var, obj, null, 1))).a;
    }

    public static boolean j0(int i2, int i3, int i4, int i5) {
        return (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2)) || (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2));
    }

    public static void k0(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l0(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        k0(byteArrayOutputStream, i2, 2);
    }

    public static float m0() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    @Override // defpackage.yk
    public void B(qx0 qx0Var, int i2, char c2) {
        qx0Var.getClass();
        M(qx0Var, i2);
        y(c2);
    }

    @Override // defpackage.bz
    public void C(int i2) {
        N(Integer.valueOf(i2));
    }

    @Override // defpackage.bz
    public void D(String str) {
        str.getClass();
        N(str);
    }

    @Override // defpackage.yk
    public void E(a71 a71Var, int i2, float f2) {
        a71Var.getClass();
        M(a71Var, i2);
        x(f2);
    }

    public void H(int i2) {
        new Handler(Looper.getMainLooper()).post(new ue(i2, 3, this));
    }

    public void M(a71 a71Var, int i2) {
        a71Var.getClass();
    }

    public void N(Object obj) {
        obj.getClass();
        throw new h71("Non-serializable " + x11.a(obj.getClass()) + " is not supported by " + x11.a(getClass()) + " encoder");
    }

    public abstract void Z(int i2);

    public void a(a71 a71Var) {
        a71Var.getClass();
    }

    public abstract void a0(Typeface typeface);

    @Override // defpackage.bz
    public yk b(a71 a71Var) {
        a71Var.getClass();
        return this;
    }

    @Override // defpackage.bz
    public void f(double d2) {
        N(Double.valueOf(d2));
    }

    @Override // defpackage.yk
    public void g(a71 a71Var, int i2, long j2) {
        a71Var.getClass();
        M(a71Var, i2);
        r(j2);
    }

    @Override // defpackage.bz
    public void h(byte b2) {
        N(Byte.valueOf(b2));
    }

    public int hashCode() {
        switch (this.a) {
            case 21:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.bz
    public bz i(a71 a71Var) {
        a71Var.getClass();
        return this;
    }

    @Override // defpackage.yk
    public void j(a71 a71Var, int i2, boolean z) {
        a71Var.getClass();
        M(a71Var, i2);
        w(z);
    }

    @Override // defpackage.yk
    public void k(a71 a71Var, int i2, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        M(a71Var, i2);
        u(vi0Var, obj);
    }

    @Override // defpackage.yk
    public void l(a71 a71Var, int i2, double d2) {
        a71Var.getClass();
        M(a71Var, i2);
        f(d2);
    }

    @Override // defpackage.yk
    public void m(qx0 qx0Var, int i2, byte b2) {
        qx0Var.getClass();
        M(qx0Var, i2);
        h(b2);
    }

    @Override // defpackage.bz
    public void n(a71 a71Var, int i2) {
        a71Var.getClass();
        N(Integer.valueOf(i2));
    }

    @Override // defpackage.yk
    public void o(qx0 qx0Var, int i2, short s) {
        qx0Var.getClass();
        M(qx0Var, i2);
        v(s);
    }

    @Override // defpackage.yk
    public void p(a71 a71Var, int i2, String str) {
        a71Var.getClass();
        str.getClass();
        M(a71Var, i2);
        D(str);
    }

    public void q(a71 a71Var, int i2, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        M(a71Var, i2);
        if (vi0Var.getDescriptor().b()) {
            u(vi0Var, obj);
        } else if (obj == null) {
            t();
        } else {
            u(vi0Var, obj);
        }
    }

    @Override // defpackage.bz
    public void r(long j2) {
        N(Long.valueOf(j2));
    }

    @Override // defpackage.yk
    public bz s(qx0 qx0Var, int i2) {
        qx0Var.getClass();
        M(qx0Var, i2);
        return i(qx0Var.g(i2));
    }

    @Override // defpackage.bz
    public void t() {
        throw new h71("'null' is not supported by default");
    }

    public String toString() {
        switch (this.a) {
            case 21:
                String c2 = x11.a(getClass()).c();
                c2.getClass();
                return c2;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.bz
    public void v(short s) {
        N(Short.valueOf(s));
    }

    @Override // defpackage.bz
    public void w(boolean z) {
        N(Boolean.valueOf(z));
    }

    @Override // defpackage.bz
    public void x(float f2) {
        N(Float.valueOf(f2));
    }

    @Override // defpackage.bz
    public void y(char c2) {
        N(Character.valueOf(c2));
    }

    @Override // defpackage.yk
    public void z(int i2, int i3, a71 a71Var) {
        a71Var.getClass();
        M(a71Var, i2);
        C(i3);
    }
}
