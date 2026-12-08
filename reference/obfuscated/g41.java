package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class g41 {
    public bp1 a;
    public ArrayList b;

    public static long a(cv cvVar, long j) {
        bp1 bp1Var = cvVar.d;
        ArrayList arrayList = cvVar.k;
        if (bp1Var instanceof ib0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            vu vuVar = (vu) arrayList.get(i);
            if (vuVar instanceof cv) {
                cv cvVar2 = (cv) vuVar;
                if (cvVar2.d != bp1Var) {
                    j2 = Math.min(j2, a(cvVar2, cvVar2.f + j));
                }
            }
        }
        cv cvVar3 = bp1Var.i;
        cv cvVar4 = bp1Var.h;
        if (cvVar != cvVar3) {
            return j2;
        }
        long j3 = j - bp1Var.j();
        return Math.min(Math.min(j2, a(cvVar4, j3)), j3 - cvVar4.f);
    }

    public static long b(cv cvVar, long j) {
        bp1 bp1Var = cvVar.d;
        ArrayList arrayList = cvVar.k;
        if (bp1Var instanceof ib0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            vu vuVar = (vu) arrayList.get(i);
            if (vuVar instanceof cv) {
                cv cvVar2 = (cv) vuVar;
                if (cvVar2.d != bp1Var) {
                    j2 = Math.max(j2, b(cvVar2, cvVar2.f + j));
                }
            }
        }
        cv cvVar3 = bp1Var.h;
        cv cvVar4 = bp1Var.i;
        if (cvVar != cvVar3) {
            return j2;
        }
        long j3 = bp1Var.j() + j;
        return Math.max(Math.max(j2, b(cvVar4, j3)), j3 - cvVar4.f);
    }
}
