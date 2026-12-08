package defpackage;

/* loaded from: classes2.dex */
public enum rv0 {
    NATIVE("native"),
    JAVASCRIPT("javascript"),
    NONE("none");

    public final String p;

    rv0(String str) {
        this.p = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.p;
    }
}
