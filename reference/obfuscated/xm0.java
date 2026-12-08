package defpackage;

import android.content.SharedPreferences;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class xm0 {
    public static final n8 a;
    public static final n8 b;
    public static final n8 c;
    public static final n8 d;
    public static final n8 e;
    public static final n8 f;
    public static final n8 g;
    public static final n8 h;
    public static final n8 i;
    public static final n8 j;
    public static final n8 k;
    public static final n8 l;
    public static final n8[] m;

    static {
        n8 n8Var = new n8(19, "none", "NONE");
        a = n8Var;
        n8 n8Var2 = new n8(19, "nightvision_a", "NVIS");
        b = n8Var2;
        n8 n8Var3 = new n8(19, "night_time_a", "NITE");
        c = n8Var3;
        n8 n8Var4 = new n8(19, "night_time_b", "NIT2");
        n8 n8Var5 = new n8(19, "night_time_c", "NIT3");
        n8 n8Var6 = new n8(19, "skyline_a", "SKY");
        d = n8Var6;
        n8 n8Var7 = new n8(19, "bw_a", "BW");
        int i2 = 19;
        n8 n8Var8 = new n8(i2, "camcorder_tint", "CAM");
        e = n8Var8;
        n8 n8Var9 = new n8(i2, "01_VHS_NTSC_SP_HomeVideo_1988", "NTSC");
        f = n8Var9;
        n8 n8Var10 = new n8(i2, "02_VHS_PAL_SP_Europe_1992", "PAL");
        n8 n8Var11 = new n8(i2, "03_VHS_EP_LongPlay_Worn", "EP");
        n8 n8Var12 = new n8(i2, "04_VHS_Rental_3rdGen_Dub", "RENT");
        g = n8Var12;
        n8 n8Var13 = new n8(i2, "05_VHS_Tungsten_Party_1986", "TUNG");
        n8 n8Var14 = new n8(i2, "06_VHS_Degraded_Tape_30yrs", "WORN");
        n8 n8Var15 = new n8(19, "07_Betamax_1984", "BETA");
        h = n8Var15;
        n8 n8Var16 = new n8(19, "08_Super8_Kodachrome40", "KD40");
        n8 n8Var17 = new n8(19, "09_Super8_Ektachrome160_1979", "EK79");
        n8 n8Var18 = new n8(19, "10_Super8_Ektachrome_Faded_70s", "EK70");
        i = n8Var18;
        n8 n8Var19 = new n8(19, "11_Super8_Agfa_Moviechrome40", "AGFA");
        int i3 = 19;
        n8 n8Var20 = new n8(i3, "12_Super8_Vision3_500T_Scan", "V3");
        n8 n8Var21 = new n8(i3, "13_Super8_Projected_On_Wall", "PROJ");
        n8 n8Var22 = new n8(19, "14_Camcorder_1984_Saticon_Tube", "SATI");
        n8 n8Var23 = new n8(19, "15_Camcorder_Video8_Handycam_1989", "V8");
        int i4 = 19;
        n8 n8Var24 = new n8(i4, "16_Camcorder_VHS-C_Palmcorder_1993", "VHSC");
        j = n8Var24;
        n8 n8Var25 = new n8(i4, "17_Camcorder_Hi8_1997", "HI8");
        k = n8Var25;
        n8 n8Var26 = new n8(i4, "18_MiniDV_Sony_2001", "DV01");
        l = n8Var26;
        m = new n8[]{n8Var, n8Var9, n8Var10, n8Var11, n8Var12, n8Var13, n8Var14, n8Var15, n8Var16, n8Var17, n8Var18, n8Var19, n8Var20, n8Var21, n8Var22, n8Var23, n8Var24, n8Var25, n8Var26, new n8(i4, "19_MiniDV_CineGamma_24p_2003", "DV24"), new n8(i4, "20_DigiCam_CCD_VideoMode_2006", "CCD"), new n8(i4, "21_CameraPhone_3GP_2007", "3GP"), new n8(i4, "22_Sony_NightShot_Infrared_2000", "NSHT"), n8Var8, n8Var2, n8Var3, n8Var4, n8Var5, n8Var6, n8Var7};
    }

    public static n8 a(String str, n8 n8Var) {
        if (n8Var == null) {
            n8Var = a;
        }
        if (str != null) {
            n8 n8Var2 = null;
            String string = ((SharedPreferences) TapeeApp.v.q).getString(io1.v(str, "lut"), null);
            if (string != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= 30) {
                        break;
                    }
                    n8 n8Var3 = m[i2];
                    if (((String) n8Var3.q).equals(string)) {
                        n8Var2 = n8Var3;
                        break;
                    }
                    i2++;
                }
            }
            if (n8Var2 != null) {
                return n8Var2;
            }
        }
        return n8Var;
    }
}
