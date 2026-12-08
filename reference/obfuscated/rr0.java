package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class rr0 extends zy0 implements ri0 {
    @Override // defpackage.ee
    public ii0 computeReflected() {
        x11.a.getClass();
        return this;
    }

    @Override // defpackage.ri0
    public Object getDelegate() {
        return ((rr0) getReflected()).getDelegate();
    }

    @Override // defpackage.ri0
    /* renamed from: getGetter, reason: collision with other method in class */
    public qi0 mo272getGetter() {
        ((rr0) getReflected()).mo272getGetter();
        return null;
    }

    /* renamed from: getSetter, reason: collision with other method in class */
    public oi0 m273getSetter() {
        ((rr0) getReflected()).m273getSetter();
        return null;
    }

    @Override // defpackage.d80
    public Object invoke() {
        return get();
    }

    public abstract void set(Object obj);

    public /* bridge */ /* synthetic */ pi0 getGetter() {
        mo272getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ ni0 getSetter() {
        m273getSetter();
        return null;
    }
}
