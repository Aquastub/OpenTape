package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mq1 extends lq1 {
    @Override // defpackage.lq1, defpackage.fu1
    public final void C(boolean z) {
        this.k.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // defpackage.lq1, defpackage.fu1
    public final void D(boolean z) {
        this.k.setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // defpackage.lq1, defpackage.fu1
    public final void F() {
        this.k.setSystemBarsBehavior(2);
    }

    @Override // defpackage.lq1, defpackage.fu1
    public final boolean y() {
        int systemBarsAppearance;
        systemBarsAppearance = this.k.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }
}
