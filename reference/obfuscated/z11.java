package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class z11 implements Serializable {
    public final Pattern p;

    public z11(String str) {
        Pattern compile = Pattern.compile(str);
        compile.getClass();
        this.p = compile;
    }

    public final boolean a(CharSequence charSequence) {
        charSequence.getClass();
        return this.p.matcher(charSequence).matches();
    }

    public final String b(String str) {
        String replaceAll = this.p.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    public final String toString() {
        String pattern = this.p.toString();
        pattern.getClass();
        return pattern;
    }
}
