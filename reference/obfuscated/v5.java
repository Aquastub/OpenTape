package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/** Retained application serialization callbacks; SDK-specific cases removed. */
public final class v5 implements d80 {
    public final int p; public final Object q; public final Object r;
    public v5(int i, Object a, Object b) { p=i; q=a; r=b; }
    @Override public Object invoke() {
        switch (p) {
            case 3: {
                mz m=(mz)q; String name=(String)r; jz j=(jz)m.c;
                if (j==null) { Enum[] values=(Enum[])m.b; j=new jz(name,values.length); for (Enum e:values) j.j(e.name(),false); }
                return j;
            }
            case 8: {
                a71 a=(a71)q; rg0 g=(rg0)r; LinkedHashMap out=new LinkedHashMap(); po po=xc.K(g,a); int count=a.d();
                for(int i=0;i<count;i++){ List values=a.f(i); ArrayList enums=new ArrayList(); for(Object v:values) if(v instanceof qh0) enums.add(v); qh0 e=(qh0)(enums.size()==1?enums.get(0):null); if(e!=null&&e.names()!=null) for(String n:e.names()) xc.l(out,a,n,i); String n=po!=null?po.r(a,a.e(i)):null; if(n!=null) xc.l(out,a,n,i); }
                return out.isEmpty()?yy.p:out;
            }
            case 9: { a71 a=(a71)q; po po=(po)r; int n=a.d(); String[] names=new String[n]; for(int i=0;i<n;i++) names[i]=po.r(a,a.e(i)); return names; }
            case 13: return ef0.M((String)q, xb1.v, new a71[0], new c((mz)r,24));
            case 15: return ef0.M((String)q, sw0.t, new a71[0], new c61((d61)r,0));
            default: return null;
        }
    }
}
