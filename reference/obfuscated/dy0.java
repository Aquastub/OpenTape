package defpackage;

import android.content.SharedPreferences;
import com.owner.tapee.TapeeApp;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class dy0 {
    public static final ms[] a = {new ms("toggle_watermark", false, "No Tapee logo", "Remove the Tapee logo", true), new ms("high_resolution", true, "HD recording", "Record in HD and FHD", false), new ms("custom_date_full", true, "Custom date", "Set a custom date", false)};
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("lut_intensity", "saturation", "blacks", "whites", "grain", "vertical_resolution", "snow", "dropout_color", "rainbow_banding", "dot_crawl_strength", "luma_noise_strength", "motion_strength", "shake_strength")));
    public static Set c;

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a() {
        /*
            io1 r0 = com.owner.tapee.TapeeApp.v
            java.lang.Object r1 = r0.q
            android.content.SharedPreferences r1 = (android.content.SharedPreferences) r1
            java.lang.Object r0 = r0.q
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0
            boolean r2 = defpackage.fz.a()
            java.lang.String r3 = "pro_upgrade_applied"
            r4 = 3
            ms[] r5 = defpackage.dy0.a
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L44
            boolean r2 = r0.getBoolean(r3, r6)
            if (r2 != 0) goto Lbd
            android.content.SharedPreferences$Editor r1 = r1.edit()
        L21:
            if (r6 >= r4) goto L35
            r2 = r5[r6]
            boolean r8 = r2.c
            if (r8 == 0) goto L32
            java.lang.Object r8 = r2.d
            java.lang.String r8 = (java.lang.String) r8
            boolean r2 = r2.b
            r1.putBoolean(r8, r2)
        L32:
            int r6 = r6 + 1
            goto L21
        L35:
            r1.apply()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r3, r7)
            r0.apply()
            return
        L44:
            boolean r2 = defpackage.fz.a()
            if (r2 != 0) goto Lbd
            io1 r2 = com.owner.tapee.TapeeApp.v
            java.lang.Object r2 = r2.q
            android.content.SharedPreferences r2 = (android.content.SharedPreferences) r2
            java.lang.String r8 = "owned_products_known"
            boolean r2 = r2.getBoolean(r8, r6)
            if (r2 != 0) goto L5a
            goto Lbd
        L5a:
            boolean r2 = r0.getBoolean(r3, r6)
            if (r2 == 0) goto L6b
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r3, r6)
            r0.apply()
        L6b:
            boolean r0 = defpackage.fz.a()
            if (r0 == 0) goto L73
        L71:
            r0 = r7
            goto L8a
        L73:
            java.lang.String[] r0 = defpackage.j20.d
            int r2 = r0.length
            r3 = r6
        L77:
            if (r3 >= r2) goto L89
            r8 = r0[r3]
            java.util.Set r9 = defpackage.fz.d()
            boolean r8 = r9.contains(r8)
            if (r8 == 0) goto L86
            goto L71
        L86:
            int r3 = r3 + 1
            goto L77
        L89:
            r0 = r6
        L8a:
            if (r6 >= r4) goto Lbd
            r2 = r5[r6]
            java.lang.Object r3 = r2.d
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = r2.b
            io1 r8 = com.owner.tapee.TapeeApp.v
            boolean r8 = r8.H(r3)
            if (r8 == 0) goto L9d
            goto Lba
        L9d:
            if (r0 == 0) goto La8
            java.lang.String r8 = "toggle_watermark"
            boolean r8 = r8.equals(r3)
            if (r8 == 0) goto La8
            goto Lba
        La8:
            r2 = r2 ^ r7
            boolean r8 = r1.getBoolean(r3, r2)
            if (r8 == r2) goto Lba
            android.content.SharedPreferences$Editor r8 = r1.edit()
            android.content.SharedPreferences$Editor r2 = r8.putBoolean(r3, r2)
            r2.apply()
        Lba:
            int r6 = r6 + 1
            goto L8a
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy0.a():void");
    }

    public static ms b(String str) {
        for (int i = 0; i < 3; i++) {
            ms msVar = a[i];
            if (((String) msVar.d).equals(str)) {
                return msVar;
            }
        }
        return null;
    }

    public static boolean c(String str) {
        return iv0.y(str) && !h("osd_layout");
    }

    public static boolean d(String str) {
        return e(str) && fz.b(str);
    }

    public static boolean e(String str) {
        return str != null && Arrays.asList(j20.d).contains(str);
    }

    public static boolean f(String str) {
        return b.contains(str) && !h(str);
    }

    public static boolean g(String str, String str2) {
        return f(str2) && !e(str);
    }

    public static boolean h(String str) {
        return fz.a() || TapeeApp.v.H(str);
    }

    public static Set i() {
        if (c == null) {
            HashSet hashSet = new HashSet(b);
            hashSet.add("unlimited_recording");
            hashSet.add("osd_layout");
            hashSet.add("camcorder_title_style");
            c = Collections.unmodifiableSet(hashSet);
        }
        return c;
    }

    public static boolean j(String str) {
        return !(h("toggle_watermark") || d(str)) || ((SharedPreferences) TapeeApp.v.q).getBoolean("toggle_watermark", true);
    }
}
