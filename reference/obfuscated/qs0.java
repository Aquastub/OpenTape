package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class qs0 extends sm {
    public final ConnectivityManager f;
    public final ps0 g;

    public qs0(Context context, lr1 lr1Var) {
        super(context, lr1Var);
        Object systemService = this.b.getSystemService("connectivity");
        systemService.getClass();
        this.f = (ConnectivityManager) systemService;
        this.g = new ps0(this);
    }

    @Override // defpackage.sm
    public final Object a() {
        return rs0.a(this.f);
    }

    @Override // defpackage.sm
    public final void c() {
        try {
            cm0.e().a(rs0.a, "Registering network callback");
            ks0.a(this.f, this.g);
        } catch (IllegalArgumentException e) {
            cm0.e().c(rs0.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            cm0.e().c(rs0.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.sm
    public final void d() {
        try {
            cm0.e().a(rs0.a, "Unregistering network callback");
            is0.c(this.f, this.g);
        } catch (IllegalArgumentException e) {
            cm0.e().c(rs0.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            cm0.e().c(rs0.a, "Received exception while unregistering network callback", e2);
        }
    }
}
