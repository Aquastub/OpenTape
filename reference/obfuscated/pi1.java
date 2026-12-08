package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class pi1 {
    public static final qd a;
    public static final pm0 b;
    public static Paint c;

    static {
        us1.h("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new vi1();
        } else if (i >= 29) {
            a = new ui1();
        } else if (i >= 28) {
            a = new ti1();
        } else if (i >= 26) {
            a = new si1();
        } else {
            Method method = ri1.r;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                a = new ri1();
            } else {
                a = new qi1();
            }
        }
        b = new pm0(16);
        c = null;
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, u50 u50Var, Resources resources, int i, String str, int i2, int i3, zu0 zu0Var, boolean z) {
        Typeface h;
        Typeface build;
        Font.Builder fontVariationSettings;
        Font build2;
        FontFamily build3;
        int i4 = 20;
        int i5 = -3;
        if (u50Var instanceof x50) {
            x50 x50Var = (x50) u50Var;
            String str2 = x50Var.d;
            h = null;
            int i6 = 1;
            boolean z2 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            if (TextUtils.isEmpty(str2) || (build = c(str2)) == null) {
                ArrayList arrayList = x50Var.a;
                if (arrayList.size() == 1) {
                    build = c(((n50) arrayList.get(0)).e);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= arrayList.size()) {
                                        break;
                                    }
                                    n50 n50Var = (n50) arrayList.get(i8);
                                    if (i8 == arrayList.size() - 1 && TextUtils.isEmpty(n50Var.f)) {
                                        customFallbackBuilder.setSystemFallback(n50Var.e);
                                        break;
                                    }
                                    String str3 = n50Var.e;
                                    String str4 = n50Var.f;
                                    Font d = d(c(str3));
                                    if (d == null) {
                                        Log.w("TypefaceCompat", "Unable identify the primary font for " + n50Var.e + ". Falling back to provider font.");
                                        break;
                                    }
                                    if (TextUtils.isEmpty(str4)) {
                                        build3 = ke0.w(d).build();
                                    } else {
                                        try {
                                            ke0.l();
                                            ke0.x();
                                            fontVariationSettings = h6.i(d).setFontVariationSettings(str4);
                                            build2 = fontVariationSettings.build();
                                            build3 = ke0.i(build2).build();
                                        } catch (IOException unused) {
                                            Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                        }
                                    }
                                    if (customFallbackBuilder == null) {
                                        customFallbackBuilder = ke0.d(build3);
                                    } else {
                                        customFallbackBuilder.addCustomFallback(build3);
                                    }
                                    i8++;
                                }
                                build = customFallbackBuilder.build();
                            } else {
                                if (c(((n50) arrayList.get(i7)).e) == null) {
                                    break;
                                }
                                i7++;
                            }
                        }
                    }
                    build = null;
                }
            }
            if (build != null) {
                if (zu0Var != null) {
                    new Handler(Looper.getMainLooper()).post(new p4(i4, zu0Var, build));
                }
                b.k(b(resources, i, str, i2, i3), build);
                return build;
            }
            Object[] objArr5 = !z ? zu0Var != null : x50Var.c != 0;
            int i9 = z ? x50Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            u70 u70Var = new u70(22, z2);
            u70Var.q = zu0Var;
            ArrayList arrayList2 = x50Var.a;
            v21 v21Var = new v21(handler, 0);
            n8 n8Var = new n8(7, u70Var, v21Var);
            int i10 = 4;
            if (objArr5 != true) {
                String a2 = t50.a(i3, arrayList2);
                Typeface typeface = (Typeface) t50.a.g(a2);
                if (typeface != null) {
                    v21Var.execute(new k2(i10, (Object) u70Var, (Object) typeface, (boolean) (objArr2 == true ? 1 : 0)));
                    h = typeface;
                } else {
                    r50 r50Var = new r50(n8Var, objArr == true ? 1 : 0);
                    synchronized (t50.c) {
                        try {
                            j91 j91Var = t50.d;
                            ArrayList arrayList3 = (ArrayList) j91Var.get(a2);
                            if (arrayList3 != null) {
                                arrayList3.add(r50Var);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(r50Var);
                                j91Var.put(a2, arrayList4);
                                q50 q50Var = new q50(a2, context, arrayList2, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = t50.b;
                                r50 r50Var2 = new r50(a2, i6);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                km kmVar = new km();
                                kmVar.q = q50Var;
                                kmVar.r = r50Var2;
                                kmVar.s = handler2;
                                threadPoolExecutor.execute(kmVar);
                            }
                        } finally {
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    t0.k("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                n50 n50Var2 = (n50) arrayList2.get(0);
                pm0 pm0Var = t50.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{n50Var2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String a3 = t50.a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) t50.a.g(a3);
                if (typeface2 != null) {
                    v21Var.execute(new k2(i10, (Object) u70Var, (Object) typeface2, (boolean) (objArr4 == true ? 1 : 0)));
                    h = typeface2;
                } else if (i9 == -1) {
                    Object[] objArr6 = {n50Var2};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = objArr6[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    s50 b2 = t50.b(a3, context, Collections.unmodifiableList(arrayList6), i3);
                    n8Var.P(b2);
                    h = b2.a;
                } else {
                    try {
                        try {
                            try {
                                s50 s50Var = (s50) t50.b.submit(new q50(a3, context, n50Var2, i3, 0)).get(i9, TimeUnit.MILLISECONDS);
                                n8Var.P(s50Var);
                                h = s50Var.a;
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        } catch (TimeoutException unused2) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused3) {
                        ((v21) n8Var.r).execute(new ne(i5, (int) (objArr3 == true ? 1 : 0), n8Var.q));
                    }
                }
            }
        } else {
            h = a.h(context, (v50) u50Var, resources, i3);
            if (zu0Var != null) {
                if (h != null) {
                    new Handler(Looper.getMainLooper()).post(new p4(i4, zu0Var, h));
                } else {
                    zu0Var.H(-3);
                }
            }
        }
        if (h != null) {
            b.k(b(resources, i, str, i2, i3), h);
        }
        return h;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        PositionedGlyphs shapeTextRun;
        int glyphCount;
        Font font;
        if (c == null) {
            c = new Paint();
        }
        c.setTextSize(10.0f);
        c.setTypeface(typeface);
        shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, c);
        glyphCount = shapeTextRun.glyphCount();
        if (glyphCount == 0) {
            return null;
        }
        font = shapeTextRun.getFont(0);
        return font;
    }
}
