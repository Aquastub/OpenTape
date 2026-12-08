package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ee0 extends InputConnectionWrapper {
    public final /* synthetic */ n4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee0(InputConnection inputConnection, n4 n4Var) {
        super(inputConnection, false);
        this.a = n4Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        u70 u70Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            u70Var = new u70(new ge0(inputContentInfo), 2);
        }
        if (this.a.k(u70Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
