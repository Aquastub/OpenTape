package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class y2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new z2(parcel.readInt(), parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
            case 1:
                z8 z8Var = new z8(parcel);
                z8Var.p = parcel.readByte() != 0;
                return z8Var;
            case 2:
                return new kb(parcel);
            case 3:
                return new lb(parcel);
            case 4:
                z60 z60Var = new z60();
                z60Var.p = parcel.readString();
                z60Var.q = parcel.readInt();
                return z60Var;
            case 5:
                e70 e70Var = new e70();
                e70Var.t = null;
                e70Var.u = new ArrayList();
                e70Var.v = new ArrayList();
                e70Var.p = parcel.createStringArrayList();
                e70Var.q = parcel.createStringArrayList();
                e70Var.r = (kb[]) parcel.createTypedArray(kb.CREATOR);
                e70Var.s = parcel.readInt();
                e70Var.t = parcel.readString();
                e70Var.u = parcel.createStringArrayList();
                e70Var.v = parcel.createTypedArrayList(lb.CREATOR);
                e70Var.w = parcel.createTypedArrayList(z60.CREATOR);
                return e70Var;
            case 6:
                return new j70(parcel);
            case 7:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new ze0((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 8:
                ik0 ik0Var = new ik0();
                ik0Var.p = parcel.readInt();
                ik0Var.q = parcel.readInt();
                ik0Var.r = parcel.readInt() == 1;
                return ik0Var;
            case 9:
                cs0 cs0Var = new cs0(parcel);
                cs0Var.p = parcel.readInt();
                return cs0Var;
            case 10:
                return new ParcelImpl(parcel);
            case 11:
                qa1 qa1Var = new qa1();
                qa1Var.p = parcel.readInt();
                qa1Var.q = parcel.readInt();
                qa1Var.s = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    qa1Var.r = iArr;
                    parcel.readIntArray(iArr);
                }
                return qa1Var;
            case 12:
                ra1 ra1Var = new ra1();
                ra1Var.p = parcel.readInt();
                ra1Var.q = parcel.readInt();
                int readInt2 = parcel.readInt();
                ra1Var.r = readInt2;
                if (readInt2 > 0) {
                    int[] iArr2 = new int[readInt2];
                    ra1Var.s = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt3 = parcel.readInt();
                ra1Var.t = readInt3;
                if (readInt3 > 0) {
                    int[] iArr3 = new int[readInt3];
                    ra1Var.u = iArr3;
                    parcel.readIntArray(iArr3);
                }
                ra1Var.w = parcel.readInt() == 1;
                ra1Var.x = parcel.readInt() == 1;
                ra1Var.y = parcel.readInt() == 1;
                ra1Var.v = parcel.readArrayList(qa1.class.getClassLoader());
                return ra1Var;
            default:
                return new WrappedParcelable(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z2[i];
            case 1:
                return new z8[i];
            case 2:
                return new kb[i];
            case 3:
                return new lb[i];
            case 4:
                return new z60[i];
            case 5:
                return new e70[i];
            case 6:
                return new j70[i];
            case 7:
                return new ze0[i];
            case 8:
                return new ik0[i];
            case 9:
                return new cs0[i];
            case 10:
                return new ParcelImpl[i];
            case 11:
                return new qa1[i];
            case 12:
                return new ra1[i];
            default:
                return new WrappedParcelable[i];
        }
    }
}
