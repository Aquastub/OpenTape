package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ak implements rn {
    public static final ak q = new ak(0);
    public static final ak r = new ak(1);
    public final /* synthetic */ int p;

    public /* synthetic */ ak(int i) {
        this.p = i;
    }

    @Override // defpackage.rn
    public final jo getContext() {
        switch (this.p) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return vy.p;
        }
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        switch (this.p) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.p) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void b(Object obj) {
    }
}
