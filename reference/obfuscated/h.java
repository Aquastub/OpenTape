package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class h implements Parcelable {
    public final Parcelable p;
    public static final f q = new f();
    public static final Parcelable.Creator<h> CREATOR = new g(0);

    public h(Parcelable parcelable) {
        if (parcelable != null) {
            this.p = parcelable == q ? null : parcelable;
        } else {
            t0.k("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.p, i);
    }

    public h() {
        this.p = null;
    }

    public h(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.p = readParcelable == null ? q : readParcelable;
    }
}
