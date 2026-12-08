package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wm1 extends k31 implements s80 {
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ View s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm1(View view, rn rnVar) {
        super(2, rnVar);
        this.s = view;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        wm1 wm1Var = new wm1(this.s, rnVar);
        wm1Var.r = obj;
        return wm1Var;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((wm1) create((v61) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        int i = this.q;
        View view = this.s;
        Object obj3 = vo.p;
        if (i == 0) {
            kr1.K(obj);
            v61 v61Var = (v61) this.r;
            this.r = v61Var;
            this.q = 1;
            v61Var.d(view, this);
            return obj3;
        }
        Object obj4 = ak1.a;
        if (i != 1) {
            if (i == 2) {
                kr1.K(obj);
                return obj4;
            }
            t0.o("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        v61 v61Var2 = (v61) this.r;
        kr1.K(obj);
        if (view instanceof ViewGroup) {
            this.r = null;
            this.q = 2;
            v61Var2.getClass();
            hh1 hh1Var = new hh1(new b0((ViewGroup) view, 7));
            if (hh1Var.q.hasNext()) {
                v61Var2.r = hh1Var;
                v61Var2.p = 2;
                v61Var2.s = this;
                obj2 = obj3;
            } else {
                obj2 = obj4;
            }
            if (obj2 != obj3) {
                obj2 = obj4;
            }
            if (obj2 == obj3) {
                return obj3;
            }
        }
        return obj4;
    }
}
