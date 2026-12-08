package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class q60 implements LayoutInflater.Factory2 {
    public final c70 p;

    public q60(c70 c70Var) {
        this.p = c70Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        Object r19;
        int i;
        k70 f;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        c70 c70Var = this.p;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, c70Var);
        }
        var r4 = null;
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oz0.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            int i2 = 2;
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = h60.class.isAssignableFrom(w60.b(attributeValue, context.getClassLoader()));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    h60 B = resourceId != -1 ? c70Var.B(resourceId) : null;
                    if (B == null && string != null) {
                        y4 y4Var = c70Var.c;
                        ArrayList arrayList = (ArrayList) y4Var.p;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size < 0) {
                                h60 h60Var = r4;
                                i = i2;
                                Iterator it = ((HashMap) y4Var.q).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        B = h60Var;
                                        r19 = h60Var;
                                        break;
                                    }
                                    k70 k70Var = (k70) it.next();
                                    if (k70Var != null) {
                                        h60 h60Var2 = k70Var.c;
                                        if (string.equals(h60Var2.N)) {
                                            B = h60Var2;
                                            r19 = h60Var;
                                            break;
                                        }
                                    }
                                }
                            } else {
                                Object obj = r4;
                                h60 h60Var3 = (h60) arrayList.get(size);
                                i = i2;
                                if (h60Var3 != null && string.equals(h60Var3.N)) {
                                    B = h60Var3;
                                    r19 = obj;
                                    break;
                                }
                                size--;
                                r4 = obj;
                                i2 = i;
                            }
                        }
                    } else {
                        r19 = 0;
                        i = 2;
                    }
                    if (B == null && id != -1) {
                        B = c70Var.B(id);
                    }
                    if (B == null) {
                        w60 D = c70Var.D();
                        context.getClassLoader();
                        B = D.a(attributeValue);
                        B.C = true;
                        B.L = resourceId != 0 ? resourceId : id;
                        B.M = id;
                        B.N = string;
                        B.D = true;
                        B.H = c70Var;
                        l60 l60Var = c70Var.u;
                        B.I = l60Var;
                        g7 g7Var = l60Var.x;
                        B.U = true;
                        if ((l60Var == null ? r19 : l60Var.w) != null) {
                            B.U = true;
                        }
                        f = c70Var.a(B);
                        if (c70.G(i)) {
                            Log.v("FragmentManager", "Fragment " + B + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (B.D) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        B.D = true;
                        B.H = c70Var;
                        l60 l60Var2 = c70Var.u;
                        B.I = l60Var2;
                        g7 g7Var2 = l60Var2.x;
                        B.U = true;
                        if ((l60Var2 == null ? r19 : l60Var2.w) != null) {
                            B.U = true;
                        }
                        f = c70Var.f(B);
                        if (c70.G(i)) {
                            Log.v("FragmentManager", "Retained Fragment " + B + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    l70 l70Var = m70.a;
                    m70.b(new n70(B, viewGroup, 0));
                    m70.a(B).getClass();
                    B.V = viewGroup;
                    f.k();
                    f.j();
                    View view2 = B.W;
                    if (view2 == null) {
                        t0.o(ev.p("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (B.W.getTag() == null) {
                        B.W.setTag(string);
                    }
                    B.W.addOnAttachStateChangeListener(new p60(this, f));
                    return B.W;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
