package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.superwall.sdk.billing.BillingClientUseCaseKt;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class xc {
    public static final po d;
    public static final po e;
    public static boolean i = true;
    public static boolean j = false;
    public static long k = 3000;
    public static long l = 30000;
    public static int m = 3;
    public static volatile boolean n = true;
    public static final rn[] a = new rn[0];
    public static final int[] b = new int[0];
    public static final Object[] c = new Object[0];
    public static final byte[] f = {112, 114, 111, 0};
    public static final byte[] g = {112, 114, 109, 0};
    public static final Object h = new Object();

    static {
        int i2 = 4;
        d = new po(i2);
        e = new po(i2);
    }

    public static j8 A(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        j8 j8Var;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return new j8((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                j8Var = j8.b(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                j8Var = null;
            }
            if (j8Var != null) {
                return j8Var;
            }
        }
        return new j8((Shader) null, (ColorStateList) null, 0);
    }

    public static final int B(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                if (i5 < 0) {
                    i5 += i4;
                }
                int i6 = i2 % i4;
                if (i6 < 0) {
                    i6 += i4;
                }
                int i7 = (i5 - i6) % i4;
                if (i7 < 0) {
                    i7 += i4;
                }
                return i3 - i7;
            }
        } else {
            if (i4 >= 0) {
                t0.k("Step is zero.");
                return 0;
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                if (i9 < 0) {
                    i9 += i8;
                }
                int i10 = i3 % i8;
                if (i10 < 0) {
                    i10 += i8;
                }
                int i11 = (i9 - i10) % i8;
                if (i11 < 0) {
                    i11 += i8;
                }
                return i11 + i3;
            }
        }
        return i3;
    }

    public static boolean C(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final boolean D(rg0 rg0Var, a71 a71Var) {
        a71Var.getClass();
        rg0Var.getClass();
        if (rg0Var.a.b) {
            return true;
        }
        List annotations = a71Var.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof mh0) {
                return true;
            }
        }
        return false;
    }

    public static final long E(long j2) {
        if (j2 < 0) {
            int i2 = cx.s;
            return cx.r;
        }
        int i3 = cx.s;
        return cx.q;
    }

    public static final void F(mh mhVar, String str) {
        mhVar.p(mhVar.b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static boolean G(Object obj) {
        if (obj == null) {
            return true;
        }
        if ((obj instanceof String) && ((String) obj).trim().length() == 0) {
            return true;
        }
        return obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof List ? ((List) obj).isEmpty() : (obj instanceof Object[]) && ((Object[]) obj).length == 0;
    }

    public static ta1 H(uo uoVar, jo joVar, xo xoVar, s80 s80Var, int i2) {
        if ((i2 & 1) != 0) {
            joVar = vy.p;
        }
        if ((i2 & 2) != 0) {
            xoVar = xo.p;
        }
        jo L = L(uoVar, joVar);
        ta1 ej0Var = xoVar == xo.q ? new ej0(L, s80Var) : new ta1(L, true);
        ej0Var.d0(xoVar, ej0Var, s80Var);
        return ej0Var;
    }

    public static List I(Object obj) {
        List singletonList = Collections.singletonList(obj);
        singletonList.getClass();
        return singletonList;
    }

    public static final CharSequence J(CharSequence charSequence, int i2) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i2 != -1) {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str = i3 <= 0 ? "" : ".....";
                String str2 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder u = fo.u(str);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length = charSequence.length();
                if (i4 > length) {
                    i4 = length;
                }
                u.append(charSequence.subSequence(i3, i4).toString());
                u.append(str2);
                return u.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final po K(rg0 rg0Var, a71 a71Var) {
        a71Var.getClass();
        rg0Var.getClass();
        if (ef0.J(a71Var.getKind(), xb1.s)) {
            return rg0Var.a.i;
        }
        return null;
    }

    public static final jo L(uo uoVar, jo joVar) {
        jo s = s(uoVar.getCoroutineContext(), joVar, true);
        au auVar = aw.a;
        return (s == auVar || s.get(wa.r) != null) ? s : s.plus(auVar);
    }

    public static TypedArray M(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static u50 N(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        int i2;
        int i3;
        int i4;
        TypedArray typedArray;
        do {
            next = xmlResourceParser.next();
            i2 = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            d0(xmlResourceParser);
            return null;
        }
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), nz0.b);
        int i5 = 0;
        String string = obtainAttributes.getString(0);
        String string2 = obtainAttributes.getString(5);
        String string3 = obtainAttributes.getString(6);
        String string4 = obtainAttributes.getString(2);
        int resourceId = obtainAttributes.getResourceId(1, 0);
        int i6 = 3;
        int integer = obtainAttributes.getInteger(3, 1);
        int integer2 = obtainAttributes.getInteger(4, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        String string5 = obtainAttributes.getString(7);
        obtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), nz0.c);
                        int i7 = obtainAttributes2.getInt(obtainAttributes2.hasValue(8) ? 8 : 1, CommonGatewayClient.CODE_400);
                        boolean z = 1 == obtainAttributes2.getInt(obtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i8 = obtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = obtainAttributes2.getString(obtainAttributes2.hasValue(7) ? 7 : 4);
                        int i9 = obtainAttributes2.getInt(i8, 0);
                        int i10 = obtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = obtainAttributes2.getResourceId(i10, 0);
                        String string7 = obtainAttributes2.getString(i10);
                        obtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            d0(xmlResourceParser);
                        }
                        arrayList.add(new w50(i7, i9, resourceId2, string7, string6, z));
                    } else {
                        d0(xmlResourceParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new v50((w50[]) arrayList.toArray(new w50[0]));
        }
        List Q = Q(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlResourceParser.next() != i6) {
            if (xmlResourceParser.getEventType() == i2) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    TypedArray obtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), nz0.d);
                    try {
                        String string8 = obtainAttributes3.getString(i5);
                        String string9 = obtainAttributes3.getString(1);
                        i4 = integer;
                        String string10 = obtainAttributes3.getString(i2);
                        if (string8 == null) {
                            typedArray = obtainAttributes3;
                            throw new XmlPullParserException("query attribute must be set in fallback element");
                        }
                        while (xmlResourceParser.next() != i6) {
                            d0(xmlResourceParser);
                        }
                        try {
                            typedArray = obtainAttributes3;
                            i3 = i6;
                            try {
                                n50 n50Var = new n50(string, string2, string8, Q, string9, string10);
                                typedArray.recycle();
                                arrayList2.add(n50Var);
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            typedArray = obtainAttributes3;
                        }
                        th = th;
                    } catch (Throwable th3) {
                        th = th3;
                        typedArray = obtainAttributes3;
                    }
                    typedArray.recycle();
                    throw th;
                }
                i3 = i6;
                i4 = integer;
                d0(xmlResourceParser);
                i6 = i3;
                integer = i4;
                i2 = 2;
                i5 = 0;
            }
        }
        int i11 = integer;
        if (!arrayList2.isEmpty()) {
            return new x50(arrayList2, i11, integer2, string5);
        }
        if (string3 == null) {
            t0.k("The provider font XML requires query attribute or fallback children.");
            return null;
        }
        arrayList2.add(new n50(string, string2, string3, Q, null, null));
        if (string4 != null) {
            arrayList2.add(new n50(string, string2, string4, Q, null, null));
        }
        return new x50(arrayList2, i11, integer2, string5);
    }

    public static final boolean O(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static String P(X509Certificate x509Certificate) {
        StringBuilder sb = new StringBuilder("sha256/");
        xd xdVar = xd.s;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        encoded.getClass();
        int length = encoded.length;
        vs.C(encoded.length, 0L, length);
        oi1.r(length, encoded.length);
        int i2 = 0;
        byte[] copyOfRange = Arrays.copyOfRange(encoded, 0, length);
        copyOfRange.getClass();
        byte[] bArr = new xd(copyOfRange).d("SHA-256").p;
        byte[] bArr2 = a.a;
        bArr.getClass();
        bArr2.getClass();
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length2 = bArr.length - (bArr.length % 3);
        int i3 = 0;
        while (i2 < length2) {
            byte b2 = bArr[i2];
            int i4 = i2 + 2;
            byte b3 = bArr[i2 + 1];
            i2 += 3;
            byte b4 = bArr[i4];
            bArr3[i3] = bArr2[(b2 & 255) >> 2];
            bArr3[i3 + 1] = bArr2[((b2 & 3) << 4) | ((b3 & 255) >> 4)];
            int i5 = i3 + 3;
            bArr3[i3 + 2] = bArr2[((b3 & 15) << 2) | ((b4 & 255) >> 6)];
            i3 += 4;
            bArr3[i5] = bArr2[b4 & 63];
        }
        int length3 = bArr.length - length2;
        if (length3 == 1) {
            byte b5 = bArr[i2];
            bArr3[i3] = bArr2[(b5 & 255) >> 2];
            bArr3[i3 + 1] = bArr2[(b5 & 3) << 4];
            bArr3[i3 + 2] = 61;
            bArr3[i3 + 3] = 61;
        } else if (length3 == 2) {
            int i6 = i2 + 1;
            byte b6 = bArr[i2];
            byte b7 = bArr[i6];
            bArr3[i3] = bArr2[(b6 & 255) >> 2];
            bArr3[i3 + 1] = bArr2[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
            bArr3[i3 + 2] = bArr2[(b7 & 15) << 2];
            bArr3[i3 + 3] = 61;
        }
        sb.append(new String(bArr3, gh.a));
        return sb.toString();
    }

    public static List Q(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i3 = 0; i3 < obtainTypedArray.length(); i3++) {
                    int resourceId = obtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static int[] R(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += (int) zu0.f0(byteArrayInputStream, 2);
            iArr[i4] = i3;
        }
        return iArr;
    }

    public static hv[] S(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, hv[] hvVarArr) {
        byte[] bArr3 = qd.n;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, qd.o)) {
                t0.o("Unsupported meta version");
                return null;
            }
            int f0 = (int) zu0.f0(fileInputStream, 2);
            byte[] e0 = zu0.e0(fileInputStream, (int) zu0.f0(fileInputStream, 4), (int) zu0.f0(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                t0.o("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e0);
            try {
                hv[] U = U(byteArrayInputStream, bArr2, f0, hvVarArr);
                byteArrayInputStream.close();
                return U;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(qd.i, bArr2)) {
            t0.o("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            t0.o("Unsupported meta version");
            return null;
        }
        int f02 = (int) zu0.f0(fileInputStream, 1);
        byte[] e02 = zu0.e0(fileInputStream, (int) zu0.f0(fileInputStream, 4), (int) zu0.f0(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            t0.o("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(e02);
        try {
            hv[] T = T(byteArrayInputStream2, f02, hvVarArr);
            byteArrayInputStream2.close();
            return T;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static hv[] T(ByteArrayInputStream byteArrayInputStream, int i2, hv[] hvVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new hv[0];
        }
        if (i2 != hvVarArr.length) {
            t0.o("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f0 = (int) zu0.f0(byteArrayInputStream, 2);
            iArr[i3] = (int) zu0.f0(byteArrayInputStream, 2);
            strArr[i3] = new String(zu0.c0(byteArrayInputStream, f0), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            hv hvVar = hvVarArr[i4];
            if (!hvVar.b.equals(strArr[i4])) {
                t0.o("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            hvVar.e = i5;
            hvVar.h = R(byteArrayInputStream, i5);
        }
        return hvVarArr;
    }

    public static hv[] U(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, hv[] hvVarArr) {
        hv hvVar;
        if (byteArrayInputStream.available() == 0) {
            return new hv[0];
        }
        if (i2 != hvVarArr.length) {
            t0.o("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            zu0.f0(byteArrayInputStream, 2);
            String str = new String(zu0.c0(byteArrayInputStream, (int) zu0.f0(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long f0 = zu0.f0(byteArrayInputStream, 4);
            int f02 = (int) zu0.f0(byteArrayInputStream, 2);
            if (hvVarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i4 = 0; i4 < hvVarArr.length; i4++) {
                    if (hvVarArr[i4].b.equals(substring)) {
                        hvVar = hvVarArr[i4];
                        break;
                    }
                }
            }
            hvVar = null;
            if (hvVar == null) {
                t0.o("Missing profile key: ".concat(str));
                return null;
            }
            hvVar.d = f0;
            int[] R = R(byteArrayInputStream, f02);
            if (Arrays.equals(bArr, qd.m)) {
                hvVar.e = f02;
                hvVar.h = R;
            }
        }
        return hvVarArr;
    }

    public static hv[] V(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, qd.j)) {
            t0.o("Unsupported version");
            return null;
        }
        int f0 = (int) zu0.f0(fileInputStream, 1);
        byte[] e0 = zu0.e0(fileInputStream, (int) zu0.f0(fileInputStream, 4), (int) zu0.f0(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            t0.o("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e0);
        try {
            hv[] X = X(byteArrayInputStream, str, f0);
            byteArrayInputStream.close();
            return X;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static final String W(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = reader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = reader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        stringWriter2.getClass();
        return stringWriter2;
    }

    public static hv[] X(ByteArrayInputStream byteArrayInputStream, String str, int i2) {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new hv[0];
        }
        hv[] hvVarArr = new hv[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int f0 = (int) zu0.f0(byteArrayInputStream, 2);
            int f02 = (int) zu0.f0(byteArrayInputStream, 2);
            hvVarArr[i4] = new hv(str, new String(zu0.c0(byteArrayInputStream, f0), StandardCharsets.UTF_8), zu0.f0(byteArrayInputStream, 4), f02, (int) zu0.f0(byteArrayInputStream, 4), (int) zu0.f0(byteArrayInputStream, 4), new int[f02], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            hv hvVar = hvVarArr[i5];
            int available = byteArrayInputStream.available();
            int i6 = hvVar.f;
            int i7 = hvVar.g;
            TreeMap treeMap = hvVar.i;
            int i8 = available - i6;
            int i9 = i3;
            while (byteArrayInputStream.available() > i8) {
                i9 += (int) zu0.f0(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i9), 1);
                int f03 = (int) zu0.f0(byteArrayInputStream, 2);
                while (f03 > 0) {
                    zu0.f0(byteArrayInputStream, 2);
                    int f04 = (int) zu0.f0(byteArrayInputStream, 1);
                    if (f04 != 6 && f04 != 7) {
                        while (f04 > 0) {
                            zu0.f0(byteArrayInputStream, 1);
                            int i10 = i3;
                            int i11 = i5;
                            for (int f05 = (int) zu0.f0(byteArrayInputStream, 1); f05 > 0; f05--) {
                                zu0.f0(byteArrayInputStream, 2);
                            }
                            f04--;
                            i3 = i10;
                            i5 = i11;
                        }
                    }
                    f03--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i12 = i3;
            int i13 = i5;
            if (byteArrayInputStream.available() != i8) {
                t0.o("Read too much data during profile line parse");
                return null;
            }
            hvVar.h = R(byteArrayInputStream, hvVar.e);
            BitSet valueOf = BitSet.valueOf(zu0.c0(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i14 = i12; i14 < i7; i14++) {
                int i15 = valueOf.get(i14) ? 2 : i12;
                if (valueOf.get(i14 + i7)) {
                    i15 |= 4;
                }
                if (i15 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i14));
                    if (num == null) {
                        num = Integer.valueOf(i12);
                    }
                    treeMap.put(Integer.valueOf(i14), Integer.valueOf(i15 | num.intValue()));
                }
            }
            i5 = i13 + 1;
            i3 = i12;
        }
        return hvVarArr;
    }

    public static final Object Y(jo joVar, s80 s80Var) {
        oz ozVar;
        jo s;
        long f0;
        Thread currentThread = Thread.currentThread();
        io ioVar = wa.r;
        lo loVar = (lo) joVar.get(ioVar);
        vy vyVar = vy.p;
        if (loVar == null) {
            ozVar = if1.a();
            s = s(vyVar, joVar.plus(ozVar), true);
            au auVar = aw.a;
            if (s != auVar && s.get(ioVar) == null) {
                s = s.plus(auVar);
            }
        } else {
            ozVar = (oz) if1.a.get();
            s = s(vyVar, joVar, true);
            au auVar2 = aw.a;
            if (s != auVar2 && s.get(ioVar) == null) {
                s = s.plus(auVar2);
            }
        }
        mc mcVar = new mc(s, currentThread, ozVar);
        mcVar.d0(xo.p, mcVar, s80Var);
        oz ozVar2 = mcVar.t;
        if (ozVar2 != null) {
            int i2 = oz.t;
            ozVar2.c0(false);
        }
        while (true) {
            if (ozVar2 != null) {
                try {
                    f0 = ozVar2.f0();
                } catch (Throwable th) {
                    if (ozVar2 != null) {
                        int i3 = oz.t;
                        ozVar2.Y(false);
                    }
                    throw th;
                }
            } else {
                f0 = Long.MAX_VALUE;
            }
            if (mcVar.M()) {
                break;
            }
            LockSupport.parkNanos(mcVar, f0);
            if (Thread.interrupted()) {
                mcVar.s(new InterruptedException());
            }
        }
        if (ozVar2 != null) {
            int i4 = oz.t;
            ozVar2.Y(false);
        }
        Object Z = sc.Z(pg0.p.get(mcVar));
        bk bkVar = Z instanceof bk ? (bk) Z : null;
        if (bkVar == null) {
            return Z;
        }
        throw bkVar.a;
    }

    public static final kh0 a(Number number, String str) {
        return new kh0("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) J(str, -1)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ff, code lost:
    
        if ((java.lang.Integer.signum(r7) * java.lang.Long.signum(r16)) > 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012d, code lost:
    
        r13 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012b, code lost:
    
        r13 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0129, code lost:
    
        if ((java.lang.Integer.signum(r7) * java.lang.Long.signum(r16)) > 0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long a0(long r34, long r36) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc.a0(long, long):long");
    }

    public static final kh0 b(a71 a71Var) {
        a71Var.getClass();
        return new kh0("Value of type '" + a71Var.h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a71Var.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final long b0(long j2, long j3) {
        long j4 = j2 - j3;
        long j5 = (j4 ^ j2) & (~(j4 ^ j3));
        fx fxVar = fx.NANOSECONDS;
        if (j5 >= 0) {
            return us1.g0(j4, fxVar);
        }
        fx fxVar2 = fx.MILLISECONDS;
        if (fxVar.compareTo(fxVar2) >= 0) {
            return cx.o(E(j4));
        }
        long j6 = (j2 / 1000000) - (j3 / 1000000);
        long j7 = (j2 % 1000000) - (j3 % 1000000);
        int i2 = cx.s;
        return cx.k(us1.g0(j6, fxVar2), us1.g0(j7, fxVar));
    }

    public static final ch0 c(int i2, CharSequence charSequence, String str) {
        charSequence.getClass();
        return d(i2, str + "\nJSON input: " + ((Object) J(charSequence, i2)));
    }

    public static final ch0 d(int i2, String str) {
        if (i2 >= 0) {
            str = "Unexpected JSON token at offset " + i2 + ": " + str;
        }
        return new ch0(str);
    }

    public static void d0(XmlPullParser xmlPullParser) {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static hc1 e() {
        return new hc1(null);
    }

    public static void e0(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            tm1.b(viewGroup, z);
        } else if (i) {
            try {
                tm1.b(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
    }

    public static final void f0(int[] iArr, int[] iArr2, a71 a71Var) {
        a71Var.getClass();
        ArrayList arrayList = new ArrayList();
        int length = iArr2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr2[i2] & (~iArr[i2]);
            if (i3 != 0) {
                for (int i4 = 0; i4 < 32; i4++) {
                    if ((i3 & 1) != 0) {
                        arrayList.add(a71Var.e((i2 * 32) + i4));
                    }
                    i3 >>>= 1;
                }
            }
        }
        throw new tq0(a71Var.h(), arrayList);
    }

    public static final Executor g(lo loVar) {
        Executor Y;
        a00 a00Var = loVar instanceof a00 ? (a00) loVar : null;
        return (a00Var == null || (Y = a00Var.Y()) == null) ? new zv(loVar) : Y;
    }

    public static final void g0(mh mhVar, Number number) {
        mh.q(mhVar, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static ku h(uo uoVar, no noVar, s80 s80Var, int i2) {
        jo joVar = noVar;
        if ((i2 & 1) != 0) {
            joVar = vy.p;
        }
        ku kuVar = new ku(L(uoVar, joVar), true);
        kuVar.d0(xo.p, kuVar, s80Var);
        return kuVar;
    }

    public static final void h0(int i2, int i3, a71 a71Var) {
        a71Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i4 = (~i2) & i3;
        for (int i5 = 0; i5 < 32; i5++) {
            if ((i4 & 1) != 0) {
                arrayList.add(a71Var.e(i5));
            }
            i4 >>>= 1;
        }
        throw new tq0(a71Var.h(), arrayList);
    }

    public static final int i(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean i0(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, hv[] hvVarArr) {
        int i2;
        long j2;
        int length;
        byte[] bArr2 = qd.m;
        byte[] bArr3 = qd.l;
        byte[] bArr4 = qd.i;
        int i3 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = qd.j;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] o = o(hvVarArr, bArr5);
                zu0.k0(byteArrayOutputStream, hvVarArr.length, 1);
                zu0.k0(byteArrayOutputStream, o.length, 4);
                byte[] I = zu0.I(o);
                zu0.k0(byteArrayOutputStream, I.length, 4);
                byteArrayOutputStream.write(I);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                zu0.k0(byteArrayOutputStream, hvVarArr.length, 1);
                for (hv hvVar : hvVarArr) {
                    int size = hvVar.i.size() * 4;
                    String v = v(hvVar.a, hvVar.b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    zu0.l0(byteArrayOutputStream, v.getBytes(charset).length);
                    zu0.l0(byteArrayOutputStream, hvVar.h.length);
                    zu0.k0(byteArrayOutputStream, size, 4);
                    zu0.k0(byteArrayOutputStream, hvVar.c, 4);
                    byteArrayOutputStream.write(v.getBytes(charset));
                    Iterator it = hvVar.i.keySet().iterator();
                    while (it.hasNext()) {
                        zu0.l0(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        zu0.l0(byteArrayOutputStream, 0);
                    }
                    for (int i4 : hvVar.h) {
                        zu0.l0(byteArrayOutputStream, i4);
                    }
                }
                return true;
            }
            byte[] bArr6 = qd.k;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] o2 = o(hvVarArr, bArr6);
                zu0.k0(byteArrayOutputStream, hvVarArr.length, 1);
                zu0.k0(byteArrayOutputStream, o2.length, 4);
                byte[] I2 = zu0.I(o2);
                zu0.k0(byteArrayOutputStream, I2.length, 4);
                byteArrayOutputStream.write(I2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            zu0.l0(byteArrayOutputStream, hvVarArr.length);
            for (hv hvVar2 : hvVarArr) {
                String str = hvVar2.a;
                TreeMap treeMap = hvVar2.i;
                String v2 = v(str, hvVar2.b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                zu0.l0(byteArrayOutputStream, v2.getBytes(charset2).length);
                zu0.l0(byteArrayOutputStream, treeMap.size());
                zu0.l0(byteArrayOutputStream, hvVar2.h.length);
                zu0.k0(byteArrayOutputStream, hvVar2.c, 4);
                byteArrayOutputStream.write(v2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    zu0.l0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i5 : hvVar2.h) {
                    zu0.l0(byteArrayOutputStream, i5);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            zu0.l0(byteArrayOutputStream2, hvVarArr.length);
            int i6 = 2;
            int i7 = 2;
            for (hv hvVar3 : hvVarArr) {
                zu0.k0(byteArrayOutputStream2, hvVar3.c, 4);
                zu0.k0(byteArrayOutputStream2, hvVar3.d, 4);
                zu0.k0(byteArrayOutputStream2, hvVar3.g, 4);
                String v3 = v(hvVar3.a, hvVar3.b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = v3.getBytes(charset3).length;
                zu0.l0(byteArrayOutputStream2, length2);
                i7 = i7 + 14 + length2;
                byteArrayOutputStream2.write(v3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i7 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray.length);
            }
            fs1 fs1Var = new fs1(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList.add(fs1Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i8 = 0;
            int i9 = 0;
            while (i8 < hvVarArr.length) {
                try {
                    hv hvVar4 = hvVarArr[i8];
                    zu0.l0(byteArrayOutputStream3, i8);
                    zu0.l0(byteArrayOutputStream3, hvVar4.e);
                    i9 = i9 + 4 + (hvVar4.e * i6);
                    int[] iArr = hvVar4.h;
                    int length3 = iArr.length;
                    int i10 = i3;
                    while (i3 < length3) {
                        int i11 = iArr[i3];
                        zu0.l0(byteArrayOutputStream3, i11 - i10);
                        i3++;
                        i6 = i6;
                        i10 = i11;
                    }
                    i8++;
                    i3 = 0;
                } catch (Throwable th) {
                }
            }
            int i12 = i6;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i9 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray2.length);
            }
            fs1 fs1Var2 = new fs1(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList.add(fs1Var2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i13 = 0;
            for (int i14 = 0; i14 < hvVarArr.length; i14++) {
                try {
                    hv hvVar5 = hvVarArr[i14];
                    Iterator it3 = hvVar5.i.entrySet().iterator();
                    int i15 = 0;
                    while (it3.hasNext()) {
                        i15 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        p0(byteArrayOutputStream4, i15, hvVar5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            q0(byteArrayOutputStream4, hvVar5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            zu0.l0(byteArrayOutputStream3, i14);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i16 = i13 + 6;
                            zu0.k0(byteArrayOutputStream3, length4, 4);
                            zu0.l0(byteArrayOutputStream3, i15);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i13 = i16 + length4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            fs1 fs1Var3 = new fs1(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList.add(fs1Var3);
            long size2 = 12 + (arrayList.size() * 16);
            zu0.k0(byteArrayOutputStream, arrayList.size(), 4);
            int i17 = 0;
            while (i17 < arrayList.size()) {
                fs1 fs1Var4 = (fs1) arrayList.get(i17);
                int i18 = fs1Var4.a;
                byte[] bArr7 = fs1Var4.b;
                if (i18 != 1) {
                    i2 = i12;
                    if (i18 == i2) {
                        j2 = 1;
                    } else if (i18 == 3) {
                        j2 = 2;
                    } else if (i18 == 4) {
                        j2 = 3;
                    } else {
                        if (i18 != 5) {
                            throw null;
                        }
                        j2 = 4;
                    }
                } else {
                    i2 = i12;
                    j2 = 0;
                }
                zu0.k0(byteArrayOutputStream, j2, 4);
                zu0.k0(byteArrayOutputStream, size2, 4);
                if (fs1Var4.c) {
                    long length5 = bArr7.length;
                    byte[] I3 = zu0.I(bArr7);
                    arrayList2.add(I3);
                    zu0.k0(byteArrayOutputStream, I3.length, 4);
                    zu0.k0(byteArrayOutputStream, length5, 4);
                    length = I3.length;
                } else {
                    arrayList2.add(bArr7);
                    zu0.k0(byteArrayOutputStream, bArr7.length, 4);
                    zu0.k0(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i17++;
                i12 = i2;
            }
            for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i19));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static final int j(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final String j0(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) J(str2, -1));
    }

    public static rk0 k(rk0 rk0Var) {
        rk0Var.h();
        rk0Var.r = true;
        return rk0Var.q > 0 ? rk0Var : rk0.s;
    }

    public static final xj1 k0(rn rnVar, jo joVar, Object obj) {
        xj1 xj1Var = null;
        if ((rnVar instanceof wo) && joVar.get(yj1.p) != null) {
            wo woVar = (wo) rnVar;
            while (true) {
                if ((woVar instanceof xv) || (woVar = woVar.getCallerFrame()) == null) {
                    break;
                }
                if (woVar instanceof xj1) {
                    xj1Var = (xj1) woVar;
                    break;
                }
            }
            if (xj1Var != null) {
                xj1Var.h0(joVar, obj);
            }
        }
        return xj1Var;
    }

    public static final void l(LinkedHashMap linkedHashMap, a71 a71Var, String str, int i2) {
        String str2 = ef0.J(a71Var.getKind(), f71.s) ? "enum value" : "property";
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(i2));
            return;
        }
        throw new lh0("The suggested name '" + str + "' for " + str2 + ' ' + a71Var.e(i2) + " is already one of the names for " + str2 + ' ' + a71Var.e(((Number) zn0.K(str, linkedHashMap)).intValue()) + " in " + a71Var);
    }

    public static boolean l0(String str, String str2) {
        byte[] decode;
        str.getClass();
        str2.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAopns7Xy5R7XxGjvz1p/zkp0Q6MHWqas0pW0dqRYlB0MX2NwYA+veuCulMaQl7oBUc1pytmmsyzyKHXSNk1ubPqA1gXEArJUQfRZ4+VQucsbEwST+0zx8ST6redmvqe35djQ1bE8P/0t3aAKQDy0n6e/hZmya/MWsCqXGNz0MeOEYwLyrAxxm9tgegA0G2/LzuYNt/1upQZpsfAqENUZas43zFzh5rEuErjviQsoOgOy7XOEVzDZeSrAqaVYR2GiSHcY4938g74PvBFUXida7BTmjf4WFFFDdRUcblEuHMTKkyTas8zQcMEaTXYvAX1oU2pIMAmXeAiFD36KrSr1xkQIDAQAB") && !TextUtils.isEmpty(str2)) {
            try {
                PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAopns7Xy5R7XxGjvz1p/zkp0Q6MHWqas0pW0dqRYlB0MX2NwYA+veuCulMaQl7oBUc1pytmmsyzyKHXSNk1ubPqA1gXEArJUQfRZ4+VQucsbEwST+0zx8ST6redmvqe35djQ1bE8P/0t3aAKQDy0n6e/hZmya/MWsCqXGNz0MeOEYwLyrAxxm9tgegA0G2/LzuYNt/1upQZpsfAqENUZas43zFzh5rEuErjviQsoOgOy7XOEVzDZeSrAqaVYR2GiSHcY4938g74PvBFUXida7BTmjf4WFFFDdRUcblEuHMTKkyTas8zQcMEaTXYvAX1oU2pIMAmXeAiFD36KrSr1xkQIDAQAB", 0)));
                generatePublic.getClass();
                try {
                    decode = Base64.decode(str2, 0);
                    decode.getClass();
                } catch (IllegalArgumentException | InvalidKeyException | SignatureException unused) {
                }
                try {
                    Signature signature = Signature.getInstance("SHA1withRSA");
                    signature.initVerify(generatePublic);
                    byte[] bytes = str.getBytes(gh.a);
                    bytes.getClass();
                    signature.update(bytes);
                    return signature.verify(decode);
                } catch (NoSuchAlgorithmException e2) {
                    b20.i(e2);
                    return false;
                }
            } catch (NoSuchAlgorithmException e3) {
                b20.i(e3);
            } catch (InvalidKeySpecException e4) {
                w31.p(e4, "Invalid key specification: ");
                return false;
            }
        }
        return false;
    }

    public static long m(boolean z, int i2, int i3, long j2, long j3, int i4, boolean z2, long j4, long j5, long j6, long j7) {
        if (i3 == 0) {
            throw null;
        }
        if (j7 != Long.MAX_VALUE && z2) {
            if (i4 != 0) {
                long j8 = j3 + BillingClientUseCaseKt.RETRY_TIMER_MAX_TIME_MILLISECONDS;
                if (j7 < j8) {
                    return j8;
                }
            }
            return j7;
        }
        if (z) {
            long scalb = i3 == 2 ? j2 * i2 : (long) Math.scalb(j2, i2 - 1);
            if (scalb > 18000000) {
                scalb = 18000000;
            }
            return j3 + scalb;
        }
        if (z2) {
            long j9 = i4 == 0 ? j3 + j4 : j3 + j6;
            return (j5 == j6 || i4 != 0) ? j9 : (j6 - j5) + j9;
        }
        if (j3 == -1) {
            return Long.MAX_VALUE;
        }
        return j3 + j4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object m0(jo joVar, s80 s80Var, rn rnVar) {
        jo context = rnVar.getContext();
        jo plus = !((Boolean) joVar.fold(Boolean.FALSE, new eb(4))).booleanValue() ? context.plus(joVar) : s(context, joVar, false);
        fu1.o(plus);
        if (plus == context) {
            t51 t51Var = new t51(rnVar, plus);
            return zu0.h0(t51Var, true, t51Var, s80Var);
        }
        wa waVar = wa.r;
        if (ef0.J(plus.get(waVar), context.get(waVar))) {
            xj1 xj1Var = new xj1(rnVar, plus);
            jo joVar2 = xj1Var.r;
            Object a0 = sc.a0(joVar2, null);
            try {
                return zu0.h0(xj1Var, true, xj1Var, s80Var);
            } finally {
                sc.V(joVar2, a0);
            }
        }
        xv xvVar = new xv(rnVar, plus);
        try {
            ef0.x0(oi1.D(((nb) s80Var).create(xvVar, xvVar)), ak1.a);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = xv.t;
            do {
                int i2 = atomicIntegerFieldUpdater.get(xvVar);
                if (i2 != 0) {
                    if (i2 != 2) {
                        t0.o("Already suspended");
                        return null;
                    }
                    Object Z = sc.Z(pg0.p.get(xvVar));
                    if (Z instanceof bk) {
                        throw ((bk) Z).a;
                    }
                    return Z;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(xvVar, 0, 1));
            return vo.p;
        } catch (Throwable th) {
            th = th;
            if (th instanceof vv) {
                th = ((vv) th).p;
            }
            xvVar.resumeWith(kr1.n(th));
            throw th;
        }
    }

    public static Object n(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(xc.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static void n0(ByteArrayOutputStream byteArrayOutputStream, hv hvVar) {
        q0(byteArrayOutputStream, hvVar);
        int i2 = hvVar.g;
        int[] iArr = hvVar.h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            zu0.l0(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : hvVar.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i6 = intValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i7 = intValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static byte[] o(hv[] hvVarArr, byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        for (hv hvVar : hvVarArr) {
            i3 += ((((hvVar.g * 2) + 7) & (-8)) / 8) + (hvVar.e * 2) + v(hvVar.a, hvVar.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + hvVar.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        if (Arrays.equals(bArr, qd.k)) {
            int length = hvVarArr.length;
            while (i2 < length) {
                hv hvVar2 = hvVarArr[i2];
                o0(byteArrayOutputStream, hvVar2, v(hvVar2.a, hvVar2.b, bArr));
                n0(byteArrayOutputStream, hvVar2);
                i2++;
            }
        } else {
            for (hv hvVar3 : hvVarArr) {
                o0(byteArrayOutputStream, hvVar3, v(hvVar3.a, hvVar3.b, bArr));
            }
            int length2 = hvVarArr.length;
            while (i2 < length2) {
                n0(byteArrayOutputStream, hvVarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == i3) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i3);
    }

    public static void o0(ByteArrayOutputStream byteArrayOutputStream, hv hvVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        zu0.l0(byteArrayOutputStream, str.getBytes(charset).length);
        zu0.l0(byteArrayOutputStream, hvVar.e);
        zu0.k0(byteArrayOutputStream, hvVar.f, 4);
        zu0.k0(byteArrayOutputStream, hvVar.c, 4);
        zu0.k0(byteArrayOutputStream, hvVar.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static rk0 p() {
        return new rk0(10);
    }

    public static void p0(ByteArrayOutputStream byteArrayOutputStream, int i2, hv hvVar) {
        int i3 = hvVar.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : hvVar.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & intValue2) == i5) {
                        int i6 = (i4 * i3) + intValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final File q(Context context, String str) {
        context.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static void q0(ByteArrayOutputStream byteArrayOutputStream, hv hvVar) {
        int i2 = 0;
        for (Map.Entry entry : hvVar.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                zu0.l0(byteArrayOutputStream, intValue - i2);
                zu0.l0(byteArrayOutputStream, 0);
                i2 = intValue;
            }
        }
    }

    public static final Map r(rg0 rg0Var, a71 a71Var) {
        rg0Var.getClass();
        a71Var.getClass();
        return (Map) rg0Var.c.C(a71Var, d, new v5(8, a71Var, rg0Var));
    }

    public static final jo s(jo joVar, jo joVar2, boolean z) {
        Boolean bool = Boolean.FALSE;
        int i2 = 4;
        boolean booleanValue = ((Boolean) joVar.fold(bool, new eb(i2))).booleanValue();
        boolean booleanValue2 = ((Boolean) joVar2.fold(bool, new eb(i2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return joVar.plus(joVar2);
        }
        eb ebVar = new eb(5);
        vy vyVar = vy.p;
        jo joVar3 = (jo) joVar.fold(vyVar, ebVar);
        Object obj = joVar2;
        if (booleanValue2) {
            obj = joVar2.fold(vyVar, new eb(6));
        }
        return joVar3.plus((jo) obj);
    }

    public static final void t(BufferedReader bufferedReader, o80 o80Var) {
        try {
            Iterator it = new vl(new nj(bufferedReader, 2)).iterator();
            while (it.hasNext()) {
                o80Var.invoke(it.next());
            }
            bufferedReader.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sc.s(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static final lo u(Executor executor) {
        lo loVar;
        zv zvVar = executor instanceof zv ? (zv) executor : null;
        return (zvVar == null || (loVar = zvVar.p) == null) ? new b00(executor) : loVar;
    }

    public static String v(String str, String str2, byte[] bArr) {
        byte[] bArr2 = qd.l;
        byte[] bArr3 = qd.m;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return fo.s(fo.u(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int w(Context context, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId != 0 ? i2 : i3;
    }

    public static final String x(a71 a71Var, rg0 rg0Var, int i2) {
        a71Var.getClass();
        rg0Var.getClass();
        po K = K(rg0Var, a71Var);
        if (K == null) {
            return a71Var.e(i2);
        }
        return ((String[]) rg0Var.c.C(a71Var, e, new v5(9, a71Var, K)))[i2];
    }

    public static final int y(a71 a71Var, rg0 rg0Var, String str) {
        a71Var.getClass();
        rg0Var.getClass();
        str.getClass();
        if (K(rg0Var, a71Var) != null) {
            Integer num = (Integer) r(rg0Var, a71Var).get(str);
            if (num != null) {
                return num.intValue();
            }
            return -3;
        }
        int c2 = a71Var.c(str);
        if (c2 != -3 || !rg0Var.a.h) {
            return c2;
        }
        Integer num2 = (Integer) r(rg0Var, a71Var).get(str);
        if (num2 != null) {
            return num2.intValue();
        }
        return -3;
    }

    public static final int z(a71 a71Var, rg0 rg0Var, String str, String str2) {
        a71Var.getClass();
        rg0Var.getClass();
        str.getClass();
        int y = y(a71Var, rg0Var, str);
        if (y != -3) {
            return y;
        }
        throw new h71(a71Var.h() + " does not contain element with name '" + str + '\'' + str2);
    }

    public abstract void c0(md1 md1Var, md1 md1Var2, Window window, View view, boolean z, boolean z2);

    public void f(Window window) {
    }
}
