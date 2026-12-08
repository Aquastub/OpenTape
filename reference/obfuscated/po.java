package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Log;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.owner.tapee.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class po implements io, we1, vc1, l90, dp, BillingClientStateListener, ry0 {
    public static po q;
    public static po r;
    public final /* synthetic */ int p;

    public /* synthetic */ po(int i) {
        this.p = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006e -> B:10:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(java.io.FileOutputStream r11, defpackage.sn r12) {
        /*
            boolean r0 = r12 instanceof defpackage.fr0
            if (r0 == 0) goto L13
            r0 = r12
            fr0 r0 = (defpackage.fr0) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            fr0 r0 = new fr0
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.r
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L2a
            long r3 = r0.q
            java.io.FileOutputStream r11 = r0.p
            defpackage.kr1.K(r12)
            r12 = r0
            goto L72
        L2a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r11)
            r11 = 0
            return r11
        L31:
            defpackage.kr1.K(r12)
            r3 = 10
            r12 = r0
        L37:
            r0 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L77
            java.nio.channels.FileChannel r5 = r11.getChannel()     // Catch: java.io.IOException -> L52
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            r6 = 0
            java.nio.channels.FileLock r0 = r5.lock(r6, r8, r10)     // Catch: java.io.IOException -> L52
            r0.getClass()     // Catch: java.io.IOException -> L52
            goto L8a
        L52:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()
            if (r1 == 0) goto L76
            java.lang.String r5 = "Resource deadlock would occur"
            r6 = 0
            boolean r1 = defpackage.nb1.s0(r1, r5, r6)
            if (r1 != r2) goto L76
            r12.p = r11
            r12.q = r3
            r12.s = r2
            java.lang.Object r0 = defpackage.ef0.e0(r3, r12)
            vo r1 = defpackage.vo.p
            if (r0 != r1) goto L72
            r0 = r1
            goto L8a
        L72:
            r0 = 2
            long r3 = r3 * r0
            goto L37
        L76:
            throw r0
        L77:
            java.nio.channels.FileChannel r5 = r11.getChannel()
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            r6 = 0
            java.nio.channels.FileLock r0 = r5.lock(r6, r8, r10)
            r0.getClass()
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po.f(java.io.FileOutputStream, sn):java.lang.Object");
    }

    public static ArrayList g(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((cz0) obj) != cz0.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(hj.v0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((cz0) obj2).p);
        }
        return arrayList2;
    }

    public static String h(int i, int i2, int i3, String str, String str2) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int i5 = i4;
        while (i5 < length) {
            int codePointAt = str.codePointAt(i5);
            int i6 = 128;
            int i7 = 32;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z4) || nb1.t0(str2, (char) codePointAt) || ((codePointAt == 37 && (!z || (z2 && !m(str, i5, length)))) || (codePointAt == 43 && z3)))) {
                bd bdVar = new bd();
                bdVar.f0(str, i4, i5);
                bd bdVar2 = null;
                while (i5 < length) {
                    int codePointAt2 = str.codePointAt(i5);
                    if (!z || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z3) {
                            bdVar.c0(z ? "+" : "%2B");
                        } else if (codePointAt2 < i7 || codePointAt2 == 127 || ((codePointAt2 >= i6 && !z4) || nb1.t0(str2, (char) codePointAt2) || (codePointAt2 == 37 && (!z || (z2 && !m(str, i5, length)))))) {
                            if (bdVar2 == null) {
                                bdVar2 = new bd();
                            }
                            bdVar2.g0(codePointAt2);
                            while (!bdVar2.j()) {
                                byte readByte = bdVar2.readByte();
                                bdVar.O(37);
                                char[] cArr = tc0.j;
                                bdVar.O(cArr[((readByte & 255) >> 4) & 15]);
                                bdVar.O(cArr[readByte & 15]);
                            }
                        } else {
                            bdVar.g0(codePointAt2);
                        }
                    }
                    i5 += Character.charCount(codePointAt2);
                    i6 = 128;
                    i7 = 32;
                }
                return bdVar.w(bdVar.q, gh.a);
            }
            i5 += Character.charCount(codePointAt);
        }
        return str.substring(i4, length);
    }

    public static byte[] i(List list) {
        list.getClass();
        bd bdVar = new bd();
        ArrayList g = g(list);
        int size = g.size();
        int i = 0;
        while (i < size) {
            Object obj = g.get(i);
            i++;
            String str = (String) obj;
            bdVar.O(str.length());
            bdVar.c0(str);
        }
        return bdVar.p(bdVar.q);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean k(defpackage.hy r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po.k(hy, android.text.Editable, int, int, boolean):boolean");
    }

    public static boolean l() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean m(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && cl1.q(str.charAt(i + 1)) != -1 && cl1.q(str.charAt(i3)) != -1;
    }

    public static String p(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int i5 = i;
        while (i5 < i2) {
            char charAt = str.charAt(i5);
            if (charAt == '%' || (charAt == '+' && z)) {
                bd bdVar = new bd();
                bdVar.f0(str, i, i5);
                while (i5 < i2) {
                    int codePointAt = str.codePointAt(i5);
                    if (codePointAt != 37 || (i4 = i5 + 2) >= i2) {
                        if (codePointAt == 43 && z) {
                            bdVar.O(32);
                            i5++;
                        }
                        bdVar.g0(codePointAt);
                        i5 += Character.charCount(codePointAt);
                    } else {
                        int q2 = cl1.q(str.charAt(i5 + 1));
                        int q3 = cl1.q(str.charAt(i4));
                        if (q2 != -1 && q3 != -1) {
                            bdVar.O((q2 << 4) + q3);
                            i5 = Character.charCount(codePointAt) + i4;
                        }
                        bdVar.g0(codePointAt);
                        i5 += Character.charCount(codePointAt);
                    }
                }
                return bdVar.w(bdVar.q, gh.a);
            }
            i5++;
        }
        return str.substring(i, i2);
    }

    public static ArrayList s(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int x0 = nb1.x0(str, '&', i, 4);
            if (x0 == -1) {
                x0 = str.length();
            }
            int x02 = nb1.x0(str, '=', i, 4);
            if (x02 == -1 || x02 > x0) {
                arrayList.add(str.substring(i, x0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, x02));
                arrayList.add(str.substring(x02 + 1, x0));
            }
            i = x0 + 1;
        }
        return arrayList;
    }

    @Override // defpackage.ry0
    public void a() {
        switch (this.p) {
            case 26:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // defpackage.vc1
    public wc1 b(ms msVar) {
        return new y70((Context) msVar.d, (String) msVar.e, (mh) msVar.f, msVar.b, msVar.c);
    }

    @Override // defpackage.ry0
    public void c(int i, Object obj) {
        String str;
        switch (this.p) {
            case 26:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i != 6 && i != 7 && i != 8) {
                    Log.d("ProfileInstaller", str);
                    break;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.we1
    public Object e(te1 te1Var) {
        switch (this.p) {
            case 2:
                js1 js1Var = (js1) te1Var.u(fu1.d);
                if (js1Var == null || (js1Var instanceof ks1)) {
                    return null;
                }
                return js1Var;
            case 18:
                return rl0.w0(te1Var);
            default:
                return wt0.u0(te1Var);
        }
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
        qv0.a.post(new a5(2));
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        qv0.a.post(new o4(billingResult, 23));
    }

    public CharSequence q(Preference preference) {
        switch (this.p) {
            case 5:
                EditTextPreference editTextPreference = (EditTextPreference) preference;
                if (TextUtils.isEmpty(null)) {
                    return editTextPreference.p.getString(R.string.not_set);
                }
                return null;
            default:
                ListPreference listPreference = (ListPreference) preference;
                if (TextUtils.isEmpty(null)) {
                    return listPreference.p.getString(R.string.not_set);
                }
                return null;
        }
    }

    public String r(a71 a71Var, String str) {
        a71Var.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length() * 2);
        Character ch = null;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (Character.isUpperCase(charAt)) {
                if (i == 0 && sb.length() > 0 && nb1.B0(sb) != '_') {
                    sb.append('_');
                }
                if (ch != null) {
                    sb.append(ch.charValue());
                }
                i++;
                ch = Character.valueOf(Character.toLowerCase(charAt));
            } else {
                if (ch != null) {
                    if (i > 1 && Character.isLetter(charAt)) {
                        sb.append('_');
                    }
                    sb.append(ch.charValue());
                    ch = null;
                    i = 0;
                }
                sb.append(charAt);
            }
        }
        if (ch != null) {
            sb.append(ch.charValue());
        }
        return sb.toString();
    }

    public String toString() {
        switch (this.p) {
            case 16:
                return "kotlinx.serialization.json.JsonNamingStrategy.SnakeCase";
            default:
                return super.toString();
        }
    }

    private final void n() {
    }

    @Override // defpackage.dp
    public Object d(cp cpVar) {
        throw cpVar;
    }

    private final void o(int i, Object obj) {
    }
}
