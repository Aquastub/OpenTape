package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public interface uc1 extends Closeable {
    boolean A0();

    void D();

    void E();

    boolean F0();

    void H();

    zc1 d0(String str);

    boolean isOpen();

    Cursor k0(yc1 yc1Var, CancellationSignal cancellationSignal);

    Cursor q0(String str);

    void r();

    Cursor t(yc1 yc1Var);

    void u(String str);
}
