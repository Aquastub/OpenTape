package defpackage;

import com.owner.tapee.MainActivity;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.spec.IvParameterSpec;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sp {
    public static final io1 c;
    public final StringBuilder a = new StringBuilder();
    public final io1 b = c;

    static {
        io1 io1Var;
        byte[] bArr = MainActivity.U1;
        try {
            dz dzVar = new dz(0);
            dzVar.g = bArr;
            dzVar.b = "Tapee1.0.2.4-194";
            dzVar.d = "AES";
            dzVar.e = "UTF-8";
            dzVar.f = 2;
            dzVar.c = "AES/CBC/PKCS5Padding";
            dzVar.h = SecureRandom.getInstance("SHA1PRNG");
            dzVar.i = new IvParameterSpec((byte[]) dzVar.g);
            io1Var = new io1(dzVar, 27);
        } catch (NoSuchAlgorithmException e) {
            oi1.L("Encryption", "AES non disponibile: gli snippet cifrati non si decifrano", e);
            io1Var = null;
        }
        c = io1Var;
    }

    public final void a(String str) {
        String str2 = null;
        StringBuilder sb = this.a;
        if (str == null) {
            sb.append((String) null);
            return;
        }
        io1 io1Var = this.b;
        io1Var.getClass();
        try {
            str2 = io1Var.u(str);
        } catch (Exception e) {
            oi1.L("Encryption", "decrypt fallita: snippet GLSL cifrato non leggibile", e);
        }
        if (str2 != null) {
            str = str2;
        }
        sb.append(str);
    }

    public final String toString() {
        return this.a.toString();
    }
}
