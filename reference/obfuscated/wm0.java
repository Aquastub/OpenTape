package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.owner.tapee.MainActivity;
import com.sun.jna.Function;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wm0 {
    public final MainActivity a;
    public final sm0 b;
    public Bitmap f;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public volatile int j;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final ConcurrentHashMap.KeySetView e = ConcurrentHashMap.newKeySet();
    public final tm0 k = new tm0(this, 0);

    public wm0(MainActivity mainActivity, sm0 sm0Var) {
        this.a = mainActivity;
        this.b = sm0Var;
    }

    public static int a(int i, int i2, int i3, int i4, float f, float f2) {
        float f3 = ((i2 - i) * f) + i;
        int round = Math.round((((((i4 - i3) * f) + i3) - f3) * f2) + f3);
        if (round < 0) {
            return 0;
        }
        return round > 255 ? Function.USE_VARARGS : round;
    }

    public static int c(float f, int i, int i2) {
        int round = Math.round(((i2 - i) * f) + i);
        if (round < 0) {
            return 0;
        }
        return round > 255 ? Function.USE_VARARGS : round;
    }

    public static int e(int[] iArr, float f, float f2) {
        float f3 = (f * 512.0f) - 0.5f;
        float f4 = (f2 * 512.0f) - 0.5f;
        int floor = (int) Math.floor(f3);
        int floor2 = (int) Math.floor(f4);
        float f5 = f3 - floor;
        float f6 = f4 - floor2;
        int i = floor + 1;
        if (i < 0) {
            i = 0;
        } else if (i >= 512) {
            i = 511;
        }
        int i2 = floor2 + 1;
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= 512) {
            i2 = 511;
        }
        if (floor < 0) {
            floor = 0;
        } else if (floor >= 512) {
            floor = 511;
        }
        if (floor2 < 0) {
            floor2 = 0;
        } else if (floor2 >= 512) {
            floor2 = 511;
        }
        int i3 = floor2 * 512;
        int i4 = iArr[i3 + floor];
        int i5 = iArr[i3 + i];
        int i6 = i2 * 512;
        int i7 = iArr[floor + i6];
        int i8 = iArr[i6 + i];
        return a(i4 & Function.USE_VARARGS, i5 & Function.USE_VARARGS, i7 & Function.USE_VARARGS, i8 & Function.USE_VARARGS, f5, f6) | (a((i4 >> 16) & Function.USE_VARARGS, (i5 >> 16) & Function.USE_VARARGS, (i7 >> 16) & Function.USE_VARARGS, (i8 >> 16) & Function.USE_VARARGS, f5, f6) << 16) | (a((i4 >> 8) & Function.USE_VARARGS, (i5 >> 8) & Function.USE_VARARGS, (i7 >> 8) & Function.USE_VARARGS, (i8 >> 8) & Function.USE_VARARGS, f5, f6) << 8);
    }

    public final void b() {
        if (!this.g || this.f == null || this.i) {
            return;
        }
        int i = this.j;
        Bitmap bitmap = this.f;
        this.i = true;
        if (this.a.f0(new mk(this, i, bitmap, 4))) {
            return;
        }
        this.i = false;
    }

    public final void d() {
        if (!this.g || this.h) {
            return;
        }
        this.h = true;
        this.a.p.b(new ue(this.j, 1, this));
    }
}
