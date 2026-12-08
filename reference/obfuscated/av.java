package defpackage;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class av extends hz {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ av(v31 v31Var, int i) {
        super(v31Var);
        this.a = i;
    }

    @Override // defpackage.hz
    public final void bind(zc1 zc1Var, Object obj) {
        int i;
        int i2;
        byte[] byteArray;
        int i3 = 3;
        switch (this.a) {
            case 0:
                uu uuVar = (uu) obj;
                zc1Var.a0(1, uuVar.a);
                String str = uuVar.b;
                if (str == null) {
                    zc1Var.y0(2);
                    return;
                } else {
                    zc1Var.a0(2, str);
                    return;
                }
            case 1:
                ax0 ax0Var = (ax0) obj;
                zc1Var.a0(1, ax0Var.a);
                zc1Var.j0(2, ax0Var.b.longValue());
                return;
            case 2:
                String str2 = ((qd1) obj).a;
                if (str2 == null) {
                    zc1Var.y0(1);
                } else {
                    zc1Var.a0(1, str2);
                }
                zc1Var.j0(2, r1.b);
                zc1Var.j0(3, r1.c);
                return;
            case 3:
                throw null;
            case 4:
                or1 or1Var = (or1) obj;
                String str3 = or1Var.a;
                if (str3 == null) {
                    zc1Var.y0(1);
                } else {
                    zc1Var.a0(1, str3);
                }
                byte[] c = oq.c(or1Var.b);
                if (c == null) {
                    zc1Var.y0(2);
                    return;
                } else {
                    zc1Var.l0(2, c);
                    return;
                }
            case 5:
                ur1 ur1Var = (ur1) obj;
                String str4 = ur1Var.a;
                if (str4 == null) {
                    zc1Var.y0(1);
                } else {
                    zc1Var.a0(1, str4);
                }
                zc1Var.j0(2, vs.k0(ur1Var.b));
                String str5 = ur1Var.c;
                if (str5 == null) {
                    zc1Var.y0(3);
                } else {
                    zc1Var.a0(3, str5);
                }
                String str6 = ur1Var.d;
                if (str6 == null) {
                    zc1Var.y0(4);
                } else {
                    zc1Var.a0(4, str6);
                }
                byte[] c2 = oq.c(ur1Var.e);
                if (c2 == null) {
                    zc1Var.y0(5);
                } else {
                    zc1Var.l0(5, c2);
                }
                byte[] c3 = oq.c(ur1Var.f);
                if (c3 == null) {
                    zc1Var.y0(6);
                } else {
                    zc1Var.l0(6, c3);
                }
                zc1Var.j0(7, ur1Var.g);
                zc1Var.j0(8, ur1Var.h);
                zc1Var.j0(9, ur1Var.i);
                zc1Var.j0(10, ur1Var.k);
                int i4 = ur1Var.l;
                if (i4 == 0) {
                    throw null;
                }
                int A = fo.A(i4);
                if (A == 0) {
                    i = 0;
                } else {
                    if (A != 1) {
                        te0.b();
                        return;
                    }
                    i = 1;
                }
                zc1Var.j0(11, i);
                zc1Var.j0(12, ur1Var.m);
                zc1Var.j0(13, ur1Var.n);
                zc1Var.j0(14, ur1Var.o);
                zc1Var.j0(15, ur1Var.p);
                zc1Var.j0(16, ur1Var.q ? 1L : 0L);
                int i5 = ur1Var.r;
                if (i5 == 0) {
                    throw null;
                }
                int A2 = fo.A(i5);
                if (A2 == 0) {
                    i2 = 0;
                } else {
                    if (A2 != 1) {
                        te0.b();
                        return;
                    }
                    i2 = 1;
                }
                zc1Var.j0(17, i2);
                zc1Var.j0(18, ur1Var.s);
                zc1Var.j0(19, ur1Var.t);
                zc1Var.j0(20, ur1Var.u);
                zc1Var.j0(21, ur1Var.v);
                zc1Var.j0(22, ur1Var.w);
                ym ymVar = ur1Var.j;
                if (ymVar == null) {
                    zc1Var.y0(23);
                    zc1Var.y0(24);
                    zc1Var.y0(25);
                    zc1Var.y0(26);
                    zc1Var.y0(27);
                    zc1Var.y0(28);
                    zc1Var.y0(29);
                    zc1Var.y0(30);
                    return;
                }
                int i6 = ymVar.a;
                if (i6 == 0) {
                    throw null;
                }
                int A3 = fo.A(i6);
                if (A3 == 0) {
                    i3 = 0;
                } else if (A3 == 1) {
                    i3 = 1;
                } else if (A3 == 2) {
                    i3 = 2;
                } else if (A3 != 3) {
                    if (A3 == 4) {
                        i3 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || i6 != 6) {
                            te0.r(ev.B(i6), " to int", "Could not convert ");
                            return;
                        }
                        i3 = 5;
                    }
                }
                zc1Var.j0(23, i3);
                zc1Var.j0(24, ymVar.b ? 1L : 0L);
                zc1Var.j0(25, ymVar.c ? 1L : 0L);
                zc1Var.j0(26, ymVar.d ? 1L : 0L);
                zc1Var.j0(27, ymVar.e ? 1L : 0L);
                zc1Var.j0(28, ymVar.f);
                zc1Var.j0(29, ymVar.g);
                Set<xm> set = ymVar.h;
                set.getClass();
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (xm xmVar : set) {
                                objectOutputStream.writeUTF(xmVar.a.toString());
                                objectOutputStream.writeBoolean(xmVar.b);
                            }
                            objectOutputStream.close();
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArray.getClass();
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            sc.s(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                }
                zc1Var.l0(30, byteArray);
                return;
            default:
                xr1 xr1Var = (xr1) obj;
                String str7 = xr1Var.a;
                if (str7 == null) {
                    zc1Var.y0(1);
                } else {
                    zc1Var.a0(1, str7);
                }
                zc1Var.a0(2, xr1Var.b);
                return;
        }
    }

    @Override // defpackage.z81
    public final String createQuery() {
        switch (this.a) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }
}
