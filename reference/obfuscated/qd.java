package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.work.impl.WorkDatabase;
import com.google.protobuf.DescriptorProtos;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class qd {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};
    public static final vo g = vo.p;
    public static final Object h = new Object();
    public static final byte[] i = {48, 49, 53, 0};
    public static final byte[] j = {48, 49, 48, 0};
    public static final byte[] k = {48, 48, 57, 0};
    public static final byte[] l = {48, 48, 53, 0};
    public static final byte[] m = {48, 48, 49, 0};
    public static final byte[] n = {48, 48, 49, 0};
    public static final byte[] o = {48, 48, 50, 0};

    public qd() {
        new ConcurrentHashMap();
    }

    public static void A(TextView textView, int i2) {
        kr1.g(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            g9.p(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void B(TextView textView, int i2) {
        kr1.g(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void C(TextView textView, int i2) {
        kr1.g(i2);
        if (i2 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i2 - r0, 1.0f);
        }
    }

    public static boolean D(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] == bArr2[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public static void E(SwitchCompat switchCompat) {
        Context context = switchCompat.getContext();
        switchCompat.setShowText(false);
        switchCompat.setSplitTrack(false);
        switchCompat.setThumbTintList(null);
        switchCompat.setTrackTintList(null);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, new id1(context, -1, true));
        stateListDrawable.addState(new int[0], new id1(context, -3289646, false));
        switchCompat.setThumbDrawable(stateListDrawable);
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{R.attr.state_checked}, H(context, context.getColor(com.owner.tapee.R.color.toggleOn)));
        stateListDrawable2.addState(new int[0], H(context, -12763838));
        switchCompat.setTrackDrawable(stateListDrawable2);
        switchCompat.setSwitchMinWidth(l(context, 44));
    }

    public static int F(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i2});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final String G(a71 a71Var) {
        return fj.M0(ef0.N0(0, a71Var.d()), ", ", a71Var.h() + '(', ")", new rw0(a71Var, 0), 24);
    }

    public static ShapeDrawable H(Context context, int i2) {
        float l2 = l(context, 26) / 2.0f;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{l2, l2, l2, l2, l2, l2, l2, l2}, null, null));
        shapeDrawable.getPaint().setColor(i2);
        shapeDrawable.setIntrinsicWidth(l(context, 44));
        shapeDrawable.setIntrinsicHeight(l(context, 26));
        int l3 = l(context, 3);
        shapeDrawable.setPadding(l3, 0, l3, 0);
        return shapeDrawable;
    }

    public static ActionMode.Callback I(ActionMode.Callback callback) {
        return (!(callback instanceof ff1) || Build.VERSION.SDK_INT < 26) ? callback : ((ff1) callback).a;
    }

    public static ActionMode.Callback J(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof ff1) || callback == null) ? callback : new ff1(callback, textView);
    }

    public static final nh0 a(rg0 rg0Var, o80 o80Var) {
        rg0Var.getClass();
        vg0 vg0Var = new vg0();
        xg0 xg0Var = rg0Var.a;
        vg0Var.a = xg0Var.a;
        vg0Var.b = xg0Var.d;
        vg0Var.c = xg0Var.b;
        vg0Var.d = xg0Var.c;
        String str = xg0Var.e;
        vg0Var.e = xg0Var.f;
        vg0Var.f = xg0Var.g;
        vg0Var.g = xg0Var.j;
        boolean z = xg0Var.h;
        vg0Var.h = xg0Var.i;
        vg0Var.i = rg0Var.b;
        o80Var.invoke(vg0Var);
        if (!ef0.J(str, "    ")) {
            t0.k("Indent should not be specified when default printing mode is used");
            return null;
        }
        xg0 xg0Var2 = new xg0(vg0Var.a, vg0Var.c, vg0Var.d, vg0Var.b, str, vg0Var.e, vg0Var.f, z, vg0Var.h, vg0Var.g);
        p21 p21Var = vg0Var.i;
        p21Var.getClass();
        nh0 nh0Var = new nh0(xg0Var2, p21Var);
        if (p21Var != l71.a) {
            boolean z2 = xg0Var2.j != ei.p;
            for (Map.Entry entry : ((Map) p21Var.b).entrySet()) {
                ji0 ji0Var = (ji0) entry.getKey();
                qn qnVar = (qn) entry.getValue();
                if (qnVar instanceof on) {
                    ji0Var.getClass();
                    ((on) qnVar).a.getClass();
                } else {
                    if (!(qnVar instanceof pn)) {
                        te0.b();
                        return null;
                    }
                    ji0Var.getClass();
                }
            }
            for (Map.Entry entry2 : ((Map) p21Var.c).entrySet()) {
                ji0 ji0Var2 = (ji0) entry2.getKey();
                for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                    ji0 ji0Var3 = (ji0) entry3.getKey();
                    vi0 vi0Var = (vi0) entry3.getValue();
                    ji0Var2.getClass();
                    ji0Var3.getClass();
                    vi0Var.getClass();
                    a71 descriptor = vi0Var.getDescriptor();
                    zu0 kind = descriptor.getKind();
                    if ((kind instanceof sw0) || ef0.J(kind, e71.s)) {
                        te0.x("Serializer for ", ((fi) ji0Var3).c(), " can't be registered as a subclass for polymorphic serialization because its kind ", kind, " is not concrete. To work with multiple hierarchies, register it as a base class.");
                        return null;
                    }
                    if (z2 && (ef0.J(kind, xb1.t) || ef0.J(kind, xb1.u) || (kind instanceof sx0) || (kind instanceof f71))) {
                        te0.x("Serializer for ", ((fi) ji0Var3).c(), " of kind ", kind, " cannot be serialized polymorphically with class discriminator.");
                        return null;
                    }
                    if (z2) {
                        int d2 = descriptor.d();
                        for (int i2 = 0; i2 < d2; i2++) {
                            String e2 = descriptor.e(i2);
                            if (ef0.J(e2, xg0Var2.g)) {
                                te0.t("Polymorphic serializer for ", ji0Var3, " has property '", e2, "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                                return null;
                            }
                        }
                    }
                }
            }
            for (Map.Entry entry4 : ((Map) p21Var.d).entrySet()) {
                ji0 ji0Var4 = (ji0) entry4.getKey();
                o80 o80Var2 = (o80) entry4.getValue();
                ji0Var4.getClass();
                o80Var2.getClass();
                oi1.f(1, o80Var2);
            }
            for (Map.Entry entry5 : p21Var.a.entrySet()) {
                ji0 ji0Var5 = (ji0) entry5.getKey();
                o80 o80Var3 = (o80) entry5.getValue();
                ji0Var5.getClass();
                o80Var3.getClass();
                oi1.f(1, o80Var3);
            }
        }
        return nh0Var;
    }

    public static final ok0 b(vi0 vi0Var, vi0 vi0Var2) {
        vi0Var.getClass();
        vi0Var2.getClass();
        return new ok0(vi0Var, vi0Var2);
    }

    public static final int c(WorkDatabase workDatabase, String str) {
        Long E = ((n8) workDatabase.preferenceDao()).E(str);
        int longValue = E != null ? (int) E.longValue() : 0;
        ((n8) workDatabase.preferenceDao()).G(new ax0(Long.valueOf(longValue != Integer.MAX_VALUE ? longValue + 1 : 0), str));
        return longValue;
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x028a, code lost:
    
        if (r7.d == r6) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0112, code lost:
    
        if (r4.d == r12) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(defpackage.wm r40, defpackage.kk0 r41, java.util.ArrayList r42, int r43) {
        /*
            Method dump skipped, instructions count: 1776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd.d(wm, kk0, java.util.ArrayList, int):void");
    }

    public static int e(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] f(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        return jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.p50 g(android.content.Context r13) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 3
            if (r0 < r1) goto Ld
            et r0 = new et
            r0.<init>(r2)
            goto L12
        Ld:
            po r0 = new po
            r0.<init>(r2)
        L12:
            android.content.pm.PackageManager r1 = r13.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            defpackage.kr1.j(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L2b:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L47
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L2b
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L2b
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L2b
            goto L48
        L47:
            r4 = r5
        L48:
            if (r4 != 0) goto L4c
        L4a:
            r6 = r5
            goto L7d
        L4c:
            java.lang.String r7 = r4.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r8 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            android.content.pm.Signature[] r0 = r0.j(r1, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            int r2 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
        L5a:
            if (r3 >= r2) goto L68
            r4 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            byte[] r4 = r4.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            r1.add(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            int r3 = r3 + 1
            goto L5a
        L68:
            java.util.List r10 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            n50 r6 = new n50     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r9 = "emojicompat-emoji-font"
            r11 = 0
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            goto L7d
        L76:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L4a
        L7d:
            if (r6 != 0) goto L80
            goto L8a
        L80:
            p50 r5 = new p50
            o50 r0 = new o50
            r0.<init>(r13, r6)
            r5.<init>(r0)
        L8a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd.g(android.content.Context):p50");
    }

    public static int l(Context context, int i2) {
        return Math.round(i2 * context.getResources().getDisplayMetrics().density);
    }

    public static y50 m(y50[] y50VarArr, int i2) {
        int i3 = (i2 & 1) == 0 ? CommonGatewayClient.CODE_400 : 700;
        boolean z = (i2 & 2) != 0;
        y50 y50Var = null;
        int i4 = DescriptorProtos.Edition.EDITION_MAX_VALUE;
        for (y50 y50Var2 : y50VarArr) {
            int abs = (Math.abs(y50Var2.c - i3) * 2) + (y50Var2.d == z ? 0 : 1);
            if (y50Var == null || i4 > abs) {
                y50Var = y50Var2;
                i4 = abs;
            }
        }
        return y50Var;
    }

    public static final cr1 n(ur1 ur1Var) {
        ur1Var.getClass();
        return new cr1(ur1Var.a, ur1Var.t);
    }

    public static cz0 o(String str) {
        if (str.equals("http/1.0")) {
            return cz0.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return cz0.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return cz0.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return cz0.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return cz0.SPDY_3;
        }
        if (str.equals("quic")) {
            return cz0.QUIC;
        }
        b20.l("Unexpected protocol: ".concat(str));
        return null;
    }

    public static final vi0 p(vi0 vi0Var) {
        vi0Var.getClass();
        return vi0Var.getDescriptor().b() ? vi0Var : new pt0(vi0Var);
    }

    public static final g61 q(Object obj) {
        if (obj != sc.b) {
            return (g61) obj;
        }
        t0.o("Does not contain segment");
        return null;
    }

    public static yw0 r(m9 m9Var) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new yw0(g9.m(m9Var));
        }
        TextPaint textPaint = new TextPaint(m9Var.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = m9Var.getBreakStrategy();
        int hyphenationFrequency = m9Var.getHyphenationFrequency();
        if (m9Var.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i2 < 28 || (m9Var.getInputType() & 15) != 3) {
                boolean z = m9Var.getLayoutDirection() == 1;
                switch (m9Var.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(g9.d(DecimalFormatSymbols.getInstance(m9Var.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new yw0(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static final void s(jo joVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = oo.a.iterator();
        while (it.hasNext()) {
            try {
                ((no) it.next()).handleException(joVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    sc.e(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            sc.e(th, new iv(joVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final int t(a71 a71Var, a71[] a71VarArr) {
        a71VarArr.getClass();
        int hashCode = (a71Var.h().hashCode() * 31) + Arrays.hashCode(a71VarArr);
        int d2 = a71Var.d();
        int i2 = 1;
        while (true) {
            int i3 = 0;
            if (!(d2 > 0)) {
                break;
            }
            int i4 = d2 - 1;
            int i5 = i2 * 31;
            String h2 = a71Var.g(a71Var.d() - d2).h();
            if (h2 != null) {
                i3 = h2.hashCode();
            }
            i2 = i5 + i3;
            d2 = i4;
        }
        int d3 = a71Var.d();
        int i6 = 1;
        while (true) {
            if (!(d3 > 0)) {
                return (((hashCode * 31) + i2) * 31) + i6;
            }
            int i7 = d3 - 1;
            int i8 = i6 * 31;
            zu0 kind = a71Var.g(a71Var.d() - d3).getKind();
            i6 = i8 + (kind != null ? kind.hashCode() : 0);
            d3 = i7;
        }
    }

    public static final boolean u(AssertionError assertionError) {
        Logger logger = au0.a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? nb1.s0(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    public static final boolean v(Object obj) {
        return obj == sc.b;
    }

    public static void w(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final int z(i61 i61Var, int i2) {
        int i3;
        int[] iArr = i61Var.u;
        int i4 = i2 + 1;
        int length = i61Var.t.length;
        iArr.getClass();
        int i5 = length - 1;
        int i6 = 0;
        while (true) {
            if (i6 <= i5) {
                i3 = (i6 + i5) >>> 1;
                int i7 = iArr[i3];
                if (i7 >= i4) {
                    if (i7 <= i4) {
                        break;
                    }
                    i5 = i3 - 1;
                } else {
                    i6 = i3 + 1;
                }
            } else {
                i3 = (-i6) - 1;
                break;
            }
        }
        return i3 >= 0 ? i3 : ~i3;
    }

    public abstract Typeface h(Context context, v50 v50Var, Resources resources, int i2);

    public abstract Typeface i(Context context, y50[] y50VarArr, int i2);

    public Typeface j(Context context, List list, int i2) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface k(Context context, Resources resources, int i2, String str, int i3) {
        File O = vs.O(context);
        if (O == null) {
            return null;
        }
        try {
            if (vs.E(O, resources, i2)) {
                return Typeface.createFromFile(O.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            O.delete();
        }
    }

    public abstract void x(Throwable th);

    public abstract void y(y4 y4Var);
}
