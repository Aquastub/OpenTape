package defpackage;

import com.owner.tapee.MainActivity;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc implements Runnable {
    public final /* synthetic */ gc p;
    public final /* synthetic */ bc q;
    public final /* synthetic */ String r;
    public final /* synthetic */ Integer s;
    public final /* synthetic */ Integer t;

    public /* synthetic */ dc(gc gcVar, bc bcVar, String str, Integer num, Integer num2) {
        this.p = gcVar;
        this.q = bcVar;
        this.r = str;
        this.s = num;
        this.t = num2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gc gcVar = this.p;
        bc bcVar = this.q;
        String str = this.r;
        Integer num = this.s;
        Integer num2 = this.t;
        try {
            ArrayList arrayList = gcVar.e;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((MainActivity) ((hc) obj)).R(bcVar, str, num, num2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
