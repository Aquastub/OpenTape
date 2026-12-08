package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ps0 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ qs0 a;

    public ps0(qs0 qs0Var) {
        this.a = qs0Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        cm0.e().a(rs0.a, "Network capabilities changed: " + networkCapabilities);
        qs0 qs0Var = this.a;
        qs0Var.b(rs0.a(qs0Var.f));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        cm0.e().a(rs0.a, "Network connection lost");
        qs0 qs0Var = this.a;
        qs0Var.b(rs0.a(qs0Var.f));
    }
}
