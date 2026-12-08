package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class wy0 extends zy0 implements ti0 {
    @Override // defpackage.ee
    public ii0 computeReflected() {
        x11.a.getClass();
        return this;
    }

    @Override // defpackage.ti0
    public Object getDelegate(Object obj) {
        return ((ti0) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.ti0
    /* renamed from: getGetter, reason: collision with other method in class */
    public si0 mo274getGetter() {
        ((ti0) getReflected()).mo274getGetter();
        return null;
    }

    @Override // defpackage.o80
    public Object invoke(Object obj) {
        return get(obj);
    }

    public /* bridge */ /* synthetic */ pi0 getGetter() {
        mo274getGetter();
        return null;
    }
}
