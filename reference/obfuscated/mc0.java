package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mc0 implements Closeable {
    public static final Logger s;
    public final nd p;
    public final lc0 q;
    public final pb0 r;

    static {
        Logger logger = Logger.getLogger(zb0.class.getName());
        logger.getClass();
        s = logger;
    }

    public mc0(d01 d01Var) {
        d01Var.getClass();
        this.p = d01Var;
        lc0 lc0Var = new lc0(d01Var);
        this.q = lc0Var;
        this.r = new pb0(lc0Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.p.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x022e, code lost:
    
        defpackage.b20.l(defpackage.ev.m(r13, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0237, code lost:
    
        return r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(boolean r23, defpackage.ec0 r24) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc0.g(boolean, ec0):boolean");
    }

    public final void i(ec0 ec0Var, int i, int i2, int i3) {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            b20.l("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            b20.l("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.p.readByte();
            byte[] bArr = cl1.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        int E = sc.E(i, i2, i4);
        nd ndVar = this.p;
        ndVar.getClass();
        jc0 jc0Var = ec0Var.q;
        if (i3 != 0 && (i3 & 1) == 0) {
            bd bdVar = new bd();
            long j = E;
            ndVar.V(j);
            ndVar.s0(j, bdVar);
            jc0Var.x.c(new fc0(jc0Var.r + '[' + i3 + "] onData", jc0Var, i3, bdVar, E, z3), 0L);
        } else {
            qc0 i5 = jc0Var.i(i3);
            if (i5 == null) {
                ec0Var.q.q(i3, 2);
                long j2 = E;
                ec0Var.q.m(j2);
                ndVar.skip(j2);
            } else {
                byte[] bArr2 = cl1.a;
                oc0 oc0Var = i5.i;
                long j3 = E;
                oc0Var.getClass();
                long j4 = j3;
                while (true) {
                    qc0 qc0Var = oc0Var.u;
                    if (j4 <= 0) {
                        byte[] bArr3 = cl1.a;
                        qc0Var.b.m(j3);
                        break;
                    }
                    synchronized (qc0Var) {
                        z = oc0Var.q;
                        z2 = oc0Var.s.q + j4 > oc0Var.p;
                    }
                    if (z2) {
                        ndVar.skip(j4);
                        oc0Var.u.e(4);
                        break;
                    }
                    if (z) {
                        ndVar.skip(j4);
                        break;
                    }
                    long s0 = ndVar.s0(j4, oc0Var.r);
                    if (s0 == -1) {
                        throw new EOFException();
                    }
                    j4 -= s0;
                    qc0 qc0Var2 = oc0Var.u;
                    synchronized (qc0Var2) {
                        try {
                            if (oc0Var.t) {
                                bd bdVar2 = oc0Var.r;
                                bdVar2.skip(bdVar2.q);
                            } else {
                                bd bdVar3 = oc0Var.s;
                                boolean z4 = bdVar3.q == 0;
                                bdVar3.L(oc0Var.r);
                                if (z4) {
                                    qc0Var2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z3) {
                    i5.i(cl1.b, true);
                }
            }
        }
        this.p.skip(i4);
    }

    public final List j(int i, int i2, int i3, int i4) {
        lc0 lc0Var = this.q;
        lc0Var.t = i;
        lc0Var.q = i;
        lc0Var.u = i2;
        lc0Var.r = i3;
        lc0Var.s = i4;
        pb0 pb0Var = this.r;
        d01 d01Var = pb0Var.c;
        ArrayList arrayList = pb0Var.b;
        while (!d01Var.g()) {
            byte readByte = d01Var.readByte();
            byte[] bArr = cl1.a;
            int i5 = readByte & 255;
            if (i5 == 128) {
                b20.l("index == 0");
                return null;
            }
            if ((readByte & 128) == 128) {
                int e = pb0Var.e(i5, 127);
                int i6 = e - 1;
                if (i6 >= 0) {
                    eb0[] eb0VarArr = rb0.a;
                    if (i6 <= eb0VarArr.length - 1) {
                        arrayList.add(eb0VarArr[i6]);
                    }
                }
                int length = pb0Var.e + 1 + (i6 - rb0.a.length);
                if (length >= 0) {
                    eb0[] eb0VarArr2 = pb0Var.d;
                    if (length < eb0VarArr2.length) {
                        eb0 eb0Var = eb0VarArr2[length];
                        eb0Var.getClass();
                        arrayList.add(eb0Var);
                    }
                }
                b20.l(ev.m(e, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                eb0[] eb0VarArr3 = rb0.a;
                xd d = pb0Var.d();
                rb0.a(d);
                pb0Var.c(new eb0(d, pb0Var.d()));
            } else if ((readByte & 64) == 64) {
                pb0Var.c(new eb0(pb0Var.b(pb0Var.e(i5, 63) - 1), pb0Var.d()));
            } else if ((readByte & 32) == 32) {
                int e2 = pb0Var.e(i5, 31);
                pb0Var.a = e2;
                if (e2 < 0 || e2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + pb0Var.a);
                }
                int i7 = pb0Var.g;
                if (e2 < i7) {
                    if (e2 == 0) {
                        na.f0(r6, null, 0, pb0Var.d.length);
                        pb0Var.e = pb0Var.d.length - 1;
                        pb0Var.f = 0;
                        pb0Var.g = 0;
                    } else {
                        pb0Var.a(i7 - e2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                eb0[] eb0VarArr4 = rb0.a;
                xd d2 = pb0Var.d();
                rb0.a(d2);
                arrayList.add(new eb0(d2, pb0Var.d()));
            } else {
                arrayList.add(new eb0(pb0Var.b(pb0Var.e(i5, 15) - 1), pb0Var.d()));
            }
        }
        List Z0 = fj.Z0(arrayList);
        arrayList.clear();
        return Z0;
    }

    public final void k(ec0 ec0Var, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            b20.l("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        int i5 = 1;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte readByte = this.p.readByte();
            byte[] bArr = cl1.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            nd ndVar = this.p;
            ndVar.readInt();
            ndVar.readByte();
            byte[] bArr2 = cl1.a;
            i -= 5;
        }
        List j = j(sc.E(i, i2, i4), i4, i2, i3);
        jc0 jc0Var = ec0Var.q;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            jc0Var.x.c(new gc0(jc0Var.r + '[' + i3 + "] onHeaders", jc0Var, i3, j, z2), 0L);
            return;
        }
        synchronized (jc0Var) {
            qc0 i6 = jc0Var.i(i3);
            if (i6 != null) {
                i6.i(cl1.t(j), z2);
                return;
            }
            if (jc0Var.u) {
                return;
            }
            if (i3 <= jc0Var.s) {
                return;
            }
            if (i3 % 2 == jc0Var.t % 2) {
                return;
            }
            qc0 qc0Var = new qc0(i3, jc0Var, false, z2, cl1.t(j));
            jc0Var.s = i3;
            jc0Var.q.put(Integer.valueOf(i3), qc0Var);
            jc0Var.v.e().c(new cc0(jc0Var, jc0Var.r + '[' + i3 + "] onStream", i5, qc0Var), 0L);
        }
    }

    public final void m(ec0 ec0Var, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            b20.l("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.p.readByte();
            byte[] bArr = cl1.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        int readInt = this.p.readInt() & DescriptorProtos.Edition.EDITION_MAX_VALUE;
        List j = j(sc.E(i - 4, i2, i4), i4, i2, i3);
        jc0 jc0Var = ec0Var.q;
        synchronized (jc0Var) {
            if (jc0Var.N.contains(Integer.valueOf(readInt))) {
                jc0Var.q(readInt, 2);
                return;
            }
            jc0Var.N.add(Integer.valueOf(readInt));
            jc0Var.x.c(new gc0(jc0Var.r + '[' + readInt + "] onRequest", jc0Var, readInt, j), 0L);
        }
    }
}
