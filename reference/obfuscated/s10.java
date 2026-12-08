package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class s10 extends y {
    public final ArrayDeque r;
    public final /* synthetic */ tu s;

    public s10(tu tuVar) {
        this.s = tuVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.r = arrayDeque;
        File file = (File) tuVar.b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (!file.isFile()) {
            this.p = 2;
        } else {
            file.getClass();
            arrayDeque.push(new q10(file));
        }
    }

    @Override // defpackage.y
    public final void a() {
        File file;
        File a;
        while (true) {
            ArrayDeque arrayDeque = this.r;
            t10 t10Var = (t10) arrayDeque.peek();
            if (t10Var == null) {
                file = null;
                break;
            }
            a = t10Var.a();
            if (a == null) {
                arrayDeque.pop();
            } else if (a.equals(t10Var.a) || !a.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(b(a));
            }
        }
        file = a;
        if (file == null) {
            this.p = 2;
        } else {
            this.q = file;
            this.p = 1;
        }
    }

    public final o10 b(File file) {
        int ordinal = ((u10) this.s.c).ordinal();
        if (ordinal == 0) {
            file.getClass();
            return new r10(file);
        }
        if (ordinal == 1) {
            file.getClass();
            return new p10(file);
        }
        te0.b();
        return null;
    }
}
