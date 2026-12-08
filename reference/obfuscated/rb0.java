package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class rb0 {
    public static final eb0[] a;
    public static final Map b;

    static {
        eb0 eb0Var = new eb0(eb0.i, "");
        xd xdVar = eb0.f;
        eb0 eb0Var2 = new eb0(xdVar, "GET");
        eb0 eb0Var3 = new eb0(xdVar, "POST");
        xd xdVar2 = eb0.g;
        eb0 eb0Var4 = new eb0(xdVar2, "/");
        eb0 eb0Var5 = new eb0(xdVar2, "/index.html");
        xd xdVar3 = eb0.h;
        eb0 eb0Var6 = new eb0(xdVar3, "http");
        eb0 eb0Var7 = new eb0(xdVar3, "https");
        xd xdVar4 = eb0.e;
        eb0[] eb0VarArr = {eb0Var, eb0Var2, eb0Var3, eb0Var4, eb0Var5, eb0Var6, eb0Var7, new eb0(xdVar4, "200"), new eb0(xdVar4, "204"), new eb0(xdVar4, "206"), new eb0(xdVar4, "304"), new eb0(xdVar4, "400"), new eb0(xdVar4, "404"), new eb0(xdVar4, "500"), new eb0("accept-charset", ""), new eb0("accept-encoding", "gzip, deflate"), new eb0("accept-language", ""), new eb0("accept-ranges", ""), new eb0("accept", ""), new eb0("access-control-allow-origin", ""), new eb0("age", ""), new eb0("allow", ""), new eb0("authorization", ""), new eb0("cache-control", ""), new eb0("content-disposition", ""), new eb0("content-encoding", ""), new eb0("content-language", ""), new eb0("content-length", ""), new eb0("content-location", ""), new eb0("content-range", ""), new eb0("content-type", ""), new eb0("cookie", ""), new eb0("date", ""), new eb0("etag", ""), new eb0("expect", ""), new eb0("expires", ""), new eb0("from", ""), new eb0("host", ""), new eb0("if-match", ""), new eb0("if-modified-since", ""), new eb0("if-none-match", ""), new eb0("if-range", ""), new eb0("if-unmodified-since", ""), new eb0("last-modified", ""), new eb0("link", ""), new eb0("location", ""), new eb0("max-forwards", ""), new eb0("proxy-authenticate", ""), new eb0("proxy-authorization", ""), new eb0("range", ""), new eb0("referer", ""), new eb0("refresh", ""), new eb0("retry-after", ""), new eb0("server", ""), new eb0("set-cookie", ""), new eb0("strict-transport-security", ""), new eb0("transfer-encoding", ""), new eb0("user-agent", ""), new eb0("vary", ""), new eb0("via", ""), new eb0("www-authenticate", "")};
        a = eb0VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(eb0VarArr[i].a)) {
                linkedHashMap.put(eb0VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        b = unmodifiableMap;
    }

    public static void a(xd xdVar) {
        xdVar.getClass();
        int e = xdVar.e();
        for (int i = 0; i < e; i++) {
            byte i2 = xdVar.i(i);
            if (65 <= i2 && i2 < 91) {
                b20.l("PROTOCOL_ERROR response malformed: mixed case name: ".concat(xdVar.m()));
                return;
            }
        }
    }
}
