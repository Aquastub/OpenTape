package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.util.SizeF;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class hf {
    public static Boolean a;
    public static Boolean b;
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static String a(Context context, int[] iArr) {
        boolean contains;
        gf l;
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            int[] iArr2 = {1, 0, 2};
            try {
                String[] cameraIdList = cameraManager.getCameraIdList();
                for (int i = 0; i < 3; i++) {
                    int i2 = iArr2[i];
                    for (String str : cameraIdList) {
                        synchronized (hf.class) {
                            contains = e.contains(str);
                        }
                        if (!contains && (l = l(cameraManager, str)) != null) {
                            int i3 = l.b;
                            if (i3 < 0) {
                                i3 = 1;
                            }
                            if (l.a && i3 == i2) {
                                if (iArr.length <= 0) {
                                    return str;
                                }
                                iArr[0] = i2;
                                return str;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                Log.e("CameraUtils", "anyUsableCamera failed: " + th);
                return null;
            }
        }
        return null;
    }

    public static long b(Size size) {
        return size.getWidth() * size.getHeight();
    }

    public static synchronized ef c(Context context, String str) {
        ef efVar;
        synchronized (hf.class) {
            ArrayList arrayList = new ArrayList();
            Size[] sizeArr = new Size[0];
            long[] jArr = new long[0];
            if (str == null) {
                return new ef(arrayList, sizeArr, jArr);
            }
            ef efVar2 = (ef) c.get(str);
            if (efVar2 != null) {
                return efVar2;
            }
            try {
                CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
                if (cameraManager != null) {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                    if (rangeArr != null) {
                        for (Range range : rangeArr) {
                            if (range != null) {
                                arrayList.add(range);
                            }
                        }
                    }
                    StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                    Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : null;
                    if (outputSizes != null) {
                        try {
                            jArr = new long[outputSizes.length];
                            for (int i = 0; i < outputSizes.length; i++) {
                                try {
                                    jArr[i] = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, outputSizes[i]);
                                } catch (Throwable unused) {
                                    jArr[i] = 0;
                                }
                            }
                            sizeArr = outputSizes;
                        } catch (Throwable th) {
                            th = th;
                            sizeArr = outputSizes;
                            Log.e("CameraUtils", "Camera " + str + " not readable: " + th.getMessage());
                            efVar = new ef(arrayList, sizeArr, jArr);
                            if (!arrayList.isEmpty()) {
                                c.put(str, efVar);
                            }
                            return efVar;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            efVar = new ef(arrayList, sizeArr, jArr);
            if (!arrayList.isEmpty() && sizeArr.length > 0) {
                c.put(str, efVar);
            }
            return efVar;
        }
    }

    public static Size d(Context context, String str, Size size) {
        int i;
        ef c2 = c(context, str);
        Size[] sizeArr = c2.b;
        if (sizeArr.length == 0) {
            Log.e("CameraUtils", "No output sizes available for SurfaceTexture");
            return size;
        }
        ArrayList g = g(c2.a);
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < sizeArr.length; i4++) {
            Size size2 = sizeArr[i4];
            if (size2 != null && size2.getHeight() * 16 == size2.getWidth() * 9 && size2.getWidth() >= size.getWidth() && size2.getHeight() >= size.getHeight()) {
                long j = c2.c[i4];
                int size3 = g.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size3) {
                        i = 0;
                        break;
                    }
                    Object obj = g.get(i5);
                    i5++;
                    i = ((Integer) obj).intValue();
                    if (j <= 0 || i * j <= 1010000000) {
                        break;
                    }
                }
                if (i > i3 || (i == i3 && b(size2) < b(sizeArr[i2]))) {
                    i2 = i4;
                    i3 = i;
                }
            }
        }
        if (i2 >= 0) {
            return sizeArr[i2];
        }
        Size size4 = null;
        Size size5 = null;
        for (Size size6 : sizeArr) {
            if (size6 != null && size6.getHeight() * 16 == size6.getWidth() * 9 && (size5 == null || b(size6) > b(size5))) {
                size5 = size6;
            }
        }
        if (size5 != null) {
            return size5;
        }
        long b2 = b(size);
        long j2 = Long.MAX_VALUE;
        for (Size size7 : sizeArr) {
            if (size7 != null) {
                long abs = Math.abs(b(size7) - b2);
                if (abs < j2) {
                    size4 = size7;
                    j2 = abs;
                }
            }
        }
        return size4 != null ? size4 : size;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:11:0x002a, B:12:0x002e, B:15:0x0035, B:20:0x003d, B:26:0x0054, B:30:0x0059, B:52:0x0082, B:65:0x0093, B:68:0x009f, B:70:0x00a9, B:72:0x00af, B:14:0x002f), top: B:10:0x002a, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ff e(android.content.Context r20, boolean r21, float r22) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf.e(android.content.Context, boolean, float):ff");
    }

    public static boolean f(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Range range = (Range) obj;
            Integer num = (Integer) range.getUpper();
            int intValue = num.intValue();
            if (((Integer) range.getLower()).intValue() == intValue && intValue > 0 && intValue <= 60 && !arrayList2.contains(num)) {
                arrayList2.add(num);
            }
        }
        if (arrayList2.isEmpty()) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                Integer num2 = (Integer) ((Range) obj2).getUpper();
                int intValue2 = num2.intValue();
                if (intValue2 > 0 && intValue2 <= 60 && !arrayList2.contains(num2)) {
                    arrayList2.add(num2);
                }
            }
        }
        Collections.sort(arrayList2, Collections.reverseOrder());
        return arrayList2;
    }

    public static String h(Context context) {
        try {
            CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
            if (cameraManager != null) {
                String[] cameraIdList = cameraManager.getCameraIdList();
                if (cameraIdList.length != 0) {
                    for (String str : cameraIdList) {
                        Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                        if (num != null && num.intValue() == 1) {
                            return str;
                        }
                    }
                    return cameraIdList[0];
                }
            }
            return null;
        } catch (Throwable th) {
            Log.e("CameraUtils", "Error getting back camera ID: " + th.getMessage());
            return null;
        }
    }

    public static String[] i(ArrayList arrayList) {
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = arrayList.get(i) + "," + arrayList.get(i);
        }
        return strArr;
    }

    public static ArrayList j(Context context, String str, Size size) {
        long j;
        ef c2 = c(context, str);
        ArrayList g = g(c2.a);
        if (g.isEmpty()) {
            return g;
        }
        Size d2 = d(context, str, size);
        int i = 0;
        int i2 = 0;
        while (true) {
            Size[] sizeArr = c2.b;
            if (i2 >= sizeArr.length) {
                j = 0;
                break;
            }
            if (d2.equals(sizeArr[i2])) {
                j = c2.c[i2];
                break;
            }
            i2++;
        }
        ArrayList arrayList = new ArrayList();
        int size2 = g.size();
        while (i < size2) {
            Object obj = g.get(i);
            i++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (j <= 0 || intValue * j <= 1010000000) {
                arrayList.add(num);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add((Integer) fo.g(1, g));
        }
        return arrayList;
    }

    public static Range k(Context context, String str, Size size, boolean z) {
        String string = ((SharedPreferences) TapeeApp.v.q).getString("camera_framerate", null);
        Range o = string != null ? o(string) : null;
        if (o == null) {
            Range n = n(60, j(context, str, size));
            if (n == null) {
                return new Range(30, 30);
            }
            p(n);
            Log.d("CameraUtils", "Initialized default framerate: " + n);
            return n;
        }
        ArrayList j = j(context, str, size);
        if (j.isEmpty() || (((Integer) o.getLower()).equals(o.getUpper()) && j.contains(o.getUpper()))) {
            return o;
        }
        Range n2 = n(((Integer) o.getUpper()).intValue(), j);
        if (z) {
            p(n2);
        }
        return n2;
    }

    public static synchronized gf l(CameraManager cameraManager, String str) {
        synchronized (hf.class) {
            gf gfVar = (gf) d.get(str);
            if (gfVar != null) {
                return gfVar;
            }
            try {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                float m = m(cameraCharacteristics);
                int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                boolean z = true;
                if (iArr != null) {
                    int length = iArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = false;
                            break;
                        }
                        if (iArr[i] == 0) {
                            break;
                        }
                        i++;
                    }
                }
                gf gfVar2 = new gf(z, num == null ? -1 : num.intValue(), m, q(cameraCharacteristics, m));
                d.put(str, gfVar2);
                return gfVar2;
            } catch (Throwable th) {
                Log.w("CamLens", "camera " + str + " illeggibile, saltata: " + th);
                return null;
            }
        }
    }

    public static float m(CameraCharacteristics cameraCharacteristics) {
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT >= 30) {
            key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
            Range range = (Range) cameraCharacteristics.get(key);
            if (range != null && ((Float) range.getUpper()).floatValue() > 1.0f && ((Float) range.getLower()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && ((Float) range.getLower()).floatValue() < 1.0f) {
                return ((Float) range.getLower()).floatValue();
            }
        }
        return 1.0f;
    }

    public static Range n(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int i2 = 0;
        int intValue = ((Integer) arrayList.get(0)).intValue();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int intValue2 = ((Integer) obj).intValue();
            if (Math.abs(intValue2 - i) < Math.abs(intValue - i)) {
                intValue = intValue2;
            }
        }
        return new Range(Integer.valueOf(intValue), Integer.valueOf(intValue));
    }

    public static Range o(String str) {
        try {
            String[] split = str.split(",");
            if (split.length == 2) {
                return new Range(Integer.valueOf(Integer.parseInt(split[0])), Integer.valueOf(Integer.parseInt(split[1])));
            }
        } catch (Throwable th) {
            Log.e("CameraUtils", "Error parsing framerate: " + str, th);
        }
        return new Range(30, 30);
    }

    public static void p(Range range) {
        ((SharedPreferences) TapeeApp.v.q).edit().putString("camera_framerate", range.getLower() + "," + range.getUpper()).apply();
    }

    public static float q(CameraCharacteristics cameraCharacteristics, float f) {
        float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        SizeF sizeF = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
        if (fArr != null && fArr.length != 0 && sizeF != null) {
            float width = sizeF.getWidth();
            Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            Size size = (Size) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
            if (rect != null && size != null && size.getWidth() > 0) {
                width *= rect.width() / size.getWidth();
            }
            if (width > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f2 = Float.MAX_VALUE;
                float f3 = 0.0f;
                for (float f4 : fArr) {
                    if (f4 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        float degrees = (float) (Math.toDegrees(Math.atan(width / (f4 * 2.0d))) * 2.0d);
                        float abs = Math.abs(degrees - 70.0f);
                        if (abs < f2) {
                            f3 = degrees;
                            f2 = abs;
                        }
                    }
                }
                if (f3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f3 < 180.0f) {
                    return f >= 1.0f ? f3 : (float) Math.min(Math.toDegrees(Math.atan(Math.tan(Math.toRadians(f3 / 2.0d)) / f)) * 2.0d, 179.0d);
                }
            }
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public static float r(float f, float f2, float f3) {
        if (f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f3 >= f) {
            return f2;
        }
        double d2 = f2;
        return (float) Math.max(d2, Math.min((Math.tan(Math.toRadians(f / 2.0d)) * d2) / Math.tan(Math.toRadians(f3 / 2.0d)), 3.0d));
    }
}
