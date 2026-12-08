package defpackage;

import com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tu implements u61 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public tu(File file, u10 u10Var) {
        file.getClass();
        this.b = file;
        this.c = u10Var;
    }

    @Override // defpackage.u61
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new su(this);
            case 1:
                return new s10(this);
            default:
                nj njVar = (nj) this.b;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Iterable) njVar.b).iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                kj.x0(arrayList, (CleanupDirectory$invoke$$inlined$sortedBy$1) this.c);
                return arrayList.iterator();
        }
    }

    public tu(nj njVar, CleanupDirectory$invoke$$inlined$sortedBy$1 cleanupDirectory$invoke$$inlined$sortedBy$1) {
        this.b = njVar;
        this.c = cleanupDirectory$invoke$$inlined$sortedBy$1;
    }

    public tu(CharSequence charSequence, s80 s80Var) {
        charSequence.getClass();
        this.b = charSequence;
        this.c = s80Var;
    }
}
