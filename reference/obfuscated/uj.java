package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class uj implements jo, Serializable {
    public final jo p;
    public final ho q;

    public uj(ho hoVar, jo joVar) {
        joVar.getClass();
        hoVar.getClass();
        this.p = joVar;
        this.q = hoVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof uj) {
            uj ujVar = (uj) obj;
            int i = 2;
            uj ujVar2 = ujVar;
            int i2 = 2;
            while (true) {
                jo joVar = ujVar2.p;
                ujVar2 = joVar instanceof uj ? (uj) joVar : null;
                if (ujVar2 == null) {
                    break;
                }
                i2++;
            }
            uj ujVar3 = this;
            while (true) {
                jo joVar2 = ujVar3.p;
                ujVar3 = joVar2 instanceof uj ? (uj) joVar2 : null;
                if (ujVar3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    ho hoVar = this.q;
                    if (!ef0.J(ujVar.get(hoVar.getKey()), hoVar)) {
                        z = false;
                        break;
                    }
                    jo joVar3 = this.p;
                    if (!(joVar3 instanceof uj)) {
                        joVar3.getClass();
                        ho hoVar2 = (ho) joVar3;
                        z = ef0.J(ujVar.get(hoVar2.getKey()), hoVar2);
                        break;
                    }
                    this = (uj) joVar3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.jo
    public final Object fold(Object obj, s80 s80Var) {
        return s80Var.invoke(this.p.fold(obj, s80Var), this.q);
    }

    @Override // defpackage.jo
    public final ho get(io ioVar) {
        ioVar.getClass();
        while (true) {
            ho hoVar = this.q.get(ioVar);
            if (hoVar != null) {
                return hoVar;
            }
            jo joVar = this.p;
            if (!(joVar instanceof uj)) {
                return joVar.get(ioVar);
            }
            this = (uj) joVar;
        }
    }

    public final int hashCode() {
        return this.q.hashCode() + this.p.hashCode();
    }

    @Override // defpackage.jo
    public final jo minusKey(io ioVar) {
        ioVar.getClass();
        ho hoVar = this.q;
        ho hoVar2 = hoVar.get(ioVar);
        jo joVar = this.p;
        if (hoVar2 != null) {
            return joVar;
        }
        jo minusKey = joVar.minusKey(ioVar);
        return minusKey == joVar ? this : minusKey == vy.p ? hoVar : new uj(hoVar, minusKey);
    }

    @Override // defpackage.jo
    public final jo plus(jo joVar) {
        joVar.getClass();
        return joVar == vy.p ? this : (jo) joVar.fold(this, new eb(3));
    }

    public final String toString() {
        return ev.r(new StringBuilder("["), (String) fold("", new eb(2)), ']');
    }
}
