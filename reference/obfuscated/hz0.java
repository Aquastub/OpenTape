package defpackage;

import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import com.superwall.sdk.analytics.superwall.SuperwallEventInfo;
import com.superwall.sdk.delegate.SuperwallDelegate;
import com.superwall.sdk.models.customer.CustomerInfo;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.models.internal.RedemptionResult;
import com.superwall.sdk.paywall.presentation.PaywallInfo;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class hz0 implements yz0, v51, SuperwallDelegate, qi, we1, io {
    public static hz0 q;
    public final /* synthetic */ int p;

    public /* synthetic */ hz0(int i) {
        this.p = i;
    }

    public static final String a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b = bArr2[i10][i11];
                    byte[] bArr4 = cl1.a;
                    int i13 = b & 255;
                    z = z2;
                    i3 = i13;
                }
                byte b2 = bArr[i7 + i12];
                byte[] bArr5 = cl1.a;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    public boolean b(CharSequence charSequence) {
        return charSequence instanceof zw0;
    }

    @Override // defpackage.we1
    public Object e(te1 te1Var) {
        switch (this.p) {
            case 11:
                return (js1) te1Var.u(this);
            case 12:
                return (ai) te1Var.u(this);
            case 13:
                return (xe1) te1Var.u(this);
            case 14:
                js1 js1Var = (js1) te1Var.u(fu1.d);
                return js1Var != null ? js1Var : (js1) te1Var.u(fu1.h);
            case 15:
                vh vhVar = vh.OFFSET_SECONDS;
                if (te1Var.m(vhVar)) {
                    return ks1.w(te1Var.l(vhVar));
                }
                return null;
            case 16:
                vh vhVar2 = vh.EPOCH_DAY;
                if (te1Var.m(vhVar2)) {
                    return rl0.C0(te1Var.i(vhVar2));
                }
                return null;
            default:
                vh vhVar3 = vh.NANO_OF_DAY;
                if (te1Var.m(vhVar3)) {
                    return tl0.z0(te1Var.i(vhVar3));
                }
                return null;
        }
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void subscriptionStatusDidChange(SubscriptionStatus subscriptionStatus, SubscriptionStatus subscriptionStatus2) {
        mc1.a(subscriptionStatus2);
    }

    public String toString() {
        switch (this.p) {
            case 2:
                int hashCode = hashCode();
                oi1.p(16);
                String num = Integer.toString(hashCode, 16);
                num.getClass();
                return fo.n("CreationExtras.Key@", num, "<", x11.a(k51.class).c(), ">");
            case 3:
                int hashCode2 = hashCode();
                oi1.p(16);
                String num2 = Integer.toString(hashCode2, 16);
                num2.getClass();
                return fo.n("CreationExtras.Key@", num2, "<", x11.a(en1.class).c(), ">");
            case 4:
                int hashCode3 = hashCode();
                oi1.p(16);
                String num3 = Integer.toString(hashCode3, 16);
                num3.getClass();
                return fo.n("CreationExtras.Key@", num3, "<", x11.a(Bundle.class).c(), ">");
            case 21:
                int hashCode4 = hashCode();
                oi1.p(16);
                String num4 = Integer.toString(hashCode4, 16);
                num4.getClass();
                return fo.n("CreationExtras.Key@", num4, "<", x11.a(Application.class).c(), ">");
            case 22:
                int hashCode5 = hashCode();
                oi1.p(16);
                String num5 = Integer.toString(hashCode5, 16);
                num5.getClass();
                return fo.n("CreationExtras.Key@", num5, "<", x11.a(String.class).c(), ">");
            default:
                return super.toString();
        }
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void willRedeemLink() {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void didDismissPaywall(PaywallInfo paywallInfo) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void didPresentPaywall(PaywallInfo paywallInfo) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void didRedeemLink(RedemptionResult redemptionResult) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void handleCustomPaywallAction(String str) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void handleSuperwallEvent(SuperwallEventInfo superwallEventInfo) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void paywallWillOpenDeepLink(Uri uri) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void paywallWillOpenURL(URI uri) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void userAttributesDidChange(Map map) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void willDismissPaywall(PaywallInfo paywallInfo) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void willPresentPaywall(PaywallInfo paywallInfo) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void customerInfoDidChange(CustomerInfo customerInfo, CustomerInfo customerInfo2) {
    }

    @Override // defpackage.v51
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.v51
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // com.superwall.sdk.delegate.SuperwallDelegate
    public void handleLog(String str, String str2, String str3, Map map, Throwable th) {
    }
}
