package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class g implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ g(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return h.q;
                }
                t0.o("superState must be null");
                return null;
            case 1:
                return new bo(parcel, classLoader);
            case 2:
                return new j11(parcel, classLoader);
            default:
                return new kg1(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new h[i];
            case 1:
                return new bo[i];
            case 2:
                return new j11[i];
            default:
                return new kg1[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return h.q;
                }
                t0.o("superState must be null");
                return null;
            case 1:
                return new bo(parcel, null);
            case 2:
                return new j11(parcel, null);
            default:
                return new kg1(parcel, null);
        }
    }
}
