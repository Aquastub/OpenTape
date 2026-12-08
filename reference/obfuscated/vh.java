package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public enum vh implements ve1 {
    NANO_OF_SECOND("NanoOfSecond", gl1.c(0, 999999999)),
    NANO_OF_DAY("NanoOfDay", gl1.c(0, 86399999999999L)),
    MICRO_OF_SECOND("MicroOfSecond", gl1.c(0, 999999)),
    MICRO_OF_DAY("MicroOfDay", gl1.c(0, 86399999999L)),
    MILLI_OF_SECOND("MilliOfSecond", gl1.c(0, 999)),
    MILLI_OF_DAY("MilliOfDay", gl1.c(0, 86399999)),
    SECOND_OF_MINUTE("SecondOfMinute", gl1.c(0, 59)),
    SECOND_OF_DAY("SecondOfDay", gl1.c(0, 86399)),
    MINUTE_OF_HOUR("MinuteOfHour", gl1.c(0, 59)),
    MINUTE_OF_DAY("MinuteOfDay", gl1.c(0, 1439)),
    HOUR_OF_AMPM("HourOfAmPm", gl1.c(0, 11)),
    CLOCK_HOUR_OF_AMPM("ClockHourOfAmPm", gl1.c(1, 12)),
    HOUR_OF_DAY("HourOfDay", gl1.c(0, 23)),
    CLOCK_HOUR_OF_DAY("ClockHourOfDay", gl1.c(1, 24)),
    AMPM_OF_DAY("AmPmOfDay", gl1.c(0, 1)),
    DAY_OF_WEEK("DayOfWeek", gl1.c(1, 7)),
    ALIGNED_DAY_OF_WEEK_IN_MONTH("AlignedDayOfWeekInMonth", gl1.c(1, 7)),
    ALIGNED_DAY_OF_WEEK_IN_YEAR("AlignedDayOfWeekInYear", gl1.c(1, 7)),
    DAY_OF_MONTH("DayOfMonth", gl1.d(28, 31)),
    DAY_OF_YEAR("DayOfYear", gl1.d(365, 366)),
    EPOCH_DAY("EpochDay", gl1.c(-365243219162L, 365241780471L)),
    ALIGNED_WEEK_OF_MONTH("AlignedWeekOfMonth", gl1.d(4, 5)),
    ALIGNED_WEEK_OF_YEAR("AlignedWeekOfYear", gl1.c(1, 53)),
    MONTH_OF_YEAR("MonthOfYear", gl1.c(1, 12)),
    PROLEPTIC_MONTH("ProlepticMonth", gl1.c(-11999999988L, 11999999999L)),
    YEAR_OF_ERA("YearOfEra", gl1.d(999999999, 1000000000)),
    YEAR("Year", gl1.c(-999999999, 999999999)),
    ERA("Era", gl1.c(0, 1)),
    INSTANT_SECONDS("InstantSeconds", gl1.c(Long.MIN_VALUE, Long.MAX_VALUE)),
    OFFSET_SECONDS("OffsetSeconds", gl1.c(-64800, 64800));

    public final String p;
    public final gl1 q;

    static {
        yh yhVar = yh.NANOS;
    }

    vh(String str, gl1 gl1Var) {
        this.p = str;
        this.q = gl1Var;
    }

    @Override // defpackage.ve1
    public final boolean d(te1 te1Var) {
        return te1Var.m(this);
    }

    @Override // defpackage.ve1
    public final gl1 e(te1 te1Var) {
        return te1Var.o(this);
    }

    @Override // defpackage.ve1
    public final se1 g(se1 se1Var, long j) {
        return se1Var.n(j, this);
    }

    @Override // defpackage.ve1
    public final long h(te1 te1Var) {
        return te1Var.i(this);
    }

    @Override // defpackage.ve1
    public final te1 i(HashMap hashMap, z21 z21Var) {
        return null;
    }

    @Override // defpackage.ve1
    public final boolean isDateBased() {
        return ordinal() >= DAY_OF_WEEK.ordinal() && ordinal() <= ERA.ordinal();
    }

    public final void j(long j) {
        this.q.b(j, this);
    }

    public final boolean k() {
        return ordinal() < DAY_OF_WEEK.ordinal();
    }

    @Override // defpackage.ve1
    public final gl1 range() {
        return this.q;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.p;
    }
}
