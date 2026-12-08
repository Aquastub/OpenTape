package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.sun.jna.Function;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Calendar;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class iv0 {
    public static final String[] H0 = {"vhs8", "vhs2", "vhs3", "vhs10", "vhs12", "vhs9", "vhs7", "vhs15", "vhs1", "vhs13", "vhs14"};
    public static final String[] I0 = {"vhs3", "vhs10", "vhs12", "vhs9", "vhs7", "vhs15", "vhs1", "vhs13", "vhs14"};
    public static final String[] J0 = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"};
    public static final int[] K0 = {-2672579, -7643506, -12616774, -16736113};
    public Canvas A;
    public boolean A0;
    public Paint B;
    public int B0;
    public Paint C;
    public int C0;
    public byte[] D;
    public float D0;
    public float[] E;
    public long E0;
    public float[] F;
    public float F0;
    public boolean[] G;
    public int[] H;
    public int[] I;
    public int[] J;
    public float[] K;
    public float[] L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public int Q;
    public long R;
    public final Rect S;
    public final Path T;
    public final Path U;
    public final Path V;
    public final Calendar W;
    public boolean X;
    public long Y;
    public boolean Z;
    public final Context a;
    public boolean a0;
    public bf b0;
    public final Handler c0;
    public final hv0 d0;
    public final v7 e0;
    public int f;
    public volatile int f0;
    public int g;
    public boolean g0;
    public int h;
    public boolean h0;
    public int i;
    public boolean i0;
    public String j;
    public float j0;
    public long k0;
    public long l0;
    public Paint m;
    public boolean m0;
    public Typeface n;
    public final hv0 n0;
    public Typeface o;
    public final hv0 o0;
    public final hv0 p0;
    public Bitmap q0;
    public volatile Bitmap r;
    public boolean r0;
    public Paint s;
    public float s0;
    public Paint t;
    public float t0;
    public Paint u;
    public float u0;
    public Paint v;
    public float v0;
    public Paint w;
    public float w0;
    public Paint x;
    public float x0;
    public final RectF[] y;
    public float y0;
    public Bitmap z;
    public int z0;
    public String b = "vhs1";
    public float c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public boolean e = true;
    public yf1 k = ag1.d("vcr");
    public zf1 l = ag1.a("white");
    public int G0 = ag1.c("outline");
    public final Bitmap[] p = new Bitmap[2];
    public int q = 0;

    public iv0(Context context) {
        RectF[] rectFArr = new RectF[4];
        for (int i = 0; i < 4; i++) {
            rectFArr[i] = new RectF();
        }
        this.y = rectFArr;
        this.M = -1.0f;
        this.N = -1.0f;
        this.Q = -1;
        this.S = new Rect();
        this.T = new Path();
        this.U = new Path();
        this.V = new Path();
        this.W = Calendar.getInstance();
        this.Z = true;
        this.a0 = true;
        this.c0 = new Handler(Looper.getMainLooper());
        this.d0 = new hv0(this, 0);
        this.e0 = new v7(this, 2);
        this.g0 = true;
        this.k0 = -4611686018427387904L;
        this.n0 = new hv0(this, 1);
        this.o0 = new hv0(this, 2);
        this.p0 = new hv0(this, 3);
        this.B0 = 6000000;
        this.C0 = -1;
        this.D0 = 1.0f;
        this.F0 = -1.0f;
        this.a = context;
    }

    public static boolean A(String str) {
        for (int i = 0; i < 11; i++) {
            if (H0[i].equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static String G(int i) {
        return i < 10 ? ev.m(i, "0") : Integer.toString(i);
    }

    public static String H(int i) {
        return i < 10 ? ev.m(i, " ") : Integer.toString(i);
    }

    public static String P(String str) {
        if (str != null) {
            StringBuilder sb = new StringBuilder(Math.min(str.length(), 20));
            for (int i = 0; i < str.length() && sb.length() < 20; i++) {
                char charAt = str.charAt(i);
                if (charAt < ' ' || charAt > '~') {
                    charAt = 0;
                }
                if (charAt != 0) {
                    sb.append(charAt);
                }
            }
            String trim = sb.toString().trim();
            if (!trim.isEmpty()) {
                return trim;
            }
        }
        return null;
    }

    public static void S(float[] fArr, float[] fArr2, float[] fArr3, boolean[] zArr, int i, int i2, int[] iArr, int[] iArr2, int[] iArr3) {
        float f;
        int length = fArr3.length / 2;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * i;
            iArr2[i3] = -1;
            iArr3[i3] = -1;
            Arrays.fill(fArr2, i4, i4 + i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (zArr[i3]) {
                int i5 = 0;
                while (true) {
                    int i6 = 1;
                    if (i5 >= i) {
                        break;
                    }
                    int i7 = i5 + 1;
                    int i8 = iArr[i5];
                    if (fArr[i5 + i4] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        i6 = 0;
                    }
                    iArr[i7] = i8 + i6;
                    i5 = i7;
                }
                if (iArr[i] != 0) {
                    for (int i9 = 0; i9 < i; i9++) {
                        int i10 = i9 - length;
                        int i11 = i - 1;
                        int i12 = i9 + length;
                        if (iArr[Math.min(i11, i12) + 1] != iArr[Math.max(0, i10)]) {
                            if (i10 < 0 || i12 >= i) {
                                float f2 = 0.0f;
                                for (int i13 = -length; i13 <= length; i13++) {
                                    f2 += fArr3[i13 + length] * fArr[Math.min(i11, Math.max(0, i9 + i13)) + i4];
                                }
                                f = f2;
                            } else {
                                int i14 = (i4 + i9) - length;
                                f = 0.0f;
                                for (int i15 = 0; i15 < fArr3.length; i15++) {
                                    f += fArr3[i15] * fArr[i14 + i15];
                                }
                            }
                            fArr2[i4 + i9] = f;
                            if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                if (iArr2[i3] < 0) {
                                    iArr2[i3] = i9;
                                }
                                iArr3[i3] = i9;
                            }
                        }
                    }
                }
            }
        }
    }

    public static String Y() {
        return ((SharedPreferences) TapeeApp.v.q).getBoolean("high_resolution", false) ? "SP" : "LP";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static iv0 f(MainActivity mainActivity, String str) {
        iv0 rt0Var;
        if (str == null) {
            str = "vhs8";
        }
        switch (str.hashCode()) {
            case 3168993:
                if (str.equals("gen1")) {
                    rt0Var = new qt0(mainActivity);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 3168994:
                if (str.equals("gen2")) {
                    rt0Var = new rt0(mainActivity, 0);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 3618896:
                if (str.equals("vhs1")) {
                    rt0Var = new rt0(mainActivity, 5);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 3618897:
                if (str.equals("vhs2")) {
                    rt0Var = new rt0(mainActivity, 6);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 3618898:
                if (str.equals("vhs3")) {
                    rt0Var = new rt0(mainActivity, 7);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 3618902:
                if (str.equals("vhs7")) {
                    rt0Var = new rt0(mainActivity, 8);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 3618903:
                str.equals("vhs8");
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 3618904:
                if (str.equals("vhs9")) {
                    rt0Var = new rt0(mainActivity, 10);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 112185824:
                if (str.equals("vhs10")) {
                    rt0Var = new st0(mainActivity);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 112185826:
                if (str.equals("vhs12")) {
                    rt0Var = new rt0(mainActivity, 1);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 112185827:
                if (str.equals("vhs13")) {
                    rt0Var = new rt0(mainActivity, 2);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 112185828:
                if (str.equals("vhs14")) {
                    rt0Var = new rt0(mainActivity, 3);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            case 112185829:
                if (str.equals("vhs15")) {
                    rt0Var = new rt0(mainActivity, 4);
                    break;
                }
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
            default:
                rt0Var = new rt0(mainActivity, 9);
                str = "vhs8";
                break;
        }
        rt0Var.b = str;
        return rt0Var;
    }

    public static float[] x(float f) {
        int ceil = (int) Math.ceil(3.0f * f);
        int i = (ceil * 2) + 1;
        float[] fArr = new float[i];
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (int i2 = -ceil; i2 <= ceil; i2++) {
            float exp = (float) Math.exp(((-i2) * i2) / ((2.0f * f) * f));
            fArr[i2 + ceil] = exp;
            f2 += exp;
        }
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = fArr[i3] / f2;
        }
        return fArr;
    }

    public static boolean y(String str) {
        for (int i = 0; i < 9; i++) {
            if (I0[i].equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final String B() {
        StringBuilder sb = new StringBuilder();
        Calendar calendar = this.W;
        sb.append(J0[calendar.get(2)]);
        sb.append(" ");
        sb.append(H(calendar.get(5)));
        sb.append(" '");
        sb.append(G(calendar.get(1) % 100));
        return sb.toString();
    }

    public final String C() {
        Calendar calendar = this.W;
        int i = calendar.get(11) % 12;
        StringBuilder sb = new StringBuilder();
        sb.append(calendar.get(11) < 12 ? "AM" : "PM");
        sb.append(" ");
        if (i == 0) {
            i = 12;
        }
        sb.append(H(i));
        sb.append(":");
        sb.append(G(calendar.get(12)));
        return sb.toString();
    }

    public Typeface D() {
        Typeface create;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 28) {
            return e31.a(context, R.font.homevideo);
        }
        create = Typeface.create(e31.a(context, R.font.homevideo), 300, false);
        return create;
    }

    public final float E(String str, int i, int i2) {
        float measureText = this.s.measureText(str, i, i2);
        if (this.P && !this.A0) {
            while (i < i2) {
                if (str.charAt(i) == ':') {
                    measureText -= this.s.getTextSize() * 0.3f;
                }
                i++;
            }
        }
        return measureText;
    }

    public final float F(String str) {
        return lw0.k.b(this.s.getTextSize()) + E(str, 0, str.length());
    }

    public final void I() {
        int i = (int) this.c;
        int i2 = (int) this.d;
        int i3 = this.q ^ 1;
        this.q = i3;
        Bitmap[] bitmapArr = this.p;
        Bitmap bitmap = bitmapArr[i3];
        if (bitmap != null && bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            bitmap.eraseColor(0);
        } else {
            bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapArr[this.q] = bitmap;
        }
        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(this.q0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
        if (this.r0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float textSize = this.s.getTextSize();
            int color = this.s.getColor();
            float strokeWidth = this.t.getStrokeWidth();
            this.s.setTextSize(this.w0);
            this.s.setColor(this.z0);
            this.t.setStrokeWidth(this.x0);
            b(this.y0, width, height);
            float f = this.v0;
            float round = ((Math.round(this.j0 * 37.0f) + 3) * f) + this.s0;
            Path path = this.T;
            path.rewind();
            float f2 = 3.0f * f;
            path.addRect(round, this.t0 + f2, (f * 7.0f) + round, this.u0 - f2, Path.Direction.CW);
            m(canvas);
            d(canvas);
            this.s.setTextSize(textSize);
            this.s.setColor(color);
            this.t.setStrokeWidth(strokeWidth);
        }
        this.r = bitmap;
        this.f0++;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            r10 = this;
            android.content.Context r0 = r10.a
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r3 = r10.C0
            if (r3 < 0) goto L15
            long r3 = r10.E0
            long r3 = r1 - r3
            r5 = 30000(0x7530, double:1.4822E-319)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L15
            return
        L15:
            r10.E0 = r1
            r1 = 0
            r2 = 0
            java.io.File r1 = r0.getExternalFilesDir(r1)     // Catch: java.lang.Exception -> L25
            if (r1 != 0) goto L27
            java.io.File r1 = r0.getFilesDir()     // Catch: java.lang.Exception -> L25
            goto L27
        L25:
            r4 = r2
            goto L39
        L27:
            android.os.StatFs r0 = new android.os.StatFs     // Catch: java.lang.Exception -> L25
            java.lang.String r1 = r1.getPath()     // Catch: java.lang.Exception -> L25
            r0.<init>(r1)     // Catch: java.lang.Exception -> L25
            long r4 = r0.getAvailableBytes()     // Catch: java.lang.Exception -> L25
            long r0 = r0.getTotalBytes()     // Catch: java.lang.Exception -> L39
            goto L3a
        L39:
            r0 = r2
        L3a:
            int r6 = r10.B0
            r7 = 128000(0x1f400, float:1.79366E-40)
            int r6 = r6 + r7
            long r6 = (long) r6
            r8 = 60
            long r6 = r6 * r8
            r8 = 8
            long r6 = r6 / r8
            r8 = 1
            long r6 = java.lang.Math.max(r8, r6)
            long r6 = r4 / r6
            r8 = 9999(0x270f, double:4.94E-320)
            long r6 = java.lang.Math.min(r8, r6)
            int r6 = (int) r6
            r10.C0 = r6
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 <= 0) goto L6a
            float r2 = (float) r4
            float r0 = (float) r0
            float r2 = r2 / r0
            float r0 = java.lang.Math.min(r3, r2)
            r1 = 0
            float r3 = java.lang.Math.max(r1, r0)
        L6a:
            r10.D0 = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv0.J():void");
    }

    public final void K() {
        hv0 hv0Var = this.d0;
        Handler handler = this.c0;
        handler.removeCallbacks(hv0Var);
        handler.removeCallbacks(this.p0);
        handler.removeCallbacks(this.n0);
        handler.removeCallbacks(this.o0);
        this.i0 = true;
        Z();
    }

    public final void L(float f, float f2, boolean z, boolean z2, String str, int i, String str2) {
        this.c = f;
        this.d = f2;
        this.e = z;
        this.Z = z2;
        this.h = 0;
        if (str != null) {
            String[] split = str.split("\\.");
            if (split.length == 3) {
                try {
                    int parseInt = Integer.parseInt(split[0]);
                    int i2 = 1;
                    int parseInt2 = Integer.parseInt(split[1]);
                    int parseInt3 = Integer.parseInt(split[2]);
                    if (parseInt3 > 0) {
                        this.f = Math.max(1, Math.min(31, parseInt));
                        if (parseInt2 >= 1 && parseInt2 <= 12) {
                            i2 = parseInt2;
                        }
                        this.g = i2;
                        this.h = parseInt3;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.i = i;
        this.j = P(str2);
        Z();
        N();
        X();
    }

    public final void M() {
        this.s.setColor(-1);
        this.s.setAlpha(O() ? Function.USE_VARARGS : 180);
    }

    public final void N() {
        Handler handler = this.c0;
        hv0 hv0Var = this.d0;
        handler.removeCallbacks(hv0Var);
        boolean z = false;
        boolean z2 = this.X && V();
        if (this.e && W()) {
            z = true;
        }
        if (this.a0 && z() && (z2 || z)) {
            handler.postDelayed(hv0Var, (this.X && V()) ? 500L : 1005 - (System.currentTimeMillis() % 1000));
        }
        hv0 hv0Var2 = this.p0;
        handler.removeCallbacks(hv0Var2);
        if (this.a0 && this.X && this.j != null && z() && 5000 - (SystemClock.elapsedRealtime() - this.Y) > 0) {
            handler.postDelayed(hv0Var2, 5000 - (SystemClock.elapsedRealtime() - this.Y));
        }
    }

    public boolean O() {
        return !(this instanceof qt0);
    }

    public final void Q(boolean z) {
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        Z();
        N();
        if (z) {
            X();
        }
    }

    public final void R(boolean z) {
        if (z == this.X) {
            return;
        }
        this.X = z;
        this.Y = SystemClock.elapsedRealtime();
        N();
        X();
    }

    public final void T(Path path, float f) {
        float f2 = this.M;
        float f3 = 0.6f * f2 * f;
        float f4 = f2 * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * f;
        this.B.setStrokeWidth(f3 * 2.0f);
        int max = f4 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.max(1, (int) Math.ceil(f4)) : 0;
        for (int i = 0; i <= max; i++) {
            float f5 = max == 0 ? 0.0f : (i * f4) / max;
            this.A.save();
            this.A.translate(f5, f5);
            this.A.drawPath(path, this.B);
            this.A.restore();
        }
        this.O = true;
    }

    public final void U(String str, int i, int i2, float f, float f2, float f3) {
        float f4 = this.M;
        float f5 = 0.6f * f4 * f3;
        float f6 = f4 * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * f3;
        this.B.setStrokeWidth(f5 * 2.0f);
        int max = f6 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.max(1, (int) Math.ceil(f6)) : 0;
        for (int i3 = 0; i3 <= max; i3++) {
            float f7 = max == 0 ? 0.0f : (i3 * f6) / max;
            this.A.drawText(str, i, i2, f + f7, f2 + f7, this.B);
        }
        this.O = true;
    }

    public final boolean V() {
        if (!this.Z) {
            return false;
        }
        String str = this.b;
        return A(str) && !"vhs3".equals(str);
    }

    public boolean W() {
        return this instanceof st0;
    }

    public final void X() {
        if (z()) {
            this.r0 = false;
            int i = (int) this.c;
            int i2 = (int) this.d;
            Bitmap bitmap = this.q0;
            if (bitmap != null && bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                bitmap.eraseColor(0);
            } else {
                bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.q0 = bitmap;
            }
            Paint paint = this.s;
            Context context = this.a;
            if (paint == null) {
                Typeface D = D();
                this.o = D;
                Typeface create = Build.VERSION.SDK_INT >= 28 ? Typeface.create(e31.a(context, R.font.homevideo), 300, false) : e31.a(context, R.font.homevideo);
                boolean O = O();
                Paint paint2 = new Paint(1);
                this.s = paint2;
                paint2.setTypeface(D);
                this.s.setColor(-1);
                this.s.setAlpha(O ? Function.USE_VARARGS : 180);
                Paint paint3 = new Paint(1);
                this.t = paint3;
                Paint.Style style = Paint.Style.STROKE;
                paint3.setStyle(style);
                this.t.setTypeface(D);
                this.t.setColor(-15592942);
                this.P = O;
                Paint paint4 = new Paint(1);
                this.B = paint4;
                paint4.setStyle(Paint.Style.FILL_AND_STROKE);
                Paint paint5 = this.B;
                Paint.Join join = Paint.Join.ROUND;
                paint5.setStrokeJoin(join);
                this.B.setColor(-16777216);
                Paint paint6 = new Paint();
                this.C = paint6;
                paint6.setColor(-16119284);
                this.C.setAlpha(Math.round(216.75f));
                this.C.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                Paint paint7 = new Paint(1);
                this.u = paint7;
                Paint.Style style2 = Paint.Style.FILL;
                paint7.setStyle(style2);
                Paint paint8 = new Paint(1);
                this.v = paint8;
                paint8.setTypeface(create);
                this.v.setColor(-1);
                Paint paint9 = new Paint(1);
                this.w = paint9;
                paint9.setTypeface(create);
                this.w.setStyle(style);
                this.w.setStrokeJoin(join);
                this.w.setColor(-15592942);
                Paint paint10 = new Paint();
                this.x = paint10;
                paint10.setStyle(style2);
            }
            float min = Math.min(this.c, this.d) / 300.0f;
            float f = min * 20.0f;
            this.s.setTextSize(f);
            this.t.setTextSize(f);
            float f2 = min * 1.7f;
            this.t.setStrokeWidth(f2);
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = this.W;
            calendar.setTimeInMillis(currentTimeMillis);
            int i3 = calendar.get(10);
            if (i3 == 0) {
                i3 = 12;
            }
            String str = (calendar.get(9) == 0 ? "AM" : "PM") + " " + i3 + ":" + G(calendar.get(12));
            int i4 = this.h;
            if (i4 > 0) {
                calendar.set(i4, this.g - 1, this.f);
            } else {
                int i5 = this.i;
                if (i5 > 0) {
                    calendar.set(1, i5);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(J0[calendar.get(2)]);
            sb.append(".");
            sb.append(G(calendar.get(5)));
            sb.append(".");
            StringBuilder sb2 = new StringBuilder(Integer.toString(calendar.get(1)));
            while (sb2.length() < 4) {
                sb2.insert(0, '0');
            }
            sb.append(sb2.toString());
            String sb3 = sb.toString();
            Canvas canvas = new Canvas(bitmap);
            b(min, bitmap.getWidth(), bitmap.getHeight());
            if (this.e) {
                k(canvas, this.c, this.d, min, str, sb3);
            }
            if (this.j != null && (!this.X || 5000 - (SystemClock.elapsedRealtime() - this.Y) > 0)) {
                if (this.n == null) {
                    yf1 yf1Var = this.k;
                    Typeface g = yf1Var.d ? this.o : ag1.g(context, yf1Var);
                    this.n = g;
                    if (g == null) {
                        this.n = this.o;
                    }
                }
                Typeface typeface = this.n;
                Paint.Join join2 = typeface == this.o ? Paint.Join.MITER : Paint.Join.ROUND;
                this.s.setTypeface(typeface);
                this.t.setTypeface(typeface);
                this.t.setStrokeJoin(join2);
                String b = ag1.b(this.k, this.j);
                float f3 = min * 30.0f;
                this.s.setTextSize(f3);
                float measureText = this.s.measureText(b);
                float f4 = this.c * 0.8f;
                if (measureText > f4) {
                    f3 *= f4 / measureText;
                    this.s.setTextSize(f3);
                }
                this.t.setTextSize(f3);
                this.t.setStrokeWidth((f3 / f) * f2);
                Paint paint11 = this.s;
                Paint.Align align = Paint.Align.CENTER;
                paint11.setTextAlign(align);
                this.t.setTextAlign(align);
                float descent = (this.d * 0.5f) - ((this.s.descent() + this.s.ascent()) / 2.0f);
                this.s.getTextBounds(b, 0, b.length(), this.S);
                this.l.a(this.s, r15.top + descent, r15.bottom + descent);
                if (this.G0 == 2) {
                    if (this.m == null) {
                        this.m = new Paint(1);
                    }
                    this.m.setTypeface(this.n);
                    this.m.setTextSize(f3);
                    this.m.setTextAlign(align);
                    Paint paint12 = this.m;
                    paint12.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint12.setStrokeJoin(Paint.Join.ROUND);
                    paint12.setColor(-16250872);
                    paint12.setStrokeWidth(0.03f * f3);
                    float f5 = f3 * 0.05f;
                    canvas.drawText(b, (this.c / 2.0f) + f5, f5 + descent, this.m);
                    canvas.drawText(b, this.c / 2.0f, descent, this.s);
                } else {
                    this.A0 = true;
                    s(canvas, b, 0, b.length(), this.c / 2.0f, descent);
                    this.A0 = false;
                }
                this.s.setShader(null);
                Typeface typeface2 = this.o;
                Paint.Join join3 = Paint.Join.MITER;
                this.s.setTypeface(typeface2);
                this.t.setTypeface(typeface2);
                this.t.setStrokeJoin(join3);
                Paint paint13 = this.s;
                Paint.Align align2 = Paint.Align.LEFT;
                paint13.setTextAlign(align2);
                this.t.setTextAlign(align2);
                this.s.setTextSize(f);
                this.t.setTextSize(f);
                this.t.setStrokeWidth(f2);
                M();
            }
            if (this.g0) {
                if (this.e) {
                    t(canvas, min);
                } else {
                    u(canvas, min, this.c * 0.1f, this.d * 0.9f);
                }
            }
            d(canvas);
            I();
        }
    }

    public final void Z() {
        boolean z = this.a0 && !this.i0;
        if (z == this.h0) {
            return;
        }
        Context applicationContext = this.a.getApplicationContext();
        v7 v7Var = this.e0;
        if (z) {
            kr1.G(applicationContext, v7Var, new IntentFilter("android.intent.action.TIME_TICK"), null, 4);
        } else {
            try {
                applicationContext.unregisterReceiver(v7Var);
            } catch (Exception unused) {
            }
        }
        this.h0 = z;
    }

    public final int a() {
        float f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.Q < 0 || elapsedRealtime - this.R > 30000) {
            this.R = elapsedRealtime;
            int i = -1;
            int i2 = 100;
            try {
                BatteryManager batteryManager = (BatteryManager) this.a.getSystemService("batterymanager");
                if (batteryManager != null) {
                    int intProperty = batteryManager.getIntProperty(4);
                    if (intProperty >= 0 && intProperty <= 100) {
                        i2 = intProperty;
                    }
                    if (!batteryManager.isCharging()) {
                        long intProperty2 = batteryManager.getIntProperty(1);
                        long abs = Math.abs(batteryManager.getIntProperty(2));
                        if (intProperty2 > 0 && abs > 0 && abs != Math.abs(-2147483648L)) {
                            if (intProperty2 < 100000) {
                                intProperty2 *= 1000;
                            }
                            if (abs < 20000) {
                                abs *= 1000;
                            }
                            i = (int) Math.min(999L, (intProperty2 * 60) / abs);
                        }
                    }
                }
            } catch (Exception unused) {
            }
            this.Q = i2;
            if (i < 0) {
                this.F0 = -1.0f;
            } else {
                float f2 = this.F0;
                if (f2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    f = i;
                } else {
                    f = (i * 0.4f) + (f2 * 0.6f);
                }
                this.F0 = f;
            }
        }
        return this.Q;
    }

    public final float a0() {
        this.v.setTextSize((Math.min(this.c, this.d) / 300.0f) * 13.0f);
        this.v.getTextBounds("TAPEE", 0, 5, this.S);
        return r4.width();
    }

    public final void b(float f, int i, int i2) {
        this.M = f;
        this.O = false;
        Bitmap bitmap = this.z;
        if (bitmap != null && bitmap.getWidth() == i && this.z.getHeight() == i2) {
            this.z.eraseColor(0);
        } else {
            this.z = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
            this.A = new Canvas(this.z);
            this.D = new byte[this.z.getRowBytes() * i2];
            int i3 = i * i2;
            this.E = new float[i3];
            this.F = new float[i3];
            this.G = new boolean[i2];
            this.H = new int[i + 1];
            this.I = new int[i2];
            this.J = new int[i2];
        }
        if (f != this.N) {
            this.N = f;
            this.K = x((0.46188003f * f) + 0.5f);
            this.L = x(f * 3.0f);
        }
    }

    public final float c() {
        return this.s.getTextSize() * 0.05f;
    }

    public final void d(Canvas canvas) {
        int i;
        float f;
        int i2;
        if (this.O) {
            int width = this.z.getWidth();
            int height = this.z.getHeight();
            int rowBytes = this.z.getRowBytes();
            this.z.copyPixelsToBuffer(ByteBuffer.wrap(this.D));
            float[] fArr = this.E;
            float[] fArr2 = this.F;
            float[] fArr3 = this.K;
            int length = fArr3.length / 2;
            boolean[] zArr = this.G;
            Arrays.fill(zArr, false);
            for (int i3 = 0; i3 < height; i3++) {
                int i4 = i3 * rowBytes;
                int i5 = 0;
                while (true) {
                    if (i5 >= width) {
                        break;
                    }
                    if (this.D[i4 + i5] != 0) {
                        zArr[i3] = true;
                        break;
                    }
                    i5++;
                }
            }
            int[] iArr = this.H;
            int[] iArr2 = this.I;
            int[] iArr3 = this.J;
            int i6 = 0;
            while (i6 < height) {
                int i7 = i6 * width;
                if (zArr[i6]) {
                    int i8 = i6 * rowBytes;
                    int i9 = 0;
                    while (true) {
                        i2 = rowBytes;
                        if (i9 >= width) {
                            break;
                        }
                        float[] fArr4 = fArr;
                        fArr4[i7 + i9] = Math.min(1.0f, (this.D[i8 + i9] & 255) / 255.0f);
                        i9++;
                        rowBytes = i2;
                        fArr = fArr4;
                    }
                } else {
                    Arrays.fill(fArr, i7, i7 + width, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    i2 = rowBytes;
                }
                i6++;
                rowBytes = i2;
                fArr = fArr;
            }
            int i10 = rowBytes;
            float[] fArr5 = this.L;
            if (fArr5 != null) {
                S(fArr, fArr2, fArr5, zArr, width, height, iArr, iArr2, iArr3);
                fArr2 = fArr;
                fArr = fArr2;
            }
            S(fArr, fArr2, fArr3, zArr, width, height, iArr, iArr2, iArr3);
            float[] fArr6 = fArr2;
            int i11 = 0;
            while (i11 < height) {
                int i12 = i11 * i10;
                Arrays.fill(this.D, i12, i12 + width, (byte) 0);
                int i13 = i11 - length;
                int max = Math.max(0, i13);
                int i14 = height - 1;
                int i15 = i11 + length;
                int min = Math.min(i14, i15);
                int i16 = i11;
                int i17 = -1;
                int i18 = Integer.MAX_VALUE;
                while (max <= min) {
                    float[] fArr7 = fArr6;
                    int i19 = iArr2[max];
                    if (i19 >= 0) {
                        int min2 = Math.min(i18, i19);
                        i17 = Math.max(i17, iArr3[max]);
                        i18 = min2;
                    }
                    max++;
                    fArr6 = fArr7;
                }
                float[] fArr8 = fArr6;
                if (i17 >= 0) {
                    boolean z = i13 >= 0 && i15 < height;
                    while (i18 <= i17) {
                        if (z) {
                            int i20 = (i13 * width) + i18;
                            i = i17;
                            int i21 = 0;
                            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            while (i21 < fArr3.length) {
                                f += fArr3[i21] * fArr8[i20];
                                i21++;
                                i20 += width;
                            }
                        } else {
                            i = i17;
                            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            for (int i22 = -length; i22 <= length; i22++) {
                                f = (fArr3[i22 + length] * fArr8[(Math.min(i14, Math.max(0, i16 + i22)) * width) + i18]) + f;
                            }
                        }
                        this.D[i12 + i18] = (byte) Math.round(Math.min(1.0f, f) * 255.0f);
                        i18++;
                        i17 = i;
                    }
                }
                i11 = i16 + 1;
                fArr6 = fArr8;
            }
            this.z.copyPixelsFromBuffer(ByteBuffer.wrap(this.D));
            canvas.drawBitmap(this.z, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.C);
        }
    }

    public final String e() {
        long elapsedRealtime = (this.X ? SystemClock.elapsedRealtime() - this.Y : 0L) / 1000;
        return ((elapsedRealtime / 3600) % 10) + ":" + G((int) ((elapsedRealtime / 60) % 60)) + ":" + G((int) (elapsedRealtime % 60));
    }

    public final void g(Canvas canvas, float f, float f2, boolean z) {
        int a = a();
        int max = a <= 5 ? 0 : Math.max(1, Math.min(3, ((a * 3) + 99) / 100));
        if (max == 0) {
            this.s.setColor(-50384);
        }
        l(canvas, (z ? lw0.e : lw0.d)[max], f, f2);
        M();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(android.graphics.Canvas r15, java.lang.String r16, float r17, float r18) {
        /*
            r14 = this;
            r2 = r16
            android.graphics.Paint r0 = r14.s
            android.graphics.Paint$Align r7 = r0.getTextAlign()
            android.graphics.Paint r0 = r14.s
            java.lang.String r1 = "0"
            float r8 = r0.measureText(r1)
            r0 = 0
            r1 = 0
            r3 = r1
        L13:
            int r4 = r2.length()
            r9 = 57
            r10 = 48
            if (r3 >= r4) goto L31
            char r4 = r2.charAt(r3)
            if (r4 < r10) goto L27
            if (r4 > r9) goto L27
            r4 = r8
            goto L2d
        L27:
            int r4 = r3 + 1
            float r4 = r14.E(r2, r3, r4)
        L2d:
            float r0 = r0 + r4
            int r3 = r3 + 1
            goto L13
        L31:
            android.graphics.Paint$Align r3 = android.graphics.Paint.Align.RIGHT
            r11 = 1073741824(0x40000000, float:2.0)
            if (r7 != r3) goto L3a
        L37:
            float r0 = r17 - r0
            goto L42
        L3a:
            android.graphics.Paint$Align r3 = android.graphics.Paint.Align.CENTER
            if (r7 != r3) goto L40
            float r0 = r0 / r11
            goto L37
        L40:
            r0 = r17
        L42:
            android.graphics.Paint r3 = r14.s
            android.graphics.Paint$Align r4 = android.graphics.Paint.Align.LEFT
            r3.setTextAlign(r4)
            android.graphics.Paint r3 = r14.t
            r3.setTextAlign(r4)
            r12 = r0
            r3 = r1
        L50:
            int r0 = r2.length()
            if (r3 >= r0) goto L78
            int r4 = r3 + 1
            float r0 = r14.E(r2, r3, r4)
            char r1 = r2.charAt(r3)
            if (r1 < r10) goto L66
            if (r1 > r9) goto L66
            r13 = r8
            goto L67
        L66:
            r13 = r0
        L67:
            float r0 = r13 - r0
            float r0 = r0 / r11
            float r5 = r0 + r12
            r0 = r14
            r1 = r15
            r6 = r18
            r0.s(r1, r2, r3, r4, r5, r6)
            float r12 = r12 + r13
            r2 = r16
            r3 = r4
            goto L50
        L78:
            android.graphics.Paint r15 = r14.s
            r15.setTextAlign(r7)
            android.graphics.Paint r14 = r14.t
            r14.setTextAlign(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv0.h(android.graphics.Canvas, java.lang.String, float, float):void");
    }

    public final void i(Canvas canvas, float f, float f2) {
        float c = c();
        float f3 = f2 - (12.0f * c);
        float f4 = 2.0f * c;
        float f5 = f2 - f4;
        Path path = this.T;
        path.rewind();
        this.U.rewind();
        float f6 = f + (48.0f * c);
        float f7 = f3 + c;
        Path.Direction direction = Path.Direction.CW;
        path.addRect(f, f3, f6, f7, direction);
        float f8 = f5 - c;
        path.addRect(f, f8, f6, f5, direction);
        path.addRect(f, f7, f + c, f8, direction);
        path.addRect(f6 - c, f7, f6, f8, direction);
        path.addRect((13.0f * c) + f, f7, (14.0f * c) + f, f8, direction);
        float textSize = this.s.getTextSize();
        lw0.o.a(path, f + f4, (7.0f * c) + f3, textSize, '#');
        float f9 = f6 - f4;
        J();
        path.addRect(f9 - Math.max(c, Math.round(((f9 - ((16.0f * c) + f)) * this.D0) / c) * c), f3 + f4, f9, f5 - f4, direction);
        m(canvas);
    }

    public final float j(Canvas canvas, String str, float f, float f2) {
        Paint.Align textAlign = this.s.getTextAlign();
        Paint paint = this.s;
        Paint.Align align = Paint.Align.LEFT;
        paint.setTextAlign(align);
        this.t.setTextAlign(align);
        s(canvas, str, 0, str.length(), f, f2);
        l(canvas, lw0.k, E(str, 0, str.length()) + f, f2);
        this.s.setTextAlign(textAlign);
        this.t.setTextAlign(textAlign);
        return F(str);
    }

    public abstract void k(Canvas canvas, float f, float f2, float f3, String str, String str2);

    public final float l(Canvas canvas, lw0 lw0Var, float f, float f2) {
        float textSize = this.s.getTextSize();
        Path path = this.T;
        path.rewind();
        Path path2 = this.U;
        path2.rewind();
        lw0Var.a(path, f, f2, textSize, '#');
        lw0Var.a(path2, f, f2, textSize, 'x');
        m(canvas);
        return lw0Var.b(textSize);
    }

    public final void m(Canvas canvas) {
        boolean z = this.P;
        Path path = this.T;
        Path path2 = this.U;
        if (z) {
            if (path2.isEmpty()) {
                T(path, this.s.getTextSize() / (this.M * 20.0f));
            } else {
                Path path3 = this.V;
                path3.set(path);
                path3.addPath(path2);
                T(path3, this.s.getTextSize() / (this.M * 20.0f));
            }
        }
        canvas.drawPath(path, this.t);
        this.u.setColor(this.s.getColor());
        canvas.drawPath(path, this.u);
        if (path2.isEmpty()) {
            return;
        }
        this.u.setColor(-15592942);
        canvas.drawPath(path2, this.u);
        path2.rewind();
    }

    public final void n(Canvas canvas, String str, float f, float f2) {
        Paint.Align textAlign = this.s.getTextAlign();
        float c = c();
        Paint paint = this.s;
        int length = str.length();
        Rect rect = this.S;
        paint.getTextBounds(str, 0, length, rect);
        float f3 = rect.right;
        float f4 = 8.0f * c;
        float f5 = (c * 13.0f) + f3 + f4;
        if (textAlign != Paint.Align.RIGHT) {
            if (textAlign == Paint.Align.CENTER) {
                f5 /= 2.0f;
            }
            float f6 = f;
            Paint paint2 = this.s;
            Paint.Align align = Paint.Align.LEFT;
            paint2.setTextAlign(align);
            this.t.setTextAlign(align);
            s(canvas, str, 0, str.length(), f6, f2);
            l(canvas, lw0.g, f6 + f3 + f4, f2);
            this.s.setTextAlign(textAlign);
            this.t.setTextAlign(textAlign);
        }
        f -= f5;
        float f62 = f;
        Paint paint22 = this.s;
        Paint.Align align2 = Paint.Align.LEFT;
        paint22.setTextAlign(align2);
        this.t.setTextAlign(align2);
        s(canvas, str, 0, str.length(), f62, f2);
        l(canvas, lw0.g, f62 + f3 + f4, f2);
        this.s.setTextAlign(textAlign);
        this.t.setTextAlign(textAlign);
    }

    public final void o(Canvas canvas, float f, float f2, boolean z) {
        int a = a();
        lw0 j = lw0.j(a);
        float b = j.b(this.s.getTextSize());
        a();
        float f3 = this.F0;
        float f4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int max = f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -1 : Math.max(1, Math.min(999, Math.round(f3)));
        String num = max >= 0 ? Integer.toString(max) : null;
        if (num != null) {
            float F = F(num);
            if (!z) {
                f4 = c();
            }
            f4 += F;
        }
        if (a <= 5) {
            this.s.setColor(-50384);
        }
        l(canvas, j, z ? f : f4 + f, f2);
        M();
        if (num != null) {
            if (z) {
                f += b;
            }
            j(canvas, num, f, f2);
        }
    }

    public final void p(Canvas canvas) {
        float f = this.c;
        float f2 = f * 0.1f;
        float f3 = this.d;
        float f4 = f3 * 0.9f;
        float min = (Math.min(f, f3) / 300.0f) * 20.0f;
        StringBuilder sb = new StringBuilder();
        Calendar calendar = this.W;
        sb.append(J0[calendar.get(2)]);
        sb.append(" ");
        sb.append(H(calendar.get(5)));
        sb.append(" ");
        StringBuilder sb2 = new StringBuilder(Integer.toString(calendar.get(1)));
        while (sb2.length() < 4) {
            sb2.insert(0, '0');
        }
        sb.append(sb2.toString());
        String sb3 = sb.toString();
        s(canvas, sb3, 0, sb3.length(), f2, f4 - min);
        int i = calendar.get(11) % 12;
        StringBuilder sb4 = new StringBuilder();
        if (i == 0) {
            i = 12;
        }
        sb4.append(i);
        sb4.append(":");
        sb4.append(G(calendar.get(12)));
        sb4.append(":");
        sb4.append(G(calendar.get(13)));
        String sb5 = sb4.toString();
        String str = calendar.get(11) < 12 ? "AM" : "PM";
        float textSize = this.s.getTextSize();
        float f5 = textSize * 0.62f;
        this.s.setTextSize(f5);
        float measureText = this.s.measureText(str);
        this.s.setTextSize(textSize);
        float E = E(sb5, 0, sb5.length());
        Paint.Align textAlign = this.s.getTextAlign();
        if (textAlign != Paint.Align.RIGHT) {
            if (textAlign == Paint.Align.CENTER) {
                measureText = (measureText + E) / 2.0f;
            }
            Paint paint = this.s;
            Paint.Align align = Paint.Align.LEFT;
            paint.setTextAlign(align);
            this.t.setTextAlign(align);
            s(canvas, sb5, 0, sb5.length(), f2, f4);
            float strokeWidth = this.t.getStrokeWidth();
            this.s.setTextSize(f5);
            this.t.setTextSize(f5);
            this.t.setStrokeWidth(0.75f * strokeWidth);
            s(canvas, str, 0, str.length(), f2 + E, f4);
            this.s.setTextSize(textSize);
            this.t.setTextSize(textSize);
            this.t.setStrokeWidth(strokeWidth);
            this.s.setTextAlign(textAlign);
            this.t.setTextAlign(textAlign);
        }
        f2 -= E;
        f2 -= measureText;
        Paint paint2 = this.s;
        Paint.Align align2 = Paint.Align.LEFT;
        paint2.setTextAlign(align2);
        this.t.setTextAlign(align2);
        s(canvas, sb5, 0, sb5.length(), f2, f4);
        float strokeWidth2 = this.t.getStrokeWidth();
        this.s.setTextSize(f5);
        this.t.setTextSize(f5);
        this.t.setStrokeWidth(0.75f * strokeWidth2);
        s(canvas, str, 0, str.length(), f2 + E, f4);
        this.s.setTextSize(textSize);
        this.t.setTextSize(textSize);
        this.t.setStrokeWidth(strokeWidth2);
        this.s.setTextAlign(textAlign);
        this.t.setTextAlign(textAlign);
    }

    public final float q(Canvas canvas, lw0 lw0Var, float f) {
        float f2 = this.c;
        float f3 = f2 * 0.1f;
        float f4 = 0.9f * f2;
        float f5 = this.d;
        float min = ((Math.min(f2, f5) / 300.0f) * 20.0f) + (0.1f * f5);
        o(canvas, f3, min, true);
        float f6 = f * this.c;
        if (lw0Var != null) {
            f6 += (c() * 3.0f) + l(canvas, lw0Var, f6, min);
        }
        l(canvas, ((SharedPreferences) TapeeApp.v.q).getBoolean("high_resolution", false) ? lw0.i : lw0.j, f6, min);
        if (V()) {
            Paint paint = this.s;
            Paint.Align align = Paint.Align.RIGHT;
            paint.setTextAlign(align);
            this.t.setTextAlign(align);
            h(canvas, e(), f4, min);
            Paint paint2 = this.s;
            Paint.Align align2 = Paint.Align.LEFT;
            paint2.setTextAlign(align2);
            this.t.setTextAlign(align2);
        }
        return min;
    }

    public final void r(Canvas canvas, String str, int i, int i2, float f, float f2) {
        if (this.P) {
            this.B.setTypeface(this.s.getTypeface());
            this.B.setTextSize(this.s.getTextSize());
            this.B.setTextAlign(this.s.getTextAlign());
            U(str, i, i2, f, f2, this.s.getTextSize() / (this.M * 20.0f));
        }
        canvas.drawText(str, i, i2, f, f2, this.t);
        canvas.drawText(str, i, i2, f, f2, this.s);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(android.graphics.Canvas r14, java.lang.String r15, int r16, int r17, float r18, float r19) {
        /*
            r13 = this;
            r1 = r16
            r7 = r17
            boolean r3 = r13.P
            if (r3 == 0) goto L99
            boolean r3 = r13.A0
            if (r3 != 0) goto L99
            r8 = 58
            int r3 = r15.indexOf(r8, r1)
            if (r3 < 0) goto L99
            int r3 = r15.indexOf(r8, r1)
            if (r3 >= r7) goto L99
            android.graphics.Paint r3 = r13.s
            android.graphics.Paint$Align r9 = r3.getTextAlign()
            android.graphics.Paint r3 = r13.s
            float r3 = r3.getTextSize()
            r4 = 1050253722(0x3e99999a, float:0.3)
            float r10 = r3 * r4
            float r3 = r13.E(r15, r1, r7)
            android.graphics.Paint$Align r4 = android.graphics.Paint.Align.RIGHT
            r11 = 1073741824(0x40000000, float:2.0)
            if (r9 != r4) goto L38
        L35:
            float r3 = r18 - r3
            goto L40
        L38:
            android.graphics.Paint$Align r4 = android.graphics.Paint.Align.CENTER
            if (r9 != r4) goto L3e
            float r3 = r3 / r11
            goto L35
        L3e:
            r3 = r18
        L40:
            android.graphics.Paint r4 = r13.s
            android.graphics.Paint$Align r5 = android.graphics.Paint.Align.LEFT
            r4.setTextAlign(r5)
            android.graphics.Paint r4 = r13.t
            r4.setTextAlign(r5)
            r12 = r3
            r3 = r1
        L4e:
            if (r3 >= r7) goto L8e
            char r1 = r15.charAt(r3)
            if (r1 != r8) goto L70
            int r4 = r3 + 1
            float r1 = r10 / r11
            float r5 = r12 - r1
            r0 = r13
            r1 = r14
            r2 = r15
            r6 = r19
            r0.r(r1, r2, r3, r4, r5, r6)
            android.graphics.Paint r1 = r13.s
            java.lang.String r3 = ":"
            float r1 = r1.measureText(r3)
            float r1 = r1 - r10
            float r12 = r12 + r1
        L6e:
            r3 = r4
            goto L4e
        L70:
            r4 = r3
        L71:
            if (r4 >= r7) goto L7c
            char r1 = r15.charAt(r4)
            if (r1 == r8) goto L7c
            int r4 = r4 + 1
            goto L71
        L7c:
            r0 = r13
            r1 = r14
            r2 = r15
            r6 = r19
            r5 = r12
            r0.r(r1, r2, r3, r4, r5, r6)
            android.graphics.Paint r1 = r13.s
            float r1 = r1.measureText(r15, r3, r4)
            float r12 = r1 + r5
            goto L6e
        L8e:
            android.graphics.Paint r1 = r13.s
            r1.setTextAlign(r9)
            android.graphics.Paint r0 = r13.t
            r0.setTextAlign(r9)
            return
        L99:
            r13.r(r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv0.s(android.graphics.Canvas, java.lang.String, int, int, float, float):void");
    }

    public abstract void t(Canvas canvas, float f);

    public final void u(Canvas canvas, float f, float f2, float f3) {
        RectF[] rectFArr;
        Canvas canvas2 = canvas;
        float round = Math.round(f2);
        float round2 = Math.round(f3);
        float f4 = f * 13.0f;
        int max = Math.max(1, Math.round(f4 / 11.0f));
        this.v.setTextSize(f4);
        Paint paint = this.v;
        Rect rect = this.S;
        paint.getTextBounds("TAPEE", 0, 5, rect);
        float f5 = -rect.top;
        float f6 = round - rect.left;
        float width = rect.width();
        this.v.getTextBounds("MADE WITH", 0, 9, rect);
        float max2 = (f4 * width) / Math.max(1, rect.width());
        this.v.setTextSize(max2);
        this.v.getTextBounds("MADE WITH", 0, 9, rect);
        float f7 = round - rect.left;
        float f8 = round2 - max;
        float f9 = (f8 - f5) - (max * 3);
        float round3 = Math.round(0.3f * f4) + f8;
        float max3 = Math.max(2, Math.round(0.22f * f4)) + round3;
        int i = 0;
        while (true) {
            float f10 = width;
            rectFArr = this.y;
            if (i >= 4) {
                break;
            }
            RectF rectF = rectFArr[i];
            float round4 = Math.round(((i * f10) / 4.0f) + round);
            i++;
            rectF.set(round4, round3, Math.round(((i * f10) / 4.0f) + r18), max3);
            width = f10;
            round = round;
        }
        float f11 = f * 1.7f;
        int max4 = Math.max(1, Math.round(f11 / 2.0f));
        this.B.setTypeface(this.v.getTypeface());
        this.B.setTextAlign(Paint.Align.LEFT);
        this.B.setTextSize(max2);
        U("MADE WITH", 0, 9, f7, f9, 1.0f);
        this.B.setTextSize(f4);
        int i2 = max4;
        U("TAPEE", 0, 5, f6, f8, 1.0f);
        float f12 = f6;
        float f13 = f8;
        Path path = this.T;
        path.rewind();
        int i3 = 0;
        for (int length = rectFArr.length; i3 < length; length = length) {
            path.addRect(rectFArr[i3], Path.Direction.CW);
            i3++;
        }
        T(path, 1.0f);
        Paint paint2 = this.w;
        if (f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            paint2.setStrokeWidth(f11);
        }
        paint2.setTextSize(max2);
        canvas2.drawText("MADE WITH", f7, f9, paint2);
        paint2.setTextSize(f4);
        canvas2.drawText("TAPEE", f12, f13, paint2);
        this.x.setColor(-15592942);
        int length2 = rectFArr.length;
        int i4 = 0;
        while (i4 < length2) {
            RectF rectF2 = rectFArr[i4];
            int i5 = i2;
            float f14 = f12;
            float f15 = i5;
            Canvas canvas3 = canvas2;
            canvas3.drawRect(rectF2.left - f15, rectF2.top - f15, rectF2.right + f15, rectF2.bottom + f15, this.x);
            i4++;
            canvas2 = canvas3;
            f12 = f14;
            f13 = f13;
            length2 = length2;
            i2 = i5;
        }
        Canvas canvas4 = canvas2;
        float f16 = f13;
        Paint paint3 = this.v;
        paint3.setTextSize(max2);
        canvas4.drawText("MADE WITH", f7, f9, paint3);
        paint3.setTextSize(f4);
        canvas4.drawText("TAPEE", f12, f16, paint3);
        for (int i6 = 0; i6 < rectFArr.length; i6++) {
            this.x.setColor(K0[i6]);
            canvas4.drawRect(rectFArr[i6], this.x);
        }
    }

    public final void v(Canvas canvas, float f, float f2) {
        if (SystemClock.elapsedRealtime() - this.k0 >= 1500 || !((SharedPreferences) TapeeApp.v.q).getBoolean("osd_zoom", true)) {
            return;
        }
        Paint.Align textAlign = this.s.getTextAlign();
        Paint paint = this.s;
        Paint.Align align = Paint.Align.LEFT;
        paint.setTextAlign(align);
        this.t.setTextAlign(align);
        float c = c();
        s(canvas, "W", 0, 1, f, f2);
        float measureText = this.s.measureText("W") + f + c;
        float f3 = f2 - (14.0f * c);
        float f4 = (50.0f * c) + measureText;
        float f5 = c * 2.0f;
        Path path = this.T;
        path.rewind();
        float f6 = f3 + f5;
        Path.Direction direction = Path.Direction.CW;
        path.addRect(measureText, f3, f4, f6, direction);
        float f7 = f2 - f5;
        path.addRect(measureText, f7, f4, f2, direction);
        path.addRect(measureText, f6, measureText + f5, f7, direction);
        path.addRect(f4 - f5, f6, f4, f7, direction);
        m(canvas);
        this.r0 = true;
        this.s0 = measureText;
        this.t0 = f3;
        this.u0 = f2;
        this.v0 = c;
        this.w0 = this.s.getTextSize();
        this.z0 = this.s.getColor();
        this.x0 = this.t.getStrokeWidth();
        this.y0 = this.M;
        s(canvas, "T", 0, 1, f4 + c, f2);
        this.s.setTextAlign(textAlign);
        this.t.setTextAlign(textAlign);
        this.s.measureText("T");
    }

    public final float w(String str) {
        float measureText = this.s.measureText("0");
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            f += (charAt < '0' || charAt > '9') ? E(str, i, i + 1) : measureText;
        }
        return f;
    }

    public final boolean z() {
        return this.c >= 1.0f && this.d >= 1.0f;
    }
}
