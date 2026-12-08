package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class cl1 {
    public static final byte[] a;
    public static final hb0 b = kr1.E(new String[0]);
    public static final h31 c;
    public static final TimeZone d;
    public static final z11 e;
    public static final String f;

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0165, code lost:
    
        continue;
     */
    static {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl1.<clinit>():void");
    }

    public static final boolean a(tc0 tc0Var, tc0 tc0Var2) {
        tc0Var.getClass();
        tc0Var2.getClass();
        return ef0.J(tc0Var.d, tc0Var2.d) && tc0Var.e == tc0Var2.e && ef0.J(tc0Var.a, tc0Var2.a);
    }

    public static final int b(long j) {
        if (j < 0) {
            w31.h("timeout".concat(" < 0"));
            return 0;
        }
        if (TimeUnit.MILLISECONDS == null) {
            t0.o("unit == null");
            return 0;
        }
        if (j > 2147483647L) {
            t0.h("timeout".concat(" too large."));
            return 0;
        }
        if (j != 0 || j <= 0) {
            return (int) j;
        }
        t0.h("timeout".concat(" too small."));
        return 0;
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!ef0.J(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(String str, char c2, int i, int i2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, int i, int i2, String str2) {
        str.getClass();
        while (i < i2) {
            if (nb1.t0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String h(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0034, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean i(java.lang.String[] r7, java.lang.String[] r8, java.util.Comparator r9) {
        /*
            r7.getClass()
            int r0 = r7.length
            r1 = 0
            if (r0 != 0) goto L8
            goto L37
        L8:
            if (r8 == 0) goto L37
            int r0 = r8.length
            if (r0 != 0) goto Le
            goto L37
        Le:
            int r0 = r7.length
            r2 = r1
        L10:
            if (r2 >= r0) goto L37
            r3 = r7[r2]
            r4 = r1
        L15:
            int r5 = r8.length
            r6 = 1
            if (r4 >= r5) goto L1b
            r5 = r6
            goto L1c
        L1b:
            r5 = r1
        L1c:
            if (r5 == 0) goto L34
            int r5 = r4 + 1
            r4 = r8[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2b
            int r4 = r9.compare(r3, r4)
            if (r4 != 0) goto L29
            return r6
        L29:
            r4 = r5
            goto L15
        L2b:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            defpackage.w31.k(r7)
            return r1
        L34:
            int r2 = r2 + 1
            goto L10
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl1.i(java.lang.String[], java.lang.String[], java.util.Comparator):boolean");
    }

    public static final long j(g31 g31Var) {
        String b2 = g31Var.u.b("Content-Length");
        if (b2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(b2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = Collections.unmodifiableList(gj.r0(Arrays.copyOf(objArr2, objArr2.length)));
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (ef0.X(charAt, 31) <= 0 || ef0.X(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(String str, int i, int i2) {
        str.getClass();
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(String str, int i, int i2) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char charAt = str.charAt(i3);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int q(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final int r(nd ndVar) {
        ndVar.getClass();
        return (ndVar.readByte() & 255) | ((ndVar.readByte() & 255) << 16) | ((ndVar.readByte() & 255) << 8);
    }

    public static final boolean s(ca1 ca1Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long nanoTime = System.nanoTime();
        long c2 = ca1Var.o().e() ? ca1Var.o().c() - nanoTime : Long.MAX_VALUE;
        ca1Var.o().d(Math.min(c2, timeUnit.toNanos(i)) + nanoTime);
        try {
            bd bdVar = new bd();
            while (ca1Var.s0(8192L, bdVar) != -1) {
                bdVar.skip(bdVar.q);
            }
            if (c2 == Long.MAX_VALUE) {
                ca1Var.o().a();
                return true;
            }
            ca1Var.o().d(nanoTime + c2);
            return true;
        } catch (InterruptedIOException unused) {
            if (c2 == Long.MAX_VALUE) {
                ca1Var.o().a();
                return false;
            }
            ca1Var.o().d(nanoTime + c2);
            return false;
        } catch (Throwable th) {
            if (c2 == Long.MAX_VALUE) {
                ca1Var.o().a();
            } else {
                ca1Var.o().d(nanoTime + c2);
            }
            throw th;
        }
    }

    public static final hb0 t(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eb0 eb0Var = (eb0) it.next();
            xd xdVar = eb0Var.a;
            xd xdVar2 = eb0Var.b;
            String m = xdVar.m();
            String m2 = xdVar2.m();
            arrayList.add(m);
            arrayList.add(nb1.R0(m2).toString());
        }
        return new hb0((String[]) arrayList.toArray(new String[0]));
    }

    public static final String u(tc0 tc0Var, boolean z) {
        tc0Var.getClass();
        int i = tc0Var.e;
        String str = tc0Var.d;
        if (nb1.s0(str, ":", false)) {
            str = "[" + str + ']';
        }
        if (!z) {
            String str2 = tc0Var.a;
            str2.getClass();
            if (i == (str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i;
    }

    public static final List v(List list) {
        list.getClass();
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    public static final int w(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return DescriptorProtos.Edition.EDITION_MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
