package defpackage;

import androidx.appcompat.widget.ActionMenuView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transport;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzkw;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class uk implements cq0 {
    public boolean p;
    public Object q;

    public uk(lw0 lw0Var) {
        this.q = lw0Var;
        this.p = true;
    }

    public boolean a() {
        return this.p;
    }

    @Override // defpackage.cq0
    public void b(mp0 mp0Var, boolean z) {
        m2 m2Var;
        mg1 mg1Var = (mg1) this.q;
        if (this.p) {
            return;
        }
        this.p = true;
        ActionMenuView actionMenuView = mg1Var.a.a.p;
        if (actionMenuView != null && (m2Var = actionMenuView.I) != null) {
            m2Var.j();
            i2 i2Var = m2Var.I;
            if (i2Var != null && i2Var.b()) {
                i2Var.i.dismiss();
            }
        }
        mg1Var.b.onPanelClosed(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, mp0Var);
        this.p = false;
    }

    public boolean c(CharSequence charSequence, int i) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            w31.o();
            return false;
        }
        if (((wa) this.q) == null) {
            return a();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            uk ukVar = cf1.a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            c = 2;
                            break;
                    }
                }
                c = 0;
            }
            c = 1;
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return a();
        }
        return false;
    }

    public void d() {
        this.p = false;
    }

    public void e(byte b) {
        ((lw0) this.q).k(String.valueOf(b));
    }

    public void f(char c) {
        lw0 lw0Var = (lw0) this.q;
        lw0Var.d(lw0Var.b, 1);
        char[] cArr = (char[]) lw0Var.c;
        int i = lw0Var.b;
        lw0Var.b = i + 1;
        cArr[i] = c;
    }

    public void g(int i) {
        ((lw0) this.q).k(String.valueOf(i));
    }

    public void h(long j) {
        ((lw0) this.q).k(String.valueOf(j));
    }

    public void i(short s) {
        ((lw0) this.q).k(String.valueOf(s));
    }

    public void j(String str) {
        int i;
        str.getClass();
        lw0 lw0Var = (lw0) this.q;
        lw0Var.d(lw0Var.b, str.length() + 2);
        char[] cArr = (char[]) lw0Var.c;
        int i2 = lw0Var.b;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = lb1.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    lw0Var.d(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = lb1.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            ((char[]) lw0Var.c)[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = lb1.a[charAt];
                                str2.getClass();
                                lw0Var.d(i5, str2.length());
                                str2.getChars(0, str2.length(), (char[]) lw0Var.c, i5);
                                int length3 = str2.length() + i5;
                                lw0Var.b = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = (char[]) lw0Var.c;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                lw0Var.b = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        ((char[]) lw0Var.c)[i5] = charAt;
                    }
                    i5 = i;
                }
                lw0Var.d(i5, 1);
                ((char[]) lw0Var.c)[i5] = '\"';
                lw0Var.b = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        lw0Var.b = i4 + 1;
    }

    @Override // defpackage.cq0
    public boolean k(mp0 mp0Var) {
        ((mg1) this.q).b.onMenuOpened(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, mp0Var);
        return true;
    }

    public void n(zzkw zzkwVar) {
        if (this.p) {
            zzc.j("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((Transport) this.q).b(Event.f(zzkwVar));
        } catch (Throwable unused) {
            zzc.j("BillingLogger", "logging failed.");
        }
    }

    public /* synthetic */ uk(Object obj) {
        this.q = obj;
    }

    public uk(wa waVar, boolean z) {
        this(waVar);
        this.p = z;
    }

    public void l() {
    }

    public void m() {
    }
}
