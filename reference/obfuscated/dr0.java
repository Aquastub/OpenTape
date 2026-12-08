package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class dr0 extends Binder implements bd0 {
    public final /* synthetic */ MultiInstanceInvalidationService p;

    public dr0(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.p = multiInstanceInvalidationService;
        attachInterface(this, bd0.c);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        er0 er0Var;
        String str = bd0.c;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        ad0 ad0Var = null;
        ad0 ad0Var2 = null;
        if (i == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(ad0.b);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof ad0)) {
                    zc0 zc0Var = new zc0();
                    zc0Var.p = readStrongBinder;
                    ad0Var = zc0Var;
                } else {
                    ad0Var = (ad0) queryLocalInterface;
                }
            }
            String readString = parcel.readString();
            ad0Var.getClass();
            if (readString != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.p;
                synchronized (multiInstanceInvalidationService.r) {
                    try {
                        int i4 = multiInstanceInvalidationService.p + 1;
                        multiInstanceInvalidationService.p = i4;
                        if (multiInstanceInvalidationService.r.register(ad0Var, Integer.valueOf(i4))) {
                            multiInstanceInvalidationService.q.put(Integer.valueOf(i4), readString);
                            i3 = i4;
                        } else {
                            multiInstanceInvalidationService.p--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(ad0.b);
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof ad0)) {
                    zc0 zc0Var2 = new zc0();
                    zc0Var2.p = readStrongBinder2;
                    ad0Var2 = zc0Var2;
                } else {
                    ad0Var2 = (ad0) queryLocalInterface2;
                }
            }
            int readInt = parcel.readInt();
            ad0Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.p;
            synchronized (multiInstanceInvalidationService2.r) {
                multiInstanceInvalidationService2.r.unregister(ad0Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int readInt2 = parcel.readInt();
        String[] createStringArray = parcel.createStringArray();
        createStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.p;
        synchronized (multiInstanceInvalidationService3.r) {
            String str2 = (String) multiInstanceInvalidationService3.q.get(Integer.valueOf(readInt2));
            if (str2 == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int beginBroadcast = multiInstanceInvalidationService3.r.beginBroadcast();
                while (true) {
                    er0Var = multiInstanceInvalidationService3.r;
                    if (i3 >= beginBroadcast) {
                        break;
                    }
                    try {
                        Object broadcastCookie = er0Var.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int intValue = num.intValue();
                        String str3 = (String) multiInstanceInvalidationService3.q.get(num);
                        if (readInt2 != intValue && str2.equals(str3)) {
                            try {
                                ((ad0) multiInstanceInvalidationService3.r.getBroadcastItem(i3)).f1(createStringArray);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i3++;
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService3.r.finishBroadcast();
                        throw th2;
                    }
                }
                er0Var.finishBroadcast();
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
