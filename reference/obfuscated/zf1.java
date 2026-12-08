package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class zf1 {
    public final String a;
    public final String b;
    public final int c;
    public final int[] d;
    public final float[] e;
    public final boolean f;

    public zf1(String str, String str2, int i, int[] iArr, float[] fArr, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = iArr;
        this.e = fArr;
        this.f = z;
    }

    public final void a(Paint paint, float f, float f2) {
        int[] iArr = this.d;
        if (iArr.length == 1) {
            paint.setShader(null);
            paint.setColor(iArr[0]);
        } else {
            paint.setColor(-1);
            paint.setShader(new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.max(f2, 1.0f + f), iArr, this.e, Shader.TileMode.CLAMP));
        }
    }
}
