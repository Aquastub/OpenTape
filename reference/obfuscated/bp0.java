package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class bp0 {
    public static final String a = fo.s(new StringBuilder(), Environment.DIRECTORY_DCIM, "/Tapee");
    public static final ap0 b = new ap0(false);
    public static final ExecutorService c = Executors.newSingleThreadExecutor();

    public static void a(File file, OutputStream outputStream) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static Bitmap b(File file, int i) {
        if (file != null && file.exists() && file.length() != 0) {
            try {
                if (file.getName().endsWith(".mp4")) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                        Bitmap g = g(mediaMetadataRetriever.getFrameAtTime(-1L), i);
                        try {
                            return g;
                        } catch (IOException unused) {
                            return g;
                        }
                    } finally {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (IOException unused2) {
                        }
                    }
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                int max = Math.max(options.outWidth, options.outHeight);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = Math.max(1, max / Math.max(1, i));
                return g(BitmapFactory.decodeFile(file.getAbsolutePath(), options2), i);
            } catch (Exception | OutOfMemoryError e) {
                Log.w("createThumbnail", "Anteprima non generata: " + e.getMessage());
            }
        }
        return null;
    }

    public static File c(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getExternalCacheDir();
        }
        if (externalFilesDir == null || externalFilesDir.exists() || externalFilesDir.mkdirs()) {
            return externalFilesDir;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            kr1.I(context, "Failed to create directory", true);
        }
        return null;
    }

    public static int d(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static ap0 e(Context context, File file, String str) {
        int k = kr1.k(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        ap0 ap0Var = b;
        if (k != 0) {
            Log.e("scanForGallery", "WRITE_EXTERNAL_STORAGE negato: impossibile pubblicare in galleria");
            p5.a("Legacy publish denied");
            return ap0Var;
        }
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "Tapee");
        if (!file2.exists() && !file2.mkdirs()) {
            Log.e("scanForGallery", "mkdirs fallita: " + file2.getAbsolutePath());
            p5.a("Legacy publish mkdirs failed");
            return ap0Var;
        }
        File file3 = new File(file2, file.getName());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                a(file, fileOutputStream);
                fileOutputStream.close();
                final AtomicReference atomicReference = new AtomicReference();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                MediaScannerConnection.scanFile(context, new String[]{file3.getAbsolutePath()}, new String[]{str}, new MediaScannerConnection.OnScanCompletedListener() { // from class: yo0
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str2, Uri uri) {
                        atomicReference.set(uri);
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                return new ap0(true);
            } finally {
            }
        } catch (IOException e) {
            oi1.L("MediaStorage", "Copia in DCIM/Tapee fallita", e);
            file3.delete();
            p5.a("Legacy publish copy failed");
            return ap0Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ap0 f(android.content.Context r8, java.io.File r9, java.lang.String r10, boolean r11) {
        /*
            if (r11 == 0) goto L5
            android.net.Uri r11 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            goto L7
        L5:
            android.net.Uri r11 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        L7:
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r1 = "_display_name"
            java.lang.String r2 = r9.getName()
            r0.put(r1, r2)
            java.lang.String r1 = "mime_type"
            r0.put(r1, r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r1 = android.os.Environment.DIRECTORY_DCIM
            r10.append(r1)
            java.lang.String r1 = "/Tapee"
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            java.lang.String r1 = "relative_path"
            r0.put(r1, r10)
            r10 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            java.lang.String r2 = "is_pending"
            r0.put(r2, r1)
            android.content.ContentResolver r8 = r8.getContentResolver()
            android.net.Uri r11 = r8.insert(r11, r0)
            ap0 r1 = defpackage.bp0.b
            if (r11 != 0) goto L55
            java.lang.String r8 = "scanForGallery"
            java.lang.String r9 = "MediaStore insert fallito, skip"
            android.util.Log.e(r8, r9)
            java.lang.String r8 = "MediaStore insert failed"
            defpackage.p5.a(r8)
            return r1
        L55:
            r3 = 0
            java.io.OutputStream r4 = r8.openOutputStream(r11)     // Catch: java.lang.RuntimeException -> L6b java.io.IOException -> L6e
            if (r4 == 0) goto L70
            a(r9, r4)     // Catch: java.lang.Throwable -> L61
            r9 = r10
            goto L71
        L61:
            r9 = move-exception
            r4.close()     // Catch: java.lang.Throwable -> L66
            goto L6a
        L66:
            r4 = move-exception
            r9.addSuppressed(r4)     // Catch: java.lang.RuntimeException -> L6b java.io.IOException -> L6e
        L6a:
            throw r9     // Catch: java.lang.RuntimeException -> L6b java.io.IOException -> L6e
        L6b:
            r9 = move-exception
        L6c:
            r4 = r3
            goto L7e
        L6e:
            r9 = move-exception
            goto L6c
        L70:
            r9 = r3
        L71:
            if (r4 == 0) goto L86
            r4.close()     // Catch: java.lang.RuntimeException -> L77 java.io.IOException -> L7c
            goto L86
        L77:
            r4 = move-exception
        L78:
            r7 = r4
            r4 = r9
            r9 = r7
            goto L7e
        L7c:
            r4 = move-exception
            goto L78
        L7e:
            java.lang.String r5 = "MediaStorage"
            java.lang.String r6 = "Copia nel MediaStore fallita"
            defpackage.oi1.L(r5, r6, r9)
            r9 = r4
        L86:
            r4 = 0
            if (r9 != 0) goto L92
            r8.delete(r11, r4, r4)
            java.lang.String r8 = "MediaStore copy failed"
            defpackage.p5.a(r8)
            return r1
        L92:
            r0.clear()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r0.put(r2, r9)
            int r8 = r8.update(r11, r0, r4, r4)
            if (r8 >= r10) goto La7
            java.lang.String r8 = "MediaStore finalize returned 0"
            defpackage.p5.a(r8)
        La7:
            ap0 r8 = new ap0
            r8.<init>(r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp0.f(android.content.Context, java.io.File, java.lang.String, boolean):ap0");
    }

    public static Bitmap g(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (max <= i) {
            return bitmap;
        }
        float f = i / max;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(1, Math.round(bitmap.getWidth() * f)), Math.max(1, Math.round(bitmap.getHeight() * f)), true);
        if (createScaledBitmap != bitmap) {
            bitmap.recycle();
        }
        return createScaledBitmap;
    }

    public static ap0 h(Context context, File file, boolean z) {
        boolean exists = file.exists();
        ap0 ap0Var = b;
        if (!exists || file.length() == 0) {
            String str = !file.exists() ? "missing" : "empty";
            StringBuilder v = fo.v("Output ", str, ", skip: ");
            v.append(file.getAbsolutePath());
            Log.e("scanForGallery", v.toString());
            p5.a("Record output ".concat(str));
            return ap0Var;
        }
        boolean endsWith = file.getName().endsWith(".mp4");
        String str2 = endsWith ? "video/mp4" : "image/png";
        try {
            ap0Var = Build.VERSION.SDK_INT >= 29 ? f(context, file, str2, endsWith) : e(context, file, str2);
        } catch (RuntimeException e) {
            oi1.L("MediaStorage", "Pubblicazione in galleria fallita", e);
        }
        if (ap0Var.a && z) {
            file.delete();
        }
        return ap0Var;
    }
}
