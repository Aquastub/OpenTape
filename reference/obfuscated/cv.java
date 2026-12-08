package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class cv implements vu {
    public final bp1 d;
    public int f;
    public int g;
    public bp1 a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public rv i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public cv(bp1 bp1Var) {
        this.d = bp1Var;
    }

    @Override // defpackage.vu
    public final void a(vu vuVar) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!((cv) obj).j) {
                return;
            }
        }
        this.c = true;
        bp1 bp1Var = this.a;
        if (bp1Var != null) {
            bp1Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        int size2 = arrayList.size();
        cv cvVar = null;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            cv cvVar2 = (cv) obj2;
            if (!(cvVar2 instanceof rv)) {
                i++;
                cvVar = cvVar2;
            }
        }
        if (cvVar != null && i == 1 && cvVar.j) {
            rv rvVar = this.i;
            if (rvVar != null) {
                if (!rvVar.j) {
                    return;
                } else {
                    this.f = this.h * rvVar.g;
                }
            }
            d(cvVar.g + this.f);
        }
        bp1 bp1Var2 = this.a;
        if (bp1Var2 != null) {
            bp1Var2.a(this);
        }
    }

    public final void b(bp1 bp1Var) {
        this.k.add(bp1Var);
        if (this.j) {
            bp1Var.a(bp1Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vu vuVar = (vu) obj;
            vuVar.a(vuVar);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.h0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
