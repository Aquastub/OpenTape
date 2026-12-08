package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.android.vending.licensing.ILicensingService;
import com.github.javiersantos.licensing.LibraryChecker;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xc0 implements ILicensingService {
    public IBinder p;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.p;
    }

    @Override // com.android.vending.licensing.ILicensingService
    public final void x3(long j, String str, LibraryChecker.ResultListener resultListener) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.android.vending.licensing.ILicensingService");
            obtain.writeLong(j);
            obtain.writeString(str);
            obtain.writeStrongBinder(resultListener);
            if (!this.p.transact(1, obtain, null, 1)) {
                int i = yc0.p;
            }
        } finally {
            obtain.recycle();
        }
    }
}
