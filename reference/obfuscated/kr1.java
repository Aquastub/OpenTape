package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.work.impl.WorkDatabase;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class kr1 {
    public static final my a;
    public static final my b;
    public static final my c;
    public static final boolean[] d = new boolean[3];
    public static final Object e = new Object();
    public static WeakReference f;

    static {
        int i = 2;
        a = new my("RESUME_TOKEN", i);
        b = new my("REMOVED_TASK", i);
        c = new my("CLOSED_EMPTY", i);
    }

    public static int A(String str, String[] strArr) {
        if (str == null) {
            return -1;
        }
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public static boolean B(byte b2) {
        return b2 > -65;
    }

    public static int C(String[] strArr, int i, int i2) {
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, i);
            GLES20.glAttachShader(glCreateProgram, i2);
            for (int i3 = 0; i3 < strArr.length; i3++) {
                GLES20.glBindAttribLocation(glCreateProgram, i3, strArr[i3]);
            }
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 0) {
                GLES20.glDeleteProgram(glCreateProgram);
                glCreateProgram = 0;
            }
        }
        if (glCreateProgram != 0) {
            return glCreateProgram;
        }
        t0.r("failed to link program.");
        return 0;
    }

    public static String D(Context context) {
        String opPackageName;
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (sc.o(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            StringBuilder sb = new StringBuilder();
            opPackageName = context.getOpPackageName();
            sb.append(opPackageName);
            sb.append(".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION");
            str = sb.toString();
            if (sc.o(context, str) == 0) {
                return str;
            }
        }
        t0.r(ev.p("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
        return null;
    }

    public static hb0 E(String... strArr) {
        if (strArr.length % 2 != 0) {
            t0.k("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                t0.k("Headers cannot be null");
                return null;
            }
            strArr2[i2] = nb1.R0(str).toString();
        }
        int B = xc.B(0, strArr2.length - 1, 2);
        if (B >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                i(str2);
                l(str3, str2);
                if (i == B) {
                    break;
                }
                i += 2;
            }
        }
        return new hb0(strArr2);
    }

    public static oq0 F(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i = duplicate.getShort() & 65535;
        if (i > 100) {
            b20.l("Cannot read metadata.");
            return null;
        }
        duplicate.position(duplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j2 = duplicate.getInt() & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = duplicate.getInt();
                long j3 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    duplicate.position((int) (j3 + j));
                    oq0 oq0Var = new oq0();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    oq0Var.s = duplicate;
                    oq0Var.p = position;
                    int i6 = position - duplicate.getInt(position);
                    oq0Var.q = i6;
                    oq0Var.r = ((ByteBuffer) oq0Var.s).getShort(i6);
                    return oq0Var;
                }
            }
        }
        b20.l("Cannot read metadata.");
        return null;
    }

    public static Intent G(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i) {
        int i2 = i & 2;
        if (i2 == 0 && (i & 4) == 0) {
            t0.k("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            return null;
        }
        if (i2 == 0 || (i & 4) == 0) {
            int i3 = Build.VERSION.SDK_INT;
            return i3 >= 33 ? u6.i(context, broadcastReceiver, intentFilter, str, i) : i3 >= 26 ? u6.h(context, broadcastReceiver, intentFilter, str, i) : ((i & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, null) : context.registerReceiver(broadcastReceiver, intentFilter, D(context), null);
        }
        t0.k("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        return null;
    }

    public static void H(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            g1.f(window, z);
        } else {
            if (i >= 30) {
                g1.e(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static void I(final Context context, final String str, final boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ov0
                @Override // java.lang.Runnable
                public final void run() {
                    kr1.I(context, str, z);
                }
            });
            return;
        }
        mv0 c2 = nv0.c(context);
        ViewGroup viewGroup = c2 != null ? (ViewGroup) ((MainActivity) c2).findViewById(R.id.dialog_layer) : null;
        if (viewGroup == null) {
            Toast.makeText(context, str, z ? 1 : 0).show();
            return;
        }
        WeakReference weakReference = f;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.animate().cancel();
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(view);
            }
        }
        f = null;
        Context context2 = viewGroup.getContext();
        float f2 = context2.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(context2);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(e31.a(context2, R.font.figtree_medium));
        textView.setGravity(17);
        textView.setMaxWidth(Math.round(300.0f * f2));
        int round = Math.round(18.0f * f2);
        int round2 = Math.round(10.0f * f2);
        textView.setPadding(round, round2, round, round2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-434891754);
        gradientDrawable.setCornerRadius(100.0f * f2);
        gradientDrawable.setStroke(Math.max(1, Math.round(f2)), 704643071);
        textView.setBackground(gradientDrawable);
        textView.setElevation(6.0f * f2);
        FrameLayout frameLayout = new FrameLayout(context2);
        frameLayout.setClickable(false);
        frameLayout.setFocusable(false);
        frameLayout.setClipChildren(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
        layoutParams.topMargin = Math.round(f2 * 64.0f);
        frameLayout.addView(textView, layoutParams);
        viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        f = new WeakReference(frameLayout);
        textView.announceForAccessibility(str);
        frameLayout.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        frameLayout.animate().alpha(1.0f).setDuration(150L);
        frameLayout.postDelayed(new jv0(frameLayout, 1), z ? 3500L : WebViewScreenCapture.CACHE_TTL_MS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static void J(Activity activity, String str, CharSequence[] charSequenceArr, int i, final IntConsumer intConsumer) {
        CharSequence[] charSequenceArr2 = charSequenceArr;
        mv0 c2 = nv0.c(activity);
        int i2 = 1;
        if (c2 == null) {
            lw0 lw0Var = new lw0(activity, R.style.dialogTheme);
            e5 e5Var = (e5) lw0Var.c;
            e5Var.d = str;
            qe qeVar = new qe(intConsumer, i2);
            e5Var.o = charSequenceArr2;
            e5Var.q = qeVar;
            e5Var.t = i;
            e5Var.s = true;
            lw0Var.g("Cancel", null);
            lw0Var.i();
            return;
        }
        ContextThemeWrapper d2 = nv0.d(activity, c2);
        float f2 = d2.getResources().getDisplayMetrics().density;
        int color = d2.getColor(R.color.colorText);
        TypedValue typedValue = new TypedValue();
        d2.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        lv0 lv0Var = new lv0(d2);
        lv0Var.e(str);
        int h = nv0.h(d2, 360, nv0.e(d2));
        final nv0 nv0Var = new nv0(c2, lv0Var.a, h, h);
        LinearLayout linearLayout = new LinearLayout(d2);
        linearLayout.setOrientation(1);
        ?? r5 = 0;
        final int i3 = 0;
        while (i3 < charSequenceArr2.length) {
            LinearLayout linearLayout2 = new LinearLayout(d2);
            linearLayout2.setOrientation(r5);
            linearLayout2.setGravity(16);
            linearLayout2.setMinimumHeight(Math.round(48.0f * f2));
            linearLayout2.setPadding(Math.round(14.0f * f2), r5, Math.round(22.0f * f2), r5);
            linearLayout2.setBackgroundResource(typedValue.resourceId);
            o8 o8Var = new o8(d2, null, r5);
            o8Var.setChecked(i3 == i ? true : r5);
            o8Var.setClickable(r5);
            o8Var.setFocusable((boolean) r5);
            o8Var.setImportantForAccessibility(2);
            o8Var.setButtonTintList(ColorStateList.valueOf(color));
            linearLayout2.addView(o8Var);
            TextView textView = new TextView(d2);
            textView.setText(charSequenceArr2[i3]);
            textView.setTextColor(color);
            textView.setTextSize(2, 15.0f);
            ContextThemeWrapper contextThemeWrapper = d2;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.leftMargin = Math.round(6.0f * f2);
            linearLayout2.addView(textView, layoutParams);
            linearLayout2.setContentDescription(charSequenceArr[i3]);
            linearLayout2.setSelected(i3 == i);
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: qh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nv0.this.a();
                    intConsumer.accept(i3);
                }
            });
            linearLayout.addView(linearLayout2);
            i3++;
            r5 = 0;
            d2 = contextThemeWrapper;
            charSequenceArr2 = charSequenceArr;
        }
        lv0Var.a(linearLayout);
        lv0Var.c("Cancel", new o4(nv0Var, 24), null, null);
        nv0Var.f();
    }

    public static final void K(Object obj) {
        if (obj instanceof l31) {
            throw ((l31) obj).p;
        }
    }

    public static final String L(byte b2) {
        return b2 == 1 ? "quotation mark '\"'" : b2 == 2 ? "string escape sequence '\\'" : b2 == 4 ? "comma ','" : b2 == 5 ? "colon ':'" : b2 == 6 ? "start of the object '{'" : b2 == 7 ? "end of the object '}'" : b2 == 8 ? "start of the array '['" : b2 == 9 ? "end of the array ']'" : b2 == 10 ? "end of the input" : b2 == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        t0.k(str);
    }

    public static void b(View view) {
        bh1 bh1Var;
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup) || view.getWidth() == 0) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int round = Math.round(48.0f * view.getResources().getDisplayMetrics().density);
        Rect rect = new Rect();
        view.getHitRect(rect);
        int max = Math.max(0, round - rect.width()) / 2;
        int max2 = Math.max(0, round - rect.height()) / 2;
        if (max == 0 && max2 == 0) {
            return;
        }
        rect.inset(-max, -max2);
        TouchDelegate touchDelegate = viewGroup.getTouchDelegate();
        if (touchDelegate instanceof bh1) {
            bh1Var = (bh1) touchDelegate;
        } else {
            bh1Var = new bh1(viewGroup);
            viewGroup.setTouchDelegate(bh1Var);
        }
        ArrayList arrayList = bh1Var.b;
        ArrayList arrayList2 = bh1Var.a;
        int indexOf = arrayList2.indexOf(view);
        TouchDelegate touchDelegate2 = new TouchDelegate(new Rect(rect), view);
        if (indexOf >= 0) {
            arrayList.set(indexOf, touchDelegate2);
        } else {
            arrayList2.add(view);
            arrayList.add(touchDelegate2);
        }
    }

    public static final void c(xm1 xm1Var, h51 h51Var, nj0 nj0Var) {
        h51Var.getClass();
        nj0Var.getClass();
        a51 a51Var = (a51) xm1Var.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (a51Var == null || a51Var.r) {
            return;
        }
        a51Var.g(nj0Var, h51Var);
        mj0 mj0Var = ((xj0) nj0Var).i;
        if (mj0Var == mj0.q || mj0Var.compareTo(mj0.s) >= 0) {
            h51Var.d();
        } else {
            nj0Var.a(new ut(nj0Var, h51Var));
        }
    }

    public static ta d() {
        ta taVar = ta.l;
        taVar.getClass();
        ta taVar2 = taVar.f;
        if (taVar2 == null) {
            long nanoTime = System.nanoTime();
            ta.i.await(ta.j, TimeUnit.MILLISECONDS);
            ta taVar3 = ta.l;
            taVar3.getClass();
            if (taVar3.f != null || System.nanoTime() - nanoTime < ta.k) {
                return null;
            }
            return ta.l;
        }
        long nanoTime2 = taVar2.g - System.nanoTime();
        if (nanoTime2 > 0) {
            ta.i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        ta taVar4 = ta.l;
        taVar4.getClass();
        taVar4.f = taVar2.f;
        taVar2.f = null;
        return taVar2;
    }

    public static final byte e(char c2) {
        if (c2 < '~') {
            return eh.b[c2];
        }
        return (byte) 0;
    }

    public static void f(String str, boolean z) {
        if (z) {
            return;
        }
        t0.k(str);
    }

    public static void g(int i) {
        if (i >= 0) {
            return;
        }
        w31.o();
    }

    public static void h(wm wmVar, kk0 kk0Var, vm vmVar) {
        vmVar.o = -1;
        wl wlVar = vmVar.M;
        int[] iArr = vmVar.p0;
        wl wlVar2 = vmVar.L;
        wl wlVar3 = vmVar.J;
        wl wlVar4 = vmVar.K;
        wl wlVar5 = vmVar.I;
        vmVar.p = -1;
        int[] iArr2 = wmVar.p0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = wlVar5.g;
            int q = wmVar.q() - wlVar4.g;
            wlVar5.i = kk0Var.k(wlVar5);
            wlVar4.i = kk0Var.k(wlVar4);
            kk0Var.d(wlVar5.i, i);
            kk0Var.d(wlVar4.i, q);
            vmVar.o = 2;
            vmVar.Y = i;
            int i2 = q - i;
            vmVar.U = i2;
            int i3 = vmVar.b0;
            if (i2 < i3) {
                vmVar.U = i3;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = wlVar3.g;
        int k = wmVar.k() - wlVar2.g;
        wlVar3.i = kk0Var.k(wlVar3);
        wlVar2.i = kk0Var.k(wlVar2);
        kk0Var.d(wlVar3.i, i4);
        kk0Var.d(wlVar2.i, k);
        if (vmVar.a0 > 0 || vmVar.g0 == 8) {
            ba1 k2 = kk0Var.k(wlVar);
            wlVar.i = k2;
            kk0Var.d(k2, vmVar.a0 + i4);
        }
        vmVar.p = 2;
        vmVar.Z = i4;
        int i5 = k - i4;
        vmVar.V = i5;
        int i6 = vmVar.c0;
        if (i5 < i6) {
            vmVar.V = i6;
        }
    }

    public static void i(String str) {
        if (str.length() <= 0) {
            t0.k("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('!' > charAt || charAt >= 127) {
                t0.h(cl1.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                return;
            }
        }
    }

    public static void j(Object obj, String str) {
        if (obj != null) {
            return;
        }
        al1.g(str);
    }

    public static int k(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new nt0(context).a.areNotificationsEnabled() ? 0 : -1;
        }
        al1.g("permission must be non-null");
        return 0;
    }

    public static void l(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                t0.h(cl1.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i), str2).concat(cl1.p(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m(int r2, java.lang.String r3) {
        /*
            int r2 = android.opengl.GLES20.glCreateShader(r2)
            r0 = 0
            if (r2 == 0) goto L23
            android.opengl.GLES20.glShaderSource(r2, r3)
            android.opengl.GLES20.glCompileShader(r2)
            r3 = 1
            int[] r3 = new int[r3]
            r1 = 35713(0x8b81, float:5.0045E-41)
            android.opengl.GLES20.glGetShaderiv(r2, r1, r3, r0)
            r3 = r3[r0]
            if (r3 != 0) goto L23
            java.lang.String r3 = android.opengl.GLES20.glGetShaderInfoLog(r2)
            android.opengl.GLES20.glDeleteShader(r2)
            r2 = r0
            goto L25
        L23:
            java.lang.String r3 = "none"
        L25:
            if (r2 == 0) goto L28
            return r2
        L28:
            java.lang.String r2 = "failed to compile shader. Reason: "
            java.lang.String r2 = defpackage.fo.l(r2, r3)
            defpackage.t0.r(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr1.m(int, java.lang.String):int");
    }

    public static final l31 n(Throwable th) {
        th.getClass();
        return new l31(th);
    }

    public static final ir1 o(Context context, jl jlVar) {
        context.getClass();
        lr1 lr1Var = new lr1(jlVar.b);
        wq1 wq1Var = WorkDatabase.Companion;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        d71 d71Var = lr1Var.a;
        d71Var.getClass();
        hz0 hz0Var = jlVar.c;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        wq1Var.getClass();
        WorkDatabase a2 = wq1.a(applicationContext, d71Var, hz0Var, z);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        eh1 eh1Var = new eh1(applicationContext2, lr1Var);
        my0 my0Var = new my0(context.getApplicationContext(), jlVar, lr1Var, a2);
        return new ir1(context.getApplicationContext(), jlVar, lr1Var, a2, (List) jr1.p.invoke(context, jlVar, lr1Var, a2, eh1Var, my0Var), my0Var, eh1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r1.emit(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0054, B:20:0x0069, B:22:0x0071, B:32:0x0045, B:35:0x0050), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0083 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object p(defpackage.v30 r7, defpackage.mg r8, boolean r9, defpackage.sn r10) {
        /*
            boolean r0 = r10 instanceof defpackage.x30
            if (r0 == 0) goto L13
            r0 = r10
            x30 r0 = (defpackage.x30) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            x30 r0 = new x30
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.t
            int r1 = r0.u
            r2 = 0
            r3 = 2
            r4 = 1
            vo r5 = defpackage.vo.p
            if (r1 == 0) goto L49
            if (r1 == r4) goto L3d
            if (r1 != r3) goto L37
            boolean r9 = r0.s
            ed r7 = r0.r
            mg r8 = r0.q
            v30 r1 = r0.p
            K(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r1
            goto L54
        L35:
            r7 = move-exception
            goto L8e
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r7)
            return r2
        L3d:
            boolean r9 = r0.s
            ed r7 = r0.r
            mg r8 = r0.q
            v30 r1 = r0.p
            K(r10)     // Catch: java.lang.Throwable -> L35
            goto L69
        L49:
            K(r10)
            boolean r10 = r7 instanceof defpackage.mf1
            if (r10 != 0) goto La9
            ed r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L54:
            r0.p = r7     // Catch: java.lang.Throwable -> L35
            r0.q = r8     // Catch: java.lang.Throwable -> L35
            r0.r = r10     // Catch: java.lang.Throwable -> L35
            r0.s = r9     // Catch: java.lang.Throwable -> L35
            r0.u = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r10.a(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 != r5) goto L65
            goto L85
        L65:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L86
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.p = r1     // Catch: java.lang.Throwable -> L35
            r0.q = r8     // Catch: java.lang.Throwable -> L35
            r0.r = r7     // Catch: java.lang.Throwable -> L35
            r0.s = r9     // Catch: java.lang.Throwable -> L35
            r0.u = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r1.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L32
        L85:
            return r5
        L86:
            if (r9 == 0) goto L8b
            r8.g(r2)
        L8b:
            ak1 r7 = defpackage.ak1.a
            return r7
        L8e:
            throw r7     // Catch: java.lang.Throwable -> L8f
        L8f:
            r10 = move-exception
            if (r9 == 0) goto La8
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L99
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L99:
            if (r2 != 0) goto La5
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r2.<init>(r9)
            r2.initCause(r7)
        La5:
            r8.g(r2)
        La8:
            throw r10
        La9:
            mf1 r7 = (defpackage.mf1) r7
            java.lang.Throwable r7 = r7.p
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr1.p(v30, mg, boolean, sn):java.lang.Object");
    }

    public static final boolean q(int i, int i2) {
        return (i & i2) == i2;
    }

    public static String r(String str, String[] strArr, String[] strArr2) {
        int A = A(str, strArr2);
        return A >= 0 ? strArr[A] : "";
    }

    public static final lz s(Enum[] enumArr) {
        enumArr.getClass();
        return new lz(enumArr);
    }

    public static void t(View view) {
        if (view == null) {
            return;
        }
        view.addOnLayoutChangeListener(new ah1());
        view.post(new ur(view, 3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList u(android.content.Context r8, int r9) {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            d31 r1 = new d31
            r1.<init>(r0, r8)
            java.lang.Object r2 = defpackage.e31.c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = defpackage.e31.b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r9)     // Catch: java.lang.Throwable -> L3c
            c31 r5 = (defpackage.c31) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r8 != 0) goto L3f
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Lb8
        L3f:
            if (r8 == 0) goto L4d
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            int r7 = r8.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r9)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            return r3
        L55:
            java.lang.ThreadLocal r2 = defpackage.e31.a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L87
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = defpackage.oj.a(r0, r2, r8)     // Catch: java.lang.Exception -> L7f
            goto L87
        L7f:
            r2 = move-exception
            java.lang.String r3 = "ResourcesCompat"
            java.lang.String r5 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r3, r5, r2)
        L87:
            if (r4 == 0) goto Lb3
            java.lang.Object r2 = defpackage.e31.c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = defpackage.e31.b     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L9f
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto La1
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L9f
            r3.<init>()     // Catch: java.lang.Throwable -> L9f
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r8 = move-exception
            goto Lb1
        La1:
            c31 r0 = new c31     // Catch: java.lang.Throwable -> L9f
            android.content.res.Resources r1 = r1.a     // Catch: java.lang.Throwable -> L9f
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L9f
            r0.<init>(r4, r1, r8)     // Catch: java.lang.Throwable -> L9f
            r3.append(r9, r0)     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            goto Lb7
        Lb1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            throw r8
        Lb3:
            android.content.res.ColorStateList r4 = r0.getColorStateList(r9, r8)
        Lb7:
            return r4
        Lb8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr1.u(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static final int v(Cursor cursor, String str) {
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        columnNames.getClass();
        String concat = ".".concat(str);
        String str2 = "." + str + '`';
        int length = columnNames.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str3 = columnNames[i];
            int i3 = i2 + 1;
            if (str3.length() >= str.length() + 2 && (str3.endsWith(concat) || (str3.charAt(0) == '`' && str3.endsWith(str2)))) {
                return i2;
            }
            i++;
            i2 = i3;
        }
        return -1;
    }

    public static final int w(Cursor cursor, String str) {
        String str2;
        cursor.getClass();
        int v = v(cursor, str);
        if (v >= 0) {
            return v;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            columnNames.getClass();
            str2 = na.m0(columnNames);
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            str2 = "unknown";
        }
        t0.k(ev.q("column '", str, "' does not exist. Available columns: ", str2));
        return 0;
    }

    public static Display x(Context context) {
        return Build.VERSION.SDK_INT >= 30 ? g1.b(context) : ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    public static me y(ke keVar) {
        je jeVar = new je();
        jeVar.c = new y21();
        me meVar = new me(jeVar);
        jeVar.b = meVar;
        jeVar.a = keVar.getClass();
        try {
            Object a2 = keVar.a(jeVar);
            if (a2 == null) {
                return meVar;
            }
            jeVar.a = a2;
            return meVar;
        } catch (Exception e2) {
            meVar.q.n(e2);
            return meVar;
        }
    }

    public static String z(String str, String str2) {
        str.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder("`room_table_modification_trigger_");
        sb.append(str);
        sb.append('_');
        return ev.r(sb, str2, '`');
    }
}
