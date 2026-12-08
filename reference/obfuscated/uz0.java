package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class uz0 {
    public static final tz0 p = new tz0();
    public static final i0 q;

    static {
        Integer num = wf0.a;
        q = (num == null || num.intValue() >= 34) ? new ow0() : new w00();
    }

    public abstract int a(int i);

    public abstract int b();

    public abstract int c(int i);

    public int d(int i, int i2) {
        int b;
        int i3;
        int i4;
        if (i2 <= i) {
            t0.h(vs.y(Integer.valueOf(i), Integer.valueOf(i2)));
            return 0;
        }
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i4 = a(31 - Integer.numberOfLeadingZeros(i5));
            } else {
                do {
                    b = b() >>> 1;
                    i3 = b % i5;
                } while ((i5 - 1) + (b - i3) < 0);
                i4 = i3;
            }
            return i + i4;
        }
        while (true) {
            int b2 = b();
            if (i <= b2 && b2 < i2) {
                return b2;
            }
        }
    }

    public abstract long e();

    public long f(long j, long j2) {
        long e;
        long j3;
        long j4;
        int b;
        if (j2 <= j) {
            t0.h(vs.y(Long.valueOf(j), Long.valueOf(j2)));
            return 0L;
        }
        long j5 = j2 - j;
        if (j5 > 0) {
            if (((-j5) & j5) == j5) {
                int i = (int) j5;
                int i2 = (int) (j5 >>> 32);
                if (i != 0) {
                    b = a(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    b = b();
                } else {
                    j4 = (a(31 - Integer.numberOfLeadingZeros(i2)) << 32) + (b() & 4294967295L);
                }
                j4 = b & 4294967295L;
            } else {
                do {
                    e = e() >>> 1;
                    j3 = e % j5;
                } while ((j5 - 1) + (e - j3) < 0);
                j4 = j3;
            }
            return j + j4;
        }
        while (true) {
            long e2 = e();
            if (j <= e2 && e2 < j2) {
                return e2;
            }
        }
    }
}
