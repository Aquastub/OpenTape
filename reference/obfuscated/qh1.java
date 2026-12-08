package defpackage;

import android.widget.FrameLayout;
import com.owner.tapee.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class qh1 {
    public static final bb a;
    public static final ThreadLocal b;
    public static final ArrayList c;

    static {
        bb bbVar = new bb();
        bbVar.P = new ArrayList();
        bbVar.S = false;
        bbVar.T = 0;
        bbVar.Q = false;
        bbVar.K(new v00(2));
        bbVar.K(new kg());
        bbVar.K(new v00(1));
        a = bbVar;
        b = new ThreadLocal();
        c = new ArrayList();
    }

    public static void a(FrameLayout frameLayout, mh1 mh1Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(frameLayout) || !frameLayout.isLaidOut()) {
            return;
        }
        arrayList.add(frameLayout);
        if (mh1Var == null) {
            mh1Var = a;
        }
        mh1 clone = mh1Var.clone();
        ArrayList arrayList2 = (ArrayList) b().get(frameLayout);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((mh1) obj).y(frameLayout);
            }
        }
        clone.i(frameLayout, true);
        if (frameLayout.getTag(R.id.transition_current_scene) != null) {
            te0.y();
            return;
        }
        frameLayout.setTag(R.id.transition_current_scene, null);
        ph1 ph1Var = new ph1();
        ph1Var.p = clone;
        ph1Var.q = frameLayout;
        frameLayout.addOnAttachStateChangeListener(ph1Var);
        frameLayout.getViewTreeObserver().addOnPreDrawListener(ph1Var);
    }

    public static ja b() {
        ja jaVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (jaVar = (ja) weakReference.get()) != null) {
            return jaVar;
        }
        ja jaVar2 = new ja(0);
        threadLocal.set(new WeakReference(jaVar2));
        return jaVar2;
    }
}
