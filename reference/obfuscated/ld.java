package defpackage;

import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ld {
    public static final ah a = new ah(-1, null, null, 0);
    public static final int b = ef0.H0("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 12);
    public static final int c = ef0.H0("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS, 12);
    public static final my d = new my("BUFFERED", 2);
    public static final my e = new my("SHOULD_BUFFER", 2);
    public static final my f = new my("S_RESUMING_BY_RCV", 2);
    public static final my g = new my("RESUMING_BY_EB", 2);
    public static final my h = new my("POISONED", 2);
    public static final my i = new my("DONE_RCV", 2);
    public static final my j = new my("INTERRUPTED_SEND", 2);
    public static final my k = new my("INTERRUPTED_RCV", 2);
    public static final my l = new my("CHANNEL_CLOSED", 2);
    public static final my m = new my("SUSPEND", 2);
    public static final my n = new my("SUSPEND_NO_WAITER", 2);
    public static final my o = new my("FAILED", 2);
    public static final my p = new my("NO_RECEIVE_RESULT", 2);
    public static final my q = new my("CLOSE_HANDLER_CLOSED", 2);
    public static final my r = new my("CLOSE_HANDLER_INVOKED", 2);
    public static final my s = new my("NO_CLOSE_CAUSE", 2);

    public static final boolean a(rf rfVar, Object obj, t80 t80Var) {
        my a2 = rfVar.a(obj, t80Var);
        if (a2 == null) {
            return false;
        }
        rfVar.f(a2);
        return true;
    }
}
