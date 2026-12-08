package defpackage;

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zq extends aj0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ rr q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zq(rr rrVar, int i) {
        super(0);
        this.p = i;
        this.q = rrVar;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        switch (this.p) {
            case 0:
                return ((m10) this.q.j.getValue()).c;
            default:
                j10 j10Var = this.q.a;
                File canonicalFile = ((File) j10Var.c.invoke()).getCanonicalFile();
                synchronized (j10.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = j10.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new m10(canonicalFile, j10Var.a, (af0) j10Var.b.invoke(canonicalFile), new i10(canonicalFile, 0));
        }
    }
}
