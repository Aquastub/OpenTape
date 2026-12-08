package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class co0 extends i {
    public final /* synthetic */ t9 p;

    public co0(t9 t9Var) {
        this.p = t9Var;
    }

    @Override // defpackage.i
    public final int b() {
        return ((Matcher) this.p.a).groupCount() + 1;
    }

    @Override // defpackage.i, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof ao0) {
            return super.contains((ao0) obj);
        }
        return false;
    }

    public final ao0 d(int i) {
        Matcher matcher = (Matcher) this.p.a;
        xe0 N0 = ef0.N0(matcher.start(i), matcher.end(i));
        if (N0.p < 0) {
            return null;
        }
        String group = matcher.group(i);
        group.getClass();
        return new ao0(group, N0);
    }

    @Override // defpackage.i, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new hh1(new e30(new nj(new xe0(0, b() - 1, 1), 0), new c(this, 21), 1));
    }
}
