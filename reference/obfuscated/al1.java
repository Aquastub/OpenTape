package defpackage;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zziht;
import com.google.android.gms.internal.ads.zzihu;
import com.google.android.gms.internal.measurement.zzagk;
import com.google.android.gms.internal.measurement.zzagl;
import com.google.android.gms.internal.play_billing.zzhb;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al1 {
    public static /* synthetic */ void a() {
        throw new zzagk();
    }

    public static /* synthetic */ void b(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static /* synthetic */ void c(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "Source subfield ");
        sb.append(i2);
        sb.append((Object) " is present but null: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void d(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj.toString()));
    }

    public static /* synthetic */ void e(int i, Object obj, Object obj2, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(obj2);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void f(Object obj, Object obj2, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i);
        sb.append((Object) " parameters found ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void g(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj) {
        sb.append(", type ");
        sb.append(obj);
        throw new wr(sb.toString());
    }

    public static /* synthetic */ void i() {
        throw new RemoteException();
    }

    public static /* synthetic */ void j(String str) {
        throw new zzhb(str);
    }

    public static /* synthetic */ void k() {
        throw new zziht();
    }

    public static /* synthetic */ void l(String str) {
        throw new GeneralSecurityException(str);
    }

    public static /* synthetic */ void m(String str) {
        throw new zzihu(str);
    }

    public static /* synthetic */ void n(String str) {
        throw new zzagl(str);
    }
}
