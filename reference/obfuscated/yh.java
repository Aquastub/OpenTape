package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public enum yh implements xe1 {
    NANOS("Nanos"),
    /* JADX INFO: Fake field, exist only in values array */
    MICROS("Micros"),
    /* JADX INFO: Fake field, exist only in values array */
    MINUTES("Millis"),
    SECONDS("Seconds"),
    /* JADX INFO: Fake field, exist only in values array */
    MINUTES("Minutes"),
    /* JADX INFO: Fake field, exist only in values array */
    HOURS("Hours"),
    /* JADX INFO: Fake field, exist only in values array */
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    /* JADX INFO: Fake field, exist only in values array */
    DECADES("Decades"),
    /* JADX INFO: Fake field, exist only in values array */
    CENTURIES("Centuries"),
    /* JADX INFO: Fake field, exist only in values array */
    MILLENNIA("Millennia"),
    /* JADX INFO: Fake field, exist only in values array */
    ERAS("Eras"),
    FOREVER("Forever");

    public final String p;

    static {
        bx.i(1L);
        bx.i(1000L);
        bx.i(1000000L);
        bx.e(0, 1L);
        bx.e(0, 60L);
        bx.e(0, 3600L);
        bx.e(0, 43200L);
        bx.e(0, 86400L);
        bx.e(0, 604800L);
        bx.e(0, 2629746L);
        bx.e(0, 31556952L);
        bx.e(0, 315569520L);
        bx.e(0, 3155695200L);
        bx.e(0, 31556952000L);
        bx.e(0, 31556952000000000L);
        bx.j(Long.MAX_VALUE, 999999999L);
    }

    yh(String str) {
        this.p = str;
    }

    @Override // defpackage.xe1
    public final se1 d(se1 se1Var, long j) {
        return se1Var.s(j, this);
    }

    @Override // defpackage.xe1
    public final long e(se1 se1Var, se1 se1Var2) {
        return se1Var.j(se1Var2, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.p;
    }
}
