package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vf {
    public boolean a;
    public uf b;
    public boolean c;

    public final void a(uf ufVar) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (this.b == ufVar) {
                return;
            }
            this.b = ufVar;
            if (this.a) {
                ufVar.onCancel();
            }
        }
    }
}
