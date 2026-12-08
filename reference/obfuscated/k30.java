package defpackage;

import android.util.Log;
import android.view.View;
import com.google.firebase.sessions.settings.SessionConfigsSerializer;
import com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent;
import com.superwall.sdk.deprecated.PaywallMessagesKt;
import com.superwall.sdk.identity.IdentityManager;
import com.superwall.sdk.identity.IdentityState;
import com.superwall.sdk.models.assignment.ConfirmedAssignmentResponse;
import com.superwall.sdk.models.entitlements.Entitlement;
import com.superwall.sdk.models.events.EventsResponse;
import com.superwall.sdk.models.paywall.Paywalls;
import com.superwall.sdk.network.JsonFactory;
import com.superwall.sdk.network.Network;
import com.superwall.sdk.paywall.presentation.PaywallInfo;
import com.superwall.sdk.paywall.presentation.get_paywall.InternalGetPaywallKt;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallState;
import com.superwall.sdk.paywall.request.PaywallLogic;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.PaywallViewState;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageHandler;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageKt;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k30 implements o80 {
    public final /* synthetic */ int p;

    public /* synthetic */ k30(int i) {
        this.p = i;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 onCreate$lambda$8;
        String _init_$lambda$0;
        IdentityState _init_$lambda$02;
        IdentityState _init_$lambda$03;
        IdentityState _init_$lambda$04;
        IdentityState _init_$lambda$05;
        IdentityState _init_$lambda$06;
        IdentityState _init_$lambda$07;
        IdentityState _init_$lambda$08;
        ak1 requestFocus$lambda$4$lambda$3;
        ak1 attachFullscreen$lambda$6;
        ak1 paywallSync$lambda$2;
        CharSequence superwallParameters$lambda$1$lambda$0;
        ak1 JSON$lambda$1;
        ak1 JSON_POLYMORPHIC$lambda$2;
        ak1 sendEvents$lambda$0;
        ak1 confirmAssignments$lambda$2;
        List paywalls$lambda$4;
        List assignments$lambda$5;
        ak1 json$lambda$26;
        boolean hasEverHadEntitlement$lambda$2;
        ak1 _init_$lambda$09;
        ak1 json$lambda$0;
        ak1 parseWrappedPaywallMessages$lambda$1;
        ak1 gameControllerJson_delegate$lambda$24$lambda$23;
        PaywallViewState _init_$lambda$010;
        switch (this.p) {
            case 0:
                cp cpVar = (cp) obj;
                cpVar.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", cpVar);
                return SessionConfigsSerializer.q;
            case 1:
                return obj;
            case 2:
                onCreate$lambda$8 = FullScreenWebViewDisplay.onCreate$lambda$8((cu0) obj);
                return onCreate$lambda$8;
            case 3:
                _init_$lambda$0 = IdentityManager._init_$lambda$0((String) obj);
                return _init_$lambda$0;
            case 4:
                _init_$lambda$02 = IdentityState.Updates.AssignmentsCompleted._init_$lambda$0((IdentityState) obj);
                return _init_$lambda$02;
            case 5:
                _init_$lambda$03 = IdentityState.Updates.BeginAttributes._init_$lambda$0((IdentityState) obj);
                return _init_$lambda$03;
            case 6:
                _init_$lambda$04 = IdentityState.Updates.BeginReset._init_$lambda$0((IdentityState) obj);
                return _init_$lambda$04;
            case 7:
                _init_$lambda$05 = IdentityState.Updates.EndAttributes._init_$lambda$0((IdentityState) obj);
                return _init_$lambda$05;
            case 8:
                _init_$lambda$06 = IdentityState.Updates.EndReset._init_$lambda$0((IdentityState) obj);
                return _init_$lambda$06;
            case 9:
                _init_$lambda$07 = IdentityState.Updates.Reset._init_$lambda$0((IdentityState) obj);
                return _init_$lambda$07;
            case 10:
                _init_$lambda$08 = IdentityState.Updates.SeedSkipped._init_$lambda$0((IdentityState) obj);
                return _init_$lambda$08;
            case 11:
                requestFocus$lambda$4$lambda$3 = InWindowPaywallHost.requestFocus$lambda$4$lambda$3((View) obj);
                return requestFocus$lambda$4$lambda$3;
            case 12:
                attachFullscreen$lambda$6 = InWindowPaywallHost.attachFullscreen$lambda$6((d80) obj);
                return attachFullscreen$lambda$6;
            case 13:
                paywallSync$lambda$2 = InternalGetPaywallKt.getPaywallSync$lambda$2((PaywallState) obj);
                return paywallSync$lambda$2;
            case 14:
                superwallParameters$lambda$1$lambda$0 = InternalSuperwallEvent.SubscriptionStatusDidChange.getSuperwallParameters$lambda$1$lambda$0((Entitlement) obj);
                return superwallParameters$lambda$1$lambda$0;
            case 15:
                gi giVar = (gi) obj;
                giVar.getClass();
                giVar.a("JsonPrimitive", new ih0(new yd(24)), false);
                giVar.a("JsonNull", new ih0(new yd(25)), false);
                giVar.a("JsonLiteral", new ih0(new yd(26)), false);
                giVar.a("JsonObject", new ih0(new yd(27)), false);
                giVar.a("JsonArray", new ih0(new yd(28)), false);
                return ak1.a;
            case 16:
                JSON$lambda$1 = JsonFactory.Companion.JSON$lambda$1((vg0) obj);
                return JSON$lambda$1;
            case 17:
                JSON_POLYMORPHIC$lambda$2 = JsonFactory.Companion.JSON_POLYMORPHIC$lambda$2((vg0) obj);
                return JSON_POLYMORPHIC$lambda$2;
            case 18:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                StringBuilder sb = new StringBuilder();
                lb1.a(str, sb);
                sb.append(':');
                sb.append(jsonElement);
                return sb.toString();
            case 19:
                sendEvents$lambda$0 = Network.sendEvents$lambda$0((EventsResponse) obj);
                return sendEvents$lambda$0;
            case 20:
                confirmAssignments$lambda$2 = Network.confirmAssignments$lambda$2((ConfirmedAssignmentResponse) obj);
                return confirmAssignments$lambda$2;
            case 21:
                paywalls$lambda$4 = Network.getPaywalls$lambda$4((Paywalls) obj);
                return paywalls$lambda$4;
            case 22:
                assignments$lambda$5 = Network.getAssignments$lambda$5((ConfirmedAssignmentResponse) obj);
                return assignments$lambda$5;
            case 23:
                json$lambda$26 = PaywallInfo.json$lambda$26((vg0) obj);
                return json$lambda$26;
            case 24:
                hasEverHadEntitlement$lambda$2 = PaywallLogic.hasEverHadEntitlement$lambda$2((Entitlement) obj);
                return Boolean.valueOf(hasEverHadEntitlement$lambda$2);
            case 25:
                _init_$lambda$09 = PaywallMessageHandler._init_$lambda$0((vg0) obj);
                return _init_$lambda$09;
            case 26:
                json$lambda$0 = PaywallMessageKt.json$lambda$0((vg0) obj);
                return json$lambda$0;
            case 27:
                parseWrappedPaywallMessages$lambda$1 = PaywallMessagesKt.parseWrappedPaywallMessages$lambda$1((Throwable) obj);
                return parseWrappedPaywallMessages$lambda$1;
            case 28:
                gameControllerJson_delegate$lambda$24$lambda$23 = PaywallView.gameControllerJson_delegate$lambda$24$lambda$23((vg0) obj);
                return gameControllerJson_delegate$lambda$24$lambda$23;
            default:
                _init_$lambda$010 = PaywallViewState.Updates.BeginPresentation._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$010;
        }
    }
}
