package defpackage;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Size;
import android.util.SizeF;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;
import com.google.protobuf.DescriptorProtos;
import com.owner.tapee.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ef0 implements zs, xk {
    public static final my b;
    public static final my c;
    public static final my d;
    public static boolean h = true;
    public static Field i;
    public static boolean j;
    public static final int[] a = new int[1];
    public static final hz0 e = new hz0(2);
    public static final hz0 f = new hz0(3);
    public static final hz0 g = new hz0(4);

    static {
        int i2 = 2;
        b = new my("UNDEFINED", i2);
        c = new my("REUSABLE_CLAIMED", i2);
        d = new my("NO_OWNER", i2);
    }

    public static void A0(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    public static ve0 E0(xe0 xe0Var, int i2) {
        xe0Var.getClass();
        boolean z = i2 > 0;
        Integer valueOf = Integer.valueOf(i2);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
        }
        int i3 = xe0Var.p;
        int i4 = xe0Var.q;
        if (xe0Var.r <= 0) {
            i2 = -i2;
        }
        return new ve0(i3, i4, i2);
    }

    public static jd F(int i2, int i3, cd cdVar) {
        int i4 = i3 & 2;
        cd cdVar2 = cd.p;
        if (i4 != 0) {
            cdVar = cdVar2;
        }
        if (i2 == -2) {
            if (cdVar != cdVar2) {
                return new ll(1, cdVar);
            }
            mg.a.getClass();
            return new jd(lg.b);
        }
        if (i2 != -1) {
            return i2 != 0 ? i2 != Integer.MAX_VALUE ? cdVar == cdVar2 ? new jd(i2) : new ll(i2, cdVar) : new jd(DescriptorProtos.Edition.EDITION_MAX_VALUE) : cdVar == cdVar2 ? new jd(0) : new ll(1, cdVar);
        }
        if (cdVar == cdVar2) {
            return new ll(1, cd.q);
        }
        t0.k("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static final gs1 F0(rg0 rg0Var, a71 a71Var) {
        a71Var.getClass();
        zu0 kind = a71Var.getKind();
        if (kind instanceof sw0) {
            return gs1.u;
        }
        if (J(kind, xb1.t)) {
            return gs1.s;
        }
        if (!J(kind, xb1.u)) {
            return gs1.r;
        }
        a71 Q = Q(a71Var.g(0), rg0Var.b);
        zu0 kind2 = Q.getKind();
        if ((kind2 instanceof sx0) || J(kind2, f71.s)) {
            return gs1.t;
        }
        throw xc.b(Q);
    }

    public static final mn G(jo joVar) {
        if (joVar.get(wa.v) == null) {
            joVar = joVar.plus(fu1.a());
        }
        return new mn(joVar);
    }

    public static final long G0(String str, long j2, long j3, long j4) {
        String str2;
        int i2 = zd1.a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j2;
        }
        Long k0 = ub1.k0(10, str2);
        if (k0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = k0.longValue();
        if (j3 <= longValue && longValue <= j4) {
            return longValue;
        }
        StringBuilder sb = new StringBuilder("System property '");
        sb.append(str);
        sb.append("' should be in range ");
        sb.append(j3);
        tg1.w(sb, "..", j4, ", but is '");
        sb.append(longValue);
        sb.append('\'');
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final mn H() {
        hc1 e2 = xc.e();
        au auVar = aw.a;
        return new mn(sc.Q(e2, nn0.a));
    }

    public static int H0(String str, int i2, int i3) {
        return (int) G0(str, i2, 1L, (i3 & 8) != 0 ? DescriptorProtos.Edition.EDITION_MAX_VALUE : 2097150);
    }

    public static final tx0 I(String str) {
        sx0 sx0Var = sx0.A;
        if (nb1.A0(str)) {
            t0.k("Blank serial names are prohibited");
            return null;
        }
        Object it = ((un0) ux0.a.values()).iterator();
        while (((rn0) it).hasNext()) {
            vi0 vi0Var = (vi0) ((pn0) it).next();
            if (str.equals(vi0Var.getDescriptor().h())) {
                StringBuilder v = fo.v("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                v.append(x11.a(vi0Var.getClass()).c());
                v.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                t0.k(ob1.e0(v.toString()));
                return null;
            }
        }
        return new tx0(str, sx0Var);
    }

    public static void I0() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static boolean J(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static void J0(String str) {
        ck ckVar = new ck(ev.p("lateinit property ", str, " has not been initialized"));
        A0(ckVar, ef0.class.getName());
        throw ckVar;
    }

    public static int K(Bitmap bitmap, boolean z) {
        int[] iArr = a;
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        GLES20.glBindTexture(3553, i2);
        GLES20.glTexParameteri(3553, 10241, z ? 9987 : 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        if (z) {
            GLES20.glGenerateMipmap(3553);
        }
        return i2;
    }

    public static final long K0(long j2) {
        int i2 = cx.s;
        boolean z = j2 > 0;
        if (z) {
            return cx.h(cx.k(j2, us1.g0(999999L, fx.NANOSECONDS)));
        }
        if (!z) {
            return 0L;
        }
        te0.b();
        return 0L;
    }

    public static c71 L(String str, a71[] a71VarArr) {
        if (nb1.A0(str)) {
            t0.k("Blank serial names are prohibited");
            return null;
        }
        gi giVar = new gi(str);
        return new c71(str, xb1.s, giVar.c.size(), na.o0(a71VarArr), giVar);
    }

    public static final fj1 L0(String str) {
        int i2;
        oi1.p(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        if (X(charAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int i4 = 119304647;
        while (i2 < length) {
            int digit = Character.digit((int) str.charAt(i2), 10);
            if (digit < 0) {
                return null;
            }
            int i5 = i3 ^ Integer.MIN_VALUE;
            if (Integer.compare(i5, i4 ^ Integer.MIN_VALUE) > 0) {
                if (i4 != 119304647 || Integer.compare(i5, -1717986919) > 0) {
                    return null;
                }
                i4 = 429496729;
            }
            int i6 = i3 * 10;
            int i7 = digit + i6;
            if (Integer.compare(i7 ^ Integer.MIN_VALUE, i6 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            i3 = i7;
        }
        return new fj1(i3);
    }

    public static final c71 M(String str, zu0 zu0Var, a71[] a71VarArr, o80 o80Var) {
        if (nb1.A0(str)) {
            t0.k("Blank serial names are prohibited");
            return null;
        }
        if (zu0Var.equals(xb1.s)) {
            t0.k("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        gi giVar = new gi(str);
        o80Var.invoke(giVar);
        return new c71(str, zu0Var, giVar.c.size(), na.o0(a71VarArr), giVar);
    }

    public static final kj1 M0(String str) {
        str.getClass();
        int i2 = 10;
        oi1.p(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        if (X(charAt, 48) < 0) {
            i3 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long j2 = 0;
        long j3 = 512409557603043100L;
        while (i3 < length) {
            int digit = Character.digit((int) str.charAt(i3), i2);
            if (digit < 0) {
                return null;
            }
            long j4 = j2 ^ Long.MIN_VALUE;
            int i4 = length;
            if (Long.compare(j4, j3 ^ Long.MIN_VALUE) > 0) {
                if (j3 != 512409557603043100L || Long.compare(j4, -7378697629483820647L) > 0) {
                    return null;
                }
                j3 = 1844674407370955161L;
            }
            long j5 = j2 * 10;
            long j6 = (digit & 4294967295L) + j5;
            if (Long.compare(j6 ^ Long.MIN_VALUE, j5 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i3++;
            j2 = j6;
            length = i4;
            i2 = 10;
        }
        return new kj1(j2);
    }

    public static c71 N(String str, zu0 zu0Var, a71[] a71VarArr) {
        if (nb1.A0(str)) {
            t0.k("Blank serial names are prohibited");
            return null;
        }
        if (zu0Var.equals(xb1.s)) {
            t0.k("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        gi giVar = new gi(str);
        return new c71(str, zu0Var, giVar.c.size(), na.o0(a71VarArr), giVar);
    }

    public static xe0 N0(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new xe0(i2, i3 - 1, 1);
        }
        xe0 xe0Var = xe0.s;
        return xe0.s;
    }

    public static final Bundle O(xv0... xv0VarArr) {
        Bundle bundle = new Bundle(xv0VarArr.length);
        for (xv0 xv0Var : xv0VarArr) {
            String str = (String) xv0Var.p;
            Object obj = xv0Var.q;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        t0.k(fo.n("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\""));
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    t0.k(fo.n("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\""));
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final void P(uo uoVar, CancellationException cancellationException) {
        dg0 dg0Var = (dg0) uoVar.getCoroutineContext().get(wa.v);
        if (dg0Var != null) {
            dg0Var.g(cancellationException);
        } else {
            te0.j(uoVar, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static final void P0(FileOutputStream fileOutputStream, String str, Charset charset) {
        charset.getClass();
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        onUnmappableCharacter.getClass();
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) Math.ceil(onUnmappableCharacter.maxBytesPerChar())));
        allocate2.getClass();
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            int min = Math.min(8192 - i3, str.length() - i2);
            int i4 = i2 + min;
            char[] array = allocate.array();
            array.getClass();
            str.getChars(i2, i4, array, i3);
            allocate.limit(min + i3);
            i3 = 1;
            if (!onUnmappableCharacter.encode(allocate, allocate2, i4 == str.length()).isUnderflow()) {
                t0.o("Check failed.");
                return;
            }
            fileOutputStream.write(allocate2.array(), 0, allocate2.position());
            if (allocate.position() != allocate.limit()) {
                allocate.put(0, allocate.get());
            } else {
                i3 = 0;
            }
            allocate.clear();
            allocate2.clear();
            i2 = i4;
        }
    }

    public static final a71 Q(a71 a71Var, p21 p21Var) {
        a71 Q;
        vi0 b2;
        a71Var.getClass();
        p21Var.getClass();
        if (!J(a71Var.getKind(), e71.s)) {
            return a71Var.isInline() ? Q(a71Var.g(0), p21Var) : a71Var;
        }
        ji0 B = oi1.B(a71Var);
        a71 a71Var2 = null;
        if (B != null && (b2 = p21.b(p21Var, B)) != null) {
            a71Var2 = b2.getDescriptor();
        }
        return (a71Var2 == null || (Q = Q(a71Var2, p21Var)) == null) ? a71Var : Q;
    }

    public static float R(float f2, float f3, float f4) {
        return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
    }

    public static int S(int i2, int i3, int i4) {
        return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
    }

    public static float T(float f2, float f3, float f4) {
        if (f3 <= f4) {
            return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int U(int i2, int i3) {
        if (i3 < 0) {
            t0.k(fo.i(i3, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
            return 0;
        }
        if (i2 < 0) {
            return 0;
        }
        return i2 > i3 ? i3 : i2;
    }

    public static long V(long j2) {
        if (j2 < -4611686018427387903L) {
            return -4611686018427387903L;
        }
        if (j2 > 4611686018427387903L) {
            return 4611686018427387903L;
        }
        return j2;
    }

    public static long W(long j2, gm0 gm0Var) {
        long j3 = gm0Var.q;
        long j4 = gm0Var.p;
        if (!gm0Var.isEmpty()) {
            return j2 < Long.valueOf(j4).longValue() ? Long.valueOf(j4).longValue() : j2 > Long.valueOf(j3).longValue() ? Long.valueOf(j3).longValue() : j2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + gm0Var + '.');
    }

    public static int X(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    public static ga0 Y(GetTopicsResponse getTopicsResponse) {
        List topics;
        List encryptedTopics;
        byte[] encryptedTopic;
        String keyIdentifier;
        byte[] encapsulatedKey;
        long taxonomyVersion;
        long modelVersion;
        int topicId;
        getTopicsResponse.getClass();
        ArrayList arrayList = new ArrayList();
        topics = getTopicsResponse.getTopics();
        Iterator it = topics.iterator();
        while (it.hasNext()) {
            Topic i2 = v2.i(it.next());
            taxonomyVersion = i2.getTaxonomyVersion();
            modelVersion = i2.getModelVersion();
            topicId = i2.getTopicId();
            arrayList.add(new ug1(taxonomyVersion, modelVersion, topicId));
        }
        ArrayList arrayList2 = new ArrayList();
        encryptedTopics = getTopicsResponse.getEncryptedTopics();
        Iterator it2 = encryptedTopics.iterator();
        while (it2.hasNext()) {
            EncryptedTopic a2 = hp.a(it2.next());
            encryptedTopic = a2.getEncryptedTopic();
            encryptedTopic.getClass();
            keyIdentifier = a2.getKeyIdentifier();
            keyIdentifier.getClass();
            encapsulatedKey = a2.getEncapsulatedKey();
            encapsulatedKey.getClass();
            arrayList2.add(new cz(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new ga0(arrayList, arrayList2);
    }

    public static final Object Z(s80 s80Var, rn rnVar) {
        t51 t51Var = new t51(rnVar, rnVar.getContext());
        return zu0.h0(t51Var, true, t51Var, s80Var);
    }

    public static final z41 a0(qp qpVar) {
        z41 z41Var;
        qpVar.getClass();
        k51 k51Var = (k51) qpVar.a(e);
        Bundle bundle = null;
        if (k51Var == null) {
            t0.k("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        en1 en1Var = (en1) qpVar.a(f);
        if (en1Var == null) {
            t0.k("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) qpVar.a(g);
        String str = (String) qpVar.a(cn1.b);
        if (str == null) {
            t0.k("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        g51 b2 = k51Var.getSavedStateRegistry().b();
        d51 d51Var = b2 instanceof d51 ? (d51) b2 : null;
        if (d51Var == null) {
            t0.o("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = l0(en1Var).a;
        z41 z41Var2 = (z41) linkedHashMap.get(str);
        if (z41Var2 != null) {
            return z41Var2;
        }
        d51Var.b();
        Bundle bundle3 = d51Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = O((xv0[]) Arrays.copyOf(new xv0[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                d51Var.c = null;
            }
            bundle = bundle4;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            z41Var = new z41();
        } else {
            ClassLoader classLoader = z41.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            sn0 sn0Var = new sn0(bundle2.size());
            for (String str2 : bundle2.keySet()) {
                str2.getClass();
                sn0Var.put(str2, bundle2.get(str2));
            }
            z41Var = new z41(sn0Var.b());
        }
        linkedHashMap.put(str, z41Var);
        return z41Var;
    }

    public static xm1 b0(Class cls) {
        cls.getClass();
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                t0.j(cls, "Cannot create an instance of ");
                return null;
            }
            try {
                Object newInstance = declaredConstructor.newInstance(null);
                newInstance.getClass();
                return (xm1) newInstance;
            } catch (IllegalAccessException e2) {
                te0.l("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                te0.l("Cannot create an instance of ", cls, e3);
                return null;
            }
        } catch (NoSuchMethodException e4) {
            te0.l("Cannot create an instance of ", cls, e4);
            return null;
        }
    }

    public static Bitmap c0(Resources resources, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i4 = 1;
        options.inJustDecodeBounds = true;
        options.inScaled = false;
        BitmapFactory.decodeResource(resources, i2, options);
        int max = Math.max(options.outWidth, options.outHeight);
        if (max <= 0) {
            return null;
        }
        while (true) {
            int i5 = i4 * 2;
            if (max / i5 < Math.max(1, i3)) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i4;
                options2.inScaled = false;
                options2.inPreferredConfig = Bitmap.Config.RGB_565;
                try {
                    return BitmapFactory.decodeResource(resources, i2, options2);
                } catch (OutOfMemoryError unused) {
                    return null;
                }
            }
            i4 = i5;
        }
    }

    public static final Object e0(long j2, rn rnVar) {
        if (j2 > 0) {
            tf tfVar = new tf(1, oi1.D(rnVar));
            tfVar.r();
            if (j2 < Long.MAX_VALUE) {
                j0(tfVar.t).m(j2, tfVar);
            }
            Object q = tfVar.q();
            if (q == vo.p) {
                return q;
            }
        }
        return ak1.a;
    }

    public static final Object f0(long j2, sn snVar) {
        Object e0 = e0(K0(j2), snVar);
        return e0 == vo.p ? e0 : ak1.a;
    }

    public static final void g0(k51 k51Var) {
        mj0 mj0Var = ((xj0) k51Var.getLifecycle()).i;
        if (mj0Var == mj0.q || mj0Var == mj0.r) {
            if (k51Var.getSavedStateRegistry().b() == null) {
                d51 d51Var = new d51(k51Var.getSavedStateRegistry(), (en1) k51Var);
                k51Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", d51Var);
                k51Var.getLifecycle().a(new p01(d51Var, 4));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Failed to enable `SavedStateHandle` for `" + k51Var + "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `" + mj0Var + "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.").toString());
    }

    public static final vi0 h0(j0 j0Var, xk xkVar, String str) {
        j0Var.getClass();
        vi0 a2 = j0Var.a(xkVar, str);
        if (a2 != null) {
            return a2;
        }
        fu1.K(str, j0Var.c());
        throw null;
    }

    public static final vi0 i0(j0 j0Var, bz bzVar, Object obj) {
        j0Var.getClass();
        obj.getClass();
        vi0 b2 = j0Var.b(bzVar, obj);
        if (b2 != null) {
            return b2;
        }
        fi a2 = x11.a(obj.getClass());
        ji0 c2 = j0Var.c();
        c2.getClass();
        String c3 = a2.c();
        if (c3 == null) {
            c3 = String.valueOf(a2);
        }
        fu1.K(c3, c2);
        throw null;
    }

    public static final nu j0(jo joVar) {
        ho hoVar = joVar.get(wa.r);
        nu nuVar = hoVar instanceof nu ? (nu) hoVar : null;
        return nuVar == null ? gt.a : nuVar;
    }

    public static final e51 l0(en1 en1Var) {
        b51 b51Var = new b51();
        qp defaultViewModelCreationExtras = en1Var instanceof db0 ? ((db0) en1Var).getDefaultViewModelCreationExtras() : pp.b;
        defaultViewModelCreationExtras.getClass();
        dn1 viewModelStore = en1Var.getViewModelStore();
        viewModelStore.getClass();
        return (e51) new y4(viewModelStore, b51Var, defaultViewModelCreationExtras).v(x11.a(e51.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static TextView n0(ContextThemeWrapper contextThemeWrapper, String str, float f2) {
        TextView textView = new TextView(contextThemeWrapper);
        textView.setText(str);
        textView.setTextColor(contextThemeWrapper.getColor(R.color.settingsHeader));
        textView.setTextSize(2, 10.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setLetterSpacing(0.08f);
        textView.setPadding(Math.round(3.0f * f2), Math.round(10.0f * f2), 0, Math.round(f2 * 4.0f));
        return textView;
    }

    public static final boolean o0(uo uoVar) {
        dg0 dg0Var = (dg0) uoVar.getCoroutineContext().get(wa.v);
        if (dg0Var != null) {
            return dg0Var.isActive();
        }
        return true;
    }

    public static final b0 q0(Object[] objArr) {
        objArr.getClass();
        return new b0(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac A[Catch: Exception -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x004c, blocks: (B:11:0x0048, B:28:0x00ac), top: B:3:0x0001 }] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap r0(android.content.Context r7, java.lang.String r8) {
        /*
            r0 = 0
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            r1.<init>()     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            r2 = 0
            r1.inScaled = r2     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            r1.inDither = r2     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            r2 = 1
            r1.inInputShareable = r2     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            r1.inPurgeable = r2     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            java.util.Locale r3 = java.util.Locale.US     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> La3 java.io.IOException -> La5
            java.lang.String r4 = r8.toLowerCase(r3)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> La3 java.io.IOException -> La5
            r5 = 2
            java.lang.String r6 = defpackage.ev.g(r5)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> La3 java.io.IOException -> La5
            boolean r4 = r4.startsWith(r6)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> La3 java.io.IOException -> La5
            if (r4 == 0) goto L59
            android.content.res.AssetManager r7 = r7.getAssets()     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            java.lang.String r8 = defpackage.ev.b(r5, r8)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            java.io.InputStream r7 = r7.open(r8)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            if (r7 == 0) goto L46
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeStream(r7, r0, r1)     // Catch: java.lang.Throwable -> L3c java.lang.OutOfMemoryError -> L40 java.io.IOException -> L43
            r7.close()     // Catch: java.lang.Exception -> L37
            return r8
        L37:
            r7 = move-exception
            r7.printStackTrace()
            return r8
        L3c:
            r8 = move-exception
            r0 = r7
            goto Lb0
        L40:
            r8 = move-exception
            goto La7
        L43:
            r8 = move-exception
            goto La7
        L46:
            if (r7 == 0) goto Laf
            r7.close()     // Catch: java.lang.Exception -> L4c
            return r0
        L4c:
            r7 = move-exception
            r7.printStackTrace()
            goto Laf
        L52:
            r8 = move-exception
            goto Lb0
        L54:
            r8 = move-exception
        L55:
            r7 = r0
            goto La7
        L57:
            r8 = move-exception
            goto L55
        L59:
            java.lang.String r4 = r8.toLowerCase(r3)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9f java.io.IOException -> La1
            java.lang.String r5 = defpackage.ev.g(r2)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9f java.io.IOException -> La1
            boolean r4 = r4.startsWith(r5)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9f java.io.IOException -> La1
            if (r4 == 0) goto L70
            java.lang.String r7 = defpackage.ev.b(r2, r8)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeFile(r7, r1)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            return r7
        L70:
            java.lang.String r2 = r8.toLowerCase(r3)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9b java.io.IOException -> L9d
            r3 = 3
            java.lang.String r4 = defpackage.ev.g(r3)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9b java.io.IOException -> L9d
            boolean r2 = r2.startsWith(r4)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9b java.io.IOException -> L9d
            if (r2 == 0) goto L90
            android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            java.lang.String r8 = defpackage.ev.b(r3, r8)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeResource(r7, r8, r1)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            return r7
        L90:
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeFile(r8, r1)     // Catch: java.lang.Throwable -> L52 java.lang.OutOfMemoryError -> L54 java.io.IOException -> L57
            return r7
        L95:
            r8 = r7
            goto Lb0
        L97:
            r8 = r7
            goto L55
        L99:
            r7 = move-exception
            goto L95
        L9b:
            r7 = move-exception
            goto L97
        L9d:
            r7 = move-exception
            goto L97
        L9f:
            r7 = move-exception
            goto L97
        La1:
            r7 = move-exception
            goto L97
        La3:
            r7 = move-exception
            goto L97
        La5:
            r7 = move-exception
            goto L97
        La7:
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L3c
            if (r7 == 0) goto Laf
            r7.close()     // Catch: java.lang.Exception -> L4c
        Laf:
            return r0
        Lb0:
            if (r0 == 0) goto Lba
            r0.close()     // Catch: java.lang.Exception -> Lb6
            goto Lba
        Lb6:
            r7 = move-exception
            r7.printStackTrace()
        Lba:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef0.r0(android.content.Context, java.lang.String):android.graphics.Bitmap");
    }

    public static final mn s0(uo uoVar, jo joVar) {
        return new mn(uoVar.getCoroutineContext().plus(joVar));
    }

    public static final Object t0(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static int u0(xe0 xe0Var) {
        tz0 tz0Var = uz0.p;
        xe0Var.getClass();
        try {
            return vs.X(xe0Var);
        } catch (IllegalArgumentException e2) {
            w31.k(e2.getMessage());
            return 0;
        }
    }

    public static String v0(File file, Charset charset) {
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String W = xc.W(inputStreamReader);
            inputStreamReader.close();
            return W;
        } finally {
        }
    }

    public static final Object w0(Object obj) {
        return obj instanceof bk ? kr1.n(((bk) obj).a) : obj;
    }

    public static final void x0(rn rnVar, Object obj) {
        if (!(rnVar instanceof wv)) {
            rnVar.resumeWith(obj);
            return;
        }
        wv wvVar = (wv) rnVar;
        lo loVar = wvVar.s;
        sn snVar = wvVar.t;
        Throwable b2 = m31.b(obj);
        Object bkVar = b2 == null ? obj : new bk(b2, false);
        if (z0(loVar, snVar.getContext())) {
            wvVar.u = bkVar;
            wvVar.r = 1;
            y0(loVar, snVar.getContext(), wvVar);
            return;
        }
        oz a2 = if1.a();
        if (a2.q >= 4294967296L) {
            wvVar.u = bkVar;
            wvVar.r = 1;
            a2.b0(wvVar);
            return;
        }
        a2.c0(true);
        try {
            dg0 dg0Var = (dg0) snVar.getContext().get(wa.v);
            if (dg0Var == null || dg0Var.isActive()) {
                Object obj2 = wvVar.v;
                jo context = snVar.getContext();
                Object a0 = sc.a0(context, obj2);
                xj1 k0 = a0 != sc.k ? xc.k0(snVar, context, a0) : null;
                try {
                    snVar.resumeWith(obj);
                } finally {
                    if (k0 == null || k0.f0()) {
                        sc.V(context, a0);
                    }
                }
            } else {
                wvVar.resumeWith(kr1.n(dg0Var.k()));
            }
            while (a2.g0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final void y0(lo loVar, jo joVar, Runnable runnable) {
        try {
            loVar.G(joVar, runnable);
        } catch (Throwable th) {
            throw new vv(th, loVar, joVar);
        }
    }

    public static final boolean z0(lo loVar, jo joVar) {
        try {
            return loVar.O(joVar);
        } catch (Throwable th) {
            throw new vv(th, loVar, joVar);
        }
    }

    @Override // defpackage.zs
    public int A(a71 a71Var) {
        a71Var.getClass();
        d0();
        throw null;
    }

    @Override // defpackage.zs
    public boolean B() {
        return true;
    }

    public abstract void B0(boolean z);

    @Override // defpackage.xk
    public boolean C(a71 a71Var, int i2) {
        a71Var.getClass();
        return t();
    }

    public abstract void C0(boolean z);

    @Override // defpackage.zs
    public abstract byte D();

    public void D0(View view, float f2) {
        if (h) {
            try {
                ln1.b(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
        view.setAlpha(f2);
    }

    @Override // defpackage.xk
    public double E(a71 a71Var, int i2) {
        a71Var.getClass();
        return r();
    }

    public abstract TransformationMethod O0(TransformationMethod transformationMethod);

    @Override // defpackage.xk
    public void a(a71 a71Var) {
        a71Var.getClass();
    }

    @Override // defpackage.zs
    public xk b(a71 a71Var) {
        a71Var.getClass();
        return this;
    }

    public void d0() {
        throw new h71(x11.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // defpackage.xk
    public zs e(qx0 qx0Var, int i2) {
        qx0Var.getClass();
        return k(qx0Var.g(i2));
    }

    @Override // defpackage.xk
    public char f(qx0 qx0Var, int i2) {
        qx0Var.getClass();
        return u();
    }

    @Override // defpackage.xk
    public byte h(qx0 qx0Var, int i2) {
        qx0Var.getClass();
        return D();
    }

    @Override // defpackage.xk
    public String i(a71 a71Var, int i2) {
        a71Var.getClass();
        return z();
    }

    @Override // defpackage.zs
    public abstract int j();

    @Override // defpackage.zs
    public zs k(a71 a71Var) {
        a71Var.getClass();
        return this;
    }

    public abstract InputFilter[] k0(InputFilter[] inputFilterArr);

    @Override // defpackage.xk
    public int l(a71 a71Var, int i2) {
        a71Var.getClass();
        return j();
    }

    @Override // defpackage.zs
    public abstract long m();

    public float m0(View view) {
        if (h) {
            try {
                return ln1.a(view);
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
        return view.getAlpha();
    }

    @Override // defpackage.xk
    public Object n(a71 a71Var, int i2, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        if (vi0Var.getDescriptor().b() || B()) {
            return s(vi0Var);
        }
        return null;
    }

    @Override // defpackage.zs
    public abstract short o();

    @Override // defpackage.zs
    public float p() {
        d0();
        throw null;
    }

    public abstract boolean p0();

    @Override // defpackage.xk
    public long q(a71 a71Var, int i2) {
        a71Var.getClass();
        return m();
    }

    @Override // defpackage.zs
    public double r() {
        d0();
        throw null;
    }

    @Override // defpackage.zs
    public boolean t() {
        d0();
        throw null;
    }

    @Override // defpackage.zs
    public char u() {
        d0();
        throw null;
    }

    @Override // defpackage.xk
    public float v(a71 a71Var, int i2) {
        a71Var.getClass();
        return p();
    }

    @Override // defpackage.xk
    public short x(qx0 qx0Var, int i2) {
        qx0Var.getClass();
        return o();
    }

    @Override // defpackage.xk
    public Object y(a71 a71Var, int i2, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        return s(vi0Var);
    }

    @Override // defpackage.zs
    public String z() {
        d0();
        throw null;
    }
}
