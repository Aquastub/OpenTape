package defpackage;

import android.content.SharedPreferences;
import com.owner.tapee.TapeeApp;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements IntConsumer {
    public final /* synthetic */ rh a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ sh c;
    public final /* synthetic */ String d;
    public final /* synthetic */ th e;
    public final /* synthetic */ CharSequence[] f;

    public /* synthetic */ oh(rh rhVar, String[] strArr, sh shVar, String str, th thVar, CharSequence[] charSequenceArr) {
        this.a = rhVar;
        this.b = strArr;
        this.c = shVar;
        this.d = str;
        this.e = thVar;
        this.f = charSequenceArr;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        String[] strArr = this.b;
        if (this.a.j(strArr[i])) {
            this.c.b(i, strArr[i]);
            return;
        }
        String str = this.d;
        if (str != null) {
            ((SharedPreferences) TapeeApp.v.q).edit().putString(str, strArr[i]).apply();
        }
        this.e.a(strArr[i], this.f[i].toString());
    }
}
