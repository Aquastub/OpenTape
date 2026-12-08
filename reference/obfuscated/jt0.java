package defpackage;

import android.app.Notification;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jt0 {
    public final String a;
    public final int b;
    public final Notification c;

    public jt0(String str, int i, Notification notification) {
        this.a = str;
        this.b = i;
        this.c = notification;
    }

    public final void a(ed0 ed0Var) {
        String str = this.a;
        int i = this.b;
        Notification notification = this.c;
        cd0 cd0Var = (cd0) ed0Var;
        cd0Var.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(ed0.d);
            obtain.writeString(str);
            obtain.writeInt(i);
            obtain.writeString(null);
            obtain.writeTypedObject(notification, 0);
            if (cd0Var.p.transact(1, obtain, null, 1)) {
            } else {
                throw new RemoteException("Method notify is unimplemented.");
            }
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.a);
        sb.append(", id:");
        return fo.p(sb, this.b, ", tag:null]");
    }
}
