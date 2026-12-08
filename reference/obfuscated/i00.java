package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import com.sun.jna.Function;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i00 {
    public static final String[] E;
    public static final int[] F;
    public static final byte[] G;
    public static final f00 H;
    public static final f00[][] I;
    public static final f00[] J;
    public static final HashMap[] K;
    public static final HashMap[] L;
    public static final Set M;
    public static final HashMap N;
    public static final Charset O;
    public static final byte[] P;
    public static final byte[] Q;
    public final FileDescriptor a;
    public final AssetManager.AssetInputStream b;
    public int c;
    public final HashMap[] d;
    public final HashSet e;
    public ByteOrder f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public e00 l;
    public static final boolean m = Log.isLoggable("ExifInterface", 3);
    public static final List n = Arrays.asList(1, 6, 3, 8);
    public static final List o = Arrays.asList(2, 7, 4, 5);
    public static final int[] p = {8, 8, 8};
    public static final int[] q = {8};
    public static final byte[] r = {-1, -40, -1};
    public static final byte[] s = {102, 116, 121, 112};
    public static final byte[] t = {109, 105, 102, 49};
    public static final byte[] u = {104, 101, 105, 99};
    public static final byte[] v = {97, 118, 105, 102};
    public static final byte[] w = {97, 118, 105, 115};
    public static final byte[] x = {79, 76, 89, 77, 80, 0};
    public static final byte[] y = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] z = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] A = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    public static final byte[] B = {82, 73, 70, 70};
    public static final byte[] C = {87, 69, 66, 80};
    public static final byte[] D = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        E = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        F = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        G = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        f00[] f00VarArr = {new f00("NewSubfileType", 254, 4), new f00("SubfileType", Function.USE_VARARGS, 4), new f00(Function.MAX_NARGS, 3, 4, "ImageWidth"), new f00(257, 3, 4, "ImageLength"), new f00("BitsPerSample", 258, 3), new f00("Compression", 259, 3), new f00("PhotometricInterpretation", 262, 3), new f00("ImageDescription", 270, 2), new f00("Make", 271, 2), new f00("Model", 272, 2), new f00(273, 3, 4, "StripOffsets"), new f00("Orientation", 274, 3), new f00("SamplesPerPixel", 277, 3), new f00(278, 3, 4, "RowsPerStrip"), new f00(279, 3, 4, "StripByteCounts"), new f00("XResolution", 282, 5), new f00("YResolution", 283, 5), new f00("PlanarConfiguration", 284, 3), new f00("ResolutionUnit", 296, 3), new f00("TransferFunction", 301, 3), new f00("Software", 305, 2), new f00("DateTime", 306, 2), new f00("Artist", 315, 2), new f00("WhitePoint", 318, 5), new f00("PrimaryChromaticities", 319, 5), new f00("SubIFDPointer", 330, 4), new f00("JPEGInterchangeFormat", 513, 4), new f00("JPEGInterchangeFormatLength", 514, 4), new f00("YCbCrCoefficients", 529, 5), new f00("YCbCrSubSampling", 530, 3), new f00("YCbCrPositioning", 531, 3), new f00("ReferenceBlackWhite", 532, 5), new f00("Copyright", 33432, 2), new f00("ExifIFDPointer", 34665, 4), new f00("GPSInfoIFDPointer", 34853, 4), new f00("SensorTopBorder", 4, 4), new f00("SensorLeftBorder", 5, 4), new f00("SensorBottomBorder", 6, 4), new f00("SensorRightBorder", 7, 4), new f00("ISO", 23, 3), new f00("JpgFromRaw", 46, 7), new f00("Xmp", 700, 1)};
        f00[] f00VarArr2 = {new f00("ExposureTime", 33434, 5), new f00("FNumber", 33437, 5), new f00("ExposureProgram", 34850, 3), new f00("SpectralSensitivity", 34852, 2), new f00("PhotographicSensitivity", 34855, 3), new f00("OECF", 34856, 7), new f00("SensitivityType", 34864, 3), new f00("StandardOutputSensitivity", 34865, 4), new f00("RecommendedExposureIndex", 34866, 4), new f00("ISOSpeed", 34867, 4), new f00("ISOSpeedLatitudeyyy", 34868, 4), new f00("ISOSpeedLatitudezzz", 34869, 4), new f00("ExifVersion", 36864, 2), new f00("DateTimeOriginal", 36867, 2), new f00("DateTimeDigitized", 36868, 2), new f00("OffsetTime", 36880, 2), new f00("OffsetTimeOriginal", 36881, 2), new f00("OffsetTimeDigitized", 36882, 2), new f00("ComponentsConfiguration", 37121, 7), new f00("CompressedBitsPerPixel", 37122, 5), new f00("ShutterSpeedValue", 37377, 10), new f00("ApertureValue", 37378, 5), new f00("BrightnessValue", 37379, 10), new f00("ExposureBiasValue", 37380, 10), new f00("MaxApertureValue", 37381, 5), new f00("SubjectDistance", 37382, 5), new f00("MeteringMode", 37383, 3), new f00("LightSource", 37384, 3), new f00("Flash", 37385, 3), new f00("FocalLength", 37386, 5), new f00("SubjectArea", 37396, 3), new f00("MakerNote", 37500, 7), new f00("UserComment", 37510, 7), new f00("SubSecTime", 37520, 2), new f00("SubSecTimeOriginal", 37521, 2), new f00("SubSecTimeDigitized", 37522, 2), new f00("FlashpixVersion", 40960, 7), new f00("ColorSpace", 40961, 3), new f00(40962, 3, 4, "PixelXDimension"), new f00(40963, 3, 4, "PixelYDimension"), new f00("RelatedSoundFile", 40964, 2), new f00("InteroperabilityIFDPointer", 40965, 4), new f00("FlashEnergy", 41483, 5), new f00("SpatialFrequencyResponse", 41484, 7), new f00("FocalPlaneXResolution", 41486, 5), new f00("FocalPlaneYResolution", 41487, 5), new f00("FocalPlaneResolutionUnit", 41488, 3), new f00("SubjectLocation", 41492, 3), new f00("ExposureIndex", 41493, 5), new f00("SensingMethod", 41495, 3), new f00("FileSource", 41728, 7), new f00("SceneType", 41729, 7), new f00("CFAPattern", 41730, 7), new f00("CustomRendered", 41985, 3), new f00("ExposureMode", 41986, 3), new f00("WhiteBalance", 41987, 3), new f00("DigitalZoomRatio", 41988, 5), new f00("FocalLengthIn35mmFilm", 41989, 3), new f00("SceneCaptureType", 41990, 3), new f00("GainControl", 41991, 3), new f00("Contrast", 41992, 3), new f00("Saturation", 41993, 3), new f00("Sharpness", 41994, 3), new f00("DeviceSettingDescription", 41995, 7), new f00("SubjectDistanceRange", 41996, 3), new f00("ImageUniqueID", 42016, 2), new f00("CameraOwnerName", 42032, 2), new f00("BodySerialNumber", 42033, 2), new f00("LensSpecification", 42034, 5), new f00("LensMake", 42035, 2), new f00("LensModel", 42036, 2), new f00("Gamma", 42240, 5), new f00("DNGVersion", 50706, 1), new f00(50720, 3, 4, "DefaultCropSize")};
        f00[] f00VarArr3 = {new f00("GPSVersionID", 0, 1), new f00("GPSLatitudeRef", 1, 2), new f00(2, 5, 10, "GPSLatitude"), new f00("GPSLongitudeRef", 3, 2), new f00(4, 5, 10, "GPSLongitude"), new f00("GPSAltitudeRef", 5, 1), new f00("GPSAltitude", 6, 5), new f00("GPSTimeStamp", 7, 5), new f00("GPSSatellites", 8, 2), new f00("GPSStatus", 9, 2), new f00("GPSMeasureMode", 10, 2), new f00("GPSDOP", 11, 5), new f00("GPSSpeedRef", 12, 2), new f00("GPSSpeed", 13, 5), new f00("GPSTrackRef", 14, 2), new f00("GPSTrack", 15, 5), new f00("GPSImgDirectionRef", 16, 2), new f00("GPSImgDirection", 17, 5), new f00("GPSMapDatum", 18, 2), new f00("GPSDestLatitudeRef", 19, 2), new f00("GPSDestLatitude", 20, 5), new f00("GPSDestLongitudeRef", 21, 2), new f00("GPSDestLongitude", 22, 5), new f00("GPSDestBearingRef", 23, 2), new f00("GPSDestBearing", 24, 5), new f00("GPSDestDistanceRef", 25, 2), new f00("GPSDestDistance", 26, 5), new f00("GPSProcessingMethod", 27, 7), new f00("GPSAreaInformation", 28, 7), new f00("GPSDateStamp", 29, 2), new f00("GPSDifferential", 30, 3), new f00("GPSHPositioningError", 31, 5)};
        f00[] f00VarArr4 = {new f00("InteroperabilityIndex", 1, 2)};
        f00[] f00VarArr5 = {new f00("NewSubfileType", 254, 4), new f00("SubfileType", Function.USE_VARARGS, 4), new f00(Function.MAX_NARGS, 3, 4, "ThumbnailImageWidth"), new f00(257, 3, 4, "ThumbnailImageLength"), new f00("BitsPerSample", 258, 3), new f00("Compression", 259, 3), new f00("PhotometricInterpretation", 262, 3), new f00("ImageDescription", 270, 2), new f00("Make", 271, 2), new f00("Model", 272, 2), new f00(273, 3, 4, "StripOffsets"), new f00("ThumbnailOrientation", 274, 3), new f00("SamplesPerPixel", 277, 3), new f00(278, 3, 4, "RowsPerStrip"), new f00(279, 3, 4, "StripByteCounts"), new f00("XResolution", 282, 5), new f00("YResolution", 283, 5), new f00("PlanarConfiguration", 284, 3), new f00("ResolutionUnit", 296, 3), new f00("TransferFunction", 301, 3), new f00("Software", 305, 2), new f00("DateTime", 306, 2), new f00("Artist", 315, 2), new f00("WhitePoint", 318, 5), new f00("PrimaryChromaticities", 319, 5), new f00("SubIFDPointer", 330, 4), new f00("JPEGInterchangeFormat", 513, 4), new f00("JPEGInterchangeFormatLength", 514, 4), new f00("YCbCrCoefficients", 529, 5), new f00("YCbCrSubSampling", 530, 3), new f00("YCbCrPositioning", 531, 3), new f00("ReferenceBlackWhite", 532, 5), new f00("Copyright", 33432, 2), new f00("ExifIFDPointer", 34665, 4), new f00("GPSInfoIFDPointer", 34853, 4), new f00("DNGVersion", 50706, 1), new f00(50720, 3, 4, "DefaultCropSize")};
        H = new f00("StripOffsets", 273, 3);
        I = new f00[][]{f00VarArr, f00VarArr2, f00VarArr3, f00VarArr4, f00VarArr5, f00VarArr, new f00[]{new f00("ThumbnailImage", Function.MAX_NARGS, 7), new f00("CameraSettingsIFDPointer", 8224, 4), new f00("ImageProcessingIFDPointer", 8256, 4)}, new f00[]{new f00("PreviewImageStart", 257, 4), new f00("PreviewImageLength", 258, 4)}, new f00[]{new f00("AspectFrame", 4371, 3)}, new f00[]{new f00("ColorSpace", 55, 3)}};
        J = new f00[]{new f00("SubIFDPointer", 330, 4), new f00("ExifIFDPointer", 34665, 4), new f00("GPSInfoIFDPointer", 34853, 4), new f00("InteroperabilityIFDPointer", 40965, 4), new f00("CameraSettingsIFDPointer", 8224, 1), new f00("ImageProcessingIFDPointer", 8256, 1)};
        K = new HashMap[10];
        L = new HashMap[10];
        M = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        N = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        O = forName;
        P = "Exif\u0000\u0000".getBytes(forName);
        Q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            f00[][] f00VarArr6 = I;
            if (i >= f00VarArr6.length) {
                HashMap hashMap = N;
                f00[] f00VarArr7 = J;
                hashMap.put(Integer.valueOf(f00VarArr7[0].a), 5);
                hashMap.put(Integer.valueOf(f00VarArr7[1].a), 1);
                hashMap.put(Integer.valueOf(f00VarArr7[2].a), 2);
                hashMap.put(Integer.valueOf(f00VarArr7[3].a), 3);
                hashMap.put(Integer.valueOf(f00VarArr7[4].a), 7);
                hashMap.put(Integer.valueOf(f00VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            K[i] = new HashMap();
            L[i] = new HashMap();
            for (f00 f00Var : f00VarArr6[i]) {
                K[i].put(Integer.valueOf(f00Var.a), f00Var);
                L[i].put(f00Var.b, f00Var);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:6:0x004f, B:8:0x0052, B:10:0x0067, B:16:0x0084, B:23:0x0097, B:24:0x00aa, B:33:0x009f, B:34:0x00a3, B:35:0x00a7, B:36:0x00b4, B:38:0x00bd, B:40:0x00c3, B:42:0x00c9, B:44:0x00cf, B:54:0x00dd), top: B:5:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i00(java.io.InputStream r10) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i00.<init>(java.io.InputStream):void");
    }

    public static ByteOrder q(d00 d00Var) {
        short readShort = d00Var.readShort();
        boolean z2 = m;
        if (readShort == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort != 19789) {
            w31.p(Integer.toHexString(readShort), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String b = b("DateTimeOriginal");
        HashMap[] hashMapArr = this.d;
        if (b != null && b("DateTime") == null) {
            HashMap hashMap = hashMapArr[0];
            byte[] bytes = b.concat("\u0000").getBytes(O);
            hashMap.put("DateTime", new e00(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", e00.a(0L, this.f));
        }
        if (b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", e00.a(0L, this.f));
        }
        if (b("Orientation") == null) {
            hashMapArr[0].put("Orientation", e00.a(0L, this.f));
        }
        if (b("LightSource") == null) {
            hashMapArr[1].put("LightSource", e00.a(0L, this.f));
        }
    }

    public final String b(String str) {
        e00 c = c(str);
        if (c != null) {
            int i = c.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                g00[] g00VarArr = (g00[]) c.g(this.f);
                if (g00VarArr == null || g00VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(g00VarArr));
                    return null;
                }
                g00 g00Var = g00VarArr[0];
                Integer valueOf = Integer.valueOf((int) (g00Var.a / g00Var.b));
                g00 g00Var2 = g00VarArr[1];
                Integer valueOf2 = Integer.valueOf((int) (g00Var2.a / g00Var2.b));
                g00 g00Var3 = g00VarArr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (g00Var3.a / g00Var3.b)));
            }
            boolean contains = M.contains(str);
            ByteOrder byteOrder = this.f;
            if (!contains) {
                return c.f(byteOrder);
            }
            try {
                return Double.toString(c.d(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final e00 c(String str) {
        e00 e00Var;
        int i;
        e00 e00Var2;
        if ("ISOSpeedRatings".equals(str)) {
            if (m) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.c) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (e00Var2 = this.l) != null)) {
            return e00Var2;
        }
        for (int i2 = 0; i2 < I.length; i2++) {
            e00 e00Var3 = (e00) this.d[i2].get(str);
            if (e00Var3 != null) {
                return e00Var3;
            }
        }
        if (!"Xmp".equals(str) || (e00Var = this.l) == null) {
            return null;
        }
        return e00Var;
    }

    public final void d(h00 h00Var, int i) {
        String str;
        String str2;
        String str3;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28) {
            b20.h("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i == 15 && i2 < 31) {
            b20.h("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new c00(h00Var));
                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(extractMetadata3)) {
                    str = mediaMetadataRetriever.extractMetadata(29);
                    str3 = mediaMetadataRetriever.extractMetadata(30);
                    str2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(extractMetadata4)) {
                    str = mediaMetadataRetriever.extractMetadata(18);
                    str3 = mediaMetadataRetriever.extractMetadata(19);
                    str2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                HashMap[] hashMapArr = this.d;
                if (str != null) {
                    hashMapArr[0].put("ImageWidth", e00.c(Integer.parseInt(str), this.f));
                }
                if (str3 != null) {
                    hashMapArr[0].put("ImageLength", e00.c(Integer.parseInt(str3), this.f));
                }
                if (str2 != null) {
                    int parseInt = Integer.parseInt(str2);
                    hashMapArr[0].put("Orientation", e00.c(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    h00Var.i(parseInt2);
                    byte[] bArr = new byte[6];
                    h00Var.readFully(bArr);
                    int i3 = parseInt2 + 6;
                    int i4 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, P)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i4];
                    h00Var.readFully(bArr2);
                    this.h = i3;
                    r(0, bArr2);
                }
                String extractMetadata5 = mediaMetadataRetriever.extractMetadata(41);
                String extractMetadata6 = mediaMetadataRetriever.extractMetadata(42);
                if (extractMetadata5 != null && extractMetadata6 != null) {
                    int parseInt4 = Integer.parseInt(extractMetadata5);
                    int parseInt5 = Integer.parseInt(extractMetadata6);
                    long j = parseInt4;
                    h00Var.i(j);
                    byte[] bArr3 = new byte[parseInt5];
                    h00Var.readFully(bArr3);
                    this.l = new e00(j, bArr3, 1, parseInt5);
                }
                if (m) {
                    Log.d("ExifInterface", "Heif meta: " + str + "x" + str3 + ", rotation " + str2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } finally {
            }
        } catch (RuntimeException e) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x016e, code lost:
    
        r23.r = r22.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0172, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a2. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00a8. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015f A[LOOP:0: B:9:0x0034->B:35:0x015f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(defpackage.d00 r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i00.e(d00, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x00f4, code lost:
    
        if (r7 != null) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0132 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0166 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f(java.io.BufferedInputStream r20) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i00.f(java.io.BufferedInputStream):int");
    }

    public final void g(h00 h00Var) {
        int i;
        int i2;
        j(h00Var);
        HashMap[] hashMapArr = this.d;
        e00 e00Var = (e00) hashMapArr[1].get("MakerNote");
        if (e00Var != null) {
            h00 h00Var2 = new h00(e00Var.d);
            h00Var2.r = this.f;
            byte[] bArr = x;
            byte[] bArr2 = new byte[bArr.length];
            h00Var2.readFully(bArr2);
            h00Var2.i(0L);
            byte[] bArr3 = y;
            byte[] bArr4 = new byte[bArr3.length];
            h00Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                h00Var2.i(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                h00Var2.i(12L);
            }
            s(h00Var2, 6);
            e00 e00Var2 = (e00) hashMapArr[7].get("PreviewImageStart");
            e00 e00Var3 = (e00) hashMapArr[7].get("PreviewImageLength");
            if (e00Var2 != null && e00Var3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", e00Var2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", e00Var3);
            }
            e00 e00Var4 = (e00) hashMapArr[8].get("AspectFrame");
            if (e00Var4 != null) {
                int[] iArr = (int[]) e00Var4.g(this.f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                e00 c = e00.c(i5, this.f);
                e00 c2 = e00.c(i6, this.f);
                hashMapArr[0].put("ImageWidth", c);
                hashMapArr[0].put("ImageLength", c2);
            }
        }
    }

    public final void h(d00 d00Var) {
        if (m) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + d00Var);
        }
        d00Var.r = ByteOrder.BIG_ENDIAN;
        int i = d00Var.q;
        d00Var.g(z.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                return;
            }
            try {
                int readInt = d00Var.readInt();
                int readInt2 = d00Var.readInt();
                int i2 = d00Var.q;
                int i3 = i2 + readInt + 4;
                int i4 = i2 - i;
                if (i4 == 16 && readInt2 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (readInt2 == 1229278788) {
                    return;
                }
                if (readInt2 == 1700284774 && !z2) {
                    this.h = i4;
                    byte[] bArr = new byte[readInt];
                    d00Var.readFully(bArr);
                    int readInt3 = d00Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(readInt2 >>> 24);
                    crc32.update(readInt2 >>> 16);
                    crc32.update(readInt2 >>> 8);
                    crc32.update(readInt2);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != readInt3) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt3 + ", calculated CRC value: " + crc32.getValue());
                    }
                    r(0, bArr);
                    x();
                    u(new d00(bArr));
                    z2 = true;
                } else if (readInt2 == 1767135348 && !z3) {
                    byte[] bArr2 = A;
                    if (readInt >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        d00Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i5 = d00Var.q - i;
                            int i6 = readInt - length;
                            byte[] bArr4 = new byte[i6];
                            d00Var.readFully(bArr4);
                            this.l = new e00(i5, bArr4, 1, i6);
                            z3 = true;
                        }
                    }
                }
                d00Var.g(i3 - d00Var.q);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void i(d00 d00Var) {
        boolean z2 = m;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + d00Var);
        }
        d00Var.g(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        d00Var.readFully(bArr);
        d00Var.readFully(bArr2);
        d00Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        d00Var.g(i - d00Var.q);
        d00Var.readFully(bArr4);
        e(new d00(bArr4), i, 5);
        d00Var.g(i3 - d00Var.q);
        d00Var.r = ByteOrder.BIG_ENDIAN;
        int readInt = d00Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i4 = 0; i4 < readInt; i4++) {
            int readUnsignedShort = d00Var.readUnsignedShort();
            int readUnsignedShort2 = d00Var.readUnsignedShort();
            if (readUnsignedShort == H.a) {
                short readShort = d00Var.readShort();
                short readShort2 = d00Var.readShort();
                e00 c = e00.c(readShort, this.f);
                e00 c2 = e00.c(readShort2, this.f);
                HashMap[] hashMapArr = this.d;
                hashMapArr[0].put("ImageLength", c);
                hashMapArr[0].put("ImageWidth", c2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            d00Var.g(readUnsignedShort2);
        }
    }

    public final void j(h00 h00Var) {
        o(h00Var);
        s(h00Var, 0);
        w(h00Var, 0);
        w(h00Var, 5);
        w(h00Var, 4);
        x();
        if (this.c == 8) {
            HashMap[] hashMapArr = this.d;
            e00 e00Var = (e00) hashMapArr[1].get("MakerNote");
            if (e00Var != null) {
                h00 h00Var2 = new h00(e00Var.d);
                h00Var2.r = this.f;
                h00Var2.g(6);
                s(h00Var2, 9);
                e00 e00Var2 = (e00) hashMapArr[9].get("ColorSpace");
                if (e00Var2 != null) {
                    hashMapArr[1].put("ColorSpace", e00Var2);
                }
            }
        }
    }

    public final void k(h00 h00Var) {
        if (m) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + h00Var);
        }
        j(h00Var);
        HashMap[] hashMapArr = this.d;
        e00 e00Var = (e00) hashMapArr[0].get("JpgFromRaw");
        if (e00Var != null) {
            e(new d00(e00Var.d), (int) e00Var.c, 5);
        }
        e00 e00Var2 = (e00) hashMapArr[0].get("ISO");
        e00 e00Var3 = (e00) hashMapArr[1].get("PhotographicSensitivity");
        if (e00Var2 == null || e00Var3 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", e00Var2);
    }

    public final void l(d00 d00Var) {
        if (m) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + d00Var);
        }
        d00Var.r = ByteOrder.LITTLE_ENDIAN;
        d00Var.g(B.length);
        int readInt = d00Var.readInt() + 8;
        byte[] bArr = C;
        d00Var.g(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                d00Var.readFully(bArr2);
                int readInt2 = d00Var.readInt();
                int i = length + 8;
                if (Arrays.equals(D, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    d00Var.readFully(bArr3);
                    byte[] bArr4 = P;
                    if (qd.D(bArr3, bArr4)) {
                        bArr3 = Arrays.copyOfRange(bArr3, bArr4.length, readInt2);
                    }
                    this.h = i;
                    r(0, bArr3);
                    u(new d00(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                d00Var.g(readInt2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void m(d00 d00Var, HashMap hashMap) {
        e00 e00Var = (e00) hashMap.get("JPEGInterchangeFormat");
        e00 e00Var2 = (e00) hashMap.get("JPEGInterchangeFormatLength");
        if (e00Var == null || e00Var2 == null) {
            return;
        }
        int e = e00Var.e(this.f);
        int e2 = e00Var2.e(this.f);
        if (this.c == 7) {
            e += this.i;
        }
        if (e > 0 && e2 > 0 && this.b == null && this.a == null) {
            d00Var.g(e);
            d00Var.readFully(new byte[e2]);
        }
        if (m) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + e + ", length: " + e2);
        }
    }

    public final boolean n(HashMap hashMap) {
        e00 e00Var = (e00) hashMap.get("ImageLength");
        e00 e00Var2 = (e00) hashMap.get("ImageWidth");
        if (e00Var == null || e00Var2 == null) {
            return false;
        }
        return e00Var.e(this.f) <= 512 && e00Var2.e(this.f) <= 512;
    }

    public final void o(h00 h00Var) {
        ByteOrder q2 = q(h00Var);
        this.f = q2;
        h00Var.r = q2;
        int readUnsignedShort = h00Var.readUnsignedShort();
        int i = this.c;
        if (i != 7 && i != 10 && readUnsignedShort != 42) {
            w31.p(Integer.toHexString(readUnsignedShort), "Invalid start code: ");
            return;
        }
        int readInt = h00Var.readInt();
        if (readInt < 8) {
            b20.l(ev.m(readInt, "Invalid first Ifd offset: "));
            return;
        }
        int i2 = readInt - 8;
        if (i2 > 0) {
            h00Var.g(i2);
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            HashMap[] hashMapArr = this.d;
            if (i >= hashMapArr.length) {
                return;
            }
            StringBuilder t2 = fo.t(i, "The size of tag group[", "]: ");
            t2.append(hashMapArr[i].size());
            Log.d("ExifInterface", t2.toString());
            for (Map.Entry entry : hashMapArr[i].entrySet()) {
                e00 e00Var = (e00) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + e00Var.toString() + ", tagValue: '" + e00Var.f(this.f) + "'");
            }
            i++;
        }
    }

    public final void r(int i, byte[] bArr) {
        h00 h00Var = new h00(bArr);
        o(h00Var);
        s(h00Var, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0299  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(defpackage.h00 r30, int r31) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i00.s(h00, int):void");
    }

    public final void t(int i, String str, String str2) {
        HashMap[] hashMapArr = this.d;
        if (hashMapArr[i].isEmpty() || hashMapArr[i].get(str) == null) {
            return;
        }
        HashMap hashMap = hashMapArr[i];
        hashMap.put(str2, (e00) hashMap.get(str));
        hashMapArr[i].remove(str);
    }

    public final void u(d00 d00Var) {
        e00 e00Var;
        int e;
        HashMap hashMap = this.d[4];
        e00 e00Var2 = (e00) hashMap.get("Compression");
        if (e00Var2 == null) {
            m(d00Var, hashMap);
            return;
        }
        int e2 = e00Var2.e(this.f);
        if (e2 != 1) {
            if (e2 == 6) {
                m(d00Var, hashMap);
                return;
            } else if (e2 != 7) {
                return;
            }
        }
        e00 e00Var3 = (e00) hashMap.get("BitsPerSample");
        if (e00Var3 != null) {
            int[] iArr = (int[]) e00Var3.g(this.f);
            int[] iArr2 = p;
            if (Arrays.equals(iArr2, iArr) || (this.c == 3 && (e00Var = (e00) hashMap.get("PhotometricInterpretation")) != null && (((e = e00Var.e(this.f)) == 1 && Arrays.equals(iArr, q)) || (e == 6 && Arrays.equals(iArr, iArr2))))) {
                e00 e00Var4 = (e00) hashMap.get("StripOffsets");
                e00 e00Var5 = (e00) hashMap.get("StripByteCounts");
                if (e00Var4 == null || e00Var5 == null) {
                    return;
                }
                long[] f = qd.f(e00Var4.g(this.f));
                long[] f2 = qd.f(e00Var5.g(this.f));
                if (f == null || f.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (f2 == null || f2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (f.length != f2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : f2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.g = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < f.length; i3++) {
                    int i4 = (int) f[i3];
                    int i5 = (int) f2[i3];
                    if (i3 < f.length - 1 && i4 + i5 != f[i3 + 1]) {
                        this.g = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        d00Var.g(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            d00Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.g) {
                    long j3 = f[0];
                    return;
                }
                return;
            }
        }
        if (m) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void v(int i, int i2) {
        HashMap[] hashMapArr = this.d;
        boolean isEmpty = hashMapArr[i].isEmpty();
        boolean z2 = m;
        if (isEmpty || hashMapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        e00 e00Var = (e00) hashMapArr[i].get("ImageLength");
        e00 e00Var2 = (e00) hashMapArr[i].get("ImageWidth");
        e00 e00Var3 = (e00) hashMapArr[i2].get("ImageLength");
        e00 e00Var4 = (e00) hashMapArr[i2].get("ImageWidth");
        if (e00Var == null || e00Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (e00Var3 == null || e00Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int e = e00Var.e(this.f);
        int e2 = e00Var2.e(this.f);
        int e3 = e00Var3.e(this.f);
        int e4 = e00Var4.e(this.f);
        if (e >= e3 || e2 >= e4) {
            return;
        }
        HashMap hashMap = hashMapArr[i];
        hashMapArr[i] = hashMapArr[i2];
        hashMapArr[i2] = hashMap;
    }

    public final void w(h00 h00Var, int i) {
        e00 c;
        e00 c2;
        HashMap[] hashMapArr = this.d;
        e00 e00Var = (e00) hashMapArr[i].get("DefaultCropSize");
        e00 e00Var2 = (e00) hashMapArr[i].get("SensorTopBorder");
        e00 e00Var3 = (e00) hashMapArr[i].get("SensorLeftBorder");
        e00 e00Var4 = (e00) hashMapArr[i].get("SensorBottomBorder");
        e00 e00Var5 = (e00) hashMapArr[i].get("SensorRightBorder");
        if (e00Var != null) {
            int i2 = e00Var.a;
            ByteOrder byteOrder = this.f;
            if (i2 == 5) {
                g00[] g00VarArr = (g00[]) e00Var.g(byteOrder);
                if (g00VarArr == null || g00VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(g00VarArr));
                    return;
                }
                c = e00.b(g00VarArr[0], this.f);
                c2 = e00.b(g00VarArr[1], this.f);
            } else {
                int[] iArr = (int[]) e00Var.g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                c = e00.c(iArr[0], this.f);
                c2 = e00.c(iArr[1], this.f);
            }
            hashMapArr[i].put("ImageWidth", c);
            hashMapArr[i].put("ImageLength", c2);
            return;
        }
        if (e00Var2 != null && e00Var3 != null && e00Var4 != null && e00Var5 != null) {
            int e = e00Var2.e(this.f);
            int e2 = e00Var4.e(this.f);
            int e3 = e00Var5.e(this.f);
            int e4 = e00Var3.e(this.f);
            if (e2 <= e || e3 <= e4) {
                return;
            }
            e00 c3 = e00.c(e2 - e, this.f);
            e00 c4 = e00.c(e3 - e4, this.f);
            hashMapArr[i].put("ImageLength", c3);
            hashMapArr[i].put("ImageWidth", c4);
            return;
        }
        e00 e00Var6 = (e00) hashMapArr[i].get("ImageLength");
        e00 e00Var7 = (e00) hashMapArr[i].get("ImageWidth");
        if (e00Var6 == null || e00Var7 == null) {
            e00 e00Var8 = (e00) hashMapArr[i].get("JPEGInterchangeFormat");
            e00 e00Var9 = (e00) hashMapArr[i].get("JPEGInterchangeFormatLength");
            if (e00Var8 == null || e00Var9 == null) {
                return;
            }
            int e5 = e00Var8.e(this.f);
            int e6 = e00Var8.e(this.f);
            h00Var.i(e5);
            byte[] bArr = new byte[e6];
            h00Var.readFully(bArr);
            e(new d00(bArr), e5, i);
        }
    }

    public final void x() {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap[] hashMapArr = this.d;
        e00 e00Var = (e00) hashMapArr[1].get("PixelXDimension");
        e00 e00Var2 = (e00) hashMapArr[1].get("PixelYDimension");
        if (e00Var != null && e00Var2 != null) {
            hashMapArr[0].put("ImageWidth", e00Var);
            hashMapArr[0].put("ImageLength", e00Var2);
        }
        if (hashMapArr[4].isEmpty() && n(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!n(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        t(0, "ThumbnailOrientation", "Orientation");
        t(0, "ThumbnailImageLength", "ImageLength");
        t(0, "ThumbnailImageWidth", "ImageWidth");
        t(5, "ThumbnailOrientation", "Orientation");
        t(5, "ThumbnailImageLength", "ImageLength");
        t(5, "ThumbnailImageWidth", "ImageWidth");
        t(4, "Orientation", "ThumbnailOrientation");
        t(4, "ImageLength", "ThumbnailImageLength");
        t(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
