package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class vr extends vs implements Cloneable {
    public tl0 A;
    public hw0 B;
    public final HashMap w = new HashMap();
    public ai x;
    public js1 y;
    public wh z;

    public final void A0(z21 z21Var) {
        vh vhVar = vh.CLOCK_HOUR_OF_DAY;
        HashMap hashMap = this.w;
        boolean containsKey = hashMap.containsKey(vhVar);
        z21 z21Var2 = z21.q;
        z21 z21Var3 = z21.r;
        if (containsKey) {
            long longValue = ((Long) hashMap.remove(vhVar)).longValue();
            if (z21Var != z21Var3 && (z21Var != z21Var2 || longValue != 0)) {
                vhVar.j(longValue);
            }
            vh vhVar2 = vh.HOUR_OF_DAY;
            if (longValue == 24) {
                longValue = 0;
            }
            u0(longValue, vhVar2);
        }
        vh vhVar3 = vh.CLOCK_HOUR_OF_AMPM;
        if (hashMap.containsKey(vhVar3)) {
            long longValue2 = ((Long) hashMap.remove(vhVar3)).longValue();
            if (z21Var != z21Var3 && (z21Var != z21Var2 || longValue2 != 0)) {
                vhVar3.j(longValue2);
            }
            u0(longValue2 != 12 ? longValue2 : 0L, vh.HOUR_OF_AMPM);
        }
        if (z21Var != z21Var3) {
            vh vhVar4 = vh.AMPM_OF_DAY;
            if (hashMap.containsKey(vhVar4)) {
                vhVar4.j(((Long) hashMap.get(vhVar4)).longValue());
            }
            vh vhVar5 = vh.HOUR_OF_AMPM;
            if (hashMap.containsKey(vhVar5)) {
                vhVar5.j(((Long) hashMap.get(vhVar5)).longValue());
            }
        }
        vh vhVar6 = vh.AMPM_OF_DAY;
        if (hashMap.containsKey(vhVar6)) {
            vh vhVar7 = vh.HOUR_OF_AMPM;
            if (hashMap.containsKey(vhVar7)) {
                u0((((Long) hashMap.remove(vhVar6)).longValue() * 12) + ((Long) hashMap.remove(vhVar7)).longValue(), vh.HOUR_OF_DAY);
            }
        }
        vh vhVar8 = vh.NANO_OF_DAY;
        if (hashMap.containsKey(vhVar8)) {
            long longValue3 = ((Long) hashMap.remove(vhVar8)).longValue();
            if (z21Var != z21Var3) {
                vhVar8.j(longValue3);
            }
            u0(longValue3 / 1000000000, vh.SECOND_OF_DAY);
            u0(longValue3 % 1000000000, vh.NANO_OF_SECOND);
        }
        vh vhVar9 = vh.MICRO_OF_DAY;
        if (hashMap.containsKey(vhVar9)) {
            long longValue4 = ((Long) hashMap.remove(vhVar9)).longValue();
            if (z21Var != z21Var3) {
                vhVar9.j(longValue4);
            }
            u0(longValue4 / 1000000, vh.SECOND_OF_DAY);
            u0(longValue4 % 1000000, vh.MICRO_OF_SECOND);
        }
        vh vhVar10 = vh.MILLI_OF_DAY;
        if (hashMap.containsKey(vhVar10)) {
            long longValue5 = ((Long) hashMap.remove(vhVar10)).longValue();
            if (z21Var != z21Var3) {
                vhVar10.j(longValue5);
            }
            u0(longValue5 / 1000, vh.SECOND_OF_DAY);
            u0(longValue5 % 1000, vh.MILLI_OF_SECOND);
        }
        vh vhVar11 = vh.SECOND_OF_DAY;
        if (hashMap.containsKey(vhVar11)) {
            long longValue6 = ((Long) hashMap.remove(vhVar11)).longValue();
            if (z21Var != z21Var3) {
                vhVar11.j(longValue6);
            }
            u0(longValue6 / 3600, vh.HOUR_OF_DAY);
            u0((longValue6 / 60) % 60, vh.MINUTE_OF_HOUR);
            u0(longValue6 % 60, vh.SECOND_OF_MINUTE);
        }
        vh vhVar12 = vh.MINUTE_OF_DAY;
        if (hashMap.containsKey(vhVar12)) {
            long longValue7 = ((Long) hashMap.remove(vhVar12)).longValue();
            if (z21Var != z21Var3) {
                vhVar12.j(longValue7);
            }
            u0(longValue7 / 60, vh.HOUR_OF_DAY);
            u0(longValue7 % 60, vh.MINUTE_OF_HOUR);
        }
        if (z21Var != z21Var3) {
            vh vhVar13 = vh.MILLI_OF_SECOND;
            if (hashMap.containsKey(vhVar13)) {
                vhVar13.j(((Long) hashMap.get(vhVar13)).longValue());
            }
            vh vhVar14 = vh.MICRO_OF_SECOND;
            if (hashMap.containsKey(vhVar14)) {
                vhVar14.j(((Long) hashMap.get(vhVar14)).longValue());
            }
        }
        vh vhVar15 = vh.MILLI_OF_SECOND;
        if (hashMap.containsKey(vhVar15)) {
            vh vhVar16 = vh.MICRO_OF_SECOND;
            if (hashMap.containsKey(vhVar16)) {
                u0((((Long) hashMap.get(vhVar16)).longValue() % 1000) + (((Long) hashMap.remove(vhVar15)).longValue() * 1000), vhVar16);
            }
        }
        vh vhVar17 = vh.MICRO_OF_SECOND;
        if (hashMap.containsKey(vhVar17)) {
            vh vhVar18 = vh.NANO_OF_SECOND;
            if (hashMap.containsKey(vhVar18)) {
                u0(((Long) hashMap.get(vhVar18)).longValue() / 1000, vhVar17);
                hashMap.remove(vhVar17);
            }
        }
        if (hashMap.containsKey(vhVar15)) {
            vh vhVar19 = vh.NANO_OF_SECOND;
            if (hashMap.containsKey(vhVar19)) {
                u0(((Long) hashMap.get(vhVar19)).longValue() / 1000000, vhVar15);
                hashMap.remove(vhVar15);
            }
        }
        if (hashMap.containsKey(vhVar17)) {
            u0(((Long) hashMap.remove(vhVar17)).longValue() * 1000, vh.NANO_OF_SECOND);
        } else if (hashMap.containsKey(vhVar15)) {
            u0(((Long) hashMap.remove(vhVar15)).longValue() * 1000000, vh.NANO_OF_SECOND);
        }
    }

    public final void B0(z21 z21Var) {
        HashMap hashMap;
        Long l;
        hw0 hw0Var;
        wh whVar;
        tl0 tl0Var;
        tl0 tl0Var2;
        y0();
        x0(z21Var);
        A0(z21Var);
        int i = 0;
        loop0: while (true) {
            hashMap = this.w;
            if (i >= 100) {
                break;
            }
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ve1 ve1Var = (ve1) ((Map.Entry) it.next()).getKey();
                te1 i2 = ve1Var.i(hashMap, z21Var);
                if (i2 != null) {
                    if (i2 instanceof zh) {
                        zh zhVar = (zh) i2;
                        js1 js1Var = this.y;
                        if (js1Var == null) {
                            this.y = ((ss1) zhVar).y;
                        } else if (!js1Var.equals(((ss1) zhVar).y)) {
                            throw new wr("ChronoZonedDateTime must use the effective parsed zone: " + this.y);
                        }
                        i2 = ((ss1) zhVar).w;
                    }
                    if (i2 instanceof wh) {
                        C0(ve1Var, (wh) i2);
                    } else if (i2 instanceof tl0) {
                        D0(ve1Var, (tl0) i2);
                    } else {
                        if (!(i2 instanceof xh)) {
                            throw new wr("Unknown type: ".concat(i2.getClass().getName()));
                        }
                        sl0 sl0Var = (sl0) ((xh) i2);
                        C0(ve1Var, sl0Var.w);
                        D0(ve1Var, sl0Var.x);
                    }
                } else if (!hashMap.containsKey(ve1Var)) {
                    break;
                }
                i++;
            }
            break loop0;
        }
        if (i == 100) {
            throw new wr("Badly written field");
        }
        if (i > 0) {
            y0();
            x0(z21Var);
            A0(z21Var);
        }
        vh vhVar = vh.HOUR_OF_DAY;
        Long l2 = (Long) hashMap.get(vhVar);
        vh vhVar2 = vh.MINUTE_OF_HOUR;
        Long l3 = (Long) hashMap.get(vhVar2);
        vh vhVar3 = vh.SECOND_OF_MINUTE;
        Long l4 = (Long) hashMap.get(vhVar3);
        vh vhVar4 = vh.NANO_OF_SECOND;
        Long l5 = (Long) hashMap.get(vhVar4);
        if (l2 != null && ((l3 != null || (l4 == null && l5 == null)) && (l3 == null || l4 != null || l5 == null))) {
            if (z21Var != z21.r) {
                if (z21Var == z21.q && l2.longValue() == 24 && ((l3 == null || l3.longValue() == 0) && ((l4 == null || l4.longValue() == 0) && (l5 == null || l5.longValue() == 0)))) {
                    this.B = hw0.j0(0, 0, 1);
                    l2 = 0L;
                }
                int a = vhVar.q.a(l2.longValue(), vhVar);
                if (l3 != null) {
                    int a2 = vhVar2.q.a(l3.longValue(), vhVar2);
                    if (l4 != null) {
                        int a3 = vhVar3.q.a(l4.longValue(), vhVar3);
                        if (l5 != null) {
                            int a4 = vhVar4.q.a(l5.longValue(), vhVar4);
                            tl0 tl0Var3 = tl0.A;
                            vhVar = vhVar;
                            vhVar.j(a);
                            vhVar2.j(a2);
                            vhVar3.j(a3);
                            vhVar4.j(a4);
                            this.A = tl0.v0(a, a2, a3, a4);
                        } else {
                            vhVar = vhVar;
                            tl0 tl0Var4 = tl0.A;
                            vhVar.j(a);
                            if ((a2 | a3) == 0) {
                                tl0Var2 = tl0.D[a];
                            } else {
                                vhVar2.j(a2);
                                vhVar3.j(a3);
                                tl0Var2 = new tl0(a, a2, a3, 0);
                            }
                            this.A = tl0Var2;
                        }
                    } else if (l5 == null) {
                        this.A = tl0.y0(a, a2);
                    }
                } else if (l4 == null && l5 == null) {
                    this.A = tl0.y0(a, 0);
                }
                l = 0L;
            } else {
                long longValue = l2.longValue();
                if (l3 == null) {
                    l = 0L;
                    int Z = us1.Z(us1.w(longValue, 24L));
                    this.A = tl0.y0(us1.x(24, longValue), 0);
                    this.B = hw0.j0(0, 0, Z);
                } else if (l4 != null) {
                    l = 0L;
                    long T = us1.T(us1.T(us1.T(us1.W(longValue, 3600000000000L), us1.W(l3.longValue(), 60000000000L)), us1.W(l4.longValue(), 1000000000L)), (l5 == null ? 0L : l5).longValue());
                    int w = (int) us1.w(T, 86400000000000L);
                    this.A = tl0.z0(((T % 86400000000000L) + 86400000000000L) % 86400000000000L);
                    this.B = hw0.j0(0, 0, w);
                } else {
                    l = 0L;
                    long T2 = us1.T(us1.W(longValue, 3600L), us1.W(l3.longValue(), 60L));
                    int w2 = (int) us1.w(T2, 86400L);
                    this.A = tl0.A0(((T2 % 86400) + 86400) % 86400);
                    this.B = hw0.j0(0, 0, w2);
                }
            }
            hashMap.remove(vhVar);
            hashMap.remove(vhVar2);
            hashMap.remove(vhVar3);
            hashMap.remove(vhVar4);
        } else {
            l = 0L;
        }
        if (hashMap.size() > 0) {
            te1 te1Var = this.z;
            if (te1Var != null && (tl0Var = this.A) != null) {
                w0(sl0.z0((rl0) te1Var, tl0Var));
            } else if (te1Var != null) {
                w0(te1Var);
            } else {
                te1 te1Var2 = this.A;
                if (te1Var2 != null) {
                    w0(te1Var2);
                }
            }
        }
        hw0 hw0Var2 = this.B;
        if (hw0Var2 != null && hw0Var2 != (hw0Var = hw0.F) && (whVar = this.z) != null && this.A != null) {
            se1 se1Var = (rl0) whVar;
            hw0Var2.getClass();
            int i3 = hw0Var2.C;
            int i4 = hw0Var2.D;
            if (i3 != 0) {
                se1Var = i4 != 0 ? se1Var.s(hw0Var2.n0(), yh.MONTHS) : se1Var.s(i3, yh.YEARS);
            } else if (i4 != 0) {
                se1Var = se1Var.s(i4, yh.MONTHS);
            }
            int i5 = hw0Var2.E;
            if (i5 != 0) {
                se1Var = ((rl0) se1Var).s(i5, yh.DAYS);
            }
            this.z = (rl0) se1Var;
            this.B = hw0Var;
        }
        if (this.A == null && (hashMap.containsKey(vh.INSTANT_SECONDS) || hashMap.containsKey(vh.SECOND_OF_DAY) || hashMap.containsKey(vhVar3))) {
            if (hashMap.containsKey(vhVar4)) {
                long longValue2 = ((Long) hashMap.get(vhVar4)).longValue();
                hashMap.put(vh.MICRO_OF_SECOND, Long.valueOf(longValue2 / 1000));
                hashMap.put(vh.MILLI_OF_SECOND, Long.valueOf(longValue2 / 1000000));
            } else {
                hashMap.put(vhVar4, l);
                hashMap.put(vh.MICRO_OF_SECOND, l);
                hashMap.put(vh.MILLI_OF_SECOND, l);
            }
        }
        if (this.z == null || this.A == null) {
            return;
        }
        Long l6 = (Long) hashMap.get(vh.OFFSET_SECONDS);
        if (l6 != null) {
            ks1 w3 = ks1.w(l6.intValue());
            wh whVar2 = this.z;
            tl0 tl0Var5 = this.A;
            rl0 rl0Var = (rl0) whVar2;
            rl0Var.getClass();
            ss1 v0 = ss1.v0(sl0.z0(rl0Var, tl0Var5), w3, null);
            vh vhVar5 = vh.INSTANT_SECONDS;
            hashMap.put(vhVar5, Long.valueOf(v0.i(vhVar5)));
            return;
        }
        if (this.y != null) {
            wh whVar3 = this.z;
            tl0 tl0Var6 = this.A;
            rl0 rl0Var2 = (rl0) whVar3;
            rl0Var2.getClass();
            ss1 v02 = ss1.v0(sl0.z0(rl0Var2, tl0Var6), this.y, null);
            vh vhVar6 = vh.INSTANT_SECONDS;
            hashMap.put(vhVar6, Long.valueOf(v02.i(vhVar6)));
        }
    }

    public final void C0(ve1 ve1Var, wh whVar) {
        ai aiVar = this.x;
        ((rl0) whVar).getClass();
        if (!aiVar.equals(nf0.p)) {
            throw new wr("ChronoLocalDate must use the effective parsed chronology: " + this.x);
        }
        long epochDay = whVar.toEpochDay();
        Long l = (Long) this.w.put(vh.EPOCH_DAY, Long.valueOf(epochDay));
        if (l == null || l.longValue() == epochDay) {
            return;
        }
        StringBuilder sb = new StringBuilder("Conflict found: ");
        sb.append(rl0.C0(l.longValue()));
        rl0 C0 = rl0.C0(epochDay);
        sb.append(" differs from ");
        sb.append(C0);
        sb.append(" while resolving  ");
        sb.append(ve1Var);
        throw new wr(sb.toString());
    }

    public final void D0(ve1 ve1Var, tl0 tl0Var) {
        long G0 = tl0Var.G0();
        Long l = (Long) this.w.put(vh.NANO_OF_DAY, Long.valueOf(G0));
        if (l == null || l.longValue() == G0) {
            return;
        }
        throw new wr("Conflict found: " + tl0.z0(l.longValue()) + " differs from " + tl0Var + " while resolving  " + ve1Var);
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        us1.Q(ve1Var, "field");
        Long l = (Long) this.w.get(ve1Var);
        if (l != null) {
            return l.longValue();
        }
        wh whVar = this.z;
        if (whVar != null && whVar.m(ve1Var)) {
            return ((rl0) this.z).i(ve1Var);
        }
        tl0 tl0Var = this.A;
        if (tl0Var == null || !tl0Var.m(ve1Var)) {
            throw new wr(fo.k("Field not found: ", ve1Var));
        }
        return this.A.i(ve1Var);
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        if (ve1Var == null) {
            return false;
        }
        if (this.w.containsKey(ve1Var)) {
            return true;
        }
        wh whVar = this.z;
        if (whVar != null && whVar.m(ve1Var)) {
            return true;
        }
        tl0 tl0Var = this.A;
        return tl0Var != null && tl0Var.m(ve1Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("DateTimeBuilder[");
        HashMap hashMap = this.w;
        if (hashMap.size() > 0) {
            sb.append("fields=");
            sb.append(hashMap);
        }
        sb.append(", ");
        sb.append(this.x);
        sb.append(", ");
        sb.append(this.y);
        sb.append(", ");
        sb.append(this.z);
        sb.append(", ");
        sb.append(this.A);
        sb.append(']');
        return sb.toString();
    }

    @Override // defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.d) {
            return this.y;
        }
        if (we1Var == fu1.e) {
            return this.x;
        }
        if (we1Var == fu1.i) {
            wh whVar = this.z;
            if (whVar != null) {
                return rl0.w0(whVar);
            }
            return null;
        }
        if (we1Var == fu1.j) {
            return this.A;
        }
        if (we1Var == fu1.g || we1Var == fu1.h) {
            return we1Var.e(this);
        }
        if (we1Var == fu1.f) {
            return null;
        }
        return we1Var.e(this);
    }

    public final void u0(long j, ve1 ve1Var) {
        us1.Q(ve1Var, "field");
        HashMap hashMap = this.w;
        Long l = (Long) hashMap.get(ve1Var);
        if (l == null || l.longValue() == j) {
            hashMap.put(ve1Var, Long.valueOf(j));
            return;
        }
        throw new wr("Conflict found: " + ve1Var + " " + l + " differs from " + ve1Var + " " + j + ": " + this);
    }

    public final void v0(rl0 rl0Var) {
        if (rl0Var != null) {
            this.z = rl0Var;
            HashMap hashMap = this.w;
            for (ve1 ve1Var : hashMap.keySet()) {
                if ((ve1Var instanceof vh) && ((vh) ve1Var).isDateBased()) {
                    try {
                        long i = rl0Var.i(ve1Var);
                        Long l = (Long) hashMap.get(ve1Var);
                        if (i != l.longValue()) {
                            throw new wr("Conflict found: Field " + ve1Var + " " + i + " differs from " + ve1Var + " " + l + " derived from " + rl0Var);
                        }
                    } catch (wr unused) {
                        continue;
                    }
                }
            }
        }
    }

    public final void w0(te1 te1Var) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ve1 ve1Var = (ve1) entry.getKey();
            long longValue = ((Long) entry.getValue()).longValue();
            if (te1Var.m(ve1Var)) {
                try {
                    long i = te1Var.i(ve1Var);
                    if (i != longValue) {
                        throw new wr("Cross check failed: " + ve1Var + " " + i + " vs " + ve1Var + " " + longValue);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final void x0(z21 z21Var) {
        rl0 rl0Var;
        rl0 t;
        rl0 t2;
        boolean z = this.x instanceof nf0;
        HashMap hashMap = this.w;
        if (!z) {
            vh vhVar = vh.EPOCH_DAY;
            if (hashMap.containsKey(vhVar)) {
                v0(rl0.C0(((Long) hashMap.remove(vhVar)).longValue()));
                return;
            }
            return;
        }
        nf0 nf0Var = nf0.p;
        vh vhVar2 = vh.EPOCH_DAY;
        if (hashMap.containsKey(vhVar2)) {
            rl0Var = rl0.C0(((Long) hashMap.remove(vhVar2)).longValue());
        } else {
            vh vhVar3 = vh.PROLEPTIC_MONTH;
            Long l = (Long) hashMap.remove(vhVar3);
            z21 z21Var2 = z21.r;
            boolean z2 = true;
            if (l != null) {
                if (z21Var != z21Var2) {
                    vhVar3.j(l.longValue());
                }
                ai.e(hashMap, vh.MONTH_OF_YEAR, us1.x(12, l.longValue()) + 1);
                ai.e(hashMap, vh.YEAR, us1.w(l.longValue(), 12L));
            }
            vh vhVar4 = vh.YEAR_OF_ERA;
            Long l2 = (Long) hashMap.remove(vhVar4);
            z21 z21Var3 = z21.p;
            if (l2 != null) {
                if (z21Var != z21Var2) {
                    vhVar4.j(l2.longValue());
                }
                Long l3 = (Long) hashMap.remove(vh.ERA);
                if (l3 == null) {
                    vh vhVar5 = vh.YEAR;
                    Long l4 = (Long) hashMap.get(vhVar5);
                    if (z21Var != z21Var3) {
                        ai.e(hashMap, vhVar5, (l4 == null || l4.longValue() > 0) ? l2.longValue() : us1.Y(1L, l2.longValue()));
                    } else if (l4 != null) {
                        long longValue = l4.longValue();
                        long longValue2 = l2.longValue();
                        if (longValue <= 0) {
                            longValue2 = us1.Y(1L, longValue2);
                        }
                        ai.e(hashMap, vhVar5, longValue2);
                    } else {
                        hashMap.put(vhVar4, l2);
                    }
                } else if (l3.longValue() == 1) {
                    ai.e(hashMap, vh.YEAR, l2.longValue());
                } else {
                    if (l3.longValue() != 0) {
                        throw new wr("Invalid value for era: " + l3);
                    }
                    ai.e(hashMap, vh.YEAR, us1.Y(1L, l2.longValue()));
                }
            } else {
                vh vhVar6 = vh.ERA;
                if (hashMap.containsKey(vhVar6)) {
                    vhVar6.j(((Long) hashMap.get(vhVar6)).longValue());
                }
            }
            vh vhVar7 = vh.YEAR;
            if (hashMap.containsKey(vhVar7)) {
                vh vhVar8 = vh.MONTH_OF_YEAR;
                if (hashMap.containsKey(vhVar8)) {
                    vh vhVar9 = vh.DAY_OF_MONTH;
                    if (hashMap.containsKey(vhVar9)) {
                        int a = vhVar7.q.a(((Long) hashMap.remove(vhVar7)).longValue(), vhVar7);
                        int Z = us1.Z(((Long) hashMap.remove(vhVar8)).longValue());
                        int Z2 = us1.Z(((Long) hashMap.remove(vhVar9)).longValue());
                        if (z21Var == z21Var2) {
                            rl0Var = rl0.B0(a, 1, 1).G0(us1.X(Z)).F0(us1.X(Z2));
                        } else if (z21Var == z21.q) {
                            vhVar9.j(Z2);
                            if (Z == 4 || Z == 6 || Z == 9 || Z == 11) {
                                Z2 = Math.min(Z2, 30);
                            } else if (Z == 2) {
                                yq0 yq0Var = yq0.p;
                                long j = a;
                                int i = hs1.w;
                                if ((3 & j) != 0 || (j % 100 == 0 && j % 400 != 0)) {
                                    z2 = false;
                                }
                                Z2 = Math.min(Z2, yq0Var.h(z2));
                            }
                            rl0Var = rl0.B0(a, Z, Z2);
                        } else {
                            rl0Var = rl0.B0(a, Z, Z2);
                        }
                    } else {
                        vh vhVar10 = vh.ALIGNED_WEEK_OF_MONTH;
                        if (hashMap.containsKey(vhVar10)) {
                            vh vhVar11 = vh.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                            if (hashMap.containsKey(vhVar11)) {
                                int a2 = vhVar7.q.a(((Long) hashMap.remove(vhVar7)).longValue(), vhVar7);
                                if (z21Var == z21Var2) {
                                    rl0Var = rl0.B0(a2, 1, 1).G0(us1.Y(((Long) hashMap.remove(vhVar8)).longValue(), 1L)).H0(us1.Y(((Long) hashMap.remove(vhVar10)).longValue(), 1L)).F0(us1.Y(((Long) hashMap.remove(vhVar11)).longValue(), 1L));
                                } else {
                                    int a3 = vhVar8.q.a(((Long) hashMap.remove(vhVar8)).longValue(), vhVar8);
                                    t2 = rl0.B0(a2, a3, 1).F0((vhVar11.q.a(((Long) hashMap.remove(vhVar11)).longValue(), vhVar11) - 1) + ((vhVar10.q.a(((Long) hashMap.remove(vhVar10)).longValue(), vhVar10) - 1) * 7));
                                    if (z21Var == z21Var3 && t2.l(vhVar8) != a3) {
                                        throw new wr("Strict mode rejected date parsed to a different month");
                                    }
                                    rl0Var = t2;
                                }
                            } else {
                                vh vhVar12 = vh.DAY_OF_WEEK;
                                if (hashMap.containsKey(vhVar12)) {
                                    int a4 = vhVar7.q.a(((Long) hashMap.remove(vhVar7)).longValue(), vhVar7);
                                    if (z21Var == z21Var2) {
                                        rl0Var = rl0.B0(a4, 1, 1).G0(us1.Y(((Long) hashMap.remove(vhVar8)).longValue(), 1L)).H0(us1.Y(((Long) hashMap.remove(vhVar10)).longValue(), 1L)).F0(us1.Y(((Long) hashMap.remove(vhVar12)).longValue(), 1L));
                                    } else {
                                        int a5 = vhVar8.q.a(((Long) hashMap.remove(vhVar8)).longValue(), vhVar8);
                                        t2 = rl0.B0(a4, a5, 1).H0(vhVar10.q.a(((Long) hashMap.remove(vhVar10)).longValue(), vhVar10) - 1).t(new hs0(0, ss.h(vhVar12.q.a(((Long) hashMap.remove(vhVar12)).longValue(), vhVar12))));
                                        if (z21Var == z21Var3 && t2.l(vhVar8) != a5) {
                                            throw new wr("Strict mode rejected date parsed to a different month");
                                        }
                                        rl0Var = t2;
                                    }
                                }
                            }
                        }
                    }
                }
                vh vhVar13 = vh.DAY_OF_YEAR;
                if (hashMap.containsKey(vhVar13)) {
                    int a6 = vhVar7.q.a(((Long) hashMap.remove(vhVar7)).longValue(), vhVar7);
                    rl0Var = z21Var == z21Var2 ? rl0.D0(a6, 1).F0(us1.Y(((Long) hashMap.remove(vhVar13)).longValue(), 1L)) : rl0.D0(a6, vhVar13.q.a(((Long) hashMap.remove(vhVar13)).longValue(), vhVar13));
                } else {
                    vh vhVar14 = vh.ALIGNED_WEEK_OF_YEAR;
                    if (hashMap.containsKey(vhVar14)) {
                        vh vhVar15 = vh.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                        if (hashMap.containsKey(vhVar15)) {
                            int a7 = vhVar7.q.a(((Long) hashMap.remove(vhVar7)).longValue(), vhVar7);
                            if (z21Var == z21Var2) {
                                rl0Var = rl0.B0(a7, 1, 1).H0(us1.Y(((Long) hashMap.remove(vhVar14)).longValue(), 1L)).F0(us1.Y(((Long) hashMap.remove(vhVar15)).longValue(), 1L));
                            } else {
                                t = rl0.B0(a7, 1, 1).F0((vhVar15.q.a(((Long) hashMap.remove(vhVar15)).longValue(), vhVar15) - 1) + ((vhVar14.q.a(((Long) hashMap.remove(vhVar14)).longValue(), vhVar14) - 1) * 7));
                                if (z21Var == z21Var3 && t.l(vhVar7) != a7) {
                                    throw new wr("Strict mode rejected date parsed to a different year");
                                }
                                rl0Var = t;
                            }
                        } else {
                            vh vhVar16 = vh.DAY_OF_WEEK;
                            if (hashMap.containsKey(vhVar16)) {
                                int a8 = vhVar7.q.a(((Long) hashMap.remove(vhVar7)).longValue(), vhVar7);
                                if (z21Var == z21Var2) {
                                    rl0Var = rl0.B0(a8, 1, 1).H0(us1.Y(((Long) hashMap.remove(vhVar14)).longValue(), 1L)).F0(us1.Y(((Long) hashMap.remove(vhVar16)).longValue(), 1L));
                                } else {
                                    t = rl0.B0(a8, 1, 1).H0(vhVar14.q.a(((Long) hashMap.remove(vhVar14)).longValue(), vhVar14) - 1).t(new hs0(0, ss.h(vhVar16.q.a(((Long) hashMap.remove(vhVar16)).longValue(), vhVar16))));
                                    if (z21Var == z21Var3 && t.l(vhVar7) != a8) {
                                        throw new wr("Strict mode rejected date parsed to a different month");
                                    }
                                    rl0Var = t;
                                }
                            }
                        }
                    }
                }
            }
            rl0Var = null;
        }
        v0(rl0Var);
    }

    public final void y0() {
        vh vhVar = vh.INSTANT_SECONDS;
        HashMap hashMap = this.w;
        if (hashMap.containsKey(vhVar)) {
            js1 js1Var = this.y;
            if (js1Var != null) {
                z0(js1Var);
                return;
            }
            Long l = (Long) hashMap.get(vh.OFFSET_SECONDS);
            if (l != null) {
                z0(ks1.w(l.intValue()));
            }
        }
    }

    public final void z0(js1 js1Var) {
        vh vhVar = vh.INSTANT_SECONDS;
        qe0 v0 = qe0.v0(0, ((Long) this.w.remove(vhVar)).longValue());
        ((nf0) this.x).getClass();
        us1.Q(v0, "instant");
        us1.Q(js1Var, "zone");
        ss1 u0 = ss1.u0(v0.w, v0.x, js1Var);
        wh whVar = this.z;
        sl0 sl0Var = u0.w;
        if (whVar == null) {
            this.z = sl0Var.w;
        } else {
            C0(vhVar, sl0Var.w);
        }
        u0(sl0Var.x.H0(), vh.SECOND_OF_DAY);
    }
}
