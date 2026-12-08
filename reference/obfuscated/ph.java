package defpackage;

import android.content.SharedPreferences;
import com.owner.tapee.TapeeApp;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph implements IntConsumer {
    public final /* synthetic */ String a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ th c;
    public final /* synthetic */ String[] d;

    public /* synthetic */ ph(String str, String[] strArr, th thVar, String[] strArr2) {
        this.a = str;
        this.b = strArr;
        this.c = thVar;
        this.d = strArr2;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        SharedPreferences.Editor edit = ((SharedPreferences) TapeeApp.v.q).edit();
        String[] strArr = this.b;
        edit.putString(this.a, strArr[i]).apply();
        this.c.a(strArr[i], this.d[i]);
    }
}
