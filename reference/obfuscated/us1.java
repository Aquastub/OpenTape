package defpackage;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build;
import android.os.Trace;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.ads.AdError;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Premium.ProCtaButton;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class us1 {
    public static long A;
    public static Method B;
    public static final mi p;
    public static final mi q;
    public static final mi r;
    public static final mi s;
    public static final mi t;
    public static final String[] u;
    public static final String[] v;
    public static final int[] w;
    public static final a71[] x;
    public static final my y;
    public static final my z;

    static {
        new wa(-16645629, -16250870, -15329767, 0, -1291845632, 704643071, -436207616);
        p = new mi(-9671565, -12763838, -14277078, 620756991, 1946157055, 1711276032, -16316664);
        q = new mi(-1, -1644820, -3552815, -1711276033, 0, 520093696, -16316664);
        r = new mi(-2066187, -4374312, -7527770, 704643071, 1728053247, 1932525624, -15597030);
        s = new mi(-7558, -670440, -3565050, 872415231, 1728053247, 1077093376, -15068416);
        t = new mi(-10658461, -12369081, -13421769, 0, 788529151, 1073741824, -16316664);
        u = new String[]{"lut_intensity", "saturation", "blacks", "whites", "grain", "vertical_resolution", "size", "motion", "motion_strength", "snow", "dropout_color", "jitter", "rainbow_banding", "dot_crawl", "dot_crawl_strength", "chroma_phase", "tape_noise", "chroma_noise", "shake", "crispy_resolution", "luma_noise_strength"};
        v = new String[]{"Intensity", "Saturation", "Blacks", "Whites", "Grain", "Resolution", "Size", "Motion sensor", "Motion strength", "Dropout", "Dropout color", "Tracking line", "Rainbow banding", "Dot crawl", "Dot crawl strength", "Hue shift", "Luma noise", "Chroma noise", "Jitter", "Crispy resolution", "Luma noise strength"};
        w = new int[]{R.drawable.ic_pref_color_grade, R.drawable.ic_pref_saturation, R.drawable.ic_pref_blacks, R.drawable.ic_pref_whites, R.drawable.ic_pref_grain, R.drawable.ic_pref_vertical_resolution, R.drawable.ic_pref_size, R.drawable.ic_pref_motion, R.drawable.ic_pref_shake, R.drawable.ic_pref_dropout, R.drawable.ic_pref_saturation, R.drawable.ic_pref_tracking_line, R.drawable.ic_pref_rainbow, R.drawable.ic_pref_dotcrawl, R.drawable.ic_pref_strength, R.drawable.ic_pref_chroma_phase, R.drawable.ic_pref_luma_noise, R.drawable.ic_pref_chroma_noise, R.drawable.ic_pref_vertical_jitter, R.drawable.ic_pref_vertical_resolution, R.drawable.ic_pref_strength};
        x = new a71[0];
        int i = 2;
        y = new my("NONE", i);
        z = new my("PENDING", i);
    }

    public static final oj0 A(uj0 uj0Var) {
        uj0Var.getClass();
        nj0 lifecycle = uj0Var.getLifecycle();
        lifecycle.getClass();
        io1 io1Var = lifecycle.a;
        while (true) {
            oj0 oj0Var = (oj0) ((AtomicReference) io1Var.q).get();
            if (oj0Var != null) {
                return oj0Var;
            }
            hc1 e = xc.e();
            au auVar = aw.a;
            oj0 oj0Var2 = new oj0(lifecycle, sc.Q(e, nn0.a.s));
            AtomicReference atomicReference = (AtomicReference) io1Var.q;
            do {
                rn rnVar = null;
                if (atomicReference.compareAndSet(null, oj0Var2)) {
                    au auVar2 = aw.a;
                    xc.H(oj0Var2, nn0.a.s, null, new bp(oj0Var2, rnVar, 3), 2);
                    return oj0Var2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static final tf B(rn rnVar) {
        tf tfVar;
        tf tfVar2;
        if (!(rnVar instanceof wv)) {
            return new tf(1, rnVar);
        }
        wv wvVar = (wv) rnVar;
        my myVar = ef0.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wv.w;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(wvVar);
            tfVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(wvVar, myVar);
                tfVar2 = null;
                break;
            }
            if (obj instanceof tf) {
                while (!atomicReferenceFieldUpdater.compareAndSet(wvVar, obj, myVar)) {
                    if (atomicReferenceFieldUpdater.get(wvVar) != obj) {
                        break;
                    }
                }
                tfVar2 = (tf) obj;
                break loop0;
            }
            if (obj != myVar && !(obj instanceof Throwable)) {
                te0.j(obj, "Inconsistent state ");
                return null;
            }
        }
        if (tfVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = tf.v;
            Object obj2 = atomicReferenceFieldUpdater2.get(tfVar2);
            if (!(obj2 instanceof zj) || ((zj) obj2).d == null) {
                tf.u.set(tfVar2, 536870911);
                atomicReferenceFieldUpdater2.set(tfVar2, s2.p);
                tfVar = tfVar2;
            } else {
                tfVar2.n();
            }
            if (tfVar != null) {
                return tfVar;
            }
        }
        return new tf(2, rnVar);
    }

    public static int D(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        t0.k(ev.m(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static boolean E(String str) {
        if (!"motion".equals(str) && !"motion_strength".equals(str)) {
            return true;
        }
        Boolean bool = ar0.q;
        return bool != null && bool.booleanValue();
    }

    public static boolean F() {
        if (Build.VERSION.SDK_INT >= 29) {
            return ch1.a();
        }
        try {
            if (B == null) {
                A = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                B = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) B.invoke(null, Long.valueOf(A))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e);
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            b20.i(cause);
            return false;
        }
    }

    public static boolean G(String str, k20 k20Var) {
        String str2 = k20Var.a;
        boolean z2 = k20Var.e;
        if (E(str2)) {
            return (str == null || dy0.g(str, str2)) ? z2 : ((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(str, str2), z2);
        }
        return false;
    }

    public static boolean H(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    public static boolean I(String str, k20 k20Var) {
        if (str == null) {
            return false;
        }
        float f = k20Var.c;
        float f2 = k20Var.b;
        return f > f2 ? Math.abs(h0(str, k20Var) - k20Var.d) > (k20Var.c - f2) * 0.005f : E(k20Var.a) && G(str, k20Var) != k20Var.e;
    }

    public static String J(int i, int i2) {
        StringBuilder sb = new StringBuilder(Integer.toString(i));
        while (sb.length() < i2) {
            sb.insert(0, '0');
        }
        return sb.toString();
    }

    public static String K(String str) {
        if ("motion_strength".equals(str)) {
            return "motion";
        }
        if ("dot_crawl_strength".equals(str)) {
            return "dot_crawl";
        }
        if ("dropout_color".equals(str)) {
            return "snow";
        }
        if ("vertical_resolution".equals(str)) {
            return "crispy_resolution";
        }
        if ("luma_noise_strength".equals(str)) {
            return "tape_noise";
        }
        return null;
    }

    public static long L(int i, String str) {
        int q2 = q(str, 0, i, false);
        Matcher matcher = un.m.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        while (q2 < i) {
            int q3 = q(str, q2 + 1, i, true);
            matcher.region(q2, q3);
            if (i3 == -1 && matcher.usePattern(un.m).matches()) {
                String group = matcher.group(1);
                group.getClass();
                i3 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                group2.getClass();
                i6 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                group3.getClass();
                i7 = Integer.parseInt(group3);
            } else if (i4 == -1 && matcher.usePattern(un.l).matches()) {
                String group4 = matcher.group(1);
                group4.getClass();
                i4 = Integer.parseInt(group4);
            } else {
                if (i5 == -1) {
                    Pattern pattern = un.k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        group5.getClass();
                        Locale locale = Locale.US;
                        locale.getClass();
                        String lowerCase = group5.toLowerCase(locale);
                        lowerCase.getClass();
                        String pattern2 = pattern.pattern();
                        pattern2.getClass();
                        i5 = nb1.y0(pattern2, lowerCase, 0, false, 6) / 4;
                    }
                }
                if (i2 == -1 && matcher.usePattern(un.j).matches()) {
                    String group6 = matcher.group(1);
                    group6.getClass();
                    i2 = Integer.parseInt(group6);
                }
            }
            q2 = q(str, q3 + 1, i, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += AdError.SERVER_ERROR_CODE;
        }
        if (i2 < 1601) {
            t0.k("Failed requirement.");
            return 0L;
        }
        if (i5 == -1) {
            t0.k("Failed requirement.");
            return 0L;
        }
        if (1 > i4 || i4 >= 32) {
            t0.k("Failed requirement.");
            return 0L;
        }
        if (i3 < 0 || i3 >= 24) {
            t0.k("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            t0.k("Failed requirement.");
            return 0L;
        }
        if (i7 < 0 || i7 >= 60) {
            t0.k("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(cl1.d);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final long M(String str) {
        char charAt;
        int length = str.length();
        int i = (length <= 0 || !nb1.t0("+-", str.charAt(0))) ? 0 : 1;
        if (length - i > 16) {
            int i2 = i;
            while (true) {
                if (i < length) {
                    char charAt2 = str.charAt(i);
                    if (charAt2 != '0') {
                        if ('1' > charAt2 || charAt2 >= ':') {
                            break;
                        }
                    } else if (i2 == i) {
                        i2++;
                    }
                    i++;
                } else if (length - i2 > 16) {
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
            }
        }
        return (!vb1.r0(str, "+", false) || length <= 1 || '0' > (charAt = str.charAt(1)) || charAt >= ':') ? Long.parseLong(str) : Long.parseLong(nb1.u0(1, str));
    }

    public static String N() {
        io1 io1Var = TapeeApp.v;
        SharedPreferences sharedPreferences = (SharedPreferences) io1Var.q;
        SharedPreferences sharedPreferences2 = (SharedPreferences) io1Var.q;
        if (sharedPreferences.getBoolean("custom_date_full", false) && sharedPreferences2.getString("custom_date", null) != null) {
            return sharedPreferences2.getString("custom_date", null);
        }
        Calendar calendar = Calendar.getInstance();
        return y(calendar.get(5), calendar.get(2) + 1, 1989);
    }

    public static String O(String str) {
        if ("lut_intensity".equals(str)) {
            return "Color intensity";
        }
        if ("vertical_resolution".equals(str)) {
            return "Crispy resolution";
        }
        int i = 0;
        while (true) {
            if (i >= 21) {
                i = -1;
                break;
            }
            if (u[i].equals(str)) {
                break;
            }
            i++;
        }
        return i >= 0 ? v[i] : str;
    }

    public static LayerDrawable P(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density * 1.2f;
        ShapeDrawable i0 = i0(R(f), new int[]{-16645629, -16250870, -15329767}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f});
        ShapeDrawable i02 = i0(R(f), new int[]{-1291845632, 0}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.18f});
        float f3 = f2 / 2.0f;
        ShapeDrawable i03 = i0(R(f - f3), new int[]{-436207616, 0, 0, 704643071}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.25f, 0.75f, 1.0f});
        i03.getPaint().setStyle(Paint.Style.STROKE);
        i03.getPaint().setStrokeWidth(f2);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{i0, i02, i03});
        int round = Math.round(f3);
        layerDrawable.setLayerInset(2, round, round, round, round);
        return layerDrawable;
    }

    public static void Q(Object obj, String str) {
        if (obj != null) {
            return;
        }
        al1.g(str.concat(" must not be null"));
    }

    public static RoundRectShape R(float f) {
        return new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null);
    }

    public static ni S(Context context, mi miVar, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        return new ni(miVar, f, 1.5f * f2, f2);
    }

    public static long T(long j, long j2) {
        long j3 = j + j2;
        if ((j ^ j3) >= 0 || (j ^ j2) < 0) {
            return j3;
        }
        throw new ArithmeticException("Addition overflows a long: " + j + " + " + j2);
    }

    public static int U(int i, int i2) {
        long j = i * i2;
        if (j < -2147483648L || j > 2147483647L) {
            throw new ArithmeticException(fo.j("Multiplication overflows an int: ", i, i2, " * "));
        }
        return (int) j;
    }

    public static long V(int i, long j) {
        if (i == -1) {
            if (j != Long.MIN_VALUE) {
                return -j;
            }
            throw new ArithmeticException("Multiplication overflows a long: " + j + " * " + i);
        }
        if (i == 0) {
            return 0L;
        }
        if (i == 1) {
            return j;
        }
        long j2 = i;
        long j3 = j * j2;
        if (j3 / j2 == j) {
            return j3;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j + " * " + i);
    }

    public static long W(long j, long j2) {
        if (j2 == 1) {
            return j;
        }
        if (j == 1) {
            return j2;
        }
        if (j == 0 || j2 == 0) {
            return 0L;
        }
        long j3 = j * j2;
        if (j3 / j2 == j && ((j != Long.MIN_VALUE || j2 != -1) && (j2 != Long.MIN_VALUE || j != -1))) {
            return j3;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j + " * " + j2);
    }

    public static int X(int i) {
        int i2 = i - 1;
        if ((i ^ i2) >= 0 || (i ^ 1) >= 0) {
            return i2;
        }
        throw new ArithmeticException(fo.i(i, "Subtraction overflows an int: ", " - 1"));
    }

    public static long Y(long j, long j2) {
        long j3 = j - j2;
        if ((j ^ j3) >= 0 || (j ^ j2) >= 0) {
            return j3;
        }
        throw new ArithmeticException("Subtraction overflows a long: " + j + " - " + j2);
    }

    public static int Z(long j) {
        if (j <= 2147483647L && j >= -2147483648L) {
            return (int) j;
        }
        throw new ArithmeticException("Calculation overflows an int: " + j);
    }

    public static final cb1 a(Object obj) {
        if (obj == null) {
            obj = zu0.g;
        }
        return new cb1(obj);
    }

    public static void a0(int i, int i2, int i3, Runnable runnable) {
        io1 io1Var = TapeeApp.v;
        ((SharedPreferences) io1Var.q).edit().putString("custom_date", y(i3, i2 + 1, i)).putBoolean("custom_date_full", true).putBoolean("change_year", true).apply();
        runnable.run();
    }

    public static String b(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static final void b0(ji0 ji0Var) {
        String c = ((fi) ji0Var).c();
        if (c == null) {
            c = "<local class name not available>";
        }
        throw new h71(ev.p("Serializer for class '", c, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.mf1 r4, defpackage.t80 r5, java.lang.Throwable r6, defpackage.sn r7) {
        /*
            boolean r0 = r7 instanceof defpackage.b40
            if (r0 == 0) goto L13
            r0 = r7
            b40 r0 = (defpackage.b40) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            b40 r0 = new b40
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.q
            int r1 = r0.r
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            java.lang.Throwable r6 = r0.p
            defpackage.kr1.K(r7)     // Catch: java.lang.Throwable -> L27
            goto L40
        L27:
            r4 = move-exception
            goto L43
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            r4 = 0
            return r4
        L30:
            defpackage.kr1.K(r7)
            r0.p = r6     // Catch: java.lang.Throwable -> L27
            r0.r = r2     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L27
            vo r5 = defpackage.vo.p
            if (r4 != r5) goto L40
            return r5
        L40:
            ak1 r4 = defpackage.ak1.a
            return r4
        L43:
            if (r6 == 0) goto L4a
            if (r6 == r4) goto L4a
            defpackage.sc.e(r4, r6)
        L4a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us1.c(mf1, t80, java.lang.Throwable, sn):java.lang.Object");
    }

    public static void c0(Activity activity, final Runnable runnable) {
        Calendar calendar = Calendar.getInstance();
        String string = ((SharedPreferences) TapeeApp.v.q).getString("custom_date", null);
        int i = 1;
        if (string != null) {
            String[] split = string.split("\\.");
            if (split.length == 3) {
                try {
                    calendar.set(Integer.parseInt(split[2]), Integer.parseInt(split[1]) - 1, Integer.parseInt(split[0]));
                } catch (NumberFormatException unused) {
                }
            }
        }
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        mv0 c = nv0.c(activity);
        if (c == null) {
            DatePickerDialog datePickerDialog = new DatePickerDialog(activity, R.style.dialogTheme, new DatePickerDialog.OnDateSetListener() { // from class: tp
                @Override // android.app.DatePickerDialog.OnDateSetListener
                public final void onDateSet(DatePicker datePicker, int i5, int i6, int i7) {
                    us1.a0(i5, i6, i7, runnable);
                }
            }, i2, i3, i4);
            datePickerDialog.setTitle("Change Date");
            datePickerDialog.show();
            return;
        }
        ContextThemeWrapper d = nv0.d(activity, c);
        DatePicker datePicker = (DatePicker) LayoutInflater.from(d).inflate(R.layout.view_date_spinner, (ViewGroup) null);
        datePicker.updateDate(i2, i3, i4);
        FrameLayout frameLayout = new FrameLayout(d);
        frameLayout.addView(datePicker, new FrameLayout.LayoutParams(-2, -2, 1));
        lv0 lv0Var = new lv0(d);
        lv0Var.e("Change Date");
        int h = nv0.h(d, 360, nv0.e(d));
        nv0 nv0Var = new nv0(c, lv0Var.a, h, h);
        lv0Var.a(frameLayout);
        lv0Var.c("Cancel", new o4(nv0Var, 24), "OK", new gl(i, nv0Var, datePicker, runnable));
        nv0Var.f();
    }

    public static final boolean d(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (ef0.X(charAt, 128) >= 0 || Character.isLetter(charAt)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d0(Activity activity, String str, final Runnable runnable, String str2, final fy0 fy0Var, String str3, fn0 fn0Var, u70 u70Var) {
        final int i;
        String str4;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            if (fn0Var != null) {
                fn0Var.run();
                return;
            }
            return;
        }
        mv0 c = nv0.c(activity);
        boolean z2 = c != null && ((MainActivity) c).L == 1;
        View inflate = LayoutInflater.from(c != null ? nv0.d(activity, c) : activity).inflate(R.layout.dialog_pro, (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.pro_dialog_root);
        float f = activity.getResources().getDisplayMetrics().density * 20.0f;
        int color = activity.getColor(R.color.proSurface);
        int i2 = (int) (activity.getResources().getDisplayMetrics().density * 2.0f);
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f - i2);
        int color2 = activity.getColor(R.color.proGradientStart);
        int color3 = activity.getColor(R.color.proGradientEnd);
        by0 by0Var = new by0(f, new int[]{color2, color3, -11907241, color3, color2});
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{max, max, max, max, max, max, max, max}, null, null));
        shapeDrawable.getPaint().setColor(color);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{by0Var, shapeDrawable});
        layerDrawable.setLayerInset(1, i2, i2, i2, i2);
        findViewById.setBackground(layerDrawable);
        boolean z3 = !z2 && activity.getResources().getConfiguration().orientation == 2;
        float f2 = activity.getResources().getDisplayMetrics().density;
        int min = Math.min(activity.getResources().getDisplayMetrics().widthPixels, activity.getResources().getDisplayMetrics().heightPixels);
        View findViewById2 = inflate.findViewById(R.id.pro_dialog_badge);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        findViewById2.measure(makeMeasureSpec, makeMeasureSpec);
        ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).topMargin = findViewById2.getMeasuredHeight() + ((int) (10.0f * f2));
        int i3 = (int) (24.0f * f2);
        inflate.findViewById(R.id.pro_dialog_content).setPadding(i3, (int) ((z3 ? 14 : 18) * f2), i3, (int) ((z3 ? 10 : 14) * f2));
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int min2 = Math.min((int) (420.0f * f2), (int) (Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels) * 0.9f));
        int min3 = Math.min((int) (340.0f * f2), (int) (min * 0.9f));
        final Runnable[] runnableArr = new Runnable[1];
        ((TextView) inflate.findViewById(R.id.pro_dialog_title)).setText(str);
        ((TextView) inflate.findViewById(R.id.pro_dialog_message)).setVisibility(8);
        ProCtaButton proCtaButton = (ProCtaButton) inflate.findViewById(R.id.pro_dialog_primary);
        float min4 = Math.min(1.0f, (Math.min(min3, min - ((int) (32.0f * f2))) - (i3 * 2)) / (f2 * 240.0f));
        proCtaButton.m(min4);
        if (min4 < 1.0f) {
            int[] g = ProCtaButton.g(activity, min4);
            i = 0;
            proCtaButton.getLayoutParams().width = g[0];
            proCtaButton.getLayoutParams().height = g[1];
            inflate.findViewById(R.id.pro_dialog_secondary).getLayoutParams().width = g[0];
        } else {
            i = 0;
        }
        proCtaButton.setOnClickListener(new View.OnClickListener() { // from class: zx0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i;
                Runnable runnable2 = runnable;
                Runnable[] runnableArr2 = runnableArr;
                switch (i4) {
                    case 0:
                        runnableArr2[0].run();
                        runnable2.run();
                        break;
                    default:
                        runnableArr2[0].run();
                        if (runnable2 != null) {
                            runnable2.run();
                            break;
                        }
                        break;
                }
            }
        });
        View findViewById3 = inflate.findViewById(R.id.pro_dialog_secondary);
        TextView textView = (TextView) inflate.findViewById(R.id.pro_dialog_secondary_label);
        if (str2 != null) {
            findViewById3.setVisibility(i);
            Drawable drawable = activity.getDrawable(R.drawable.ic_ad_clapper);
            if (drawable == null) {
                str4 = str2;
            } else {
                int textSize = (int) (textView.getTextSize() * 0.95f);
                drawable.setBounds(0, 0, drawable.getIntrinsicHeight() > 0 ? Math.round((textSize * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) : textSize, textSize);
                int i4 = Build.VERSION.SDK_INT >= 29 ? 2 : 0;
                SpannableStringBuilder append = new SpannableStringBuilder(str2).append((CharSequence) "  ");
                int length = append.length();
                append.append((CharSequence) " ");
                append.setSpan(new ImageSpan(drawable, i4), length, append.length(), 33);
                str4 = append;
            }
            textView.setText(str4);
            findViewById3.setContentDescription(str2.concat(" (ad)"));
            final int i5 = 1;
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: zx0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i5;
                    Runnable runnable2 = fy0Var;
                    Runnable[] runnableArr2 = runnableArr;
                    switch (i42) {
                        case 0:
                            runnableArr2[0].run();
                            runnable2.run();
                            break;
                        default:
                            runnableArr2[0].run();
                            if (runnable2 != null) {
                                runnable2.run();
                                break;
                            }
                            break;
                    }
                }
            });
            if (u70Var != null) {
                Runnable[] runnableArr2 = new Runnable[1];
                ay0 ay0Var = new ay0(u70Var, inflate.findViewById(R.id.pro_dialog_secondary_spinner), textView, findViewById3, str4, str2.concat(" (ad)"));
                runnableArr2[0] = new gl(7, findViewById3, ay0Var, runnableArr2);
                ay0Var.run();
                findViewById3.addOnAttachStateChangeListener(new zf(runnableArr2, 2));
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.pro_dialog_dismiss);
        textView2.setText(str3);
        textView2.setOnClickListener(new iq(runnableArr, 6));
        if (c != null) {
            nv0 nv0Var = new nv0(c, inflate, min2, min3);
            runnableArr[0] = new o4(nv0Var, 24);
            if (fn0Var != null) {
                nv0Var.f = fn0Var;
            }
            nv0Var.f();
            return;
        }
        Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        dialog.setContentView(inflate);
        runnableArr[0] = new o4(dialog, 25);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (!z3) {
                min2 = min3;
            }
            window.setLayout(min2, -2);
            window.setDimAmount(0.9411765f);
        }
        if (fn0Var != null) {
            dialog.setOnDismissListener(new fq(fn0Var, 2));
        }
        dialog.show();
    }

    public static final void e(fe1 fe1Var, je1 je1Var, String str) {
        ke1 ke1Var = ke1.h;
        ke1.i.fine(je1Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + fe1Var.a);
    }

    public static ArrayList e0(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (int i = 0; i < 21; i++) {
            String str = u[i];
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                k20 k20Var = (k20) it.next();
                if (k20Var.a.equals(str) && !arrayList.contains(k20Var)) {
                    arrayList.add(k20Var);
                }
            }
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            k20 k20Var2 = (k20) it2.next();
            if (!arrayList.contains(k20Var2)) {
                arrayList.add(k20Var2);
            }
        }
        return arrayList;
    }

    public static final long f(String str) {
        fx fxVar;
        long j;
        char charAt;
        int length = str.length();
        if (length == 0) {
            t0.k("The string is empty");
            return 0L;
        }
        int i = cx.s;
        char charAt2 = str.charAt(0);
        int i2 = (charAt2 == '+' || charAt2 == '-') ? 1 : 0;
        boolean z2 = i2 > 0 && str.length() > 0 && oi1.u(str.charAt(0), '-', false);
        if (length <= i2) {
            t0.k("No components");
            return 0L;
        }
        if (str.charAt(i2) != 'P') {
            w31.o();
            return 0L;
        }
        int i3 = i2 + 1;
        if (i3 == length) {
            w31.o();
            return 0L;
        }
        fx fxVar2 = null;
        long j2 = 0;
        boolean z3 = false;
        while (i3 < length) {
            if (str.charAt(i3) != 'T') {
                int i4 = i3;
                while (i4 < str.length() && (('0' <= (charAt = str.charAt(i4)) && charAt < ':') || nb1.t0("+-.", charAt))) {
                    i4++;
                }
                String substring = str.substring(i3, i4);
                if (substring.length() == 0) {
                    w31.o();
                    return 0L;
                }
                int length2 = substring.length() + i3;
                if (length2 < 0 || length2 >= str.length()) {
                    t0.k("Missing unit for value ".concat(substring));
                    return 0L;
                }
                char charAt3 = str.charAt(length2);
                int i5 = length2 + 1;
                fx fxVar3 = fx.SECONDS;
                if (z3) {
                    if (charAt3 == 'H') {
                        fxVar = fx.HOURS;
                    } else if (charAt3 == 'M') {
                        fxVar = fx.MINUTES;
                    } else {
                        if (charAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + charAt3);
                        }
                        fxVar = fxVar3;
                    }
                } else {
                    if (charAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + charAt3);
                    }
                    fxVar = fx.DAYS;
                }
                if (fxVar2 != null && fxVar2.compareTo(fxVar) <= 0) {
                    t0.k("Unexpected order of duration components");
                    return 0L;
                }
                int x0 = nb1.x0(substring, '.', 0, 6);
                if (fxVar != fxVar3 || x0 <= 0) {
                    j2 = cx.k(j2, g0(M(substring), fxVar));
                } else {
                    long k = cx.k(j2, g0(M(substring.substring(0, x0)), fxVar));
                    double parseDouble = Double.parseDouble(substring.substring(x0));
                    double h = fu1.h(parseDouble, fxVar, fx.NANOSECONDS);
                    if (Double.isNaN(h)) {
                        t0.k("Duration value cannot be NaN.");
                    } else if (Double.isNaN(h)) {
                        t0.k("Cannot round NaN value.");
                    } else {
                        long round = Math.round(h);
                        if (-4611686018426999999L > round || round >= 4611686018427000000L) {
                            double h2 = fu1.h(parseDouble, fxVar, fx.MILLISECONDS);
                            if (Double.isNaN(h2)) {
                                t0.k("Cannot round NaN value.");
                            } else {
                                j = t(Math.round(h2));
                            }
                        } else {
                            j = u(round);
                        }
                        j2 = cx.k(k, j);
                    }
                    j = 0;
                    j2 = cx.k(k, j);
                }
                fxVar2 = fxVar;
                i3 = i5;
            } else {
                if (z3 || (i3 = i3 + 1) == length) {
                    w31.o();
                    return 0L;
                }
                z3 = true;
            }
        }
        return z2 ? cx.o(j2) : j2;
    }

    public static final long f0(int i, fx fxVar) {
        if (fxVar.compareTo(fx.SECONDS) > 0) {
            return g0(i, fxVar);
        }
        return u(TimeUnit.NANOSECONDS.convert(i, fxVar.p));
    }

    public static final Object g(List list, sn snVar) {
        return list.isEmpty() ? xy.p : new hb((ju[]) list.toArray(new ju[0])).a(snVar);
    }

    public static final long g0(long j, fx fxVar) {
        TimeUnit timeUnit = fxVar.p;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        return ((-convert) > j || j > convert) ? s(ef0.V(TimeUnit.MILLISECONDS.convert(j, timeUnit))) : u(timeUnit2.convert(j, timeUnit));
    }

    public static void h(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static float h0(String str, k20 k20Var) {
        float f;
        if (str == null || dy0.g(str, k20Var.a)) {
            f = k20Var.d;
        } else {
            io1 io1Var = TapeeApp.v;
            String str2 = k20Var.a;
            f = ((SharedPreferences) io1Var.q).getFloat(io1.v(str, str2), k20Var.d);
        }
        return Math.max(k20Var.b, Math.min(k20Var.c, f));
    }

    public static void i(xc1 xc1Var, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                xc1Var.y0(i);
            } else if (obj instanceof byte[]) {
                xc1Var.l0(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                xc1Var.x(i, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                xc1Var.x(i, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                xc1Var.j0(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                xc1Var.j0(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                xc1Var.j0(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                xc1Var.j0(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                xc1Var.a0(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                xc1Var.j0(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static ShapeDrawable i0(Shape shape, int[] iArr, float[] fArr) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(shape);
        shapeDrawable.setShaderFactory(new ki(iArr, fArr, 0));
        return shapeDrawable;
    }

    public static final Set j(a71 a71Var) {
        a71Var.getClass();
        if (a71Var instanceof be) {
            return ((be) a71Var).a();
        }
        HashSet hashSet = new HashSet(a71Var.d());
        int d = a71Var.d();
        for (int i = 0; i < d; i++) {
            hashSet.add(a71Var.e(i));
        }
        return hashSet;
    }

    public static void k(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            te0.f(i3, ev.v("startIndex: ", i, ", endIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            t0.k(fo.j("startIndex: ", i, i2, " > endIndex: "));
        }
    }

    public static void l(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            te0.f(i3, ev.v("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            t0.k(fo.j("fromIndex: ", i, i2, " > toIndex: "));
        }
    }

    public static final a71[] m(List list) {
        a71[] a71VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (a71VarArr = (a71[]) list.toArray(new a71[0])) == null) ? x : a71VarArr;
    }

    public static int n(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j > j2 ? 1 : 0;
    }

    public static final mz o(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr) {
        enumArr.getClass();
        jz jzVar = new jz(str, enumArr.length);
        int length = enumArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Enum r5 = enumArr[i];
            int i3 = i2 + 1;
            String str2 = (String) na.j0(i2, strArr);
            if (str2 == null) {
                str2 = r5.name();
            }
            jzVar.j(str2, false);
            Annotation[] annotationArr2 = (Annotation[]) na.j0(i2, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    annotation.getClass();
                    int i4 = jzVar.d;
                    List[] listArr = jzVar.f;
                    List list = listArr[i4];
                    if (list == null) {
                        list = new ArrayList(1);
                        listArr[jzVar.d] = list;
                    }
                    list.add(annotation);
                }
            }
            i++;
            i2 = i3;
        }
        mz mzVar = new mz(str, enumArr);
        mzVar.c = jzVar;
        return mzVar;
    }

    public static final t31 p(Context context, Class cls, String str) {
        context.getClass();
        if (!nb1.A0(str)) {
            return new t31(context, cls, str);
        }
        t0.k("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    public static int q(String str, int i, int i2, boolean z2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (!z2)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final long s(long j) {
        long j2 = (j << 1) + 1;
        int i = cx.s;
        int i2 = dx.a;
        return j2;
    }

    public static final long t(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? s(ef0.V(j)) : u(j * 1000000);
    }

    public static final long u(long j) {
        long j2 = j << 1;
        int i = cx.s;
        int i2 = dx.a;
        return j2;
    }

    public static long w(long j, long j2) {
        return j >= 0 ? j / j2 : ((j + 1) / j2) - 1;
    }

    public static int x(int i, long j) {
        long j2 = i;
        return (int) (((j % j2) + j2) % j2);
    }

    public static String y(int i, int i2, int i3) {
        return J(i, 2) + "." + J(i2, 2) + "." + J(i3, 4);
    }

    public static final String z(long j) {
        return String.format("%6s", Arrays.copyOf(new Object[]{j <= -999500000 ? fo.q(new StringBuilder(), (j - 500000000) / 1000000000, " s ") : j <= -999500 ? fo.q(new StringBuilder(), (j - 500000) / 1000000, " ms") : j <= 0 ? fo.q(new StringBuilder(), (j - 500) / 1000, " µs") : j < 999500 ? fo.q(new StringBuilder(), (j + 500) / 1000, " µs") : j < 999500000 ? fo.q(new StringBuilder(), (j + 500000) / 1000000, " ms") : fo.q(new StringBuilder(), (j + 500000000) / 1000000000, " s ")}, 1));
    }

    public abstract Path C(float f, float f2, float f3, float f4);

    public abstract String r(byte[] bArr, int i, int i2);

    public abstract int v(String str, byte[] bArr, int i, int i2);
}
