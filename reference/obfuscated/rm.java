package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class rm {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, 6);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_BANNER_SIZE_MISMATCH, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE, 13);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD, 16);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_NULL_CONTEXT, 14);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_FACEBOOK_INITIALIZATION, 11);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, 15);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_REQUIRES_UNIFIED_NATIVE_ADS, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(FacebookMediationAdapter.ERROR_REQUIRES_UNIFIED_NATIVE_ADS, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(FacebookMediationAdapter.ERROR_NULL_CONTEXT, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(FacebookMediationAdapter.ERROR_FACEBOOK_INITIALIZATION, 83);
        sparseIntArray2.append(FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT, 84);
        sparseIntArray2.append(FacebookMediationAdapter.ERROR_BANNER_SIZE_MISMATCH, 85);
        sparseIntArray2.append(FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] g(Barrier barrier, String str) {
        int i;
        Object designInformation;
        String[] split = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < split.length) {
            String trim = split[i2].trim();
            try {
                i = jz0.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, FacebookMediationAdapter.KEY_ID, context.getPackageName());
            }
            if (i == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i = ((Integer) designInformation).intValue();
            }
            iArr[i3] = i;
            i2++;
            i3++;
        }
        return i3 != split.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    public static mm h(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        mm mmVar = new mm();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? lz0.c : lz0.a);
        String[] strArr = zu0.f;
        pm pmVar = mmVar.b;
        qm qmVar = mmVar.e;
        om omVar = mmVar.c;
        nm nmVar = mmVar.d;
        int[] iArr = d;
        SparseIntArray sparseIntArray = e;
        if (z) {
            lm lmVar = new lm();
            lmVar.a = new int[10];
            lmVar.b = new int[10];
            lmVar.c = 0;
            lmVar.d = new int[10];
            lmVar.e = new float[10];
            lmVar.f = 0;
            lmVar.g = new int[5];
            lmVar.h = new String[5];
            lmVar.i = 0;
            lmVar.j = new int[4];
            lmVar.k = new boolean[4];
            lmVar.l = 0;
            omVar.getClass();
            nmVar.getClass();
            qmVar.getClass();
            int i3 = 0;
            for (int indexCount = obtainStyledAttributes.getIndexCount(); i3 < indexCount; indexCount = i2) {
                int index = obtainStyledAttributes.getIndex(i3);
                int i4 = i3;
                switch (f.get(index)) {
                    case 2:
                        i2 = indexCount;
                        lmVar.b(2, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.I));
                        continue;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = indexCount;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        i2 = indexCount;
                        lmVar.c(5, obtainStyledAttributes.getString(index));
                        continue;
                    case 6:
                        i2 = indexCount;
                        lmVar.b(6, obtainStyledAttributes.getDimensionPixelOffset(index, nmVar.C));
                        break;
                    case 7:
                        i2 = indexCount;
                        lmVar.b(7, obtainStyledAttributes.getDimensionPixelOffset(index, nmVar.D));
                        break;
                    case 8:
                        i2 = indexCount;
                        lmVar.b(8, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.J));
                        break;
                    case 11:
                        i2 = indexCount;
                        lmVar.b(11, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.P));
                        break;
                    case 12:
                        i2 = indexCount;
                        lmVar.b(12, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.Q));
                        break;
                    case 13:
                        i2 = indexCount;
                        lmVar.b(13, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.M));
                        break;
                    case 14:
                        i2 = indexCount;
                        lmVar.b(14, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.O));
                        break;
                    case 15:
                        i2 = indexCount;
                        lmVar.b(15, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.R));
                        break;
                    case 16:
                        i2 = indexCount;
                        lmVar.b(16, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.N));
                        break;
                    case 17:
                        i2 = indexCount;
                        lmVar.b(17, obtainStyledAttributes.getDimensionPixelOffset(index, nmVar.d));
                        break;
                    case 18:
                        i2 = indexCount;
                        lmVar.b(18, obtainStyledAttributes.getDimensionPixelOffset(index, nmVar.e));
                        break;
                    case 19:
                        i2 = indexCount;
                        lmVar.a(19, obtainStyledAttributes.getFloat(index, nmVar.f));
                        break;
                    case 20:
                        i2 = indexCount;
                        lmVar.a(20, obtainStyledAttributes.getFloat(index, nmVar.w));
                        break;
                    case 21:
                        i2 = indexCount;
                        lmVar.b(21, obtainStyledAttributes.getLayoutDimension(index, nmVar.c));
                        break;
                    case 22:
                        i2 = indexCount;
                        lmVar.b(22, iArr[obtainStyledAttributes.getInt(index, pmVar.a)]);
                        break;
                    case 23:
                        i2 = indexCount;
                        lmVar.b(23, obtainStyledAttributes.getLayoutDimension(index, nmVar.b));
                        break;
                    case 24:
                        i2 = indexCount;
                        lmVar.b(24, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.F));
                        break;
                    case 27:
                        i2 = indexCount;
                        lmVar.b(27, obtainStyledAttributes.getInt(index, nmVar.E));
                        break;
                    case 28:
                        i2 = indexCount;
                        lmVar.b(28, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.G));
                        break;
                    case 31:
                        i2 = indexCount;
                        lmVar.b(31, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.K));
                        break;
                    case 34:
                        i2 = indexCount;
                        lmVar.b(34, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.H));
                        break;
                    case 37:
                        i2 = indexCount;
                        lmVar.a(37, obtainStyledAttributes.getFloat(index, nmVar.x));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                        i2 = indexCount;
                        int resourceId = obtainStyledAttributes.getResourceId(index, mmVar.a);
                        mmVar.a = resourceId;
                        lmVar.b(38, resourceId);
                        break;
                    case 39:
                        i2 = indexCount;
                        lmVar.a(39, obtainStyledAttributes.getFloat(index, nmVar.U));
                        break;
                    case 40:
                        i2 = indexCount;
                        lmVar.a(40, obtainStyledAttributes.getFloat(index, nmVar.T));
                        break;
                    case 41:
                        i2 = indexCount;
                        lmVar.b(41, obtainStyledAttributes.getInt(index, nmVar.V));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SAVED_OPERATIVE_EVENT_SENT_VALUE:
                        i2 = indexCount;
                        lmVar.b(42, obtainStyledAttributes.getInt(index, nmVar.W));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                        i2 = indexCount;
                        lmVar.a(43, obtainStyledAttributes.getFloat(index, pmVar.c));
                        break;
                    case 44:
                        i2 = indexCount;
                        lmVar.d(44, true);
                        lmVar.a(44, obtainStyledAttributes.getDimension(index, qmVar.m));
                        break;
                    case 45:
                        i2 = indexCount;
                        lmVar.a(45, obtainStyledAttributes.getFloat(index, qmVar.b));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                        i2 = indexCount;
                        lmVar.a(46, obtainStyledAttributes.getFloat(index, qmVar.c));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                        i2 = indexCount;
                        lmVar.a(47, obtainStyledAttributes.getFloat(index, qmVar.d));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                        i2 = indexCount;
                        lmVar.a(48, obtainStyledAttributes.getFloat(index, qmVar.e));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                        i2 = indexCount;
                        lmVar.a(49, obtainStyledAttributes.getDimension(index, qmVar.f));
                        break;
                    case 50:
                        i2 = indexCount;
                        lmVar.a(50, obtainStyledAttributes.getDimension(index, qmVar.g));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                        i2 = indexCount;
                        lmVar.a(51, obtainStyledAttributes.getDimension(index, qmVar.i));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                        i2 = indexCount;
                        lmVar.a(52, obtainStyledAttributes.getDimension(index, qmVar.j));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                        i2 = indexCount;
                        lmVar.a(53, obtainStyledAttributes.getDimension(index, qmVar.k));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                        i2 = indexCount;
                        lmVar.b(54, obtainStyledAttributes.getInt(index, nmVar.X));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                        i2 = indexCount;
                        lmVar.b(55, obtainStyledAttributes.getInt(index, nmVar.Y));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                        i2 = indexCount;
                        lmVar.b(56, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.Z));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                        i2 = indexCount;
                        lmVar.b(57, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.a0));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                        i2 = indexCount;
                        lmVar.b(58, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.b0));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                        i2 = indexCount;
                        lmVar.b(59, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.c0));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                        i2 = indexCount;
                        lmVar.a(60, obtainStyledAttributes.getFloat(index, qmVar.a));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                        i2 = indexCount;
                        lmVar.b(62, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.A));
                        break;
                    case 63:
                        i2 = indexCount;
                        lmVar.a(63, obtainStyledAttributes.getFloat(index, nmVar.B));
                        break;
                    case 64:
                        i2 = indexCount;
                        lmVar.b(64, m(obtainStyledAttributes, index, omVar.a));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                        i2 = indexCount;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            lmVar.c(65, obtainStyledAttributes.getString(index));
                            break;
                        } else {
                            lmVar.c(65, strArr[obtainStyledAttributes.getInteger(index, 0)]);
                            break;
                        }
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                        i2 = indexCount;
                        lmVar.b(66, obtainStyledAttributes.getInt(index, 0));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                        i2 = indexCount;
                        lmVar.a(67, obtainStyledAttributes.getFloat(index, omVar.e));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                        i2 = indexCount;
                        lmVar.a(68, obtainStyledAttributes.getFloat(index, pmVar.d));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE_VALUE:
                        i2 = indexCount;
                        lmVar.a(69, obtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_STARTED_VALUE:
                        i2 = indexCount;
                        lmVar.a(70, obtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME_VALUE:
                        i2 = indexCount;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_STARTED_VALUE:
                        i2 = indexCount;
                        lmVar.b(72, obtainStyledAttributes.getInt(index, nmVar.f0));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME_VALUE:
                        i2 = indexCount;
                        lmVar.b(73, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.g0));
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_FAILURE_TIME_VALUE:
                        i2 = indexCount;
                        lmVar.c(74, obtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i2 = indexCount;
                        lmVar.d(75, obtainStyledAttributes.getBoolean(index, nmVar.n0));
                        break;
                    case 76:
                        i2 = indexCount;
                        lmVar.b(76, obtainStyledAttributes.getInt(index, omVar.c));
                        break;
                    case 77:
                        i2 = indexCount;
                        lmVar.c(77, obtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i2 = indexCount;
                        lmVar.b(78, obtainStyledAttributes.getInt(index, pmVar.b));
                        break;
                    case 79:
                        i2 = indexCount;
                        lmVar.a(79, obtainStyledAttributes.getFloat(index, omVar.d));
                        break;
                    case 80:
                        i2 = indexCount;
                        lmVar.d(80, obtainStyledAttributes.getBoolean(index, nmVar.l0));
                        break;
                    case 81:
                        i2 = indexCount;
                        lmVar.d(81, obtainStyledAttributes.getBoolean(index, nmVar.m0));
                        break;
                    case 82:
                        i2 = indexCount;
                        lmVar.b(82, obtainStyledAttributes.getInteger(index, omVar.b));
                        break;
                    case 83:
                        i2 = indexCount;
                        lmVar.b(83, m(obtainStyledAttributes, index, qmVar.h));
                        break;
                    case 84:
                        i2 = indexCount;
                        lmVar.b(84, obtainStyledAttributes.getInteger(index, omVar.g));
                        break;
                    case 85:
                        i2 = indexCount;
                        lmVar.a(85, obtainStyledAttributes.getFloat(index, omVar.f));
                        break;
                    case 86:
                        i2 = indexCount;
                        int i5 = obtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                            omVar.i = resourceId2;
                            lmVar.b(89, resourceId2);
                            if (omVar.i != -1) {
                                lmVar.b(88, -2);
                                break;
                            }
                        } else if (i5 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            omVar.h = string;
                            lmVar.c(90, string);
                            if (omVar.h.indexOf("/") > 0) {
                                int resourceId3 = obtainStyledAttributes.getResourceId(index, -1);
                                omVar.i = resourceId3;
                                lmVar.b(89, resourceId3);
                                lmVar.b(88, -2);
                                break;
                            } else {
                                lmVar.b(88, -1);
                                break;
                            }
                        } else {
                            lmVar.b(88, obtainStyledAttributes.getInteger(index, omVar.i));
                            break;
                        }
                        break;
                    case 87:
                        i2 = indexCount;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i2 = indexCount;
                        lmVar.b(93, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.L));
                        break;
                    case 94:
                        i2 = indexCount;
                        lmVar.b(94, obtainStyledAttributes.getDimensionPixelSize(index, nmVar.S));
                        break;
                    case 95:
                        i2 = indexCount;
                        n(lmVar, obtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i2 = indexCount;
                        n(lmVar, obtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i2 = indexCount;
                        lmVar.b(97, obtainStyledAttributes.getInt(index, nmVar.o0));
                        break;
                    case 98:
                        i2 = indexCount;
                        int i6 = zq0.p;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            mmVar.a = obtainStyledAttributes.getResourceId(index, mmVar.a);
                            break;
                        }
                    case 99:
                        i2 = indexCount;
                        lmVar.d(99, obtainStyledAttributes.getBoolean(index, nmVar.g));
                        break;
                }
                i3 = i4 + 1;
            }
        } else {
            int i7 = 0;
            for (int indexCount2 = obtainStyledAttributes.getIndexCount(); i7 < indexCount2; indexCount2 = i) {
                int index2 = obtainStyledAttributes.getIndex(i7);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        omVar.getClass();
                        nmVar.getClass();
                        qmVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        nmVar.p = m(obtainStyledAttributes, index2, nmVar.p);
                        continue;
                    case 2:
                        i = indexCount2;
                        nmVar.I = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.I);
                        continue;
                    case 3:
                        i = indexCount2;
                        nmVar.o = m(obtainStyledAttributes, index2, nmVar.o);
                        continue;
                    case 4:
                        i = indexCount2;
                        nmVar.n = m(obtainStyledAttributes, index2, nmVar.n);
                        continue;
                    case 5:
                        i = indexCount2;
                        nmVar.y = obtainStyledAttributes.getString(index2);
                        continue;
                    case 6:
                        i = indexCount2;
                        nmVar.C = obtainStyledAttributes.getDimensionPixelOffset(index2, nmVar.C);
                        continue;
                    case 7:
                        i = indexCount2;
                        nmVar.D = obtainStyledAttributes.getDimensionPixelOffset(index2, nmVar.D);
                        continue;
                    case 8:
                        i = indexCount2;
                        nmVar.J = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.J);
                        continue;
                    case 9:
                        i = indexCount2;
                        nmVar.v = m(obtainStyledAttributes, index2, nmVar.v);
                        continue;
                    case 10:
                        i = indexCount2;
                        nmVar.u = m(obtainStyledAttributes, index2, nmVar.u);
                        continue;
                    case 11:
                        i = indexCount2;
                        nmVar.P = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.P);
                        continue;
                    case 12:
                        i = indexCount2;
                        nmVar.Q = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.Q);
                        continue;
                    case 13:
                        i = indexCount2;
                        nmVar.M = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.M);
                        continue;
                    case 14:
                        i = indexCount2;
                        nmVar.O = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.O);
                        continue;
                    case 15:
                        i = indexCount2;
                        nmVar.R = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.R);
                        continue;
                    case 16:
                        i = indexCount2;
                        nmVar.N = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.N);
                        continue;
                    case 17:
                        i = indexCount2;
                        nmVar.d = obtainStyledAttributes.getDimensionPixelOffset(index2, nmVar.d);
                        continue;
                    case 18:
                        i = indexCount2;
                        nmVar.e = obtainStyledAttributes.getDimensionPixelOffset(index2, nmVar.e);
                        continue;
                    case 19:
                        i = indexCount2;
                        nmVar.f = obtainStyledAttributes.getFloat(index2, nmVar.f);
                        continue;
                    case 20:
                        i = indexCount2;
                        nmVar.w = obtainStyledAttributes.getFloat(index2, nmVar.w);
                        continue;
                    case 21:
                        i = indexCount2;
                        nmVar.c = obtainStyledAttributes.getLayoutDimension(index2, nmVar.c);
                        continue;
                    case 22:
                        i = indexCount2;
                        int i8 = obtainStyledAttributes.getInt(index2, pmVar.a);
                        pmVar.a = i8;
                        pmVar.a = iArr[i8];
                        continue;
                    case 23:
                        i = indexCount2;
                        nmVar.b = obtainStyledAttributes.getLayoutDimension(index2, nmVar.b);
                        continue;
                    case 24:
                        i = indexCount2;
                        nmVar.F = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.F);
                        continue;
                    case 25:
                        i = indexCount2;
                        nmVar.h = m(obtainStyledAttributes, index2, nmVar.h);
                        continue;
                    case 26:
                        i = indexCount2;
                        nmVar.i = m(obtainStyledAttributes, index2, nmVar.i);
                        continue;
                    case 27:
                        i = indexCount2;
                        nmVar.E = obtainStyledAttributes.getInt(index2, nmVar.E);
                        continue;
                    case 28:
                        i = indexCount2;
                        nmVar.G = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.G);
                        continue;
                    case 29:
                        i = indexCount2;
                        nmVar.j = m(obtainStyledAttributes, index2, nmVar.j);
                        continue;
                    case 30:
                        i = indexCount2;
                        nmVar.k = m(obtainStyledAttributes, index2, nmVar.k);
                        continue;
                    case 31:
                        i = indexCount2;
                        nmVar.K = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.K);
                        continue;
                    case 32:
                        i = indexCount2;
                        nmVar.s = m(obtainStyledAttributes, index2, nmVar.s);
                        continue;
                    case 33:
                        i = indexCount2;
                        nmVar.t = m(obtainStyledAttributes, index2, nmVar.t);
                        continue;
                    case 34:
                        i = indexCount2;
                        nmVar.H = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.H);
                        continue;
                    case 35:
                        i = indexCount2;
                        nmVar.m = m(obtainStyledAttributes, index2, nmVar.m);
                        continue;
                    case 36:
                        i = indexCount2;
                        nmVar.l = m(obtainStyledAttributes, index2, nmVar.l);
                        continue;
                    case 37:
                        i = indexCount2;
                        nmVar.x = obtainStyledAttributes.getFloat(index2, nmVar.x);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                        i = indexCount2;
                        mmVar.a = obtainStyledAttributes.getResourceId(index2, mmVar.a);
                        continue;
                    case 39:
                        i = indexCount2;
                        nmVar.U = obtainStyledAttributes.getFloat(index2, nmVar.U);
                        continue;
                    case 40:
                        i = indexCount2;
                        nmVar.T = obtainStyledAttributes.getFloat(index2, nmVar.T);
                        continue;
                    case 41:
                        i = indexCount2;
                        nmVar.V = obtainStyledAttributes.getInt(index2, nmVar.V);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SAVED_OPERATIVE_EVENT_SENT_VALUE:
                        i = indexCount2;
                        nmVar.W = obtainStyledAttributes.getInt(index2, nmVar.W);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                        i = indexCount2;
                        pmVar.c = obtainStyledAttributes.getFloat(index2, pmVar.c);
                        continue;
                    case 44:
                        i = indexCount2;
                        qmVar.l = true;
                        qmVar.m = obtainStyledAttributes.getDimension(index2, qmVar.m);
                        continue;
                    case 45:
                        i = indexCount2;
                        qmVar.b = obtainStyledAttributes.getFloat(index2, qmVar.b);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                        i = indexCount2;
                        qmVar.c = obtainStyledAttributes.getFloat(index2, qmVar.c);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                        i = indexCount2;
                        qmVar.d = obtainStyledAttributes.getFloat(index2, qmVar.d);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                        i = indexCount2;
                        qmVar.e = obtainStyledAttributes.getFloat(index2, qmVar.e);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                        i = indexCount2;
                        qmVar.f = obtainStyledAttributes.getDimension(index2, qmVar.f);
                        continue;
                    case 50:
                        i = indexCount2;
                        qmVar.g = obtainStyledAttributes.getDimension(index2, qmVar.g);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                        i = indexCount2;
                        qmVar.i = obtainStyledAttributes.getDimension(index2, qmVar.i);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                        i = indexCount2;
                        qmVar.j = obtainStyledAttributes.getDimension(index2, qmVar.j);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                        i = indexCount2;
                        qmVar.k = obtainStyledAttributes.getDimension(index2, qmVar.k);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                        i = indexCount2;
                        nmVar.X = obtainStyledAttributes.getInt(index2, nmVar.X);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                        i = indexCount2;
                        nmVar.Y = obtainStyledAttributes.getInt(index2, nmVar.Y);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                        i = indexCount2;
                        nmVar.Z = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.Z);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                        i = indexCount2;
                        nmVar.a0 = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.a0);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                        i = indexCount2;
                        nmVar.b0 = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.b0);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                        i = indexCount2;
                        nmVar.c0 = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.c0);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                        i = indexCount2;
                        qmVar.a = obtainStyledAttributes.getFloat(index2, qmVar.a);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                        i = indexCount2;
                        nmVar.z = m(obtainStyledAttributes, index2, nmVar.z);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                        i = indexCount2;
                        nmVar.A = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.A);
                        continue;
                    case 63:
                        i = indexCount2;
                        nmVar.B = obtainStyledAttributes.getFloat(index2, nmVar.B);
                        continue;
                    case 64:
                        i = indexCount2;
                        omVar.a = m(obtainStyledAttributes, index2, omVar.a);
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                        i = indexCount2;
                        if (obtainStyledAttributes.peekValue(index2).type == 3) {
                            obtainStyledAttributes.getString(index2);
                            omVar.getClass();
                            break;
                        } else {
                            String str = strArr[obtainStyledAttributes.getInteger(index2, 0)];
                            omVar.getClass();
                            break;
                        }
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                        i = indexCount2;
                        obtainStyledAttributes.getInt(index2, 0);
                        omVar.getClass();
                        continue;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                        i = indexCount2;
                        omVar.e = obtainStyledAttributes.getFloat(index2, omVar.e);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                        i = indexCount2;
                        pmVar.d = obtainStyledAttributes.getFloat(index2, pmVar.d);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE_VALUE:
                        i = indexCount2;
                        nmVar.d0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_STARTED_VALUE:
                        i = indexCount2;
                        nmVar.e0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME_VALUE:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_STARTED_VALUE:
                        i = indexCount2;
                        nmVar.f0 = obtainStyledAttributes.getInt(index2, nmVar.f0);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME_VALUE:
                        i = indexCount2;
                        nmVar.g0 = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.g0);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_FAILURE_TIME_VALUE:
                        i = indexCount2;
                        nmVar.j0 = obtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i = indexCount2;
                        nmVar.n0 = obtainStyledAttributes.getBoolean(index2, nmVar.n0);
                        break;
                    case 76:
                        i = indexCount2;
                        omVar.c = obtainStyledAttributes.getInt(index2, omVar.c);
                        break;
                    case 77:
                        i = indexCount2;
                        nmVar.k0 = obtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i = indexCount2;
                        pmVar.b = obtainStyledAttributes.getInt(index2, pmVar.b);
                        break;
                    case 79:
                        i = indexCount2;
                        omVar.d = obtainStyledAttributes.getFloat(index2, omVar.d);
                        break;
                    case 80:
                        i = indexCount2;
                        nmVar.l0 = obtainStyledAttributes.getBoolean(index2, nmVar.l0);
                        break;
                    case 81:
                        i = indexCount2;
                        nmVar.m0 = obtainStyledAttributes.getBoolean(index2, nmVar.m0);
                        break;
                    case 82:
                        i = indexCount2;
                        omVar.b = obtainStyledAttributes.getInteger(index2, omVar.b);
                        break;
                    case 83:
                        i = indexCount2;
                        qmVar.h = m(obtainStyledAttributes, index2, qmVar.h);
                        break;
                    case 84:
                        i = indexCount2;
                        omVar.g = obtainStyledAttributes.getInteger(index2, omVar.g);
                        break;
                    case 85:
                        i = indexCount2;
                        omVar.f = obtainStyledAttributes.getFloat(index2, omVar.f);
                        break;
                    case 86:
                        i = indexCount2;
                        int i9 = obtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            omVar.i = obtainStyledAttributes.getResourceId(index2, -1);
                            break;
                        } else if (i9 == 3) {
                            String string2 = obtainStyledAttributes.getString(index2);
                            omVar.h = string2;
                            if (string2.indexOf("/") > 0) {
                                omVar.i = obtainStyledAttributes.getResourceId(index2, -1);
                                break;
                            }
                        } else {
                            obtainStyledAttributes.getInteger(index2, omVar.i);
                            break;
                        }
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 91:
                        i = indexCount2;
                        nmVar.q = m(obtainStyledAttributes, index2, nmVar.q);
                        break;
                    case 92:
                        i = indexCount2;
                        nmVar.r = m(obtainStyledAttributes, index2, nmVar.r);
                        break;
                    case 93:
                        i = indexCount2;
                        nmVar.L = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.L);
                        break;
                    case 94:
                        i = indexCount2;
                        nmVar.S = obtainStyledAttributes.getDimensionPixelSize(index2, nmVar.S);
                        break;
                    case 95:
                        i = indexCount2;
                        n(nmVar, obtainStyledAttributes, index2, 0);
                        continue;
                    case 96:
                        i = indexCount2;
                        n(nmVar, obtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        nmVar.o0 = obtainStyledAttributes.getInt(index2, nmVar.o0);
                        break;
                }
                i7++;
            }
            if (nmVar.j0 != null) {
                nmVar.i0 = null;
            }
        }
        obtainStyledAttributes.recycle();
        return mmVar;
    }

    public static int m(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void n(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm.n(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void o(dm dmVar, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i = -1;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                i = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : -1;
                r2 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                    String substring2 = str.substring(r2);
                    if (substring2.length() > 0) {
                        Float.parseFloat(substring2);
                    }
                } else {
                    String substring3 = str.substring(r2, indexOf2);
                    String substring4 = str.substring(indexOf2 + 1);
                    if (substring3.length() > 0 && substring4.length() > 0) {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && parseFloat2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            if (i == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        dmVar.G = str;
    }

    public static String p(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(ConstraintLayout constraintLayout) {
        b(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void b(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        HashMap hashMap;
        String str;
        rm rmVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = rmVar.c;
        HashSet hashSet2 = new HashSet(hashMap2.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!hashMap2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = "UNKNOWN";
                }
                sb.append(str);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (rmVar.b && id == -1) {
                    t0.r("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (hashMap2.containsKey(Integer.valueOf(id))) {
                        hashSet2.remove(Integer.valueOf(id));
                        mm mmVar = (mm) hashMap2.get(Integer.valueOf(id));
                        if (mmVar != null) {
                            pm pmVar = mmVar.b;
                            nm nmVar = mmVar.d;
                            qm qmVar = mmVar.e;
                            if (childAt instanceof Barrier) {
                                nmVar.h0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(nmVar.f0);
                                barrier.setMargin(nmVar.g0);
                                barrier.setAllowsGoneWidget(nmVar.n0);
                                int[] iArr = nmVar.i0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str2 = nmVar.j0;
                                    if (str2 != null) {
                                        int[] g = g(barrier, str2);
                                        nmVar.i0 = g;
                                        barrier.setReferencedIds(g);
                                    }
                                }
                            }
                            dm dmVar = (dm) childAt.getLayoutParams();
                            dmVar.a();
                            mmVar.a(dmVar);
                            HashMap hashMap3 = mmVar.f;
                            Class<?> cls = childAt.getClass();
                            for (String str3 : hashMap3.keySet()) {
                                xl xlVar = (xl) hashMap3.get(str3);
                                HashSet hashSet3 = hashSet2;
                                String l = !xlVar.a ? fo.l("set", str3) : str3;
                                int i3 = i2;
                                try {
                                    int A = fo.A(xlVar.b);
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    switch (A) {
                                        case 0:
                                            hashMap = hashMap3;
                                            cls.getMethod(l, cls3).invoke(childAt, Integer.valueOf(xlVar.c));
                                            break;
                                        case 1:
                                            hashMap = hashMap3;
                                            cls.getMethod(l, cls2).invoke(childAt, Float.valueOf(xlVar.d));
                                            break;
                                        case 2:
                                            hashMap = hashMap3;
                                            cls.getMethod(l, cls3).invoke(childAt, Integer.valueOf(xlVar.g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(l, Drawable.class);
                                            hashMap = hashMap3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(xlVar.g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                StringBuilder v = fo.v(" Custom Attribute \"", str3, "\" not found on ");
                                                v.append(cls.getName());
                                                Log.e("TransitionLayout", v.toString(), e);
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            } catch (NoSuchMethodException e3) {
                                                e = e3;
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + l, e);
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            } catch (InvocationTargetException e4) {
                                                e = e4;
                                                StringBuilder v2 = fo.v(" Custom Attribute \"", str3, "\" not found on ");
                                                v2.append(cls.getName());
                                                Log.e("TransitionLayout", v2.toString(), e);
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            }
                                        case 4:
                                            cls.getMethod(l, CharSequence.class).invoke(childAt, xlVar.e);
                                            hashMap = hashMap3;
                                            break;
                                        case 5:
                                            cls.getMethod(l, Boolean.TYPE).invoke(childAt, Boolean.valueOf(xlVar.f));
                                            hashMap = hashMap3;
                                            break;
                                        case 6:
                                            cls.getMethod(l, cls2).invoke(childAt, Float.valueOf(xlVar.d));
                                            hashMap = hashMap3;
                                            break;
                                        case 7:
                                            cls.getMethod(l, cls3).invoke(childAt, Integer.valueOf(xlVar.c));
                                            hashMap = hashMap3;
                                            break;
                                        default:
                                            hashMap = hashMap3;
                                            break;
                                    }
                                } catch (IllegalAccessException e5) {
                                    e = e5;
                                    hashMap = hashMap3;
                                } catch (NoSuchMethodException e6) {
                                    e = e6;
                                    hashMap = hashMap3;
                                } catch (InvocationTargetException e7) {
                                    e = e7;
                                    hashMap = hashMap3;
                                }
                                hashSet2 = hashSet3;
                                i2 = i3;
                                hashMap3 = hashMap;
                            }
                            hashSet = hashSet2;
                            i = i2;
                            childAt.setLayoutParams(dmVar);
                            if (pmVar.b == 0) {
                                childAt.setVisibility(pmVar.a);
                            }
                            childAt.setAlpha(pmVar.c);
                            childAt.setRotation(qmVar.a);
                            childAt.setRotationX(qmVar.b);
                            childAt.setRotationY(qmVar.c);
                            childAt.setScaleX(qmVar.d);
                            childAt.setScaleY(qmVar.e);
                            if (qmVar.h != -1) {
                                if (((View) childAt.getParent()).findViewById(qmVar.h) != null) {
                                    float bottom = (r0.getBottom() + r0.getTop()) / 2.0f;
                                    float right = (r0.getRight() + r0.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(qmVar.f)) {
                                    childAt.setPivotX(qmVar.f);
                                }
                                if (!Float.isNaN(qmVar.g)) {
                                    childAt.setPivotY(qmVar.g);
                                }
                            }
                            childAt.setTranslationX(qmVar.i);
                            childAt.setTranslationY(qmVar.j);
                            childAt.setTranslationZ(qmVar.k);
                            if (qmVar.l) {
                                childAt.setElevation(qmVar.m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i2;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                    i2 = i + 1;
                    rmVar = this;
                    hashSet2 = hashSet;
                }
            }
            hashSet = hashSet2;
            i = i2;
            i2 = i + 1;
            rmVar = this;
            hashSet2 = hashSet;
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            mm mmVar2 = (mm) hashMap2.get(num);
            if (mmVar2 != null) {
                nm nmVar2 = mmVar2.d;
                if (nmVar2.h0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = nmVar2.i0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str4 = nmVar2.j0;
                        if (str4 != null) {
                            int[] g2 = g(barrier2, str4);
                            nmVar2.i0 = g2;
                            barrier2.setReferencedIds(g2);
                        }
                    }
                    barrier2.setType(nmVar2.f0);
                    barrier2.setMargin(nmVar2.g0);
                    dm generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.i();
                    mmVar2.a(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (nmVar2.a) {
                    View sa0Var = new sa0(constraintLayout.getContext());
                    sa0Var.setId(num.intValue());
                    dm generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    mmVar2.a(generateDefaultLayoutParams2);
                    constraintLayout.addView(sa0Var, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof bm) {
                ((bm) childAt2).e(constraintLayout);
            }
        }
    }

    public final void c(Context context, int i) {
        d((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    public final void d(ConstraintLayout constraintLayout) {
        int i;
        HashMap hashMap;
        int i2;
        rm rmVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = rmVar.c;
        hashMap2.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            dm dmVar = (dm) childAt.getLayoutParams();
            int id = childAt.getId();
            if (rmVar.b && id == -1) {
                t0.r("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!hashMap2.containsKey(Integer.valueOf(id))) {
                hashMap2.put(Integer.valueOf(id), new mm());
            }
            mm mmVar = (mm) hashMap2.get(Integer.valueOf(id));
            if (mmVar == null) {
                i = childCount;
                hashMap = hashMap2;
                i2 = i3;
            } else {
                pm pmVar = mmVar.b;
                nm nmVar = mmVar.d;
                qm qmVar = mmVar.e;
                i = childCount;
                HashMap hashMap3 = new HashMap();
                hashMap = hashMap2;
                Class<?> cls = childAt.getClass();
                i2 = i3;
                HashMap hashMap4 = rmVar.a;
                for (String str : hashMap4.keySet()) {
                    xl xlVar = (xl) hashMap4.get(str);
                    HashMap hashMap5 = hashMap4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            hashMap3.put(str, new xl(xlVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            hashMap3.put(str, new xl(xlVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder v = fo.v(" Custom Attribute \"", str, "\" not found on ");
                        v.append(cls.getName());
                        Log.e("TransitionLayout", v.toString(), e2);
                    } catch (NoSuchMethodException e3) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder v2 = fo.v(" Custom Attribute \"", str, "\" not found on ");
                        v2.append(cls.getName());
                        Log.e("TransitionLayout", v2.toString(), e4);
                    }
                    hashMap4 = hashMap5;
                }
                mmVar.f = hashMap3;
                mmVar.a = id;
                nmVar.h = dmVar.e;
                nmVar.i = dmVar.f;
                nmVar.j = dmVar.g;
                nmVar.k = dmVar.h;
                nmVar.l = dmVar.i;
                nmVar.m = dmVar.j;
                nmVar.n = dmVar.k;
                nmVar.o = dmVar.l;
                nmVar.p = dmVar.m;
                nmVar.q = dmVar.n;
                nmVar.r = dmVar.o;
                nmVar.s = dmVar.s;
                nmVar.t = dmVar.t;
                nmVar.u = dmVar.u;
                nmVar.v = dmVar.v;
                nmVar.w = dmVar.E;
                nmVar.x = dmVar.F;
                nmVar.y = dmVar.G;
                nmVar.z = dmVar.p;
                nmVar.A = dmVar.q;
                nmVar.B = dmVar.r;
                nmVar.C = dmVar.T;
                nmVar.D = dmVar.U;
                nmVar.E = dmVar.V;
                nmVar.f = dmVar.c;
                nmVar.d = dmVar.a;
                nmVar.e = dmVar.b;
                nmVar.b = ((ViewGroup.MarginLayoutParams) dmVar).width;
                nmVar.c = ((ViewGroup.MarginLayoutParams) dmVar).height;
                nmVar.F = ((ViewGroup.MarginLayoutParams) dmVar).leftMargin;
                nmVar.G = ((ViewGroup.MarginLayoutParams) dmVar).rightMargin;
                nmVar.H = ((ViewGroup.MarginLayoutParams) dmVar).topMargin;
                nmVar.I = ((ViewGroup.MarginLayoutParams) dmVar).bottomMargin;
                nmVar.L = dmVar.D;
                nmVar.T = dmVar.I;
                nmVar.U = dmVar.H;
                nmVar.W = dmVar.K;
                nmVar.V = dmVar.J;
                nmVar.l0 = dmVar.W;
                nmVar.m0 = dmVar.X;
                nmVar.X = dmVar.L;
                nmVar.Y = dmVar.M;
                nmVar.Z = dmVar.P;
                nmVar.a0 = dmVar.Q;
                nmVar.b0 = dmVar.N;
                nmVar.c0 = dmVar.O;
                nmVar.d0 = dmVar.R;
                nmVar.e0 = dmVar.S;
                nmVar.k0 = dmVar.Y;
                nmVar.N = dmVar.x;
                nmVar.P = dmVar.z;
                nmVar.M = dmVar.w;
                nmVar.O = dmVar.y;
                nmVar.R = dmVar.A;
                nmVar.Q = dmVar.B;
                nmVar.S = dmVar.C;
                nmVar.o0 = dmVar.Z;
                nmVar.J = dmVar.getMarginEnd();
                nmVar.K = dmVar.getMarginStart();
                pmVar.a = childAt.getVisibility();
                pmVar.c = childAt.getAlpha();
                qmVar.a = childAt.getRotation();
                qmVar.b = childAt.getRotationX();
                qmVar.c = childAt.getRotationY();
                qmVar.d = childAt.getScaleX();
                qmVar.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    qmVar.f = pivotX;
                    qmVar.g = pivotY;
                }
                qmVar.i = childAt.getTranslationX();
                qmVar.j = childAt.getTranslationY();
                qmVar.k = childAt.getTranslationZ();
                if (qmVar.l) {
                    qmVar.m = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    nmVar.n0 = barrier.getAllowsGoneWidget();
                    nmVar.i0 = barrier.getReferencedIds();
                    nmVar.f0 = barrier.getType();
                    nmVar.g0 = barrier.getMargin();
                }
            }
            i3 = i2 + 1;
            rmVar = this;
            childCount = i;
            hashMap2 = hashMap;
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.c;
        if (!hashMap.containsKey(valueOf)) {
            hashMap.put(Integer.valueOf(i), new mm());
        }
        mm mmVar = (mm) hashMap.get(Integer.valueOf(i));
        if (mmVar == null) {
        }
        nm nmVar = mmVar.d;
        switch (i2) {
            case 1:
                if (i4 != 1) {
                    if (i4 != 2) {
                        te0.r(p(i4), " undefined", "left to ");
                        break;
                    } else {
                        nmVar.i = i3;
                        nmVar.h = -1;
                        break;
                    }
                } else {
                    nmVar.h = i3;
                    nmVar.i = -1;
                    break;
                }
            case 2:
                if (i4 != 1) {
                    if (i4 != 2) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.k = i3;
                        nmVar.j = -1;
                        break;
                    }
                } else {
                    nmVar.j = i3;
                    nmVar.k = -1;
                    break;
                }
            case 3:
                if (i4 != 3) {
                    if (i4 != 4) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.m = i3;
                        nmVar.l = -1;
                        nmVar.p = -1;
                        nmVar.q = -1;
                        nmVar.r = -1;
                        break;
                    }
                } else {
                    nmVar.l = i3;
                    nmVar.m = -1;
                    nmVar.p = -1;
                    nmVar.q = -1;
                    nmVar.r = -1;
                    break;
                }
            case 4:
                if (i4 != 4) {
                    if (i4 != 3) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.n = i3;
                        nmVar.o = -1;
                        nmVar.p = -1;
                        nmVar.q = -1;
                        nmVar.r = -1;
                        break;
                    }
                } else {
                    nmVar.o = i3;
                    nmVar.n = -1;
                    nmVar.p = -1;
                    nmVar.q = -1;
                    nmVar.r = -1;
                    break;
                }
            case 5:
                if (i4 != 5) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            te0.r(p(i4), " undefined", "right to ");
                            break;
                        } else {
                            nmVar.r = i3;
                            nmVar.o = -1;
                            nmVar.n = -1;
                            nmVar.l = -1;
                            nmVar.m = -1;
                            break;
                        }
                    } else {
                        nmVar.q = i3;
                        nmVar.o = -1;
                        nmVar.n = -1;
                        nmVar.l = -1;
                        nmVar.m = -1;
                        break;
                    }
                } else {
                    nmVar.p = i3;
                    nmVar.o = -1;
                    nmVar.n = -1;
                    nmVar.l = -1;
                    nmVar.m = -1;
                    break;
                }
            case 6:
                if (i4 != 6) {
                    if (i4 != 7) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.s = i3;
                        nmVar.t = -1;
                        break;
                    }
                } else {
                    nmVar.t = i3;
                    nmVar.s = -1;
                    break;
                }
            case 7:
                if (i4 != 7) {
                    if (i4 != 6) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.u = i3;
                        nmVar.v = -1;
                        break;
                    }
                } else {
                    nmVar.v = i3;
                    nmVar.u = -1;
                    break;
                }
            default:
                t0.i(p(i2), " to ", p(i4), " unknown");
                break;
        }
    }

    public final void f(int i, int i2, int i3, int i4, int i5) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.c;
        if (!hashMap.containsKey(valueOf)) {
            hashMap.put(Integer.valueOf(i), new mm());
        }
        mm mmVar = (mm) hashMap.get(Integer.valueOf(i));
        if (mmVar == null) {
        }
        nm nmVar = mmVar.d;
        switch (i2) {
            case 1:
                if (i4 != 1) {
                    if (i4 != 2) {
                        te0.r(p(i4), " undefined", "Left to ");
                        break;
                    } else {
                        nmVar.i = i3;
                        nmVar.h = -1;
                    }
                } else {
                    nmVar.h = i3;
                    nmVar.i = -1;
                }
                nmVar.F = i5;
                break;
            case 2:
                if (i4 != 1) {
                    if (i4 != 2) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.k = i3;
                        nmVar.j = -1;
                    }
                } else {
                    nmVar.j = i3;
                    nmVar.k = -1;
                }
                nmVar.G = i5;
                break;
            case 3:
                if (i4 != 3) {
                    if (i4 != 4) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.m = i3;
                        nmVar.l = -1;
                        nmVar.p = -1;
                        nmVar.q = -1;
                        nmVar.r = -1;
                    }
                } else {
                    nmVar.l = i3;
                    nmVar.m = -1;
                    nmVar.p = -1;
                    nmVar.q = -1;
                    nmVar.r = -1;
                }
                nmVar.H = i5;
                break;
            case 4:
                if (i4 != 4) {
                    if (i4 != 3) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.n = i3;
                        nmVar.o = -1;
                        nmVar.p = -1;
                        nmVar.q = -1;
                        nmVar.r = -1;
                    }
                } else {
                    nmVar.o = i3;
                    nmVar.n = -1;
                    nmVar.p = -1;
                    nmVar.q = -1;
                    nmVar.r = -1;
                }
                nmVar.I = i5;
                break;
            case 5:
                if (i4 != 5) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            te0.r(p(i4), " undefined", "right to ");
                            break;
                        } else {
                            nmVar.r = i3;
                            nmVar.o = -1;
                            nmVar.n = -1;
                            nmVar.l = -1;
                            nmVar.m = -1;
                            break;
                        }
                    } else {
                        nmVar.q = i3;
                        nmVar.o = -1;
                        nmVar.n = -1;
                        nmVar.l = -1;
                        nmVar.m = -1;
                        break;
                    }
                } else {
                    nmVar.p = i3;
                    nmVar.o = -1;
                    nmVar.n = -1;
                    nmVar.l = -1;
                    nmVar.m = -1;
                    break;
                }
            case 6:
                if (i4 != 6) {
                    if (i4 != 7) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.s = i3;
                        nmVar.t = -1;
                    }
                } else {
                    nmVar.t = i3;
                    nmVar.s = -1;
                }
                nmVar.K = i5;
                break;
            case 7:
                if (i4 != 7) {
                    if (i4 != 6) {
                        te0.r(p(i4), " undefined", "right to ");
                        break;
                    } else {
                        nmVar.u = i3;
                        nmVar.v = -1;
                    }
                } else {
                    nmVar.v = i3;
                    nmVar.u = -1;
                }
                nmVar.J = i5;
                break;
            default:
                t0.i(p(i2), " to ", p(i4), " unknown");
                break;
        }
    }

    public final mm i(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.c;
        if (!hashMap.containsKey(valueOf)) {
            hashMap.put(Integer.valueOf(i), new mm());
        }
        return (mm) hashMap.get(Integer.valueOf(i));
    }

    public final mm j() {
        Integer valueOf = Integer.valueOf(R.id.filter_options_frame);
        HashMap hashMap = this.c;
        if (hashMap.containsKey(valueOf)) {
            return (mm) hashMap.get(valueOf);
        }
        return null;
    }

    public final int[] k() {
        Integer[] numArr = (Integer[]) this.c.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    public final void l(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    mm h = h(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        h.d.a = true;
                    }
                    this.c.put(Integer.valueOf(h.a), h);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e3);
        }
    }
}
