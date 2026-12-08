package defpackage;

import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class eh0 {
    public static final ce0 a = vs.w(mb1.a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    public static final JsonPrimitive a(Boolean bool) {
        return bool == null ? JsonNull.INSTANCE : new oh0(bool, false, null);
    }

    public static final JsonPrimitive b(Number number) {
        return number == null ? JsonNull.INSTANCE : new oh0(number, false, null);
    }

    public static final JsonPrimitive c(String str) {
        return str == null ? JsonNull.INSTANCE : new oh0(str, true, null);
    }

    public static final void d(String str, JsonElement jsonElement) {
        throw new IllegalArgumentException("Element " + x11.a(jsonElement.getClass()) + " is not a " + str);
    }

    public static final boolean e(JsonPrimitive jsonPrimitive) {
        jsonPrimitive.getClass();
        Boolean b = lb1.b(jsonPrimitive.b());
        if (b != null) {
            return b.booleanValue();
        }
        throw new IllegalStateException(jsonPrimitive + " does not represent a Boolean");
    }

    public static final int f(JsonPrimitive jsonPrimitive) {
        jsonPrimitive.getClass();
        try {
            long m = m(jsonPrimitive);
            if (-2147483648L <= m && m <= 2147483647L) {
                return (int) m;
            }
            throw new NumberFormatException(jsonPrimitive.b() + " is not an Int");
        } catch (ch0 e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    public static final Integer g(JsonPrimitive jsonPrimitive) {
        Long l;
        jsonPrimitive.getClass();
        try {
            l = Long.valueOf(m(jsonPrimitive));
        } catch (ch0 unused) {
            l = null;
        }
        if (l != null) {
            long longValue = l.longValue();
            if (-2147483648L <= longValue && longValue <= 2147483647L) {
                return Integer.valueOf((int) longValue);
            }
        }
        return null;
    }

    public static final JsonArray h(JsonElement jsonElement) {
        jsonElement.getClass();
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArray != null) {
            return jsonArray;
        }
        d("JsonArray", jsonElement);
        throw null;
    }

    public static final JsonObject i(JsonElement jsonElement) {
        jsonElement.getClass();
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject != null) {
            return jsonObject;
        }
        d("JsonObject", jsonElement);
        throw null;
    }

    public static final JsonPrimitive j(JsonElement jsonElement) {
        jsonElement.getClass();
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        d("JsonPrimitive", jsonElement);
        throw null;
    }

    public static final long k(JsonPrimitive jsonPrimitive) {
        jsonPrimitive.getClass();
        try {
            return m(jsonPrimitive);
        } catch (ch0 e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    public static final Long l(JsonPrimitive jsonPrimitive) {
        jsonPrimitive.getClass();
        try {
            return Long.valueOf(m(jsonPrimitive));
        } catch (ch0 unused) {
            return null;
        }
    }

    public static final long m(JsonPrimitive jsonPrimitive) {
        jsonPrimitive.getClass();
        String b = jsonPrimitive.b();
        mh mhVar = new mh(b);
        long j = mhVar.j();
        if (mhVar.g() == 10) {
            return j;
        }
        int i = mhVar.b;
        int i2 = i - 1;
        mh.q(mhVar, ev.p("Expected input to contain a single valid number, but got '", (i == b.length() || i2 < 0) ? "EOF" : String.valueOf(b.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
