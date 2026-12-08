package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ri1 extends qd {
    public static final Class p;
    public static final Constructor q;
    public static final Method r;
    public static final Method s;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        q = constructor;
        p = cls;
        r = method2;
        s = method;
    }

    public static boolean K(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) r.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface L(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) p, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) s.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.qd
    public final Typeface h(Context context, v50 v50Var, Resources resources, int i) {
        Object obj;
        int i2;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = q.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            for (w50 w50Var : v50Var.a) {
                int i3 = w50Var.f;
                File O = vs.O(context);
                if (O != null) {
                    try {
                        if (vs.E(O, resources, i3)) {
                            try {
                                fileInputStream = new FileInputStream(O);
                            } catch (IOException unused2) {
                                mappedByteBuffer = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                i2 = (mappedByteBuffer != null && K(obj, mappedByteBuffer, w50Var.e, w50Var.b, w50Var.c)) ? i2 + 1 : 0;
                            } finally {
                            }
                        }
                    } finally {
                        O.delete();
                    }
                }
                mappedByteBuffer = null;
                if (mappedByteBuffer != null) {
                }
            }
            return L(obj);
        }
        return null;
    }

    @Override // defpackage.qd
    public final Typeface i(Context context, y50[] y50VarArr, int i) {
        Object obj;
        try {
            obj = q.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            int i2 = 0;
            j91 j91Var = new j91(0);
            int length = y50VarArr.length;
            while (true) {
                if (i2 < length) {
                    y50 y50Var = y50VarArr[i2];
                    Uri uri = y50Var.a;
                    ByteBuffer byteBuffer = (ByteBuffer) j91Var.get(uri);
                    if (byteBuffer == null) {
                        byteBuffer = vs.W(context, uri);
                        j91Var.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null || !K(obj, byteBuffer, y50Var.b, y50Var.c, y50Var.d)) {
                        break;
                    }
                    i2++;
                } else {
                    Typeface L = L(obj);
                    if (L != null) {
                        return Typeface.create(L, i);
                    }
                }
            }
        }
        return null;
    }
}
