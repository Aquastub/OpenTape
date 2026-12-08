package defpackage;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.StreamCorruptedException;
import java.net.URL;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class zi1 {
    public static final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap e = new ConcurrentHashMap(512, 0.75f, 2);
    public List a;
    public final ConcurrentSkipListMap b = new ConcurrentSkipListMap();
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();

    static {
        AtomicReference atomicReference = rs1.b;
        if (rs1.a.getAndSet(true)) {
            t0.o("Already initialized");
            return;
        }
        rs1 rs1Var = new rs1();
        while (!atomicReference.compareAndSet(null, rs1Var) && atomicReference.get() == null) {
        }
        ((rs1) atomicReference.get()).getClass();
        try {
            Iterator it = Arrays.asList(new zi1()).iterator();
            while (it.hasNext()) {
                try {
                    c((zi1) it.next());
                } catch (ServiceConfigurationError e2) {
                    if (!(e2.getCause() instanceof SecurityException)) {
                        throw e2;
                    }
                }
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zi1() {
        URL nextElement;
        boolean b;
        InputStream inputStream = null;
        try {
            Enumeration<URL> resources = zi1.class.getClassLoader().getResources("org/threeten/bp/TZDB.dat");
            InputStream inputStream2 = null;
            boolean z = false;
            while (resources.hasMoreElements()) {
                try {
                    nextElement = resources.nextElement();
                } catch (Exception e2) {
                    e = e2;
                    inputStream = inputStream2;
                }
                try {
                    if (this.c.add(nextElement.toExternalForm())) {
                        try {
                            InputStream openStream = FirebasePerfUrlConnection.openStream(nextElement);
                            try {
                                b = b(openStream);
                                if (openStream != null) {
                                    openStream.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                inputStream = openStream;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        b = false;
                    }
                    z |= b;
                    inputStream2 = nextElement;
                } catch (Exception e3) {
                    e = e3;
                    inputStream = nextElement;
                    throw new qs1("Unable to load TZDB time-zone rules: " + inputStream, e);
                }
            }
            if (!z) {
                throw new qs1("No time-zone rules found for 'TZDB'");
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public static ps1 a(String str) {
        ps1 a;
        us1.Q(str, "zoneId");
        ConcurrentHashMap concurrentHashMap = e;
        zi1 zi1Var = (zi1) concurrentHashMap.get(str);
        if (zi1Var == null) {
            if (concurrentHashMap.isEmpty()) {
                throw new qs1("No time-zone data files registered");
            }
            throw new qs1("Unknown time-zone ID: ".concat(str));
        }
        yi1 yi1Var = (yi1) zi1Var.b.lastEntry().getValue();
        int binarySearch = Arrays.binarySearch(yi1Var.b, str);
        if (binarySearch < 0) {
            a = null;
        } else {
            try {
                a = yi1Var.a(yi1Var.c[binarySearch]);
            } catch (Exception e2) {
                StringBuilder v = fo.v("Invalid binary time-zone data: TZDB:", str, ", version: ");
                v.append(yi1Var.a);
                throw new qs1(v.toString(), e2);
            }
        }
        if (a != null) {
            return a;
        }
        throw new qs1("Unknown time-zone ID: ".concat(str));
    }

    public static void c(zi1 zi1Var) {
        us1.Q(zi1Var, "provider");
        Iterator it = new HashSet(zi1Var.a).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            us1.Q(str, "zoneId");
            if (((zi1) e.putIfAbsent(str, zi1Var)) != null) {
                throw new qs1("Unable to register zone as one already registered with that ID: " + str + ", currently loading from provider: " + zi1Var);
            }
        }
        d.add(zi1Var);
    }

    public final boolean b(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        if (dataInputStream.readByte() != 1) {
            throw new StreamCorruptedException("File format not recognised");
        }
        if (!"TZDB".equals(dataInputStream.readUTF())) {
            throw new StreamCorruptedException("File format not recognised");
        }
        int readShort = dataInputStream.readShort();
        String[] strArr = new String[readShort];
        boolean z = false;
        for (int i = 0; i < readShort; i++) {
            strArr[i] = dataInputStream.readUTF();
        }
        int readShort2 = dataInputStream.readShort();
        String[] strArr2 = new String[readShort2];
        for (int i2 = 0; i2 < readShort2; i2++) {
            strArr2[i2] = dataInputStream.readUTF();
        }
        this.a = Arrays.asList(strArr2);
        int readShort3 = dataInputStream.readShort();
        Object[] objArr = new Object[readShort3];
        for (int i3 = 0; i3 < readShort3; i3++) {
            byte[] bArr = new byte[dataInputStream.readShort()];
            dataInputStream.readFully(bArr);
            objArr[i3] = bArr;
        }
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(objArr);
        HashSet hashSet = new HashSet(readShort);
        for (int i4 = 0; i4 < readShort; i4++) {
            int readShort4 = dataInputStream.readShort();
            String[] strArr3 = new String[readShort4];
            short[] sArr = new short[readShort4];
            for (int i5 = 0; i5 < readShort4; i5++) {
                strArr3[i5] = strArr2[dataInputStream.readShort()];
                sArr[i5] = dataInputStream.readShort();
            }
            hashSet.add(new yi1(strArr[i4], strArr3, sArr, atomicReferenceArray));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            yi1 yi1Var = (yi1) it.next();
            String str = yi1Var.a;
            yi1 yi1Var2 = (yi1) this.b.putIfAbsent(str, yi1Var);
            if (yi1Var2 != null && !yi1Var2.a.equals(str)) {
                throw new qs1(fo.l("Data already loaded for TZDB time-zone rules version: ", str));
            }
            z = true;
        }
        return z;
    }

    public final String toString() {
        return "TZDB";
    }
}
