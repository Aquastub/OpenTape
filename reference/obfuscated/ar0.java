package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.owner.tapee.MainActivity;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ar0 implements SensorEventListener {
    public static Boolean q;
    public final SensorManager a;
    public final Sensor b;
    public final boolean c;
    public final zm0 d;
    public final zm0 e;
    public boolean g;
    public boolean h;
    public boolean i;
    public float j;
    public float l;
    public float m;
    public float n;
    public float o;
    public long p;
    public final float[] f = new float[3];
    public int k = -1;

    public ar0(MainActivity mainActivity, zm0 zm0Var, zm0 zm0Var2) {
        Sensor sensor;
        this.d = zm0Var;
        this.e = zm0Var2;
        SensorManager sensorManager = (SensorManager) mainActivity.getSystemService("sensor");
        this.a = sensorManager;
        boolean z = false;
        if (sensorManager != null) {
            sensor = sensorManager.getDefaultSensor(10);
            if (sensor == null) {
                z = true;
                sensor = sensorManager.getDefaultSensor(1);
            }
        } else {
            sensor = null;
        }
        this.b = sensor;
        this.c = z;
    }

    public static float d(float f) {
        float abs = Math.abs(f);
        if (abs <= 0.25f) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f2 = (abs - 0.25f) / 6.25f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -f2 : f2;
    }

    public final void a(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        if (!z) {
            this.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (this.k != 0) {
                this.d.a(0);
            }
            this.k = -1;
        }
        c();
    }

    public final void b(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        if (!z) {
            this.m = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (this.n != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.o != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.o = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                this.n = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                this.e.b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        c();
    }

    public final void c() {
        Sensor sensor = this.b;
        boolean z = sensor != null && (this.g || this.h);
        if (z == this.i) {
            return;
        }
        SensorManager sensorManager = this.a;
        if (z) {
            this.p = 0L;
            sensorManager.registerListener(this, sensor, 1);
        } else {
            sensorManager.unregisterListener(this);
            float[] fArr = this.f;
            fArr[2] = 0.0f;
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
        }
        this.i = z;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float f;
        float f2;
        float f3;
        float f4;
        float[] fArr;
        if (this.c) {
            int i = 0;
            while (true) {
                fArr = this.f;
                if (i >= 3) {
                    break;
                }
                fArr[i] = (sensorEvent.values[i] * 0.19999999f) + (fArr[i] * 0.8f);
                i++;
            }
            float[] fArr2 = sensorEvent.values;
            f = fArr2[0] - fArr[0];
            f2 = fArr2[1] - fArr[1];
            f3 = fArr2[2] - fArr[2];
        } else {
            float[] fArr3 = sensorEvent.values;
            f = fArr3[0];
            f2 = fArr3[1];
            f3 = fArr3[2];
        }
        float f5 = 1.0f;
        if (this.g) {
            float sqrt = (((float) Math.sqrt((f3 * f3) + ((f2 * f2) + (f * f)))) - 1.6f) / 18.4f;
            if (sqrt < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                sqrt = 0.0f;
            } else if (sqrt > 1.0f) {
                sqrt = 1.0f;
            }
            float f6 = sqrt * 100.0f;
            float f7 = this.j;
            float c = fo.c(f6, f7, f6 > f7 ? 0.55f : 0.12f, f7);
            this.j = c;
            int i2 = (int) c;
            if (i2 != this.k) {
                this.k = i2;
                this.d.a(i2);
            }
        }
        if (this.h) {
            long j = sensorEvent.timestamp;
            if (this.p == 0) {
                f4 = 0.02f;
            } else {
                f4 = (j - r6) / 1.0E9f;
                if (f4 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return;
                }
                if (f4 > 0.05f) {
                    f4 = 0.05f;
                }
            }
            this.p = j;
            float exp = 1.0f - ((float) Math.exp((-f4) / 0.06f));
            float c2 = fo.c(d(f), this.l, exp, this.l);
            if (c2 < -1.0f) {
                c2 = -1.0f;
            } else if (c2 > 1.0f) {
                c2 = 1.0f;
            }
            this.l = c2;
            float c3 = fo.c(d(f2), this.m, exp, this.m);
            if (c3 < -1.0f) {
                f5 = -1.0f;
            } else if (c3 <= 1.0f) {
                f5 = c3;
            }
            this.m = f5;
            if (Math.abs(this.l) < 0.002f) {
                this.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            if (Math.abs(this.m) < 0.002f) {
                this.m = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            if (Math.abs(this.l - this.n) >= 0.004f || Math.abs(this.m - this.o) >= 0.004f) {
                float f8 = this.l;
                this.n = f8;
                float f9 = this.m;
                this.o = f9;
                this.e.b(f8, f9);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
