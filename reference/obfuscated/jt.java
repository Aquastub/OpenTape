package defpackage;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.heartbeatinfo.HeartBeatConsumer;
import com.google.firebase.perf.FirebasePerfEarly;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jt implements ComponentFactory {
    public final /* synthetic */ int p;
    public final /* synthetic */ Qualified q;

    public /* synthetic */ jt(Qualified qualified, int i) {
        this.p = i;
        this.q = qualified;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object c(ComponentContainer componentContainer) {
        FirebasePerfEarly lambda$getComponents$0;
        RemoteConfigComponent lambda$getComponents$02;
        int i = this.p;
        Qualified qualified = this.q;
        switch (i) {
            case 0:
                return new DefaultHeartBeatController((Context) componentContainer.a(Context.class), ((FirebaseApp) componentContainer.a(FirebaseApp.class)).c(), componentContainer.f(HeartBeatConsumer.class), componentContainer.g(UserAgentPublisher.class), (Executor) componentContainer.e(qualified));
            case 1:
                lambda$getComponents$0 = FirebasePerfRegistrar.lambda$getComponents$0(qualified, componentContainer);
                return lambda$getComponents$0;
            default:
                lambda$getComponents$02 = RemoteConfigRegistrar.lambda$getComponents$0(qualified, componentContainer);
                return lambda$getComponents$02;
        }
    }
}
