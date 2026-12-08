package defpackage;

import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class c20 {
    public final String a;
    public final float b;
    public final float c;
    public final boolean d;
    public final float e;

    public c20(String str, float f, float f2, float f3, boolean z) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = z;
        this.e = f3;
    }

    public c20(String str, float f, float f2, boolean z) {
        this(str, f, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z);
    }
}
