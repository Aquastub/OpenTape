package defpackage;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class js1 implements Serializable {
    public static final Map p;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("ACT", "Australia/Darwin");
        hashMap.put("AET", "Australia/Sydney");
        hashMap.put("AGT", "America/Argentina/Buenos_Aires");
        hashMap.put("ART", "Africa/Cairo");
        hashMap.put("AST", "America/Anchorage");
        hashMap.put("BET", "America/Sao_Paulo");
        hashMap.put("BST", "Asia/Dhaka");
        hashMap.put("CAT", "Africa/Harare");
        hashMap.put("CNT", "America/St_Johns");
        hashMap.put("CST", "America/Chicago");
        hashMap.put("CTT", "Asia/Shanghai");
        hashMap.put("EAT", "Africa/Addis_Ababa");
        hashMap.put("ECT", "Europe/Paris");
        hashMap.put("IET", "America/Indiana/Indianapolis");
        hashMap.put("IST", "Asia/Kolkata");
        hashMap.put("JST", "Asia/Tokyo");
        hashMap.put("MIT", "Pacific/Apia");
        hashMap.put("NET", "Asia/Yerevan");
        hashMap.put("NST", "Pacific/Auckland");
        hashMap.put("PLT", "Asia/Karachi");
        hashMap.put("PNT", "America/Phoenix");
        hashMap.put("PRT", "America/Puerto_Rico");
        hashMap.put("PST", "America/Los_Angeles");
        hashMap.put("SST", "Pacific/Guadalcanal");
        hashMap.put("VST", "Asia/Ho_Chi_Minh");
        hashMap.put("EST", "-05:00");
        hashMap.put("MST", "-07:00");
        hashMap.put("HST", "-10:00");
        p = Collections.unmodifiableMap(hashMap);
    }

    public js1() {
        if (getClass() == ks1.class || getClass() == ns1.class) {
            return;
        }
        t0.n("Invalid subclass");
        throw null;
    }

    public static js1 g(te1 te1Var) {
        js1 js1Var = (js1) te1Var.u(fu1.g);
        if (js1Var != null) {
            return js1Var;
        }
        StringBuilder sb = new StringBuilder("Unable to obtain ZoneId from TemporalAccessor: ");
        sb.append(te1Var);
        al1.h(sb, te1Var.getClass().getName());
        return null;
    }

    public static js1 k(String str) {
        ps1 os1Var;
        us1.Q(str, "zoneId");
        if (str.equals("Z")) {
            return ks1.u;
        }
        if (str.length() == 1) {
            throw new wr("Invalid zone: ".concat(str));
        }
        if (str.startsWith("+") || str.startsWith("-")) {
            return ks1.r(str);
        }
        if (str.equals("UTC") || str.equals("GMT") || str.equals("UT")) {
            ks1 ks1Var = ks1.u;
            ks1Var.getClass();
            return new ns1(str, new os1(ks1Var));
        }
        if (str.startsWith("UTC+") || str.startsWith("GMT+") || str.startsWith("UTC-") || str.startsWith("GMT-")) {
            ks1 r = ks1.r(str.substring(3));
            if (r.q == 0) {
                return new ns1(str.substring(0, 3), new os1(r));
            }
            return new ns1(str.substring(0, 3) + r.r, new os1(r));
        }
        if (str.startsWith("UT+") || str.startsWith("UT-")) {
            ks1 r2 = ks1.r(str.substring(2));
            if (r2.q == 0) {
                return new ns1("UT", new os1(r2));
            }
            return new ns1("UT" + r2.r, new os1(r2));
        }
        Pattern pattern = ns1.s;
        if (str.length() < 2 || !ns1.s.matcher(str).matches()) {
            throw new wr("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
        }
        try {
            os1Var = zi1.a(str);
        } catch (qs1 e) {
            if (!str.equals("GMT0")) {
                throw e;
            }
            ks1 ks1Var2 = ks1.u;
            ks1Var2.getClass();
            os1Var = new os1(ks1Var2);
        }
        return new ns1(str, os1Var);
    }

    public static js1 p(String str, ks1 ks1Var) {
        us1.Q(str, "prefix");
        us1.Q(ks1Var, "offset");
        if (str.length() == 0) {
            return ks1Var;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            t0.k("Invalid prefix, must be GMT, UTC or UT: ".concat(str));
            return null;
        }
        if (ks1Var.q == 0) {
            return new ns1(str, new os1(ks1Var));
        }
        StringBuilder u = fo.u(str);
        u.append(ks1Var.r);
        return new ns1(u.toString(), new os1(ks1Var));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof js1) {
            return getId().equals(((js1) obj).getId());
        }
        return false;
    }

    public abstract String getId();

    public abstract ps1 h();

    public int hashCode() {
        return getId().hashCode();
    }

    public String toString() {
        return getId();
    }
}
