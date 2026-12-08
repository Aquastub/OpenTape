package defpackage;

import com.google.android.gms.internal.ads.zzhcz;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class gu1 {
    public static /* synthetic */ boolean a(Unsafe unsafe, zzhcz zzhczVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(zzhczVar, j, obj, obj2)) {
            if (unsafe.getObject(zzhczVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
