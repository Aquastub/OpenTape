package defpackage;

import com.superwall.sdk.identity.IdentityState;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;

    public /* synthetic */ mj(int i, int i2) {
        this.p = i2;
        this.q = i;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        IdentityState _init_$lambda$0;
        int i = this.p;
        int i2 = this.q;
        switch (i) {
            case 0:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i2 + '.');
            default:
                _init_$lambda$0 = IdentityState.Updates.SeedResolved._init_$lambda$0(i2, (IdentityState) obj);
                return _init_$lambda$0;
        }
    }
}
