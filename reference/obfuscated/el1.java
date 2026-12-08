package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class el1 implements vi0 {
    public static final el1 a = new el1();
    public static final tx0 b = new tx0("kotlin.uuid.Uuid", sx0.A);

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        String z = zsVar.z();
        z.getClass();
        int length = z.length();
        if (length == 32) {
            long b2 = kb0.b(z, 0, 16);
            long b3 = kb0.b(z, 16, 32);
            if (b2 != 0 || b3 != 0) {
                return new dl1(b2, b3);
            }
        } else {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(z.length() <= 64 ? z : z.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(z.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long b4 = kb0.b(z, 0, 8);
            fu1.e(8, z);
            long b5 = kb0.b(z, 9, 13);
            fu1.e(13, z);
            long b6 = kb0.b(z, 14, 18);
            fu1.e(18, z);
            long b7 = kb0.b(z, 19, 23);
            fu1.e(23, z);
            long j = (b5 << 16) | (b4 << 32) | b6;
            long b8 = kb0.b(z, 24, 36) | (b7 << 48);
            if (j != 0 || b8 != 0) {
                return new dl1(j, b8);
            }
        }
        return dl1.r;
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        dl1 dl1Var = (dl1) obj;
        dl1Var.getClass();
        bzVar.D(dl1Var.toString());
    }
}
