package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class d61 extends j0 {
    public final fi a;
    public final List b;
    public final dj0 c;
    public final Map d;
    public final LinkedHashMap e;

    public d61(String str, fi fiVar, ji0[] ji0VarArr, vi0[] vi0VarArr, Annotation[] annotationArr) {
        this.a = fiVar;
        this.b = xy.p;
        this.c = oi1.I(fj0.p, new v5(15, str, this));
        if (ji0VarArr.length != vi0VarArr.length) {
            te0.r(fiVar.c(), " should be marked @Serializable", "All subclasses of sealed class ");
            throw null;
        }
        int min = Math.min(ji0VarArr.length, vi0VarArr.length);
        ArrayList arrayList = new ArrayList(min);
        for (int i = 0; i < min; i++) {
            arrayList.add(new xv0(ji0VarArr[i], vi0VarArr[i]));
        }
        Map T = zn0.T(arrayList);
        this.d = T;
        Set<Map.Entry> entrySet = T.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : entrySet) {
            String h = ((vi0) entry.getValue()).getDescriptor().h();
            Object obj = linkedHashMap.get(h);
            if (obj == null) {
                linkedHashMap.containsKey(h);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.a);
                sb.append("' have the same serial name '");
                sb.append(h);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(h, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(zn0.M(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (vi0) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.e = linkedHashMap2;
        List asList = Arrays.asList(annotationArr);
        asList.getClass();
        this.b = asList;
    }

    @Override // defpackage.j0
    public final vi0 a(xk xkVar, String str) {
        vi0 vi0Var = (vi0) this.e.get(str);
        return vi0Var != null ? vi0Var : super.a(xkVar, str);
    }

    @Override // defpackage.j0
    public final vi0 b(bz bzVar, Object obj) {
        obj.getClass();
        vi0 vi0Var = (vi0) this.d.get(x11.a(obj.getClass()));
        vi0 b = vi0Var != null ? vi0Var : super.b(bzVar, obj);
        if (b != null) {
            return b;
        }
        return null;
    }

    @Override // defpackage.j0
    public final ji0 c() {
        return this.a;
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return (a71) this.c.getValue();
    }
}
