package defpackage;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class s31 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ RolloutsStateSubscriber q;
    public final /* synthetic */ RolloutsState r;

    public /* synthetic */ s31(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState, int i) {
        this.p = i;
        this.q = rolloutsStateSubscriber;
        this.r = rolloutsState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        RolloutsState rolloutsState = this.r;
        RolloutsStateSubscriber rolloutsStateSubscriber = this.q;
        switch (i) {
            case 0:
                rolloutsStateSubscriber.a(rolloutsState);
                break;
            default:
                rolloutsStateSubscriber.a(rolloutsState);
                break;
        }
    }
}
