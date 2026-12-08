package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Parcel;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzear;
import com.google.android.gms.internal.ads.zzeh;
import com.google.android.gms.internal.consent_sdk.zzpv;
import com.google.android.gms.internal.measurement.zzagg;
import com.google.android.gms.internal.play_billing.zzfx;
import com.google.android.gms.measurement.internal.zzof;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class tg1 {
    public static int A(int i, int i2, int i3) {
        return zzpv.c(i) + i2 + i3;
    }

    public static /* synthetic */ String B(int i) {
        if (i == 1) {
            return "NONE";
        }
        if (i == 2) {
            return "VHS";
        }
        if (i == 3) {
            return "SUPER8";
        }
        throw null;
    }

    public static /* synthetic */ String C(int i) {
        switch (i) {
            case 1:
                return "ENQUEUED";
            case 2:
                return "RUNNING";
            case 3:
                return "SUCCEEDED";
            case 4:
                return "FAILED";
            case 5:
                return "BLOCKED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }

    public static final boolean a(int i) {
        return i == 3 || i == 4 || i == 6;
    }

    public static int b(int i, int i2) {
        return String.valueOf(i).length() + i2;
    }

    public static int c(int i, int i2, int i3) {
        return zzfx.u(i) + i2 + i3;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return ((i + i2) - i3) + i4;
    }

    public static int e(int i, int i2, int i3, int i4, int i5) {
        return Math.max(((i * i2) / i3) + i4, i5);
    }

    public static int f(int i, long j, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int g(int i, String str) {
        return String.valueOf(str).length() + i;
    }

    public static int h(String str, int i, int i2) {
        return str.length() + i + i2;
    }

    public static Bundle i(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static BillingResult j(int i, String str) {
        BillingResult.Builder newBuilder = BillingResult.newBuilder();
        newBuilder.setResponseCode(i);
        newBuilder.setDebugMessage(str);
        return newBuilder.build();
    }

    public static IObjectWrapper k(Parcel parcel) {
        IObjectWrapper p0 = IObjectWrapper.Stub.p0(parcel.readStrongBinder());
        parcel.recycle();
        return p0;
    }

    public static IObjectWrapper l(Parcel parcel, Parcel parcel2) {
        IObjectWrapper p0 = IObjectWrapper.Stub.p0(parcel.readStrongBinder());
        zzbfh.f(parcel2);
        return p0;
    }

    public static zzagg m(zzagg zzaggVar) {
        int size = zzaggVar.size();
        return zzaggVar.w(size + size);
    }

    public static String n(String str, int i, String str2, String str3) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, int i, String str2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return sb.toString();
    }

    public static void p(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void q(DefaultClock defaultClock, zzear zzearVar, String str) {
        defaultClock.getClass();
        zzearVar.c(System.currentTimeMillis(), str);
    }

    public static void r(zzof zzofVar) {
        zzofVar.a().f();
        zzofVar.m0();
    }

    public static /* synthetic */ void s(AutoCloseable autoCloseable) {
        boolean isTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                w31.o();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void t(String str, int i, int i2, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        zzeh.c(str2, sb.toString());
    }

    public static void u(String str, String str2, String str3) {
        zzeh.c(str3, str2.concat(String.valueOf(str)));
    }

    public static void v(StringBuilder sb, String str, int i, String str2) {
        sb.append(str);
        sb.append(i);
        zzeh.c(str2, sb.toString());
    }

    public static void w(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static int x(int i, int i2, int i3) {
        int i4 = i / i2;
        return i4 + i4 + i3;
    }

    public static int y(int i, int i2, int i3, int i4) {
        return zzfx.u(i) + i2 + i3 + i4;
    }

    public static int z(int i, int i2, int i3, int i4, int i5) {
        return i + i2 + i3 + i4 + i5;
    }
}
