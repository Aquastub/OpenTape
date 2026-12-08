package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ro0 {
    public final MainActivity a;
    public Uri b;
    public volatile boolean d;
    public int e;
    public boolean f;
    public float c = Float.NaN;
    public int g = 30;

    public ro0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[Catch: Exception -> 0x000c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x000c, blocks: (B:6:0x0008, B:19:0x0037), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b A[Catch: all -> 0x003f, TRY_ENTER, TryCatch #7 {all -> 0x003f, blocks: (B:13:0x0018, B:48:0x001f, B:20:0x003b, B:41:0x0043, B:42:0x004a, B:43:0x004e, B:44:0x0055, B:45:0x0059), top: B:12:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #5 {all -> 0x0078, blocks: (B:24:0x006e, B:26:0x0074), top: B:23:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0043 A[Catch: all -> 0x003f, TryCatch #7 {all -> 0x003f, blocks: (B:13:0x0018, B:48:0x001f, B:20:0x003b, B:41:0x0043, B:42:0x004a, B:43:0x004e, B:44:0x0055, B:45:0x0059), top: B:12:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004a A[Catch: all -> 0x003f, TryCatch #7 {all -> 0x003f, blocks: (B:13:0x0018, B:48:0x001f, B:20:0x003b, B:41:0x0043, B:42:0x004a, B:43:0x004e, B:44:0x0055, B:45:0x0059), top: B:12:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004e A[Catch: all -> 0x003f, TryCatch #7 {all -> 0x003f, blocks: (B:13:0x0018, B:48:0x001f, B:20:0x003b, B:41:0x0043, B:42:0x004a, B:43:0x004e, B:44:0x0055, B:45:0x0059), top: B:12:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0055 A[Catch: all -> 0x003f, TryCatch #7 {all -> 0x003f, blocks: (B:13:0x0018, B:48:0x001f, B:20:0x003b, B:41:0x0043, B:42:0x004a, B:43:0x004e, B:44:0x0055, B:45:0x0059), top: B:12:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0059 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #7 {all -> 0x003f, blocks: (B:13:0x0018, B:48:0x001f, B:20:0x003b, B:41:0x0043, B:42:0x004a, B:43:0x004e, B:44:0x0055, B:45:0x0059), top: B:12:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005f A[Catch: all -> 0x0082, TRY_ENTER, TryCatch #3 {all -> 0x0082, blocks: (B:11:0x0011, B:16:0x0027, B:21:0x0062, B:46:0x005f), top: B:10:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap b(android.content.ContentResolver r8, android.net.Uri r9, android.graphics.Bitmap r10) {
        /*
            java.io.InputStream r8 = r8.openInputStream(r9)     // Catch: java.lang.Exception -> L8f
            if (r8 != 0) goto L11
            if (r8 == 0) goto L3a
            r8.close()     // Catch: java.lang.Exception -> Lc
            return r10
        Lc:
            r0 = move-exception
            r8 = r0
            r1 = r10
            goto L92
        L11:
            i00 r9 = new i00     // Catch: java.lang.Throwable -> L82
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "Orientation"
            e00 r0 = r9.c(r0)     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L1f
            goto L26
        L1f:
            java.nio.ByteOrder r9 = r9.f     // Catch: java.lang.NumberFormatException -> L26 java.lang.Throwable -> L3f
            int r9 = r0.e(r9)     // Catch: java.lang.NumberFormatException -> L26 java.lang.Throwable -> L3f
            goto L27
        L26:
            r9 = 1
        L27:
            android.graphics.Matrix r6 = new android.graphics.Matrix     // Catch: java.lang.Throwable -> L82
            r6.<init>()     // Catch: java.lang.Throwable -> L82
            r0 = 1119092736(0x42b40000, float:90.0)
            r1 = 1132920832(0x43870000, float:270.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            switch(r9) {
                case 2: goto L5f;
                case 3: goto L59;
                case 4: goto L55;
                case 5: goto L4e;
                case 6: goto L4a;
                case 7: goto L43;
                case 8: goto L3b;
                default: goto L37;
            }
        L37:
            r8.close()     // Catch: java.lang.Exception -> Lc
        L3a:
            return r10
        L3b:
            r6.postRotate(r1)     // Catch: java.lang.Throwable -> L3f
            goto L62
        L3f:
            r0 = move-exception
            r9 = r0
            r1 = r10
            goto L85
        L43:
            r6.postRotate(r1)     // Catch: java.lang.Throwable -> L3f
            r6.postScale(r3, r2)     // Catch: java.lang.Throwable -> L3f
            goto L62
        L4a:
            r6.postRotate(r0)     // Catch: java.lang.Throwable -> L3f
            goto L62
        L4e:
            r6.postRotate(r0)     // Catch: java.lang.Throwable -> L3f
            r6.postScale(r3, r2)     // Catch: java.lang.Throwable -> L3f
            goto L62
        L55:
            r6.postScale(r2, r3)     // Catch: java.lang.Throwable -> L3f
            goto L62
        L59:
            r9 = 1127481344(0x43340000, float:180.0)
            r6.postRotate(r9)     // Catch: java.lang.Throwable -> L3f
            goto L62
        L5f:
            r6.postScale(r3, r2)     // Catch: java.lang.Throwable -> L82
        L62:
            int r4 = r10.getWidth()     // Catch: java.lang.Throwable -> L82
            int r5 = r10.getHeight()     // Catch: java.lang.Throwable -> L82
            r7 = 1
            r2 = 0
            r3 = 0
            r1 = r10
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L78
            if (r9 == r1) goto L7b
            r1.recycle()     // Catch: java.lang.Throwable -> L78
            goto L7b
        L78:
            r0 = move-exception
        L79:
            r9 = r0
            goto L85
        L7b:
            r8.close()     // Catch: java.lang.Exception -> L7f
            return r9
        L7f:
            r0 = move-exception
        L80:
            r8 = r0
            goto L92
        L82:
            r0 = move-exception
            r1 = r10
            goto L79
        L85:
            r8.close()     // Catch: java.lang.Throwable -> L89
            goto L8e
        L89:
            r0 = move-exception
            r8 = r0
            r9.addSuppressed(r8)     // Catch: java.lang.Exception -> L7f
        L8e:
            throw r9     // Catch: java.lang.Exception -> L7f
        L8f:
            r0 = move-exception
            r1 = r10
            goto L80
        L92:
            java.lang.String r9 = "MediaImporter"
            java.lang.String r10 = "EXIF non leggibile: foto importata non raddrizzata"
            defpackage.oi1.L(r9, r10, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro0.b(android.content.ContentResolver, android.net.Uri, android.graphics.Bitmap):android.graphics.Bitmap");
    }

    public static Bitmap f(ContentResolver contentResolver, Uri uri, int i) {
        int i2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream openInputStream = contentResolver.openInputStream(uri);
        try {
            BitmapFactory.decodeStream(openInputStream, null, options);
            if (openInputStream != null) {
                openInputStream.close();
            }
            int i3 = options.outWidth;
            if (i3 <= 0 || (i2 = options.outHeight) <= 0) {
                te0.s(uri, "Cannot decode image bounds for ");
                return null;
            }
            int max = Math.max(i3, i2);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = 1;
            while (true) {
                int i4 = options2.inSampleSize;
                if (max / (i4 * 2) < i) {
                    break;
                }
                options2.inSampleSize = i4 * 2;
            }
            openInputStream = contentResolver.openInputStream(uri);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options2);
                if (openInputStream != null) {
                    openInputStream.close();
                }
                if (decodeStream == null) {
                    te0.s(uri, "Cannot decode image ");
                    return null;
                }
                int max2 = Math.max(decodeStream.getWidth(), decodeStream.getHeight());
                if (max2 <= i) {
                    return decodeStream;
                }
                float f = i / max2;
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, Math.max(1, Math.round(decodeStream.getWidth() * f)), Math.max(1, Math.round(decodeStream.getHeight() * f)), true);
                if (createScaledBitmap != decodeStream) {
                    decodeStream.recycle();
                }
                return createScaledBitmap;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r10 >= 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r1.selectTrack(r10);
        r10 = Long.MAX_VALUE;
        r4 = Long.MIN_VALUE;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r0 >= 120) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        r6 = r1.getSampleTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        if (r6 >= 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        r10 = java.lang.Math.min(r10, r6);
        r4 = java.lang.Math.max(r4, r6);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r1.advance() != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (r0 < 2) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if (r4 > r10) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        r1.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        return (int) java.lang.Math.round(((r0 - 1) * 1000000.0d) / (r4 - r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int k(android.content.Context r10, android.net.Uri r11) {
        /*
            java.lang.String r0 = "frame-rate"
            android.media.MediaExtractor r1 = new android.media.MediaExtractor
            r1.<init>()
            r2 = 0
            r3 = 0
            r1.setDataSource(r10, r11, r2)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r10 = r3
        Ld:
            int r11 = r1.getTrackCount()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r10 >= r11) goto L50
            android.media.MediaFormat r11 = r1.getTrackFormat(r10)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            java.lang.String r2 = "mime"
            java.lang.String r2 = r11.getString(r2)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r2 == 0) goto L4d
            java.lang.String r4 = "video/"
            boolean r2 = r2.startsWith(r4)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r2 == 0) goto L4d
            boolean r2 = r11.containsKey(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r2 == 0) goto L51
            int r11 = r11.getInteger(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a java.lang.ClassCastException -> L3c
            if (r11 <= 0) goto L51
            r1.release()
            return r11
        L37:
            r10 = move-exception
            goto Lc0
        L3a:
            r10 = move-exception
            goto La2
        L3c:
            float r11 = r11.getFloat(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r0 = 0
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 <= 0) goto L51
            int r10 = java.lang.Math.round(r11)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r1.release()
            return r10
        L4d:
            int r10 = r10 + 1
            goto Ld
        L50:
            r10 = -1
        L51:
            if (r10 >= 0) goto L57
            r1.release()
            return r3
        L57:
            r1.selectTrack(r10)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = -9223372036854775808
            r0 = r3
        L62:
            r2 = 120(0x78, float:1.68E-43)
            if (r0 >= r2) goto L81
            long r6 = r1.getSampleTime()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r8 = 0
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 >= 0) goto L71
            goto L81
        L71:
            long r10 = java.lang.Math.min(r10, r6)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            long r4 = java.lang.Math.max(r4, r6)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            int r0 = r0 + 1
            boolean r2 = r1.advance()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r2 != 0) goto L62
        L81:
            r2 = 2
            if (r0 < r2) goto L9e
            int r2 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r2 > 0) goto L89
            goto L9e
        L89:
            int r0 = r0 + (-1)
            double r6 = (double) r0     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r8 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r6 = r6 * r8
            long r4 = r4 - r10
            double r10 = (double) r4     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            double r6 = r6 / r10
            long r10 = java.lang.Math.round(r6)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            int r10 = (int) r10
            r1.release()
            return r10
        L9e:
            r1.release()
            return r3
        La2:
            java.lang.String r11 = "Recording"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37
            r0.<init>()     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = "Could not measure video FPS: "
            r0.append(r2)     // Catch: java.lang.Throwable -> L37
            java.lang.String r10 = r10.getMessage()     // Catch: java.lang.Throwable -> L37
            r0.append(r10)     // Catch: java.lang.Throwable -> L37
            java.lang.String r10 = r0.toString()     // Catch: java.lang.Throwable -> L37
            android.util.Log.w(r11, r10)     // Catch: java.lang.Throwable -> L37
            r1.release()
            return r3
        Lc0:
            r1.release()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro0.k(android.content.Context, android.net.Uri):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static qo0 m(Context context, Uri uri) {
        int i = uri;
        qo0 qo0Var = new qo0();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(context, (Uri) i);
                int d = bp0.d(-1, mediaMetadataRetriever.extractMetadata(18));
                int d2 = bp0.d(-1, mediaMetadataRetriever.extractMetadata(19));
                int d3 = bp0.d(0, mediaMetadataRetriever.extractMetadata(24));
                if (d <= 0 || d2 <= 0) {
                    b20.l("Video size not available");
                    return null;
                }
                qo0Var.a = d;
                qo0Var.b = d2;
                qo0Var.c = d3;
                mediaMetadataRetriever = new MediaMetadataRetriever();
                int i2 = 30;
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(context, (Uri) i);
                        String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(32);
                        long parseLong = extractMetadata != null ? Long.parseLong(extractMetadata) : 0L;
                        long parseLong2 = extractMetadata2 != null ? Long.parseLong(extractMetadata2) : 0L;
                        try {
                            if (parseLong <= 0 || parseLong2 <= 0) {
                                i = k(context, uri);
                                if (i > 0) {
                                    Log.d("Recording", "Video FPS measured from samples: " + ((int) i));
                                } else {
                                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(25);
                                    if (extractMetadata3 != null) {
                                        i = (int) Math.round(Double.parseDouble(extractMetadata3));
                                        Log.d("Recording", "Video FPS from CAPTURE_FRAMERATE: " + ((int) i));
                                    } else {
                                        Log.w("Recording", "Could not determine video FPS, using default 30fps");
                                        i = 30;
                                    }
                                }
                            } else {
                                i = (int) Math.round((parseLong2 * 1000.0d) / parseLong);
                                Log.d("Recording", "Video FPS from frame count: " + ((int) i) + " (" + parseLong2 + " frames / " + parseLong + "ms)");
                            }
                        } catch (Exception e) {
                            Log.w("Recording", "Error getting video FPS, using default 30fps: " + e.getMessage());
                        }
                    } catch (Exception e2) {
                        i = 30;
                        Log.w("Recording", "Error getting video FPS, using default 30fps: " + e2.getMessage());
                    }
                    if (i >= 15 && i <= 120) {
                        i2 = i;
                    }
                    qo0Var.d = i2;
                    return qo0Var;
                } finally {
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        } catch (Exception e3) {
            p5.b("Retriever error, " + e3.getMessage());
            oi1.L("Importing error", "Metadati del video importato non leggibili", e3);
            throw new IOException("Video metadata not readable", e3);
        }
    }

    public final Size a(int i, int i2, int i3) {
        if (i3 == 90 || i3 == 270) {
            i2 = i;
            i = i2;
        }
        MainActivity mainActivity = this.a;
        return (i <= 0 || i2 <= 0) ? af.K(mainActivity.w1, 1.0f) : af.K(mainActivity.w1, i / i2);
    }

    public final void c(Uri uri, Bitmap bitmap) {
        boolean equals = uri.equals(this.b);
        this.b = uri;
        if (!equals) {
            TapeeApp.u.b(null, "photo_imported");
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = 0;
        Size a = a(width, height, 0);
        po0 d = d(a);
        float f = d.c;
        float f2 = d.b;
        StringBuilder v = ev.v("Original: ", width, "x", height, " -> Resized: ");
        v.append(a.getWidth());
        v.append("x");
        v.append(a.getHeight());
        v.append(" -> Cropped: ");
        MainActivity mainActivity = this.a;
        v.append(mainActivity.B1.getWidth());
        v.append("x");
        v.append(mainActivity.B1.getHeight());
        v.append(" crop=");
        v.append(f2);
        v.append(",");
        v.append(f);
        Log.e("ImageResize", v.toString());
        j();
        Size size = mainActivity.B1;
        int i2 = lx.a;
        jc jcVar = new jc();
        jcVar.h = -1;
        jcVar.i = -1;
        jcVar.f = bitmap;
        int width2 = size.getWidth();
        int height2 = size.getHeight();
        jcVar.h = width2;
        jcVar.i = height2;
        jcVar.d = "";
        jcVar.b = true;
        jcVar.c = false;
        mainActivity.o1 = jcVar.c(mainActivity.p);
        mainActivity.p.f(mainActivity.z1 ? 3 : 0);
        mainActivity.p.setRenderMode(0);
        t00 t00Var = mainActivity.o1.g;
        if (t00Var instanceof kc) {
            kc kcVar = (kc) t00Var;
            kcVar.b0 = f2;
            kcVar.c0 = f;
        }
        mainActivity.J0 = false;
        mainActivity.H0 = false;
        mainActivity.runOnUiThread(new oo0(this, i));
        mainActivity.m0();
        mainActivity.p.requestLayout();
        mainActivity.p.c();
        mainActivity.runOnUiThread(new fn0(mainActivity, 13));
    }

    public final po0 d(Size size) {
        float f;
        po0 po0Var;
        float A = TapeeApp.v.A();
        MainActivity mainActivity = this.a;
        float f2 = 1.0f;
        if (A <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            po0Var = new po0(size, 1.0f, 1.0f);
        } else {
            float width = size.getWidth() / size.getHeight();
            if (width > A) {
                float f3 = A / width;
                f = 1.0f;
                f2 = f3;
            } else {
                f = width / A;
            }
            po0Var = new po0(af.K(mainActivity.w1, A), f2, f);
        }
        this.c = TapeeApp.v.A();
        mainActivity.B1 = po0Var.a;
        return po0Var;
    }

    public final void e(Uri uri, qo0 qo0Var) {
        boolean equals = uri.equals(this.b);
        this.b = uri;
        if (!equals) {
            TapeeApp.u.b(null, "video_imported");
        }
        this.g = qo0Var.d;
        int i = qo0Var.a;
        int i2 = qo0Var.b;
        Size a = a(i, i2, qo0Var.c);
        po0 d = d(a);
        StringBuilder v = ev.v("Loading video - Original: ", i, "x", i2, " -> Resized: ");
        v.append(a.getWidth());
        v.append("x");
        v.append(a.getHeight());
        v.append(" -> Cropped: ");
        v.append(this.a.B1.getWidth());
        v.append("x");
        v.append(this.a.B1.getHeight());
        v.append(" crop=");
        v.append(d.b);
        v.append(",");
        v.append(d.c);
        Log.e("VideoImport", v.toString());
        j();
        boolean z = false;
        this.d = false;
        MainActivity mainActivity = this.a;
        Size size = mainActivity.B1;
        int i3 = lx.a;
        zl1 zl1Var = new zl1();
        zl1Var.g = true;
        zl1Var.h = 1.0f;
        zl1Var.i = new yt();
        zl1Var.j = true;
        zl1Var.l = -1;
        zl1Var.m = -1;
        zl1Var.f = uri;
        int width = size.getWidth();
        int height = size.getHeight();
        zl1Var.l = width;
        zl1Var.m = height;
        zl1Var.g = false;
        zl1Var.h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        zl1Var.d = "";
        zl1Var.b = true;
        zl1Var.c = true;
        mainActivity.o1 = zl1Var.c(this.a.p);
        MainActivity mainActivity2 = this.a;
        mainActivity2.p.f(mainActivity2.z1 ? 3 : 0);
        this.a.p.setRenderMode(0);
        MainActivity mainActivity3 = this.a;
        mainActivity3.J0 = true;
        mainActivity3.m0();
        t00 t00Var = this.a.o1.g;
        if (t00Var instanceof am1) {
            am1 am1Var = (am1) t00Var;
            float f = d.b;
            float f2 = d.c;
            am1Var.e0 = f;
            am1Var.f0 = f2;
            SurfaceFitView surfaceFitView = am1Var.g0;
            if (surfaceFitView != null) {
                surfaceFitView.c();
            }
            am1Var.m0 = new n8(20, this, am1Var, z);
            am1Var.n0 = new u70(this, 3);
            am1Var.o0 = new n4(this, 15);
        }
        this.a.D0();
    }

    public final void g(final Uri uri, final String str) {
        final int i = this.e + 1;
        this.e = i;
        this.f = true;
        MainActivity mainActivity = this.a;
        final int width = mainActivity.w1.getWidth() * 2;
        final ContentResolver contentResolver = mainActivity.getContentResolver();
        if (mainActivity.f0(new Runnable() { // from class: no0
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap;
                Bitmap bitmap2;
                ContentResolver contentResolver2 = contentResolver;
                Uri uri2 = uri;
                Exception exc = null;
                try {
                    bitmap = ro0.f(contentResolver2, uri2, width);
                } catch (Exception e) {
                    e = e;
                    bitmap = null;
                }
                try {
                    bitmap2 = ro0.b(contentResolver2, uri2, bitmap);
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    bitmap2 = bitmap;
                    Exception exc2 = exc;
                    ro0 ro0Var = ro0.this;
                    ro0Var.a.runOnUiThread(new hn0(ro0Var, i, bitmap2, exc2, str, uri2));
                }
                Exception exc22 = exc;
                ro0 ro0Var2 = ro0.this;
                ro0Var2.a.runOnUiThread(new hn0(ro0Var2, i, bitmap2, exc22, str, uri2));
            }
        })) {
            return;
        }
        this.f = false;
    }

    public final void h(Uri uri, String str) {
        MainActivity mainActivity = this.a;
        String str2 = null;
        try {
            String type = mainActivity.getContentResolver().getType(uri);
            if (type != null) {
                str = type;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            mainActivity.z.setIcon(R.drawable.ic_cam_close);
            mainActivity.z.setLabel("CLOSE");
            mainActivity.z.setContentDescription("Close the imported media and go back to the camera");
            if (str != null && str.startsWith("video/")) {
                i(uri, str);
                return;
            }
            if (str != null && str.startsWith("image/")) {
                g(uri, str);
                return;
            }
            p5.b("Cant find mimetype");
            Log.e("Importing error", "Import: Cant find mimetype");
            mainActivity.v();
            kr1.I(mainActivity, "Failed to load from Gallery, contact support", false);
        } catch (Exception e2) {
            e = e2;
            str2 = str;
            l(str2, e);
        }
    }

    public final void i(final Uri uri, final String str) {
        MainActivity mainActivity = this.a;
        mainActivity.u0(null);
        final int i = this.e + 1;
        this.e = i;
        this.f = true;
        final Context applicationContext = mainActivity.getApplicationContext();
        if (mainActivity.f0(new Runnable() { // from class: mo0
            @Override // java.lang.Runnable
            public final void run() {
                Exception exc;
                qo0 qo0Var;
                Context context = applicationContext;
                Uri uri2 = uri;
                try {
                    qo0Var = ro0.m(context, uri2);
                    exc = null;
                } catch (Exception e) {
                    exc = e;
                    qo0Var = null;
                }
                ro0 ro0Var = ro0.this;
                ro0Var.a.runOnUiThread(new hn0(ro0Var, i, exc, str, uri2, qo0Var));
            }
        })) {
            return;
        }
        this.f = false;
    }

    public final void j() {
        MainActivity mainActivity = this.a;
        mainActivity.D();
        g21 g21Var = mainActivity.x1;
        boolean z = false;
        if (g21Var != null) {
            ((f21) g21Var.e).disable();
            g21 g21Var2 = mainActivity.x1;
            g21Var2.b = false;
            g21Var2.a = -1L;
        }
        Size size = mainActivity.B1;
        if (size != null && size.getHeight() > mainActivity.B1.getWidth()) {
            z = true;
        }
        if (mainActivity.p != null) {
            mainActivity.n(z);
        }
    }

    public final void l(String str, Exception exc) {
        this.f = false;
        p5.b("Load failed " + exc.getMessage());
        oi1.L("Importing error", "Import: caricamento fallito", exc);
        MainActivity mainActivity = this.a;
        mainActivity.v();
        if (str != null && (((str.equals("image/heic") || str.equals("image/heif")) && Build.VERSION.SDK_INT < 28) || (str.equals("image/avif") && Build.VERSION.SDK_INT < 31))) {
            kr1.I(mainActivity, "This photo format isn't supported on this Android version", true);
        } else {
            kr1.I(mainActivity, "Failed to load from Gallery, contact support", false);
        }
    }

    public final void n() {
        Uri uri;
        MainActivity mainActivity = this.a;
        if (!mainActivity.I0 || this.b == null) {
            return;
        }
        float A = TapeeApp.v.A();
        if (A == this.c) {
            return;
        }
        Log.e("ImportCrop", "Aspect changed (" + this.c + " -> " + A + "): reloading imported media " + this.b);
        if (!mainActivity.I0 || (uri = this.b) == null) {
            return;
        }
        if (mainActivity.J0) {
            i(uri, null);
        } else {
            g(uri, null);
        }
    }

    public final boolean o(int i) {
        if (i == this.e) {
            this.f = false;
            MainActivity mainActivity = this.a;
            if (mainActivity.I0 && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                return true;
            }
        }
        return false;
    }
}
