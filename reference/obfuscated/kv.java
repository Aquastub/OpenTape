package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class kv {
    public static final String a = cm0.i("DiagnosticsWrkr");

    public static final String a(nr1 nr1Var, yr1 yr1Var, rd1 rd1Var, ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ur1 ur1Var = (ur1) obj;
            cr1 n = qd.n(ur1Var);
            String str2 = ur1Var.a;
            qd1 u = ((y4) rd1Var).u(n);
            Integer valueOf = u != null ? Integer.valueOf(u.c) : null;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ((dp1) nr1Var).b;
            z31 j = z31.j(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                j.y0(1);
            } else {
                j.a0(1, str2);
            }
            workDatabase_Impl.assertNotSuspendingTransaction();
            Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
            try {
                ArrayList arrayList2 = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    arrayList2.add(query.isNull(0) ? null : query.getString(0));
                }
                query.close();
                j.k();
                String M0 = fj.M0(arrayList2, ",", null, null, null, 62);
                String M02 = fj.M0(((fr1) yr1Var).a(str2), ",", null, null, null, 62);
                StringBuilder v = fo.v("\n", str2, "\t ");
                v.append(ur1Var.c);
                v.append("\t ");
                v.append(valueOf);
                v.append("\t ");
                switch (ur1Var.b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                v.append(str);
                v.append("\t ");
                v.append(M0);
                v.append("\t ");
                v.append(M02);
                v.append('\t');
                sb.append(v.toString());
            } catch (Throwable th) {
                query.close();
                j.k();
                throw th;
            }
        }
        return sb.toString();
    }
}
