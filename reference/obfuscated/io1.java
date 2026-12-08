package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.facebook.ads.internal.api.AdComponentViewParentApi;
import com.owner.tapee.MainActivity;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.fid.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class io1 implements WebMessageListenerBoundaryInterface, cq0, kp0, AdComponentViewParentApi, j9, BillingClientStateListener, rp0, gn, in, bu0, z20 {
    public static final v90 r = new v90(1);
    public final /* synthetic */ int p;
    public final Object q;

    public io1(int i) {
        Handler handler;
        jq0 jq0Var;
        this.p = i;
        switch (i) {
            case 3:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.q = new n1(this);
                    return;
                } else {
                    this.q = new m1(this);
                    return;
                }
            case 11:
                this.q = new AtomicInteger(0);
                return;
            case 12:
                this.q = new AtomicReference(null);
                return;
            case 16:
                TimeUnit.MINUTES.getClass();
                this.q = new ux(ke1.h);
                return;
            case 20:
                this.q = new HashMap();
                return;
            case 21:
                this.q = us1.a(uj1.b);
                return;
            case 22:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = g9.c(mainLooper);
                } else {
                    try {
                        handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
                    } catch (IllegalAccessException e) {
                        e = e;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        this.q = handler;
                        return;
                    } catch (InstantiationException e2) {
                        e = e2;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        this.q = handler;
                        return;
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        this.q = handler;
                        return;
                    } catch (InvocationTargetException e4) {
                        Throwable cause = e4.getCause();
                        if (cause instanceof RuntimeException) {
                            throw ((RuntimeException) cause);
                        }
                        if (cause instanceof Error) {
                            throw ((Error) cause);
                        }
                        b20.i(cause);
                        throw null;
                    }
                }
                this.q = handler;
                return;
            case 23:
                this.q = new ConcurrentHashMap(16);
                return;
            case 29:
                this.q = new yt1();
                return;
            default:
                az0 az0Var = az0.c;
                try {
                    jq0Var = (jq0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused) {
                    jq0Var = r;
                }
                jq0[] jq0VarArr = {v90.b, jq0Var};
                on0 on0Var = new on0();
                on0Var.a = jq0VarArr;
                Charset charset = df0.a;
                this.q = on0Var;
                return;
        }
    }

    public static io1 J(boolean z, int i, int i2, int i3, int i4) {
        return new io1(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z), 2);
    }

    public static String v(String str, String str2) {
        return ev.q("fx_", str, "_", str2);
    }

    public float A() {
        String string = ((SharedPreferences) this.q).getString("imported_media_aspect", "original");
        if (string != null && !"original".equals(string)) {
            try {
                float parseFloat = Float.parseFloat(string);
                if (parseFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return parseFloat;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public float B() {
        float parseFloat;
        try {
            parseFloat = Float.parseFloat(((SharedPreferences) this.q).getString("aspect_ratio", String.valueOf(1.3333334f)));
        } catch (NumberFormatException unused) {
        }
        if (parseFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return parseFloat;
        }
        return 1.3333334f;
    }

    public Object C(a71 a71Var, po poVar, d80 d80Var) {
        a71Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.q;
        Map map = (Map) concurrentHashMap.get(a71Var);
        Object obj = map != null ? map.get(poVar) : null;
        Object obj2 = obj != null ? obj : null;
        if (obj2 != null) {
            return obj2;
        }
        Object invoke = d80Var.invoke();
        invoke.getClass();
        Object obj3 = concurrentHashMap.get(a71Var);
        if (obj3 == null) {
            obj3 = new ConcurrentHashMap(2);
            concurrentHashMap.put(a71Var, obj3);
        }
        ((Map) obj3).put(poVar, invoke);
        return invoke;
    }

    public String D() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.q;
        return !sharedPreferences.getBoolean("high_resolution", false) ? "sd" : "fhd".equals(sharedPreferences.getString("resolution_tier", "hd")) ? "fhd" : "hd";
    }

    public long[] E() {
        String string = ((SharedPreferences) this.q).getString("rewarded_earned_times", "");
        int i = 0;
        if (string.isEmpty()) {
            return new long[0];
        }
        String[] split = string.split(",");
        int length = split.length;
        long[] jArr = new long[length];
        int length2 = split.length;
        int i2 = 0;
        while (i < length2) {
            int i3 = i2 + 1;
            try {
                jArr[i2] = Long.parseLong(split[i]);
            } catch (NumberFormatException unused) {
            }
            i++;
            i2 = i3;
        }
        return i2 == length ? jArr : Arrays.copyOf(jArr, i2);
    }

    public boolean F(String str) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.q;
        if (sharedPreferences.getInt("amount_hint_count", 0) < 2) {
            return str != null && str.equals(sharedPreferences.getString("amount_hint_filter", null));
        }
        return true;
    }

    public boolean G() {
        return !((SharedPreferences) this.q).contains("firstStart");
    }

    public boolean H(String str) {
        return ((SharedPreferences) this.q).getBoolean("pro_oneshot_" + str, false);
    }

    public void I(String str) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.q;
        if (F(str)) {
            return;
        }
        sharedPreferences.edit().putInt("amount_hint_count", sharedPreferences.getInt("amount_hint_count", 0) + 1).putString("amount_hint_filter", str).apply();
    }

    public boolean K(int i, int i2, Bundle bundle) {
        return false;
    }

    public void L(Object obj, String str) {
        HashMap hashMap = (HashMap) this.q;
        if (obj == null) {
            hashMap.put(str, null);
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
            hashMap.put(str, obj);
            return;
        }
        int i = 0;
        if (cls == boolean[].class) {
            boolean[] zArr = (boolean[]) obj;
            String str2 = oq.b;
            Boolean[] boolArr = new Boolean[zArr.length];
            while (i < zArr.length) {
                boolArr[i] = Boolean.valueOf(zArr[i]);
                i++;
            }
            hashMap.put(str, boolArr);
            return;
        }
        if (cls == byte[].class) {
            byte[] bArr = (byte[]) obj;
            String str3 = oq.b;
            Byte[] bArr2 = new Byte[bArr.length];
            while (i < bArr.length) {
                bArr2[i] = Byte.valueOf(bArr[i]);
                i++;
            }
            hashMap.put(str, bArr2);
            return;
        }
        if (cls == int[].class) {
            int[] iArr = (int[]) obj;
            String str4 = oq.b;
            Integer[] numArr = new Integer[iArr.length];
            while (i < iArr.length) {
                numArr[i] = Integer.valueOf(iArr[i]);
                i++;
            }
            hashMap.put(str, numArr);
            return;
        }
        if (cls == long[].class) {
            long[] jArr = (long[]) obj;
            String str5 = oq.b;
            Long[] lArr = new Long[jArr.length];
            while (i < jArr.length) {
                lArr[i] = Long.valueOf(jArr[i]);
                i++;
            }
            hashMap.put(str, lArr);
            return;
        }
        if (cls == float[].class) {
            float[] fArr = (float[]) obj;
            String str6 = oq.b;
            Float[] fArr2 = new Float[fArr.length];
            while (i < fArr.length) {
                fArr2[i] = Float.valueOf(fArr[i]);
                i++;
            }
            hashMap.put(str, fArr2);
            return;
        }
        if (cls != double[].class) {
            w31.l("Key ", str, " has invalid type ", cls);
            return;
        }
        double[] dArr = (double[]) obj;
        String str7 = oq.b;
        Double[] dArr2 = new Double[dArr.length];
        while (i < dArr.length) {
            dArr2[i] = Double.valueOf(dArr[i]);
            i++;
        }
        hashMap.put(str, dArr2);
    }

    public void M(HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            L(entry.getValue(), (String) entry.getKey());
        }
    }

    public void N(Activity activity) {
        yt1 yt1Var = (yt1) this.q;
        ArrayList arrayList = (ArrayList) yt1Var.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            WeakReference weakReference = (WeakReference) obj;
            if (weakReference.get() == activity) {
                arrayList.remove(weakReference);
                break;
            }
        }
        activity.getWindow().removeOnFrameMetricsAvailableListener((q70) yt1Var.d);
    }

    public void O(String str, String str2) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.q;
        if (str2 == null) {
            sharedPreferences.edit().remove(v(str, "lut")).apply();
        } else {
            sharedPreferences.edit().putString(v(str, "lut"), str2).apply();
        }
    }

    public void P(String str, String str2, boolean z) {
        ((SharedPreferences) this.q).edit().putBoolean(v(str, str2), z).apply();
    }

    public void Q(String str, boolean z) {
        ((SharedPreferences) this.q).edit().putBoolean("pro_oneshot_" + str, z).apply();
    }

    public void R(String str) {
        SharedPreferences.Editor edit = ((SharedPreferences) this.q).edit();
        boolean equals = "sd".equals(str);
        edit.putBoolean("high_resolution", !equals);
        if (!equals) {
            edit.putString("resolution_tier", str);
        }
        edit.apply();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r5.a > r1.a) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void S(defpackage.za1 r5) {
        /*
            r4 = this;
            r5.getClass()
            java.lang.Object r4 = r4.q
            cb1 r4 = (defpackage.cb1) r4
        L7:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            za1 r1 = (defpackage.za1) r1
            boolean r2 = r1 instanceof defpackage.zz0
            if (r2 == 0) goto L14
            r2 = 1
            goto L1a
        L14:
            uj1 r2 = defpackage.uj1.b
            boolean r2 = defpackage.ef0.J(r1, r2)
        L1a:
            if (r2 == 0) goto L1d
            goto L27
        L1d:
            boolean r2 = r1 instanceof defpackage.pq
            if (r2 == 0) goto L29
            int r2 = r5.a
            int r3 = r1.a
            if (r2 <= r3) goto L2d
        L27:
            r1 = r5
            goto L2d
        L29:
            boolean r2 = r1 instanceof defpackage.f30
            if (r2 == 0) goto L34
        L2d:
            boolean r0 = r4.g(r0, r1)
            if (r0 == 0) goto L7
            return
        L34:
            defpackage.te0.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io1.S(za1):void");
    }

    public void T(int i, Object obj, r51 r51Var) {
        aj ajVar = (aj) this.q;
        ajVar.B(i, 3);
        r51Var.e((f0) obj, ajVar.a);
        ajVar.B(i, 4);
    }

    @Override // defpackage.in
    public int a() {
        int source;
        source = ((ContentInfo) this.q).getSource();
        return source;
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super/*android.view.ViewGroup*/.addView(view, i, layoutParams);
    }

    @Override // defpackage.cq0
    public void b(mp0 mp0Var, boolean z) {
        if (mp0Var instanceof yb1) {
            ((yb1) mp0Var).z.k().c(false);
        }
        cq0 cq0Var = ((m2) this.q).t;
        if (cq0Var != null) {
            cq0Var.b(mp0Var, z);
        }
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void bringChildToFront(View view) {
        super/*android.view.ViewGroup*/.bringChildToFront(view);
    }

    @Override // defpackage.gn
    public jn build() {
        ContentInfo build;
        build = ((ContentInfo.Builder) this.q).build();
        return new jn(new io1(build));
    }

    @Override // defpackage.rp0
    public void c(mp0 mp0Var, MenuItem menuItem) {
        ((cg) this.q).u.removeCallbacksAndMessages(mp0Var);
    }

    @Override // defpackage.gn
    public void d(Uri uri) {
        ((ContentInfo.Builder) this.q).setLinkUri(uri);
    }

    @Override // defpackage.z20
    public void e(float f) {
        MainActivity mainActivity = ((a30) this.q).a;
        mainActivity.l1 = f;
        mainActivity.k();
        mainActivity.b0();
    }

    @Override // defpackage.in
    public ContentInfo g() {
        return (ContentInfo) this.q;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // defpackage.rp0
    public void h(mp0 mp0Var, sp0 sp0Var) {
        cg cgVar = (cg) this.q;
        Handler handler = cgVar.u;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = cgVar.w;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (mp0Var == ((bg) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new ag(this, i2 < arrayList.size() ? (bg) arrayList.get(i2) : null, sp0Var, mp0Var, 0), mp0Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.kp0
    public void i(mp0 mp0Var) {
        kp0 kp0Var = ((ActionMenuView) this.q).K;
        if (kp0Var != null) {
            kp0Var.i(mp0Var);
        }
    }

    @Override // defpackage.cq0
    public boolean k(mp0 mp0Var) {
        m2 m2Var = (m2) this.q;
        if (mp0Var == m2Var.r) {
            return false;
        }
        int i = ((yb1) mp0Var).A.a;
        cq0 cq0Var = m2Var.t;
        if (cq0Var != null) {
            return cq0Var.k(mp0Var);
        }
        return false;
    }

    @Override // defpackage.in
    public ClipData l() {
        ClipData clip;
        clip = ((ContentInfo) this.q).getClip();
        return clip;
    }

    @Override // defpackage.kp0
    public boolean m(mp0 mp0Var, MenuItem menuItem) {
        boolean onMenuItemSelected;
        p2 p2Var = ((ActionMenuView) this.q).P;
        if (p2Var != null) {
            Toolbar toolbar = ((gg1) p2Var).p;
            if (toolbar.V.a()) {
                onMenuItemSelected = true;
            } else {
                jg1 jg1Var = toolbar.a0;
                onMenuItemSelected = jg1Var != null ? ((lg1) jg1Var).p.b.onMenuItemSelected(0, menuItem) : false;
            }
            if (onMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.z20
    public String n(float f) {
        return a30.a(f);
    }

    @Override // defpackage.gn
    public void o(int i) {
        ((ContentInfo.Builder) this.q).setFlags(i);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
        gc.f((gc) this.q, bc.r, null, null, 14);
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        billingResult.getClass();
        gc gcVar = (gc) this.q;
        billingResult.getResponseCode();
        gc.f(gcVar, billingResult.getResponseCode() == 0 ? bc.p : bc.q, billingResult.getDebugMessage(), Integer.valueOf(billingResult.getResponseCode()), 8);
        if (billingResult.getResponseCode() == 0) {
            gcVar.e(gcVar.c(), 0, new ArrayList(), new ArrayList());
            gcVar.d(gcVar.c(), 0, new ArrayList());
        }
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onMeasure(int i, int i2) {
        super/*android.widget.FrameLayout*/.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPostMessage(android.webkit.WebView r5, java.lang.reflect.InvocationHandler r6, android.net.Uri r7, boolean r8, java.lang.reflect.InvocationHandler r9) {
        /*
            r4 = this;
            java.lang.Class<org.chromium.support_lib_boundary.WebMessageBoundaryInterface> r5 = org.chromium.support_lib_boundary.WebMessageBoundaryInterface.class
            java.lang.Object r5 = defpackage.xc.n(r5, r6)
            org.chromium.support_lib_boundary.WebMessageBoundaryInterface r5 = (org.chromium.support_lib_boundary.WebMessageBoundaryInterface) r5
            java.lang.reflect.InvocationHandler[] r6 = r5.getPorts()
            int r7 = r6.length
            u70[] r7 = new defpackage.u70[r7]
            r8 = 0
            r0 = r8
        L11:
            int r1 = r6.length
            if (r0 >= r1) goto L2c
            u70 r1 = new u70
            r2 = r6[r0]
            r3 = 26
            r1.<init>(r3, r8)
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface> r3 = org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface.class
            java.lang.Object r2 = defpackage.xc.n(r3, r2)
            org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface r2 = (org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface) r2
            r1.q = r2
            r7[r0] = r1
            int r0 = r0 + 1
            goto L11
        L2c:
            x6 r6 = defpackage.vo1.d
            boolean r6 = r6.b()
            r7 = 5
            if (r6 == 0) goto L61
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface> r6 = org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface.class
            java.lang.reflect.InvocationHandler r5 = r5.getMessagePayload()
            java.lang.Object r5 = defpackage.xc.n(r6, r5)
            org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface r5 = (org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface) r5
            int r6 = r5.getType()
            if (r6 == 0) goto L57
            r7 = 1
            if (r6 == r7) goto L4c
            r5 = 0
            goto L6b
        L4c:
            lw0 r6 = new lw0
            byte[] r5 = r5.getAsArrayBuffer()
            r6.<init>(r5)
        L55:
            r5 = r6
            goto L6b
        L57:
            lw0 r6 = new lw0
            java.lang.String r5 = r5.getAsString()
            r6.<init>(r7, r5)
            goto L55
        L61:
            lw0 r6 = new lw0
            java.lang.String r5 = r5.getData()
            r6.<init>(r7, r5)
            goto L55
        L6b:
            if (r5 == 0) goto L88
            java.lang.Class<org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface> r6 = org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface.class
            java.lang.Object r6 = defpackage.xc.n(r6, r9)
            org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface r6 = (org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface) r6
            el r7 = new el
            r8 = 2
            r7.<init>(r6, r8)
            java.lang.Object r6 = r6.getOrCreatePeer(r7)
            yf0 r6 = (defpackage.yf0) r6
            java.lang.Object r4 = r4.q
            ro1 r4 = (defpackage.ro1) r4
            r4.a(r5)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io1.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onVisibilityChanged(View view, int i) {
        super/*android.view.View*/.onVisibilityChanged(view, i);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void onWindowFocusChanged(boolean z) {
        super/*android.view.View*/.onWindowFocusChanged(z);
    }

    @Override // defpackage.z20
    public void p(float f) {
        ((SharedPreferences) TapeeApp.v.q).edit().putFloat("shake_strength", f).apply();
    }

    @Override // defpackage.bu0
    public hq1 q(View view, hq1 hq1Var) {
        eq1 eq1Var = hq1Var.a;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.q;
        if (!Objects.equals(coordinatorLayout.C, hq1Var)) {
            coordinatorLayout.C = hq1Var;
            boolean z = hq1Var.d() > 0;
            coordinatorLayout.D = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            if (!eq1Var.q()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = pm1.a;
                    if (childAt.getFitsSystemWindows() && ((zn) childAt.getLayoutParams()).a != null && eq1Var.q()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return hq1Var;
    }

    @Override // defpackage.in
    public int r() {
        int flags;
        flags = ((ContentInfo) this.q).getFlags();
        return flags;
    }

    @Override // defpackage.gn
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.q).setExtras(bundle);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super/*android.view.View*/.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void setMeasuredDimension(int i, int i2) {
        super/*android.view.View*/.setMeasuredDimension(i, i2);
    }

    public l1 t(int i) {
        return null;
    }

    public String toString() {
        switch (this.p) {
            case 18:
                return "ContentInfoCompat{" + ((ContentInfo) this.q) + "}";
            default:
                return super.toString();
        }
    }

    public String u(String str) {
        dz dzVar = (dz) this.q;
        if (str == null) {
            return null;
        }
        if (!str.startsWith("$E$")) {
            return str;
        }
        byte[] decode = Base64.decode(str.substring(3), dzVar.f);
        byte[] bytes = dzVar.b.getBytes(dzVar.e);
        if (bytes.length != 16 && bytes.length != 24 && bytes.length != 32) {
            t0.k(fo.p(new StringBuilder("AES key must be 16, 24, or 32 bytes long, but got "), bytes.length, ". Adatta la lunghezza della tua chiave."));
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, dzVar.d);
        Cipher cipher = Cipher.getInstance(dzVar.c);
        cipher.init(2, secretKeySpec, (IvParameterSpec) dzVar.i, (SecureRandom) dzVar.h);
        return new String(cipher.doFinal(decode), dzVar.e);
    }

    public l1 w(int i) {
        return null;
    }

    public String x() {
        String string = ((SharedPreferences) this.q).getString("camcorder_title_color", "white");
        ms[] msVarArr = dy0.a;
        return (!ag1.a(string).f || dy0.h("camcorder_title_style")) ? ag1.a(string).a : "white";
    }

    public String y() {
        String string = ((SharedPreferences) this.q).getString("camcorder_title_font", "vcr");
        ms[] msVarArr = dy0.a;
        return (!ag1.d(string).e || dy0.h("camcorder_title_style")) ? ag1.d(string).a : "vcr";
    }

    public za1 z() {
        return (za1) ((cb1) this.q).getValue();
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view) {
        super/*android.view.ViewGroup*/.addView(view);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view, int i) {
        super/*android.view.ViewGroup*/.addView(view, i);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super/*android.view.ViewGroup*/.addView(view, layoutParams);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view, int i, int i2) {
        super/*android.view.ViewGroup*/.addView(view, i, i2);
    }

    @Override // defpackage.j9
    public void f(int i) {
    }

    @Override // defpackage.j9
    public void s(int i) {
    }

    @Override // defpackage.j9
    public void j(int i, float f) {
    }

    public io1(aj ajVar) {
        this.p = 15;
        df0.a(ajVar, "output");
        this.q = ajVar;
        ajVar.a = this;
    }

    public io1(boolean z) {
        this.p = 10;
        this.q = new AtomicBoolean(z);
    }

    public /* synthetic */ io1(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    public io1(TextView textView) {
        this.p = 26;
        this.q = new py(textView);
    }

    public io1(EditText editText) {
        this.p = 25;
        this.q = new n8(editText, 13);
    }

    public io1(TapeeApp tapeeApp) {
        this.p = 9;
        this.q = tapeeApp.getApplicationContext().getSharedPreferences(tapeeApp.getPackageName() + "_preferences", 0);
    }

    public io1(ContentInfo contentInfo) {
        this.p = 18;
        contentInfo.getClass();
        this.q = h6.o(contentInfo);
    }

    public io1(ClipData clipData, int i) {
        this.p = 17;
        this.q = h6.m(clipData, i);
    }
}
