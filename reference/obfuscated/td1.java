package defpackage;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class td1 {
    public static final String c = cm0.i("SystemJobInfoConverter");
    public final ComponentName a;
    public final qi b;

    public td1(Context context, hz0 hz0Var) {
        this.b = hz0Var;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
