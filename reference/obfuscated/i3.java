package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i3 extends e3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j3 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ c3 d;

    public /* synthetic */ i3(j3 j3Var, String str, c3 c3Var, int i) {
        this.a = i;
        this.b = j3Var;
        this.c = str;
        this.d = c3Var;
    }

    @Override // defpackage.e3
    public final void a(Object obj, io1 io1Var) {
        int i = this.a;
        c3 c3Var = this.d;
        String str = this.c;
        j3 j3Var = this.b;
        switch (i) {
            case 0:
                ArrayList arrayList = j3Var.d;
                Object obj2 = j3Var.b.get(str);
                if (obj2 == null) {
                    te0.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", c3Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int intValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    j3Var.b(intValue, c3Var, obj, io1Var);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = j3Var.d;
                Object obj3 = j3Var.b.get(str);
                if (obj3 == null) {
                    te0.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", c3Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int intValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    j3Var.b(intValue2, c3Var, obj, io1Var);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    @Override // defpackage.e3
    public final void b() {
        int i = this.a;
        String str = this.c;
        j3 j3Var = this.b;
        switch (i) {
            case 0:
                j3Var.f(str);
                break;
            default:
                j3Var.f(str);
                break;
        }
    }
}
