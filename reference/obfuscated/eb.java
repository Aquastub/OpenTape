package defpackage;

/** Shared Kotlin function adapter with SDK-specific branches removed. */
public final class eb implements s80 {
    public final int p;
    public eb(int i) { this.p = i; }
    @Override public Object invoke(Object obj, Object obj2) {
        switch (p) {
            case 2: {
                String s = (String) obj; ho e = (ho) obj2;
                if (s.length() == 0) return e.toString();
                return s + ", " + e;
            }
            case 3: {
                jo context = (jo) obj; ho element = (ho) obj2;
                jo remaining = context.minusKey(element.getKey());
                if (remaining == vy.p) return element;
                wa key = wa.r; lo interceptor = (lo) remaining.get(key);
                if (interceptor == null) return new uj(element, remaining);
                jo tail = remaining.minusKey(key);
                if (tail == vy.p) return new uj(interceptor, element);
                return new uj(interceptor, new uj(element, tail));
            }
            case 4: return obj;
            case 5: case 6: return ((jo) obj).plus((ho) obj2);
            case 9: return Boolean.valueOf(ef0.J(obj, obj2));
            case 12: return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 13: return obj;
            case 14: if (obj != null) te0.y(); return null;
            case 15: return (kf1) obj;
            default: return null;
        }
    }
}
