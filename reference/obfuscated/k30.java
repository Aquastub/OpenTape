package defpackage;

/** Retained JSON serializer registration callback. */
public final class k30 implements o80 {
    public final int p; public k30(int i) { p=i; }
    @Override public Object invoke(Object obj) {
        if (p == 15) {
            gi g = (gi) obj;
            g.a("JsonPrimitive", new ih0(new yd(24)), false);
            g.a("JsonNull", new ih0(new yd(25)), false);
            g.a("JsonLiteral", new ih0(new yd(26)), false);
            g.a("JsonObject", new ih0(new yd(27)), false);
            g.a("JsonArray", new ih0(new yd(28)), false);
            return ak1.a;
        }
        return null;
    }
}
