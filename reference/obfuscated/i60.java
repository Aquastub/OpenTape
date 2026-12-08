package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i60 implements g51 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i60(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.g51
    public final Bundle a() {
        xv0[] xv0VarArr;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                g7 g7Var = (g7) obj;
                g7Var.markFragmentsCreated();
                g7Var.mFragmentLifecycleRegistry.e(lj0.ON_STOP);
                return new Bundle();
            case 1:
                return qk.c((qk) obj);
            case 2:
                return ((c70) obj).T();
            default:
                p21 p21Var = (p21) obj;
                for (Map.Entry entry : zn0.U((LinkedHashMap) p21Var.d).entrySet()) {
                    p21Var.e(((cb1) ((vr0) entry.getValue())).getValue(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : zn0.U((LinkedHashMap) p21Var.b).entrySet()) {
                    p21Var.e(((g51) entry2.getValue()).a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) p21Var.a;
                if (linkedHashMap.isEmpty()) {
                    xv0VarArr = new xv0[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new xv0((String) entry3.getKey(), entry3.getValue()));
                    }
                    xv0VarArr = (xv0[]) arrayList.toArray(new xv0[0]);
                }
                return ef0.O((xv0[]) Arrays.copyOf(xv0VarArr, xv0VarArr.length));
        }
    }
}
