package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class j61 {
    public final Object a;
    public final t80 b;
    public final t80 c;
    public final Object d;
    public final hd1 e;
    public final t80 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ l61 i;

    public j61(l61 l61Var, Object obj, t80 t80Var, t80 t80Var2, my myVar, hd1 hd1Var, t80 t80Var3) {
        this.i = l61Var;
        this.a = obj;
        this.b = t80Var;
        this.c = t80Var2;
        this.d = myVar;
        this.e = hd1Var;
        this.f = t80Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof g61) {
            ((g61) obj).h(this.h, this.i.p);
            return;
        }
        gw gwVar = obj instanceof gw ? (gw) obj : null;
        if (gwVar != null) {
            gwVar.e();
        }
    }
}
