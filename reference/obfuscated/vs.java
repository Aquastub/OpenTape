package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.google.protobuf.DescriptorProtos;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class vs implements te1, hn1 {
    public static ri s;
    public static Method u;
    public static boolean v;
    public static final Object p = new Object();
    public static final qb q = new qb();
    public static final ri r = new ri(null, null, null);
    public static final Object t = new Object();

    public static boolean A(vm vmVar) {
        int[] iArr = vmVar.p0;
        int i = iArr[0];
        int i2 = iArr[1];
        vm vmVar2 = vmVar.T;
        wm wmVar = vmVar2 != null ? (wm) vmVar2 : null;
        if (wmVar != null) {
            int i3 = wmVar.p0[0];
        }
        if (wmVar != null) {
            int i4 = wmVar.p0[1];
        }
        boolean z = i == 1 || vmVar.A() || i == 2 || (i == 3 && vmVar.r == 0 && vmVar.W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && vmVar.t(0)) || (i == 3 && vmVar.r == 1 && vmVar.u(0, vmVar.q()));
        boolean z2 = i2 == 1 || vmVar.B() || i2 == 2 || (i2 == 3 && vmVar.s == 0 && vmVar.W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && vmVar.t(1)) || (i2 == 3 && vmVar.s == 1 && vmVar.u(1, vmVar.k()));
        return (vmVar.W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (z || z2)) || (z && z2);
    }

    public static final void B(zu0 zu0Var) {
        zu0Var.getClass();
        if (zu0Var instanceof f71) {
            t0.o("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (zu0Var instanceof sx0) {
            t0.o("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (zu0Var instanceof sw0) {
            t0.o("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final void C(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static final String D(rg0 rg0Var, a71 a71Var) {
        a71Var.getClass();
        rg0Var.getClass();
        for (Annotation annotation : a71Var.getAnnotations()) {
            if (annotation instanceof wg0) {
                return ((wg0) annotation).discriminator();
            }
        }
        return rg0Var.a.g;
    }

    public static boolean E(File file, Resources resources, int i) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i);
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            boolean F = F(file, inputStream);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            return F;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static boolean F(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            fileOutputStream.close();
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return true;
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    public static fu0 G(du0 du0Var, du0 du0Var2, eu0 eu0Var, eu0 eu0Var2) {
        return new fu0(du0Var, du0Var2, eu0Var, eu0Var2);
    }

    public static Drawable H(Context context, int i) {
        return b31.b().c(context, i);
    }

    public static Set I() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final String J(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final Class K(ji0 ji0Var) {
        ji0Var.getClass();
        Class a = ((di) ji0Var).a();
        a.getClass();
        return a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class L(ji0 ji0Var) {
        ji0Var.getClass();
        Class a = ((di) ji0Var).a();
        if (a.isPrimitive()) {
            String name = a.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return a;
    }

    public static Object M(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return h1.d(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static Parcelable[] N(Bundle bundle, String str) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) h1.e(bundle, str) : bundle.getParcelableArray(str);
    }

    public static File O(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static final void P(jo joVar, Throwable th) {
        if (th instanceof vv) {
            th = ((vv) th).p;
        }
        try {
            no noVar = (no) joVar.get(mo.p);
            if (noVar != null) {
                noVar.handleException(joVar, th);
            } else {
                qd.s(joVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                sc.e(runtimeException, th);
                th = runtimeException;
            }
            qd.s(joVar, th);
        }
    }

    public static void Q(int i, em emVar, vm vmVar, boolean z) {
        wl wlVar;
        wl wlVar2;
        boolean z2;
        wl wlVar3;
        wl wlVar4;
        if (vmVar.m) {
            return;
        }
        if (!(vmVar instanceof wm) && vmVar.z() && A(vmVar)) {
            wm.V(vmVar, emVar, new qb());
        }
        wl i2 = vmVar.i(2);
        wl i3 = vmVar.i(4);
        int d = i2.d();
        int d2 = i3.d();
        HashSet hashSet = i2.a;
        if (hashSet != null && i2.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                wl wlVar5 = (wl) it.next();
                vm vmVar2 = wlVar5.d;
                int i4 = i + 1;
                boolean A = A(vmVar2);
                wl wlVar6 = vmVar2.I;
                wl wlVar7 = vmVar2.K;
                if (vmVar2.z() && A) {
                    z2 = true;
                    wm.V(vmVar2, emVar, new qb());
                } else {
                    z2 = true;
                }
                boolean z3 = ((wlVar5 == wlVar6 && (wlVar4 = wlVar7.f) != null && wlVar4.c) || (wlVar5 == wlVar7 && (wlVar3 = wlVar6.f) != null && wlVar3.c)) ? z2 : false;
                int i5 = vmVar2.p0[0];
                if (i5 != 3 || A) {
                    if (!vmVar2.z()) {
                        if (wlVar5 == wlVar6 && wlVar7.f == null) {
                            int e = wlVar6.e() + d;
                            vmVar2.J(e, vmVar2.q() + e);
                            Q(i4, emVar, vmVar2, z);
                        } else if (wlVar5 == wlVar7 && wlVar6.f == null) {
                            int e2 = d - wlVar7.e();
                            vmVar2.J(e2 - vmVar2.q(), e2);
                            Q(i4, emVar, vmVar2, z);
                        } else if (z3 && !vmVar2.x()) {
                            g0(i4, emVar, vmVar2, z);
                        }
                    }
                } else if (i5 == 3 && vmVar2.v >= 0 && vmVar2.u >= 0 && (vmVar2.g0 == 8 || (vmVar2.r == 0 && vmVar2.W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))) {
                    if (!vmVar2.x() && !vmVar2.F && z3 && !vmVar2.x()) {
                        h0(i4, vmVar, emVar, vmVar2, z);
                    }
                }
            }
        }
        if (vmVar instanceof ta0) {
            return;
        }
        HashSet hashSet2 = i3.a;
        if (hashSet2 != null && i3.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                wl wlVar8 = (wl) it2.next();
                vm vmVar3 = wlVar8.d;
                int i6 = i + 1;
                boolean A2 = A(vmVar3);
                wl wlVar9 = vmVar3.I;
                wl wlVar10 = vmVar3.K;
                if (vmVar3.z() && A2) {
                    wm.V(vmVar3, emVar, new qb());
                }
                boolean z4 = (wlVar8 == wlVar9 && (wlVar2 = wlVar10.f) != null && wlVar2.c) || (wlVar8 == wlVar10 && (wlVar = wlVar9.f) != null && wlVar.c);
                int i7 = vmVar3.p0[0];
                if (i7 != 3 || A2) {
                    if (!vmVar3.z()) {
                        if (wlVar8 == wlVar9 && wlVar10.f == null) {
                            int e3 = wlVar9.e() + d2;
                            vmVar3.J(e3, vmVar3.q() + e3);
                            Q(i6, emVar, vmVar3, z);
                        } else if (wlVar8 == wlVar10 && wlVar9.f == null) {
                            int e4 = d2 - wlVar10.e();
                            vmVar3.J(e4 - vmVar3.q(), e4);
                            Q(i6, emVar, vmVar3, z);
                        } else if (z4 && !vmVar3.x()) {
                            g0(i6, emVar, vmVar3, z);
                        }
                    }
                } else if (i7 == 3 && vmVar3.v >= 0 && vmVar3.u >= 0) {
                    if (vmVar3.g0 == 8 || (vmVar3.r == 0 && vmVar3.W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                        if (!vmVar3.x() && !vmVar3.F && z4 && !vmVar3.x()) {
                            h0(i6, vmVar, emVar, vmVar3, z);
                        }
                    }
                }
            }
        }
        vmVar.m = true;
    }

    public static final int R(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        t0.k(fo.i(i, "Could not convert ", " to BackoffPolicy"));
        return 0;
    }

    public static final int S(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return 6;
        }
        t0.k(fo.i(i, "Could not convert ", " to NetworkType"));
        return 0;
    }

    public static final int T(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        t0.k(fo.i(i, "Could not convert ", " to OutOfQuotaPolicy"));
        return 0;
    }

    public static final int U(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        t0.k(fo.i(i, "Could not convert ", " to State"));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static v61 V(s80 s80Var) {
        v61 v61Var = new v61();
        v61Var.s = ((nb) s80Var).create(v61Var, v61Var);
        return v61Var;
    }

    public static MappedByteBuffer W(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public static final int X(xe0 xe0Var) {
        tz0 tz0Var = uz0.p;
        xe0Var.getClass();
        if (xe0Var.isEmpty()) {
            te0.w(xe0Var, "Cannot get random in empty range: ");
            return 0;
        }
        int i = xe0Var.q;
        int i2 = xe0Var.p;
        if (i < Integer.MAX_VALUE) {
            return uz0.q.d(i2, i + 1);
        }
        if (i2 <= Integer.MIN_VALUE) {
            return uz0.q.b();
        }
        return uz0.q.d(i2 - 1, i) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r5 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (r5 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a0(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.Object r0 = defpackage.vs.p
            monitor-enter(r0)
            java.lang.String r1 = ""
            boolean r1 = r6.equals(r1)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            java.lang.String r6 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r5.deleteFile(r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r5 = move-exception
            goto L60
        L14:
            java.lang.String r1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r2 = 0
            java.io.FileOutputStream r5 = r5.openFileOutput(r1, r2)     // Catch: java.lang.Throwable -> L12 java.io.FileNotFoundException -> L57
            org.xmlpull.v1.XmlSerializer r1 = android.util.Xml.newSerializer()     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r1.setOutput(r5, r2)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "UTF-8"
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.startDocument(r3, r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "locales"
            r1.startTag(r2, r3)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "application_locales"
            r1.attribute(r2, r3, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r6 = "locales"
            r1.endTag(r2, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.endDocument()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r5 == 0) goto L4f
        L3e:
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L4f
            goto L4f
        L42:
            r6 = move-exception
            goto L51
        L44:
            r6 = move-exception
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = "Storing App Locales : Failed to persist app-locales in storage "
            android.util.Log.w(r1, r2, r6)     // Catch: java.lang.Throwable -> L42
            if (r5 == 0) goto L4f
            goto L3e
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            goto L5f
        L51:
            if (r5 == 0) goto L56
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L56
        L56:
            throw r6     // Catch: java.lang.Throwable -> L12
        L57:
            java.lang.String r5 = "AppLocalesStorageHelper"
            java.lang.String r6 = "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing "
            android.util.Log.w(r5, r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
        L5f:
            return
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs.a0(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r2 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        if (r5 != 4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x003b, code lost:
    
        if (r3.getName().equals("locales") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003d, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0053, code lost:
    
        if (r2 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b0(android.content.Context r8) {
        /*
            java.lang.Object r0 = defpackage.vs.p
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: java.lang.Throwable -> L4a java.io.FileNotFoundException -> L6a
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L18:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            r6 = 1
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 != r6) goto L2b
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r7 <= r4) goto L44
            goto L2b
        L29:
            r8 = move-exception
            goto L64
        L2b:
            if (r5 == r6) goto L18
            r6 = 4
            if (r5 != r6) goto L31
            goto L18
        L31:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r5 == 0) goto L18
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L44:
            if (r2 == 0) goto L56
        L46:
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L56
            goto L56
        L4a:
            r8 = move-exception
            goto L6c
        L4c:
            java.lang.String r3 = "AppLocalesStorageHelper"
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r3, r4)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L56
            goto L46
        L56:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L5d
            goto L62
        L5d:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: java.lang.Throwable -> L4a
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L64:
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L69
        L69:
            throw r8     // Catch: java.lang.Throwable -> L4a
        L6a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs.b0(android.content.Context):java.lang.String");
    }

    public static int c0(double d) {
        if (Double.isNaN(d)) {
            t0.k("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return DescriptorProtos.Edition.EDITION_MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static int d0(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        t0.k("Cannot round NaN value.");
        return 0;
    }

    public static void e0(g7 g7Var, View view) {
        Window window = g7Var.getWindow();
        kr1.H(window, false);
        u70 u70Var = new u70(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        fu1 mq1Var = i >= 35 ? new mq1(window, u70Var) : i >= 30 ? new lq1(window, u70Var) : i >= 26 ? new jq1(window, u70Var) : new iq1(window, u70Var);
        mq1Var.D(false);
        mq1Var.C(false);
        mq1Var.w(1);
        mq1Var.F();
        w31 w31Var = new w31(13);
        WeakHashMap weakHashMap = pm1.a;
        gm1.c(view, w31Var);
    }

    public static final Object f0(uf1 uf1Var, s80 s80Var) {
        fu1.x(uf1Var, true, new hw(ef0.j0(uf1Var.s.getContext()).w(uf1Var.t, uf1Var, uf1Var.r), 0));
        return zu0.h0(uf1Var, false, uf1Var, s80Var);
    }

    public static void g0(int i, em emVar, vm vmVar, boolean z) {
        float f = vmVar.d0;
        wl wlVar = vmVar.I;
        int d = wlVar.f.d();
        wl wlVar2 = vmVar.K;
        int d2 = wlVar2.f.d();
        int e = wlVar.e() + d;
        int e2 = d2 - wlVar2.e();
        if (d == d2) {
            f = 0.5f;
        } else {
            d = e;
            d2 = e2;
        }
        int q2 = vmVar.q();
        int i2 = (d2 - d) - q2;
        if (d > d2) {
            i2 = (d - d2) - q2;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + d;
        int i4 = i3 + q2;
        if (d > d2) {
            i4 = i3 - q2;
        }
        vmVar.J(i3, i4);
        Q(i + 1, emVar, vmVar, z);
    }

    public static void h0(int i, vm vmVar, em emVar, vm vmVar2, boolean z) {
        float f = vmVar2.d0;
        wl wlVar = vmVar2.I;
        int e = wlVar.e() + wlVar.f.d();
        wl wlVar2 = vmVar2.K;
        int d = wlVar2.f.d() - wlVar2.e();
        if (d >= e) {
            int q2 = vmVar2.q();
            if (vmVar2.g0 != 8) {
                int i2 = vmVar2.r;
                if (i2 == 2) {
                    q2 = (int) (vmVar2.d0 * 0.5f * (vmVar instanceof wm ? vmVar.q() : vmVar.T.q()));
                } else if (i2 == 0) {
                    q2 = d - e;
                }
                q2 = Math.max(vmVar2.u, q2);
                int i3 = vmVar2.v;
                if (i3 > 0) {
                    q2 = Math.min(i3, q2);
                }
            }
            int i4 = e + ((int) ((f * ((d - e) - q2)) + 0.5f));
            vmVar2.J(i4, q2 + i4);
            Q(i + 1, emVar, vmVar2, z);
        }
    }

    public static void i0(int i, em emVar, vm vmVar) {
        float f = vmVar.e0;
        wl wlVar = vmVar.J;
        int d = wlVar.f.d();
        wl wlVar2 = vmVar.L;
        int d2 = wlVar2.f.d();
        int e = wlVar.e() + d;
        int e2 = d2 - wlVar2.e();
        if (d == d2) {
            f = 0.5f;
        } else {
            d = e;
            d2 = e2;
        }
        int k = vmVar.k();
        int i2 = (d2 - d) - k;
        if (d > d2) {
            i2 = (d - d2) - k;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = d + i3;
        int i5 = i4 + k;
        if (d > d2) {
            i4 = d - i3;
            i5 = i4 - k;
        }
        vmVar.K(i4, i5);
        o0(i + 1, emVar, vmVar);
    }

    public static void j0(int i, vm vmVar, em emVar, vm vmVar2) {
        float f = vmVar2.e0;
        wl wlVar = vmVar2.J;
        int e = wlVar.e() + wlVar.f.d();
        wl wlVar2 = vmVar2.L;
        int d = wlVar2.f.d() - wlVar2.e();
        if (d >= e) {
            int k = vmVar2.k();
            if (vmVar2.g0 != 8) {
                int i2 = vmVar2.s;
                if (i2 == 2) {
                    k = (int) (f * 0.5f * (vmVar instanceof wm ? vmVar.k() : vmVar.T.k()));
                } else if (i2 == 0) {
                    k = d - e;
                }
                k = Math.max(vmVar2.x, k);
                int i3 = vmVar2.y;
                if (i3 > 0) {
                    k = Math.min(i3, k);
                }
            }
            int i4 = e + ((int) ((f * ((d - e) - k)) + 0.5f));
            vmVar2.K(i4, k + i4);
            o0(i + 1, emVar, vmVar2);
        }
    }

    public static final int k0(int i) {
        if (i == 0) {
            throw null;
        }
        int A = fo.A(i);
        if (A == 0) {
            return 0;
        }
        int i2 = 1;
        if (A != 1) {
            i2 = 2;
            if (A != 2) {
                i2 = 3;
                if (A != 3) {
                    i2 = 4;
                    if (A != 4) {
                        if (A == 5) {
                            return 5;
                        }
                        te0.b();
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static final void l0(String str, JsonElement jsonElement) {
        StringBuilder v2 = fo.v("Class with serial name ", str, " cannot be serialized polymorphically because it is represented as ");
        v2.append(x11.a(jsonElement.getClass()).c());
        v2.append(". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
        throw new kh0(v2.toString());
    }

    public static final String m0(rn rnVar) {
        Object l31Var;
        if (rnVar instanceof wv) {
            return ((wv) rnVar).toString();
        }
        try {
            l31Var = rnVar + '@' + J(rnVar);
        } catch (Throwable th) {
            l31Var = new l31(th);
        }
        if (m31.b(l31Var) != null) {
            l31Var = rnVar.getClass().getName() + '@' + J(rnVar);
        }
        return (String) l31Var;
    }

    public static void n0(double[] dArr, double[] dArr2, boolean z) {
        int length = dArr.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2++) {
            int i3 = length >> 1;
            while ((i & i3) != 0) {
                i ^= i3;
                i3 >>= 1;
            }
            i ^= i3;
            if (i2 < i) {
                double d = dArr[i2];
                dArr[i2] = dArr[i];
                dArr[i] = d;
                double d2 = dArr2[i2];
                dArr2[i2] = dArr2[i];
                dArr2[i] = d2;
            }
        }
        for (int i4 = 2; i4 <= length; i4 <<= 1) {
            double d3 = ((z ? 2 : -2) * 3.141592653589793d) / i4;
            double cos = Math.cos(d3);
            double sin = Math.sin(d3);
            for (int i5 = 0; i5 < length; i5 += i4) {
                double d4 = 1.0d;
                double d5 = 0.0d;
                int i6 = 0;
                while (true) {
                    int i7 = i4 / 2;
                    if (i6 < i7) {
                        int i8 = i5 + i6;
                        double d6 = dArr[i8];
                        double d7 = dArr2[i8];
                        int i9 = i8 + i7;
                        double d8 = dArr[i9];
                        double d9 = dArr2[i9];
                        double d10 = (d8 * d4) - (d9 * d5);
                        double d11 = (d9 * d4) + (d8 * d5);
                        dArr[i8] = d6 + d10;
                        dArr2[i8] = d7 + d11;
                        dArr[i9] = d6 - d10;
                        dArr2[i9] = d7 - d11;
                        double d12 = (d4 * cos) - (d5 * sin);
                        d5 = (d5 * cos) + (d4 * sin);
                        i6++;
                        d4 = d12;
                    }
                }
            }
        }
        if (z) {
            for (int i10 = 0; i10 < length; i10++) {
                double d13 = length;
                dArr[i10] = dArr[i10] / d13;
                dArr2[i10] = dArr2[i10] / d13;
            }
        }
    }

    public static void o0(int i, em emVar, vm vmVar) {
        boolean z;
        wl wlVar;
        wl wlVar2;
        wl wlVar3;
        wl wlVar4;
        if (vmVar.n) {
            return;
        }
        if (!(vmVar instanceof wm) && vmVar.z() && A(vmVar)) {
            wm.V(vmVar, emVar, new qb());
        }
        wl i2 = vmVar.i(3);
        wl i3 = vmVar.i(5);
        int d = i2.d();
        int d2 = i3.d();
        HashSet hashSet = i2.a;
        if (hashSet != null && i2.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                wl wlVar5 = (wl) it.next();
                vm vmVar2 = wlVar5.d;
                int i4 = i + 1;
                boolean A = A(vmVar2);
                wl wlVar6 = vmVar2.J;
                wl wlVar7 = vmVar2.L;
                if (vmVar2.z() && A) {
                    wm.V(vmVar2, emVar, new qb());
                }
                boolean z2 = (wlVar5 == wlVar6 && (wlVar4 = wlVar7.f) != null && wlVar4.c) || (wlVar5 == wlVar7 && (wlVar3 = wlVar6.f) != null && wlVar3.c);
                int i5 = vmVar2.p0[1];
                if (i5 != 3 || A) {
                    if (!vmVar2.z()) {
                        if (wlVar5 == wlVar6 && wlVar7.f == null) {
                            int e = wlVar6.e() + d;
                            vmVar2.K(e, vmVar2.k() + e);
                            o0(i4, emVar, vmVar2);
                        } else if (wlVar5 == wlVar7 && wlVar6.f == null) {
                            int e2 = d - wlVar7.e();
                            vmVar2.K(e2 - vmVar2.k(), e2);
                            o0(i4, emVar, vmVar2);
                        } else if (z2 && !vmVar2.y()) {
                            i0(i4, emVar, vmVar2);
                        }
                    }
                } else if (i5 == 3 && vmVar2.y >= 0 && vmVar2.x >= 0 && (vmVar2.g0 == 8 || (vmVar2.s == 0 && vmVar2.W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))) {
                    if (!vmVar2.y() && !vmVar2.F && z2 && !vmVar2.y()) {
                        j0(i4, vmVar, emVar, vmVar2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (vmVar instanceof ta0) {
            return;
        }
        HashSet hashSet2 = i3.a;
        if (hashSet2 != null && i3.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                wl wlVar8 = (wl) it2.next();
                vm vmVar3 = wlVar8.d;
                int i6 = i + 1;
                boolean A2 = A(vmVar3);
                wl wlVar9 = vmVar3.J;
                wl wlVar10 = vmVar3.L;
                if (vmVar3.z() && A2) {
                    wm.V(vmVar3, emVar, new qb());
                }
                boolean z4 = (wlVar8 == wlVar9 && (wlVar2 = wlVar10.f) != null && wlVar2.c) || (wlVar8 == wlVar10 && (wlVar = wlVar9.f) != null && wlVar.c);
                int i7 = vmVar3.p0[1];
                if (i7 != 3 || A2) {
                    if (!vmVar3.z()) {
                        if (wlVar8 == wlVar9 && wlVar10.f == null) {
                            int e3 = wlVar9.e() + d2;
                            vmVar3.K(e3, vmVar3.k() + e3);
                            o0(i6, emVar, vmVar3);
                        } else if (wlVar8 == wlVar10 && wlVar9.f == null) {
                            int e4 = d2 - wlVar10.e();
                            vmVar3.K(e4 - vmVar3.k(), e4);
                            o0(i6, emVar, vmVar3);
                        } else if (z4 && !vmVar3.y()) {
                            i0(i6, emVar, vmVar3);
                        }
                    }
                } else if (i7 == 3 && vmVar3.y >= 0 && vmVar3.x >= 0 && (vmVar3.g0 == 8 || (vmVar3.s == 0 && vmVar3.W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))) {
                    if (!vmVar3.y() && !vmVar3.F && z4 && !vmVar3.y()) {
                        j0(i6, vmVar, emVar, vmVar3);
                    }
                }
            }
        }
        wl i8 = vmVar.i(6);
        if (i8.a != null && i8.c) {
            int d3 = i8.d();
            Iterator it3 = i8.a.iterator();
            while (it3.hasNext()) {
                wl wlVar11 = (wl) it3.next();
                vm vmVar4 = wlVar11.d;
                int i9 = i + 1;
                boolean A3 = A(vmVar4);
                wl wlVar12 = vmVar4.M;
                if (vmVar4.z() && A3) {
                    wm.V(vmVar4, emVar, new qb());
                }
                if (vmVar4.p0[z3 ? 1 : 0] != 3 || A3) {
                    if (!vmVar4.z()) {
                        if (wlVar11 == wlVar12) {
                            int e5 = wlVar11.e() + d3;
                            if (vmVar4.E) {
                                int i10 = e5 - vmVar4.a0;
                                int i11 = vmVar4.V + i10;
                                vmVar4.Z = i10;
                                vmVar4.J.l(i10);
                                vmVar4.L.l(i11);
                                wlVar12.l(e5);
                                z = z3 ? 1 : 0;
                                vmVar4.l = z;
                            } else {
                                z = z3 ? 1 : 0;
                            }
                            o0(i9, emVar, vmVar4);
                            z3 = z;
                        }
                    }
                }
                z = z3 ? 1 : 0;
                z3 = z;
            }
        }
        vmVar.n = z3;
    }

    public static final Object p0(jo joVar, Object obj, Object obj2, s80 s80Var, rn rnVar) {
        Object invoke;
        Object a0 = sc.a0(joVar, obj2);
        try {
            ma1 ma1Var = new ma1(rnVar, joVar);
            if (s80Var == null) {
                invoke = oi1.Z(s80Var, obj, ma1Var);
            } else {
                oi1.f(2, s80Var);
                invoke = s80Var.invoke(obj, ma1Var);
            }
            sc.V(joVar, a0);
            if (invoke == vo.p) {
                rnVar.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            sc.V(joVar, a0);
            throw th;
        }
    }

    public static final Object q0(long j, s80 s80Var, sn snVar) {
        if (j > 0) {
            return f0(new uf1(j, snVar), s80Var);
        }
        throw new tf1("Timed out immediately", null);
    }

    public static final Object r0(long j, s80 s80Var, sn snVar) {
        return q0(ef0.K0(j), s80Var, snVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object s0(long r6, defpackage.s80 r8, defpackage.rn r9) {
        /*
            boolean r0 = r9 instanceof defpackage.vf1
            if (r0 == 0) goto L13
            r0 = r9
            vf1 r0 = (defpackage.vf1) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            vf1 r0 = new vf1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.q
            int r1 = r0.r
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            w11 r6 = r0.p
            defpackage.kr1.K(r9)     // Catch: defpackage.tf1 -> L28
            return r9
        L28:
            r7 = move-exception
            goto L56
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            return r2
        L30:
            defpackage.kr1.K(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3a
            goto L5c
        L3a:
            w11 r9 = new w11
            r9.<init>()
            r0.p = r9     // Catch: defpackage.tf1 -> L54
            r0.r = r3     // Catch: defpackage.tf1 -> L54
            uf1 r1 = new uf1     // Catch: defpackage.tf1 -> L54
            r1.<init>(r6, r0)     // Catch: defpackage.tf1 -> L54
            r9.p = r1     // Catch: defpackage.tf1 -> L54
            java.lang.Object r6 = f0(r1, r8)     // Catch: defpackage.tf1 -> L54
            vo r7 = defpackage.vo.p
            if (r6 != r7) goto L53
            return r7
        L53:
            return r6
        L54:
            r7 = move-exception
            r6 = r9
        L56:
            dg0 r8 = r7.p
            java.lang.Object r6 = r6.p
            if (r8 != r6) goto L5d
        L5c:
            return r2
        L5d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs.s0(long, s80, rn):java.lang.Object");
    }

    public static final Object t0(long j, s80 s80Var, rn rnVar) {
        return s0(ef0.K0(j), s80Var, rnVar);
    }

    public static xj v() {
        xj xjVar = new xj(true);
        xjVar.K(null);
        return xjVar;
    }

    public static final ce0 w(vi0 vi0Var, String str) {
        return new ce0(str, new de0(vi0Var));
    }

    public static final void x(vi0 vi0Var, vi0 vi0Var2, String str) {
        if (vi0Var instanceof d61) {
            a71 descriptor = vi0Var2.getDescriptor();
            descriptor.getClass();
            if (us1.j(descriptor).contains(str)) {
                StringBuilder w = fo.w("Sealed class '", vi0Var2.getDescriptor().h(), "' cannot be serialized as base class '", ((d61) vi0Var).getDescriptor().h(), "' because it has property name that conflicts with JSON class discriminator '");
                w.append(str);
                w.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                throw new IllegalStateException(w.toString().toString());
            }
        }
    }

    public static final String y(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static final LinkedHashSet z(byte[] bArr) {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int readInt = objectInputStream.readInt();
                    for (int i = 0; i < readInt; i++) {
                        Uri parse = Uri.parse(objectInputStream.readUTF());
                        boolean readBoolean = objectInputStream.readBoolean();
                        parse.getClass();
                        linkedHashSet.add(new xm(readBoolean, parse));
                    }
                    objectInputStream.close();
                } finally {
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            byteArrayInputStream.close();
            return linkedHashSet;
        } finally {
        }
    }

    public abstract View Y(int i);

    public abstract boolean Z();

    @Override // defpackage.te1
    public int l(ve1 ve1Var) {
        return o(ve1Var).a(i(ve1Var), ve1Var);
    }

    @Override // defpackage.te1
    public gl1 o(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return ve1Var.e(this);
        }
        if (m(ve1Var)) {
            return ((vh) ve1Var).q;
        }
        throw new rk1(fo.k("Unsupported field: ", ve1Var));
    }

    @Override // defpackage.te1
    public Object u(we1 we1Var) {
        if (we1Var == fu1.d || we1Var == fu1.e || we1Var == fu1.f) {
            return null;
        }
        return we1Var.e(this);
    }

    public void k() {
    }

    public void p() {
    }
}
