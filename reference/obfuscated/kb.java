package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kb implements Parcelable {
    public static final Parcelable.Creator<kb> CREATOR = new y2(2);
    public final ArrayList A;
    public final ArrayList B;
    public final boolean C;
    public final int[] p;
    public final ArrayList q;
    public final int[] r;
    public final int[] s;
    public final int t;
    public final String u;
    public final int v;
    public final int w;
    public final CharSequence x;
    public final int y;
    public final CharSequence z;

    public kb(jb jbVar) {
        int size = jbVar.a.size();
        this.p = new int[size * 6];
        if (!jbVar.g) {
            t0.o("Not on back stack");
            throw null;
        }
        this.q = new ArrayList(size);
        this.r = new int[size];
        this.s = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            o70 o70Var = (o70) jbVar.a.get(i2);
            int i3 = i + 1;
            this.p[i] = o70Var.a;
            ArrayList arrayList = this.q;
            h60 h60Var = o70Var.b;
            arrayList.add(h60Var != null ? h60Var.u : null);
            int[] iArr = this.p;
            iArr[i3] = o70Var.c ? 1 : 0;
            iArr[i + 2] = o70Var.d;
            iArr[i + 3] = o70Var.e;
            int i4 = i + 5;
            iArr[i + 4] = o70Var.f;
            i += 6;
            iArr[i4] = o70Var.g;
            this.r[i2] = o70Var.h.ordinal();
            this.s[i2] = o70Var.i.ordinal();
        }
        this.t = jbVar.f;
        this.u = jbVar.h;
        this.v = jbVar.r;
        this.w = jbVar.i;
        this.x = jbVar.j;
        this.y = jbVar.k;
        this.z = jbVar.l;
        this.A = jbVar.m;
        this.B = jbVar.n;
        this.C = jbVar.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.p);
        parcel.writeStringList(this.q);
        parcel.writeIntArray(this.r);
        parcel.writeIntArray(this.s);
        parcel.writeInt(this.t);
        parcel.writeString(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        TextUtils.writeToParcel(this.x, parcel, 0);
        parcel.writeInt(this.y);
        TextUtils.writeToParcel(this.z, parcel, 0);
        parcel.writeStringList(this.A);
        parcel.writeStringList(this.B);
        parcel.writeInt(this.C ? 1 : 0);
    }

    public kb(Parcel parcel) {
        this.p = parcel.createIntArray();
        this.q = parcel.createStringArrayList();
        this.r = parcel.createIntArray();
        this.s = parcel.createIntArray();
        this.t = parcel.readInt();
        this.u = parcel.readString();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.x = (CharSequence) creator.createFromParcel(parcel);
        this.y = parcel.readInt();
        this.z = (CharSequence) creator.createFromParcel(parcel);
        this.A = parcel.createStringArrayList();
        this.B = parcel.createStringArrayList();
        this.C = parcel.readInt() != 0;
    }
}
