package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class pl0 extends nl0 {
    public final uj0 a;

    public pl0(uj0 uj0Var, dn1 dn1Var) {
        this.a = uj0Var;
        dn1Var.getClass();
        pp ppVar = pp.b;
        ppVar.getClass();
        y4 y4Var = new y4(dn1Var, ol0.b, ppVar);
        fi a = x11.a(ol0.class);
        String b = a.b();
        if (b != null) {
        } else {
            t0.k("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public final String toString() {
        int lastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        uj0 uj0Var = this.a;
        if (uj0Var == null) {
            sb.append("null");
        } else {
            String simpleName = uj0Var.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = uj0Var.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(lastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            sb.append(Integer.toHexString(System.identityHashCode(uj0Var)));
        }
        sb.append("}}");
        return sb.toString();
    }
}
