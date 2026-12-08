package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class k20 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;

    public k20(String str, float f, float f2, float f3, boolean z) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = z;
    }

    public static k20 a(String str, float f, float f2, float f3) {
        return new k20(str, f, f2, Math.max(f, Math.min(f2, f3)), false);
    }
}
