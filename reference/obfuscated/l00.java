package defpackage;

import com.owner.tapee.MainActivity;
import java.io.File;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l00 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ String q;

    public /* synthetic */ l00(String str, int i) {
        this.p = i;
        this.q = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        String str = this.q;
        switch (i) {
            case 0:
                new File(str).delete();
                break;
            default:
                byte[] bArr = MainActivity.U1;
                new File(str).delete();
                break;
        }
    }
}
