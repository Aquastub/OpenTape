package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.protobuf.CodedOutputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class lq1 extends fu1 {
    public final WindowInsetsController k;
    public final u70 l;
    public final Window m;

    public lq1(Window window, u70 u70Var) {
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.k = insetsController;
        this.l = u70Var;
        this.m = window;
    }

    @Override // defpackage.fu1
    public void C(boolean z) {
        Window window = this.m;
        if (window != null) {
            if (!z) {
                R(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.k;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.fu1
    public void D(boolean z) {
        Window window = this.m;
        if (window != null) {
            if (!z) {
                R(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.k;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // defpackage.fu1
    public void F() {
        Window window = this.m;
        if (window == null) {
            this.k.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        R(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | CodedOutputStream.DEFAULT_BUFFER_SIZE);
    }

    public final void R(int i) {
        View decorView = this.m.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    @Override // defpackage.fu1
    public final void w(int i) {
        if ((i & 8) != 0) {
            ((u70) this.l.q).k();
        }
        this.k.hide(i & (-9));
    }

    @Override // defpackage.fu1
    public boolean y() {
        int systemBarsAppearance;
        Window window = this.m;
        if (window != null) {
            return (window.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }
        this.k.setSystemBarsAppearance(0, 0);
        systemBarsAppearance = this.k.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }
}
