package defpackage;

import android.view.View;
import android.view.Window;
import com.google.protobuf.CodedOutputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class iq1 extends fu1 {
    public final Window k;
    public final u70 l;

    public iq1(Window window, u70 u70Var) {
        this.k = window;
        this.l = u70Var;
    }

    @Override // defpackage.fu1
    public final void D(boolean z) {
        if (!z) {
            S(8192);
            return;
        }
        Window window = this.k;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        R(8192);
    }

    @Override // defpackage.fu1
    public final void F() {
        this.k.getDecorView().setTag(356039078, 2);
        S(2048);
        R(CodedOutputStream.DEFAULT_BUFFER_SIZE);
    }

    public final void R(int i) {
        View decorView = this.k.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void S(int i) {
        View decorView = this.k.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    @Override // defpackage.fu1
    public final void w(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    R(4);
                } else if (i2 == 2) {
                    R(2);
                } else if (i2 == 8) {
                    ((u70) this.l.q).k();
                }
            }
        }
    }

    @Override // defpackage.fu1
    public final boolean y() {
        return (this.k.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }
}
