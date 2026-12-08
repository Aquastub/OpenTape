package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xj0 extends nj0 {
    public final boolean b;
    public t9 c;
    public final u70 d;
    public int e;
    public boolean f;
    public boolean g;
    public final ArrayList h;
    public mj0 i;
    public final cb1 j;

    public xj0(uj0 uj0Var) {
        this.a = new io1(12);
        this.b = true;
        this.c = new t9(4);
        this.d = new u70(uj0Var);
        this.h = new ArrayList();
        mj0 mj0Var = mj0.q;
        this.i = mj0Var;
        this.j = us1.a(mj0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0237, code lost:
    
        r6[r7] = (r38 & (~(255 << r8))) | ((r14 & 127) << r8);
        r6[r11] = (r6[r11] & (~(255 << r12))) | (128 << r12);
        r26[r21] = r26[r10];
        r26[r10] = null;
        r9[r21] = r9[r10];
        r9[r10] = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0283, code lost:
    
        r6[r6.length - 1] = r6[r20];
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0260, code lost:
    
        r6[r7] = ((r14 & 127) << r8) | (r38 & (~(255 << r8)));
        r7 = r26[r21];
        r26[r21] = r26[r10];
        r26[r10] = r7;
        r7 = r9[r21];
        r9[r21] = r9[r10];
        r9[r10] = r7;
        r10 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ea, code lost:
    
        r14 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01d9, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x028b, code lost:
    
        r5 = r4.d;
        r6 = defpackage.n51.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0291, code lost:
    
        if (r5 != 7) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0293, code lost:
    
        r12 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0299, code lost:
    
        r4.f = r12 - r4.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x032c, code lost:
    
        r6 = r4.b(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0330, code lost:
    
        r4.e++;
        r5 = r4.f;
        r7 = r4.a;
        r8 = r6 >> 3;
        r9 = r7[r8];
        r11 = (r6 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0348, code lost:
    
        if (((r9 >> r11) & 255) != r36) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x034a, code lost:
    
        r12 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x034f, code lost:
    
        r4.f = r5 - r12;
        r5 = r4.d;
        r9 = (r9 & (~(255 << r11))) | (r28 << r11);
        r7[r8] = r9;
        r7[(((r6 - 7) & r5) + (r5 & 7)) >> 3] = r9;
        r5 = ~r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x034d, code lost:
    
        r12 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0295, code lost:
    
        r12 = r5 - (r5 / 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02a0, code lost:
    
        r36 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02a6, code lost:
    
        r5 = r4.d;
        r6 = defpackage.n51.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02aa, code lost:
    
        if (r5 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02ac, code lost:
    
        r12 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02b2, code lost:
    
        r6 = r4.a;
        r7 = r4.b;
        r8 = r4.c;
        r4.d(r12);
        r9 = r4.a;
        r10 = r4.b;
        r11 = r4.c;
        r12 = r4.d;
        r14 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02c5, code lost:
    
        if (r14 >= r5) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02d5, code lost:
    
        if (((r6[r14 >> 3] >> ((r14 & 7) << 3)) & 255) >= 128) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02d7, code lost:
    
        r15 = r7[r14];
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02d9, code lost:
    
        if (r15 == null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02db, code lost:
    
        r21 = r15.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02e2, code lost:
    
        r21 = r21 * r27;
        r21 = r21 ^ (r21 << 16);
        r22 = r5;
        r5 = r4.b(r21 >>> 7);
        r5 = r21 & 127;
        r21 = r6;
        r30 = r5 >> 3;
        r31 = (r5 & 7) << 3;
        r5 = (r9[r30] & (~(255 << r31))) | (r5 << r31);
        r9[r30] = r5;
        r9[(((r5 - 7) & r12) + (r12 & 7)) >> 3] = r5;
        r10[r5] = r15;
        r11[r5] = r8[r14];
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0325, code lost:
    
        r14 = r14 + 1;
        r6 = r21;
        r5 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02e0, code lost:
    
        r21 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0321, code lost:
    
        r22 = r5;
        r21 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02ae, code lost:
    
        r12 = (r5 * 2) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02a3, code lost:
    
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0158, code lost:
    
        r28 = r8;
        r36 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012c, code lost:
    
        r27 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0138, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013a, code lost:
    
        r6 = r4.b(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0142, code lost:
    
        if (r4.f != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0156, code lost:
    
        if (((r4.a[r6 >> 3] >> ((r6 & 7) << 3)) & 255) != 254) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015e, code lost:
    
        r6 = r4.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0160, code lost:
    
        if (r6 <= 8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0162, code lost:
    
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017d, code lost:
    
        if (java.lang.Long.compare((r4.e * 32) ^ Long.MIN_VALUE, (r6 * 25) ^ Long.MIN_VALUE) > 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017f, code lost:
    
        r6 = r4.a;
        r7 = r4.d;
        r8 = r4.b;
        r9 = r4.c;
        r10 = (r7 + 7) >> 3;
        r12 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018d, code lost:
    
        if (r12 >= r10) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018f, code lost:
    
        r14 = r6[r12] & (-9187201950435737472L);
        r26 = r12;
        r6[r26] = ((~r14) + (r14 >>> 7)) & (-72340172838076674L);
        r12 = r26 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a8, code lost:
    
        r36 = 128;
        r6.getClass();
        r10 = r6.length;
        r11 = r10 - 1;
        r10 = r10 - r5;
        r6[r10] = (r6[r10] & 72057594037927935L) | (-72057594037927936L);
        r6[r11] = r6[r20];
        r10 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c8, code lost:
    
        if (r10 == r7) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ca, code lost:
    
        r11 = r10 >> 3;
        r12 = (r10 & 7) << 3;
        r14 = (r6[r11] >> r12) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d7, code lost:
    
        if (r14 != 128) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01de, code lost:
    
        if (r14 == 254) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01e1, code lost:
    
        r14 = r8[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e3, code lost:
    
        if (r14 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01e5, code lost:
    
        r14 = r14.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ec, code lost:
    
        r14 = r14 * r27;
        r15 = (r14 ^ (r14 << 16)) >>> 7;
        r21 = r4.b(r15);
        r15 = r15 & r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0203, code lost:
    
        if ((((r21 - r15) & r7) / 8) != (((r10 - r15) & r7) / 8)) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0205, code lost:
    
        r5 = r7;
        r26 = r8;
        r6[r11] = (r6[r11] & (~(255 << r12))) | ((r14 & 127) << r12);
        r6[r6.length - 1] = r6[r20];
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x021d, code lost:
    
        r10 = r10 + 1;
        r7 = r5;
        r8 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0224, code lost:
    
        r5 = r7;
        r26 = r8;
        r7 = r21 >> 3;
        r38 = r6[r7];
        r8 = (r21 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0235, code lost:
    
        if (((r38 >> r8) & 255) != 128) goto L70;
     */
    @Override // defpackage.nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.tj0 r43) {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj0.a(tj0):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        r10 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.tj0 r19) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj0.b(tj0):void");
    }

    public final mj0 c(tj0 tj0Var) {
        t9 t9Var = this.c;
        t9Var.getClass();
        tj0Var.getClass();
        y00 y00Var = (y00) ((tr0) t9Var.a).c(tj0Var);
        y00 y00Var2 = y00Var != null ? y00Var.s : null;
        mj0 mj0Var = y00Var2 != null ? y00Var2.q.a : null;
        ArrayList arrayList = this.h;
        mj0 mj0Var2 = arrayList.isEmpty() ? null : (mj0) fo.g(1, arrayList);
        mj0 mj0Var3 = this.i;
        if (mj0Var == null || mj0Var.compareTo(mj0Var3) >= 0) {
            mj0Var = mj0Var3;
        }
        return (mj0Var2 == null || mj0Var2.compareTo(mj0Var) >= 0) ? mj0Var : mj0Var2;
    }

    public final void d(String str) {
        if (this.b) {
            y9.M().g.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            w31.h(ev.p("Method ", str, " must be called on the main thread"));
        }
    }

    public final void e(lj0 lj0Var) {
        lj0Var.getClass();
        d("handleLifecycleEvent");
        f(lj0Var.d());
    }

    public final void f(mj0 mj0Var) {
        if (this.i == mj0Var) {
            return;
        }
        uj0 uj0Var = (uj0) ((WeakReference) this.d.q).get();
        mj0 mj0Var2 = this.i;
        mj0 mj0Var3 = mj0.q;
        mj0 mj0Var4 = mj0.p;
        if (mj0Var2 == mj0Var3 && mj0Var == mj0Var4) {
            throw new IllegalStateException(("State must be at least '" + mj0.r + "' to be moved to '" + mj0Var + "' in component " + uj0Var).toString());
        }
        if (mj0Var2 == mj0Var4 && mj0Var2 != mj0Var) {
            throw new IllegalStateException(("State is '" + mj0Var4 + "' and cannot be moved to `" + mj0Var + "` in component " + uj0Var).toString());
        }
        this.i = mj0Var;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        g();
        this.f = false;
        if (this.i == mj0Var4) {
            this.c = new t9(4);
        }
    }

    public final void g() {
        Object obj = ((WeakReference) this.d.q).get();
        if (obj == null) {
            t0.o("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final uj0 uj0Var = (uj0) obj;
        while (true) {
            t9 t9Var = this.c;
            final int i = 0;
            if (((tr0) t9Var.a).e == 0) {
                break;
            }
            y00 y00Var = (y00) t9Var.b;
            if (y00Var == null) {
                w31.k("Collection is empty.");
                return;
            }
            mj0 mj0Var = y00Var.q.a;
            y00 y00Var2 = (y00) t9Var.c;
            if (y00Var2 == null) {
                w31.k("Collection is empty.");
                return;
            }
            mj0 mj0Var2 = y00Var2.q.a;
            if (mj0Var == mj0Var2 && this.i == mj0Var2) {
                break;
            }
            this.g = false;
            mj0 mj0Var3 = this.i;
            if (y00Var == null) {
                w31.k("Collection is empty.");
                return;
            }
            if (mj0Var3.compareTo(mj0Var) < 0) {
                t9 t9Var2 = this.c;
                o80 o80Var = new o80(this) { // from class: vj0
                    public final /* synthetic */ xj0 q;

                    {
                        this.q = this;
                    }

                    @Override // defpackage.o80
                    public final Object invoke(Object obj2) {
                        int i2 = i;
                        ak1 ak1Var = ak1.a;
                        uj0 uj0Var2 = uj0Var;
                        xj0 xj0Var = this.q;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (i2) {
                            case 0:
                                entry.getClass();
                                tj0 tj0Var = (tj0) entry.getKey();
                                wj0 wj0Var = (wj0) entry.getValue();
                                while (true) {
                                    mj0 mj0Var4 = wj0Var.a;
                                    mj0 mj0Var5 = xj0Var.i;
                                    ArrayList arrayList = xj0Var.h;
                                    if (mj0Var4.compareTo(mj0Var5) > 0 && !xj0Var.g) {
                                        t9 t9Var3 = xj0Var.c;
                                        t9Var3.getClass();
                                        tj0Var.getClass();
                                        if (!((tr0) t9Var3.a).a(tj0Var)) {
                                            break;
                                        } else {
                                            jj0 jj0Var = lj0.Companion;
                                            mj0 mj0Var6 = wj0Var.a;
                                            jj0Var.getClass();
                                            lj0 a = jj0.a(mj0Var6);
                                            if (a == null) {
                                                te0.A(wj0Var.a, "no event down from ");
                                                break;
                                            } else {
                                                arrayList.add(a.d());
                                                wj0Var.a(uj0Var2, a);
                                                lj.B0(arrayList);
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                entry.getClass();
                                tj0 tj0Var2 = (tj0) entry.getKey();
                                wj0 wj0Var2 = (wj0) entry.getValue();
                                while (true) {
                                    mj0 mj0Var7 = wj0Var2.a;
                                    mj0 mj0Var8 = xj0Var.i;
                                    ArrayList arrayList2 = xj0Var.h;
                                    if (mj0Var7.compareTo(mj0Var8) < 0 && !xj0Var.g) {
                                        t9 t9Var4 = xj0Var.c;
                                        t9Var4.getClass();
                                        tj0Var2.getClass();
                                        if (!((tr0) t9Var4.a).a(tj0Var2)) {
                                            break;
                                        } else {
                                            arrayList2.add(wj0Var2.a);
                                            jj0 jj0Var2 = lj0.Companion;
                                            mj0 mj0Var9 = wj0Var2.a;
                                            jj0Var2.getClass();
                                            mj0Var9.getClass();
                                            int ordinal = mj0Var9.ordinal();
                                            lj0 lj0Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : lj0.ON_RESUME : lj0.ON_START : lj0.ON_CREATE;
                                            if (lj0Var == null) {
                                                te0.A(wj0Var2.a, "no event up from ");
                                                break;
                                            } else {
                                                wj0Var2.a(uj0Var2, lj0Var);
                                                lj.B0(arrayList2);
                                            }
                                        }
                                    }
                                }
                                break;
                        }
                        return null;
                    }
                };
                t9Var2.getClass();
                for (y00 y00Var3 = (y00) t9Var2.c; y00Var3 != null; y00Var3 = y00Var3.s) {
                    if (!y00Var3.t) {
                        o80Var.invoke(y00Var3);
                    }
                }
            }
            y00 y00Var4 = (y00) this.c.c;
            if (!this.g && y00Var4 != null && this.i.compareTo(y00Var4.q.a) > 0) {
                t9 t9Var3 = this.c;
                final int i2 = 1;
                o80 o80Var2 = new o80(this) { // from class: vj0
                    public final /* synthetic */ xj0 q;

                    {
                        this.q = this;
                    }

                    @Override // defpackage.o80
                    public final Object invoke(Object obj2) {
                        int i22 = i2;
                        ak1 ak1Var = ak1.a;
                        uj0 uj0Var2 = uj0Var;
                        xj0 xj0Var = this.q;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (i22) {
                            case 0:
                                entry.getClass();
                                tj0 tj0Var = (tj0) entry.getKey();
                                wj0 wj0Var = (wj0) entry.getValue();
                                while (true) {
                                    mj0 mj0Var4 = wj0Var.a;
                                    mj0 mj0Var5 = xj0Var.i;
                                    ArrayList arrayList = xj0Var.h;
                                    if (mj0Var4.compareTo(mj0Var5) > 0 && !xj0Var.g) {
                                        t9 t9Var32 = xj0Var.c;
                                        t9Var32.getClass();
                                        tj0Var.getClass();
                                        if (!((tr0) t9Var32.a).a(tj0Var)) {
                                            break;
                                        } else {
                                            jj0 jj0Var = lj0.Companion;
                                            mj0 mj0Var6 = wj0Var.a;
                                            jj0Var.getClass();
                                            lj0 a = jj0.a(mj0Var6);
                                            if (a == null) {
                                                te0.A(wj0Var.a, "no event down from ");
                                                break;
                                            } else {
                                                arrayList.add(a.d());
                                                wj0Var.a(uj0Var2, a);
                                                lj.B0(arrayList);
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                entry.getClass();
                                tj0 tj0Var2 = (tj0) entry.getKey();
                                wj0 wj0Var2 = (wj0) entry.getValue();
                                while (true) {
                                    mj0 mj0Var7 = wj0Var2.a;
                                    mj0 mj0Var8 = xj0Var.i;
                                    ArrayList arrayList2 = xj0Var.h;
                                    if (mj0Var7.compareTo(mj0Var8) < 0 && !xj0Var.g) {
                                        t9 t9Var4 = xj0Var.c;
                                        t9Var4.getClass();
                                        tj0Var2.getClass();
                                        if (!((tr0) t9Var4.a).a(tj0Var2)) {
                                            break;
                                        } else {
                                            arrayList2.add(wj0Var2.a);
                                            jj0 jj0Var2 = lj0.Companion;
                                            mj0 mj0Var9 = wj0Var2.a;
                                            jj0Var2.getClass();
                                            mj0Var9.getClass();
                                            int ordinal = mj0Var9.ordinal();
                                            lj0 lj0Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : lj0.ON_RESUME : lj0.ON_START : lj0.ON_CREATE;
                                            if (lj0Var == null) {
                                                te0.A(wj0Var2.a, "no event up from ");
                                                break;
                                            } else {
                                                wj0Var2.a(uj0Var2, lj0Var);
                                                lj.B0(arrayList2);
                                            }
                                        }
                                    }
                                }
                                break;
                        }
                        return null;
                    }
                };
                t9Var3.getClass();
                for (y00 y00Var5 = (y00) t9Var3.b; y00Var5 != null; y00Var5 = y00Var5.r) {
                    if (!y00Var5.t) {
                        o80Var2.invoke(y00Var5);
                    }
                }
            }
        }
        this.g = false;
        this.j.h(this.i);
    }
}
