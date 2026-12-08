package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zc0 implements ad0 {
    public IBinder p;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.p;
    }

    @Override // defpackage.ad0
    public final void f1(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(ad0.b);
            obtain.writeStringArray(strArr);
            this.p.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
