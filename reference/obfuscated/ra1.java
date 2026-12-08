package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ra1 implements Parcelable {
    public static final Parcelable.Creator<ra1> CREATOR = new y2(12);
    public int p;
    public int q;
    public int r;
    public int[] s;
    public int t;
    public int[] u;
    public ArrayList v;
    public boolean w;
    public boolean x;
    public boolean y;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
        if (this.r > 0) {
            parcel.writeIntArray(this.s);
        }
        parcel.writeInt(this.t);
        if (this.t > 0) {
            parcel.writeIntArray(this.u);
        }
        parcel.writeInt(this.w ? 1 : 0);
        parcel.writeInt(this.x ? 1 : 0);
        parcel.writeInt(this.y ? 1 : 0);
        parcel.writeList(this.v);
    }
}
