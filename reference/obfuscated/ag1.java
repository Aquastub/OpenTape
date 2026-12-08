package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ag1 {
    public static final yf1[] a = {new yf1(R.font.homevideo, "vcr", "VCR", true, false), new yf1(R.font.arimo_bold, "broadcast", "Broadcast", false, false), new yf1(R.font.yellowtail_regular, "script", "Script", false, true), new yf1(R.font.tinos_bold_italic, "classic", "Classic", false, true), new yf1(R.font.nunito_extrabold, "rounded", "Rounded", false, true), new yf1(R.font.jost_bold_italic, "retro", "Retro", false, true), new yf1(R.font.mr_dafoe_regular, "brush", "Brush", false, true), new yf1(R.font.shrikhand_regular, "groovy", "Groovy", false, true), new yf1(R.font.abril_fatface_regular, "poster", "Poster", false, true), new yf1(R.font.alfa_slab_one_regular, "slab", "Slab", false, true), new yf1(R.font.courier_prime_bold, "typewriter", "Typewriter", false, true), new yf1(R.font.limelight_regular, "deco", "Deco", false, true), new yf1(R.font.rye_regular, "western", "Western", false, true)};
    public static final zf1[] b = {e("white", -1, "White", false), e("yellow", -1453982, "Yellow", true), e("orange", -1861035, "Orange", true), e("red", -2531238, "Red", true), e("magenta", -3117642, "Magenta", true), e("purple", -6257706, "Purple", true), e("blue", -9399850, "Blue", true), e("cyan", -9648168, "Cyan", true), e("green", -8795775, "Green", true), f(-2991536, "red_white", "Red fade"), f(-2388918, "orange_white", "Orange fade"), f(-2245552, "yellow_white", "Yellow fade"), f(-10243988, "green_white", "Green fade"), f(-11030588, "cyan_white", "Cyan fade"), f(-10519092, "blue_white", "Blue fade"), f(-7574328, "purple_white", "Purple fade"), f(-3183972, "pink_white", "Pink fade")};

    public static zf1 a(String str) {
        zf1[] zf1VarArr = b;
        for (zf1 zf1Var : zf1VarArr) {
            if (zf1Var.a.equals(str)) {
                return zf1Var;
            }
        }
        return zf1VarArr[0];
    }

    public static String b(yf1 yf1Var, String str) {
        if (str == null || !yf1Var.d) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (c >= 'a' && c <= 'z') {
                charArray[i] = (char) (c - ' ');
            }
        }
        return new String(charArray);
    }

    public static int c(String str) {
        for (int i : fo.B(2)) {
            if (ev.e(i).equals(str)) {
                return i;
            }
        }
        return 1;
    }

    public static yf1 d(String str) {
        int i = 0;
        while (true) {
            yf1[] yf1VarArr = a;
            if (i >= 13) {
                return yf1VarArr[0];
            }
            yf1 yf1Var = yf1VarArr[i];
            if (yf1Var.a.equals(str)) {
                return yf1Var;
            }
            i++;
        }
    }

    public static zf1 e(String str, int i, String str2, boolean z) {
        return new zf1(str, str2, 1, new int[]{i}, null, z);
    }

    public static zf1 f(int i, String str, String str2) {
        return new zf1(str, str2, 2, new int[]{i, i, -1}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.25f, 1.0f}, true);
    }

    public static Typeface g(Context context, yf1 yf1Var) {
        Typeface create;
        Typeface a2 = e31.a(context, yf1Var.c);
        if (a2 == null || !yf1Var.d || Build.VERSION.SDK_INT < 28) {
            return a2;
        }
        create = Typeface.create(a2, 300, false);
        return create;
    }
}
