package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class lo extends l implements ho {
    public static final ko p = new ko(wa.r, new db(12));

    public lo() {
        super(wa.r);
    }

    public abstract void G(jo joVar, Runnable runnable);

    public void L(jo joVar, Runnable runnable) {
        ef0.y0(this, joVar, runnable);
    }

    public boolean O(jo joVar) {
        return !(this instanceof wj1);
    }

    public lo T(int i) {
        fu1.f(i);
        return new ck0(this, i);
    }

    @Override // defpackage.l, defpackage.jo
    public final ho get(io ioVar) {
        ho hoVar;
        ioVar.getClass();
        if (ioVar instanceof ko) {
            ko koVar = (ko) ioVar;
            io key = getKey();
            key.getClass();
            if ((key == koVar || koVar.q == key) && (hoVar = (ho) koVar.p.invoke(this)) != null) {
                return hoVar;
            }
        } else if (wa.r == ioVar) {
            return this;
        }
        return null;
    }

    @Override // defpackage.l, defpackage.jo
    public final jo minusKey(io ioVar) {
        ioVar.getClass();
        if (ioVar instanceof ko) {
            ko koVar = (ko) ioVar;
            io key = getKey();
            key.getClass();
            if (key != koVar && koVar.q != key) {
                return this;
            }
            if (((ho) koVar.p.invoke(this)) == null) {
                return this;
            }
        } else if (wa.r != ioVar) {
            return this;
        }
        return vy.p;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + vs.J(this);
    }
}
