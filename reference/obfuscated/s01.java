package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import com.google.protobuf.DescriptorProtos;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class s01 implements qv {
    public final /* synthetic */ RecyclerView p;

    public /* synthetic */ s01(RecyclerView recyclerView) {
        this.p = recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(androidx.recyclerview.widget.g r8, defpackage.hs0 r9, defpackage.hs0 r10) {
        /*
            r7 = this;
            r0 = 0
            r8.setIsRecyclable(r0)
            androidx.recyclerview.widget.RecyclerView r7 = r7.p
            androidx.recyclerview.widget.d r0 = r7.d0
            r1 = r0
            st r1 = (defpackage.st) r1
            if (r9 == 0) goto L1d
            r1.getClass()
            int r3 = r9.p
            int r5 = r10.p
            if (r3 != r5) goto L1f
            int r0 = r9.q
            int r2 = r10.q
            if (r0 == r2) goto L1d
            goto L1f
        L1d:
            r2 = r8
            goto L29
        L1f:
            int r4 = r9.q
            int r6 = r10.q
            r2 = r8
            boolean r8 = r1.g(r2, r3, r4, r5, r6)
            goto L38
        L29:
            r1.l(r2)
            android.view.View r8 = r2.itemView
            r9 = 0
            r8.setAlpha(r9)
            java.util.ArrayList r8 = r1.i
            r8.add(r2)
            r8 = 1
        L38:
            if (r8 == 0) goto L3d
            r7.W()
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s01.a(androidx.recyclerview.widget.g, hs0, hs0):void");
    }

    @Override // defpackage.qv
    public boolean b(float f) {
        int i;
        int i2;
        RecyclerView recyclerView = this.p;
        if (recyclerView.C.e()) {
            i2 = (int) f;
            i = 0;
        } else if (recyclerView.C.d()) {
            i = (int) f;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        recyclerView.o0();
        return recyclerView.I(i, i2, 0, DescriptorProtos.Edition.EDITION_MAX_VALUE);
    }

    public void c(g gVar, hs0 hs0Var, hs0 hs0Var2) {
        boolean z;
        RecyclerView recyclerView = this.p;
        recyclerView.r.l(gVar);
        recyclerView.h(gVar);
        gVar.setIsRecyclable(false);
        st stVar = (st) recyclerView.d0;
        stVar.getClass();
        int i = hs0Var.p;
        int i2 = hs0Var.q;
        View view = gVar.itemView;
        int left = hs0Var2 == null ? view.getLeft() : hs0Var2.p;
        int top = hs0Var2 == null ? view.getTop() : hs0Var2.q;
        if (gVar.isRemoved() || (i == left && i2 == top)) {
            stVar.l(gVar);
            stVar.h.add(gVar);
            z = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z = stVar.g(gVar, i, i2, left, top);
        }
        if (z) {
            recyclerView.W();
        }
    }

    public void d(int i) {
        RecyclerView recyclerView = this.p;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            g M = RecyclerView.M(childAt);
            c cVar = recyclerView.B;
            if (cVar != null && M != null) {
                cVar.onViewDetachedFromWindow(M);
            }
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // defpackage.qv
    public float f() {
        float f;
        RecyclerView recyclerView = this.p;
        if (recyclerView.C.e()) {
            f = recyclerView.q0;
        } else {
            if (!recyclerView.C.d()) {
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            f = recyclerView.p0;
        }
        return -f;
    }

    @Override // defpackage.qv
    public void g() {
        this.p.o0();
    }
}
