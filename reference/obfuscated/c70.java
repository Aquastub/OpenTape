package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.owner.tapee.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class c70 {
    public i3 A;
    public i3 B;
    public i3 C;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public g70 M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public ju0 g;
    public final s60 o;
    public final s60 p;
    public final s60 q;
    public final s60 r;
    public l60 u;
    public vs v;
    public h60 w;
    public h60 x;
    public final ArrayList a = new ArrayList();
    public final y4 c = new y4(7);
    public final q60 f = new q60(this);
    public final u60 h = new u60(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final n8 m = new n8(this);
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();
    public final v60 s = new v60(this);
    public int t = -1;
    public final w60 y = new w60(this);
    public final po z = new po(12);
    public ArrayDeque D = new ArrayDeque();
    public final ab N = new ab(this, 6);

    /* JADX WARN: Type inference failed for: r0v13, types: [s60] */
    /* JADX WARN: Type inference failed for: r0v14, types: [s60] */
    /* JADX WARN: Type inference failed for: r0v15, types: [s60] */
    /* JADX WARN: Type inference failed for: r0v16, types: [s60] */
    public c70() {
        final int i = 0;
        this.o = new en(this) { // from class: s60
            public final /* synthetic */ c70 b;

            {
                this.b = this;
            }

            @Override // defpackage.en
            public final void accept(Object obj) {
                int i2 = i;
                c70 c70Var = this.b;
                switch (i2) {
                    case 0:
                        if (c70Var.I()) {
                            c70Var.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (c70Var.I() && num.intValue() == 80) {
                            c70Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        lr0 lr0Var = (lr0) obj;
                        if (c70Var.I()) {
                            boolean z = lr0Var.a;
                            c70Var.m(false);
                            break;
                        }
                        break;
                    default:
                        jw0 jw0Var = (jw0) obj;
                        if (c70Var.I()) {
                            boolean z2 = jw0Var.a;
                            c70Var.r(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.p = new en(this) { // from class: s60
            public final /* synthetic */ c70 b;

            {
                this.b = this;
            }

            @Override // defpackage.en
            public final void accept(Object obj) {
                int i22 = i2;
                c70 c70Var = this.b;
                switch (i22) {
                    case 0:
                        if (c70Var.I()) {
                            c70Var.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (c70Var.I() && num.intValue() == 80) {
                            c70Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        lr0 lr0Var = (lr0) obj;
                        if (c70Var.I()) {
                            boolean z = lr0Var.a;
                            c70Var.m(false);
                            break;
                        }
                        break;
                    default:
                        jw0 jw0Var = (jw0) obj;
                        if (c70Var.I()) {
                            boolean z2 = jw0Var.a;
                            c70Var.r(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.q = new en(this) { // from class: s60
            public final /* synthetic */ c70 b;

            {
                this.b = this;
            }

            @Override // defpackage.en
            public final void accept(Object obj) {
                int i22 = i3;
                c70 c70Var = this.b;
                switch (i22) {
                    case 0:
                        if (c70Var.I()) {
                            c70Var.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (c70Var.I() && num.intValue() == 80) {
                            c70Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        lr0 lr0Var = (lr0) obj;
                        if (c70Var.I()) {
                            boolean z = lr0Var.a;
                            c70Var.m(false);
                            break;
                        }
                        break;
                    default:
                        jw0 jw0Var = (jw0) obj;
                        if (c70Var.I()) {
                            boolean z2 = jw0Var.a;
                            c70Var.r(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.r = new en(this) { // from class: s60
            public final /* synthetic */ c70 b;

            {
                this.b = this;
            }

            @Override // defpackage.en
            public final void accept(Object obj) {
                int i22 = i4;
                c70 c70Var = this.b;
                switch (i22) {
                    case 0:
                        if (c70Var.I()) {
                            c70Var.h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (c70Var.I() && num.intValue() == 80) {
                            c70Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        lr0 lr0Var = (lr0) obj;
                        if (c70Var.I()) {
                            boolean z = lr0Var.a;
                            c70Var.m(false);
                            break;
                        }
                        break;
                    default:
                        jw0 jw0Var = (jw0) obj;
                        if (c70Var.I()) {
                            boolean z2 = jw0Var.a;
                            c70Var.r(false);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public static boolean G(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean H(h60 h60Var) {
        if (h60Var.S && h60Var.T) {
            return true;
        }
        ArrayList r = h60Var.J.c.r();
        int size = r.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            h60 h60Var2 = (h60) obj;
            if (h60Var2 != null) {
                z = H(h60Var2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(h60 h60Var) {
        if (h60Var == null) {
            return true;
        }
        if (h60Var.T) {
            return h60Var.H == null || J(h60Var.K);
        }
        return false;
    }

    public static boolean K(h60 h60Var) {
        if (h60Var == null) {
            return true;
        }
        c70 c70Var = h60Var.H;
        return h60Var == c70Var.x && K(c70Var.w);
    }

    public static void Z(h60 h60Var) {
        if (G(2)) {
            Log.v("FragmentManager", "show: " + h60Var);
        }
        if (h60Var.O) {
            h60Var.O = false;
            h60Var.a0 = !h60Var.a0;
        }
    }

    public final void A(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        int i6;
        int i7;
        y4 y4Var = this.c;
        boolean z5 = ((jb) arrayList.get(i)).o;
        ArrayList arrayList3 = this.L;
        if (arrayList3 == null) {
            this.L = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.L.addAll(y4Var.t());
        h60 h60Var = this.x;
        int i8 = i;
        boolean z6 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i2) {
                boolean z7 = z5;
                this.L.clear();
                if (!z7 && this.t >= 1) {
                    for (int i10 = i; i10 < i2; i10++) {
                        ArrayList arrayList4 = ((jb) arrayList.get(i10)).a;
                        int size = arrayList4.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList4.get(i11);
                            i11++;
                            h60 h60Var2 = ((o70) obj).b;
                            if (h60Var2 != null && h60Var2.H != null) {
                                y4Var.x(f(h60Var2));
                            }
                        }
                    }
                }
                for (int i12 = i; i12 < i2; i12++) {
                    jb jbVar = (jb) arrayList.get(i12);
                    if (((Boolean) arrayList2.get(i12)).booleanValue()) {
                        jbVar.c(-1);
                        c70 c70Var = jbVar.p;
                        ArrayList arrayList5 = jbVar.a;
                        boolean z8 = true;
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            o70 o70Var = (o70) arrayList5.get(size2);
                            h60 h60Var3 = o70Var.b;
                            if (h60Var3 != null) {
                                if (h60Var3.Z != null) {
                                    h60Var3.d().a = z8;
                                }
                                int i13 = jbVar.f;
                                int i14 = 8194;
                                int i15 = 4097;
                                if (i13 != 4097) {
                                    if (i13 != 8194) {
                                        i14 = 4100;
                                        i15 = 8197;
                                        if (i13 != 8197) {
                                            if (i13 == 4099) {
                                                i14 = 4099;
                                            } else if (i13 != 4100) {
                                                i14 = 0;
                                            }
                                        }
                                    }
                                    i14 = i15;
                                }
                                if (h60Var3.Z != null || i14 != 0) {
                                    h60Var3.d();
                                    h60Var3.Z.f = i14;
                                }
                                h60Var3.d();
                                h60Var3.Z.getClass();
                            }
                            switch (o70Var.a) {
                                case 1:
                                    h60Var3.I(o70Var.d, o70Var.e, o70Var.f, o70Var.g);
                                    z8 = true;
                                    c70Var.V(h60Var3, true);
                                    c70Var.Q(h60Var3);
                                case 2:
                                default:
                                    te0.e(o70Var.a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    h60Var3.I(o70Var.d, o70Var.e, o70Var.f, o70Var.g);
                                    c70Var.a(h60Var3);
                                    z8 = true;
                                case 4:
                                    h60Var3.I(o70Var.d, o70Var.e, o70Var.f, o70Var.g);
                                    c70Var.getClass();
                                    Z(h60Var3);
                                    z8 = true;
                                case 5:
                                    h60Var3.I(o70Var.d, o70Var.e, o70Var.f, o70Var.g);
                                    c70Var.V(h60Var3, true);
                                    c70Var.F(h60Var3);
                                    z8 = true;
                                case 6:
                                    h60Var3.I(o70Var.d, o70Var.e, o70Var.f, o70Var.g);
                                    c70Var.c(h60Var3);
                                    z8 = true;
                                case 7:
                                    h60Var3.I(o70Var.d, o70Var.e, o70Var.f, o70Var.g);
                                    c70Var.V(h60Var3, true);
                                    c70Var.g(h60Var3);
                                    z8 = true;
                                case 8:
                                    c70Var.X(null);
                                    z8 = true;
                                case 9:
                                    c70Var.X(h60Var3);
                                    z8 = true;
                                case 10:
                                    c70Var.W(h60Var3, o70Var.h);
                                    z8 = true;
                            }
                        }
                    } else {
                        jbVar.c(1);
                        c70 c70Var2 = jbVar.p;
                        ArrayList arrayList6 = jbVar.a;
                        int size3 = arrayList6.size();
                        for (int i16 = 0; i16 < size3; i16++) {
                            o70 o70Var2 = (o70) arrayList6.get(i16);
                            h60 h60Var4 = o70Var2.b;
                            if (h60Var4 != null) {
                                if (h60Var4.Z != null) {
                                    h60Var4.d().a = false;
                                }
                                int i17 = jbVar.f;
                                if (h60Var4.Z != null || i17 != 0) {
                                    h60Var4.d();
                                    h60Var4.Z.f = i17;
                                }
                                h60Var4.d();
                                h60Var4.Z.getClass();
                            }
                            switch (o70Var2.a) {
                                case 1:
                                    h60Var4.I(o70Var2.d, o70Var2.e, o70Var2.f, o70Var2.g);
                                    c70Var2.V(h60Var4, false);
                                    c70Var2.a(h60Var4);
                                    break;
                                case 2:
                                default:
                                    te0.e(o70Var2.a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    h60Var4.I(o70Var2.d, o70Var2.e, o70Var2.f, o70Var2.g);
                                    c70Var2.Q(h60Var4);
                                    break;
                                case 4:
                                    h60Var4.I(o70Var2.d, o70Var2.e, o70Var2.f, o70Var2.g);
                                    c70Var2.F(h60Var4);
                                    break;
                                case 5:
                                    h60Var4.I(o70Var2.d, o70Var2.e, o70Var2.f, o70Var2.g);
                                    c70Var2.V(h60Var4, false);
                                    Z(h60Var4);
                                    break;
                                case 6:
                                    h60Var4.I(o70Var2.d, o70Var2.e, o70Var2.f, o70Var2.g);
                                    c70Var2.g(h60Var4);
                                    break;
                                case 7:
                                    h60Var4.I(o70Var2.d, o70Var2.e, o70Var2.f, o70Var2.g);
                                    c70Var2.V(h60Var4, false);
                                    c70Var2.c(h60Var4);
                                    break;
                                case 8:
                                    c70Var2.X(h60Var4);
                                    break;
                                case 9:
                                    c70Var2.X(null);
                                    break;
                                case 10:
                                    c70Var2.W(h60Var4, o70Var2.i);
                                    break;
                            }
                        }
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i18 = i; i18 < i2; i18++) {
                    jb jbVar2 = (jb) arrayList.get(i18);
                    if (booleanValue) {
                        for (int size4 = jbVar2.a.size() - 1; size4 >= 0; size4--) {
                            h60 h60Var5 = ((o70) jbVar2.a.get(size4)).b;
                            if (h60Var5 != null) {
                                f(h60Var5).k();
                            }
                        }
                    } else {
                        ArrayList arrayList7 = jbVar2.a;
                        int size5 = arrayList7.size();
                        int i19 = 0;
                        while (i19 < size5) {
                            Object obj2 = arrayList7.get(i19);
                            i19++;
                            h60 h60Var6 = ((o70) obj2).b;
                            if (h60Var6 != null) {
                                f(h60Var6).k();
                            }
                        }
                    }
                }
                L(this.t, true);
                HashSet hashSet = new HashSet();
                for (int i20 = i; i20 < i2; i20++) {
                    ArrayList arrayList8 = ((jb) arrayList.get(i20)).a;
                    int size6 = arrayList8.size();
                    int i21 = 0;
                    while (i21 < size6) {
                        Object obj3 = arrayList8.get(i21);
                        i21++;
                        h60 h60Var7 = ((o70) obj3).b;
                        if (h60Var7 != null && (viewGroup = h60Var7.V) != null) {
                            hashSet.add(fu.f(viewGroup, E()));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    fu fuVar = (fu) it.next();
                    fuVar.d = booleanValue;
                    synchronized (fuVar.b) {
                        try {
                            fuVar.g();
                            fuVar.e = false;
                            int size7 = fuVar.b.size() - 1;
                            while (true) {
                                if (size7 >= 0) {
                                    ja1 ja1Var = (ja1) fuVar.b.get(size7);
                                    int d = ev.d(ja1Var.c.W);
                                    if (ja1Var.a != 2 || d == 2) {
                                        size7--;
                                    } else {
                                        g60 g60Var = ja1Var.c.Z;
                                        fuVar.e = false;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    fuVar.c();
                }
                for (int i22 = i; i22 < i2; i22++) {
                    jb jbVar3 = (jb) arrayList.get(i22);
                    if (((Boolean) arrayList2.get(i22)).booleanValue() && jbVar3.r >= 0) {
                        jbVar3.r = -1;
                    }
                    jbVar3.getClass();
                }
                return;
            }
            jb jbVar4 = (jb) arrayList.get(i8);
            boolean booleanValue2 = ((Boolean) arrayList2.get(i8)).booleanValue();
            ArrayList arrayList9 = this.L;
            if (booleanValue2) {
                z = z5;
                i3 = i8;
                z2 = z6;
                int i23 = 1;
                ArrayList arrayList10 = jbVar4.a;
                int size8 = arrayList10.size() - 1;
                while (size8 >= 0) {
                    o70 o70Var3 = (o70) arrayList10.get(size8);
                    int i24 = o70Var3.a;
                    if (i24 != i23) {
                        if (i24 != 3) {
                            switch (i24) {
                                case 8:
                                    h60Var = null;
                                    break;
                                case 9:
                                    h60Var = o70Var3.b;
                                    break;
                                case 10:
                                    o70Var3.i = o70Var3.h;
                                    break;
                            }
                            size8--;
                            i23 = 1;
                        }
                        arrayList9.add(o70Var3.b);
                        size8--;
                        i23 = 1;
                    }
                    arrayList9.remove(o70Var3.b);
                    size8--;
                    i23 = 1;
                }
            } else {
                ArrayList arrayList11 = jbVar4.a;
                int i25 = 0;
                while (i25 < arrayList11.size()) {
                    o70 o70Var4 = (o70) arrayList11.get(i25);
                    int i26 = o70Var4.a;
                    if (i26 != i9) {
                        if (i26 != 2) {
                            if (i26 == 3 || i26 == 6) {
                                z3 = z5;
                                arrayList9.remove(o70Var4.b);
                                h60 h60Var8 = o70Var4.b;
                                if (h60Var8 == h60Var) {
                                    arrayList11.add(i25, new o70(9, h60Var8));
                                    i25++;
                                    i5 = i8;
                                    z4 = z6;
                                    i4 = 1;
                                    h60Var = null;
                                }
                            } else if (i26 == 7) {
                                z3 = z5;
                                i4 = 1;
                            } else if (i26 != 8) {
                                z3 = z5;
                            } else {
                                z3 = z5;
                                arrayList11.add(i25, new o70(9, h60Var, 0));
                                o70Var4.c = true;
                                i25++;
                                h60Var = o70Var4.b;
                            }
                            i5 = i8;
                            z4 = z6;
                            i4 = 1;
                        } else {
                            z3 = z5;
                            h60 h60Var9 = o70Var4.b;
                            int i27 = h60Var9.M;
                            int size9 = arrayList9.size() - 1;
                            boolean z9 = false;
                            while (size9 >= 0) {
                                int i28 = i8;
                                h60 h60Var10 = (h60) arrayList9.get(size9);
                                boolean z10 = z6;
                                if (h60Var10.M != i27) {
                                    i6 = i27;
                                } else if (h60Var10 == h60Var9) {
                                    i6 = i27;
                                    z9 = true;
                                } else {
                                    if (h60Var10 == h60Var) {
                                        i6 = i27;
                                        i7 = 0;
                                        arrayList11.add(i25, new o70(9, h60Var10, 0));
                                        i25++;
                                        h60Var = null;
                                    } else {
                                        i6 = i27;
                                        i7 = 0;
                                    }
                                    o70 o70Var5 = new o70(3, h60Var10, i7);
                                    o70Var5.d = o70Var4.d;
                                    o70Var5.f = o70Var4.f;
                                    o70Var5.e = o70Var4.e;
                                    o70Var5.g = o70Var4.g;
                                    arrayList11.add(i25, o70Var5);
                                    arrayList9.remove(h60Var10);
                                    i25++;
                                    h60Var = h60Var;
                                }
                                size9--;
                                i27 = i6;
                                z6 = z10;
                                i8 = i28;
                            }
                            i5 = i8;
                            z4 = z6;
                            i4 = 1;
                            if (z9) {
                                arrayList11.remove(i25);
                                i25--;
                            } else {
                                o70Var4.a = 1;
                                o70Var4.c = true;
                                arrayList9.add(h60Var9);
                            }
                        }
                        i25 += i4;
                        i9 = i4;
                        z5 = z3;
                        z6 = z4;
                        i8 = i5;
                    } else {
                        z3 = z5;
                        i4 = i9;
                    }
                    i5 = i8;
                    z4 = z6;
                    arrayList9.add(o70Var4.b);
                    i25 += i4;
                    i9 = i4;
                    z5 = z3;
                    z6 = z4;
                    i8 = i5;
                }
                z = z5;
                i3 = i8;
                z2 = z6;
            }
            z6 = z2 || jbVar4.g;
            i8 = i3 + 1;
            z5 = z;
        }
    }

    public final h60 B(int i) {
        y4 y4Var = this.c;
        ArrayList arrayList = (ArrayList) y4Var.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h60 h60Var = (h60) arrayList.get(size);
            if (h60Var != null && h60Var.L == i) {
                return h60Var;
            }
        }
        for (k70 k70Var : ((HashMap) y4Var.q).values()) {
            if (k70Var != null) {
                h60 h60Var2 = k70Var.c;
                if (h60Var2.L == i) {
                    return h60Var2;
                }
            }
        }
        return null;
    }

    public final ViewGroup C(h60 h60Var) {
        ViewGroup viewGroup = h60Var.V;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (h60Var.M <= 0 || !this.v.Z()) {
            return null;
        }
        View Y = this.v.Y(h60Var.M);
        if (Y instanceof ViewGroup) {
            return (ViewGroup) Y;
        }
        return null;
    }

    public final w60 D() {
        h60 h60Var = this.w;
        return h60Var != null ? h60Var.H.D() : this.y;
    }

    public final po E() {
        h60 h60Var = this.w;
        return h60Var != null ? h60Var.H.E() : this.z;
    }

    public final void F(h60 h60Var) {
        if (G(2)) {
            Log.v("FragmentManager", "hide: " + h60Var);
        }
        if (h60Var.O) {
            return;
        }
        h60Var.O = true;
        h60Var.a0 = true ^ h60Var.a0;
        Y(h60Var);
    }

    public final boolean I() {
        h60 h60Var = this.w;
        if (h60Var == null) {
            return true;
        }
        return h60Var.n() && this.w.i().I();
    }

    public final void L(int i, boolean z) {
        l60 l60Var;
        if (this.u == null && i != -1) {
            t0.o("No activity");
            return;
        }
        if (z || i != this.t) {
            this.t = i;
            y4 y4Var = this.c;
            HashMap hashMap = (HashMap) y4Var.q;
            ArrayList arrayList = (ArrayList) y4Var.p;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k70 k70Var = (k70) hashMap.get(((h60) obj).u);
                if (k70Var != null) {
                    k70Var.k();
                }
            }
            for (k70 k70Var2 : hashMap.values()) {
                if (k70Var2 != null) {
                    k70Var2.k();
                    h60 h60Var = k70Var2.c;
                    if (h60Var.B && !h60Var.p()) {
                        y4Var.z(k70Var2);
                    }
                }
            }
            a0();
            if (this.E && (l60Var = this.u) != null && this.t == 7) {
                l60Var.A.invalidateOptionsMenu();
                this.E = false;
            }
        }
    }

    public final void M() {
        if (this.u == null) {
            return;
        }
        this.F = false;
        this.G = false;
        this.M.f = false;
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null) {
                h60Var.J.M();
            }
        }
    }

    public final boolean N() {
        return O(-1, 0);
    }

    public final boolean O(int i, int i2) {
        y(false);
        x(true);
        h60 h60Var = this.x;
        if (h60Var != null && i < 0 && h60Var.f().N()) {
            return true;
        }
        boolean P = P(this.J, this.K, i, i2);
        if (P) {
            this.b = true;
            try {
                R(this.J, this.K);
            } finally {
                d();
            }
        }
        c0();
        u();
        ((HashMap) this.c.q).values().removeAll(Collections.singleton(null));
        return P;
    }

    public final boolean P(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int i3 = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                i3 = z ? 0 : this.d.size() - 1;
            } else {
                int size = this.d.size() - 1;
                while (size >= 0) {
                    jb jbVar = (jb) this.d.get(size);
                    if (i >= 0 && i == jbVar.r) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i3 = size;
                } else if (z) {
                    i3 = size;
                    while (i3 > 0) {
                        jb jbVar2 = (jb) this.d.get(i3 - 1);
                        if (i < 0 || i != jbVar2.r) {
                            break;
                        }
                        i3--;
                    }
                } else if (size != this.d.size() - 1) {
                    i3 = size + 1;
                }
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.d.size() - 1; size2 >= i3; size2--) {
            arrayList.add((jb) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void Q(h60 h60Var) {
        if (G(2)) {
            Log.v("FragmentManager", "remove: " + h60Var + " nesting=" + h60Var.G);
        }
        boolean p = h60Var.p();
        if (h60Var.P && p) {
            return;
        }
        y4 y4Var = this.c;
        synchronized (((ArrayList) y4Var.p)) {
            ((ArrayList) y4Var.p).remove(h60Var);
        }
        h60Var.A = false;
        if (H(h60Var)) {
            this.E = true;
        }
        h60Var.B = true;
        Y(h60Var);
    }

    public final void R(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            t0.o("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((jb) arrayList.get(i)).o) {
                if (i2 != i) {
                    A(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((jb) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                A(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A(arrayList, arrayList2, i2, size);
        }
    }

    public final void S(Parcelable parcelable) {
        n8 n8Var;
        int i;
        boolean z;
        int i2;
        k70 k70Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.u.x.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.u.x.getClassLoader());
                arrayList.add((j70) bundle.getParcelable("state"));
            }
        }
        y4 y4Var = this.c;
        HashMap hashMap = (HashMap) y4Var.r;
        HashMap hashMap2 = (HashMap) y4Var.q;
        hashMap.clear();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j70 j70Var = (j70) obj;
            hashMap.put(j70Var.q, j70Var);
        }
        e70 e70Var = (e70) bundle3.getParcelable("state");
        if (e70Var == null) {
            return;
        }
        hashMap2.clear();
        ArrayList arrayList2 = e70Var.p;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            n8Var = this.m;
            i = 2;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            j70 j70Var2 = (j70) ((HashMap) y4Var.r).remove((String) obj2);
            if (j70Var2 != null) {
                h60 h60Var = (h60) this.M.a.get(j70Var2.q);
                if (h60Var != null) {
                    if (G(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + h60Var);
                    }
                    k70Var = new k70(n8Var, y4Var, h60Var, j70Var2);
                } else {
                    k70Var = new k70(this.m, this.c, this.u.x.getClassLoader(), D(), j70Var2);
                }
                h60 h60Var2 = k70Var.c;
                h60Var2.H = this;
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + h60Var2.u + "): " + h60Var2);
                }
                k70Var.m(this.u.x.getClassLoader());
                y4Var.x(k70Var);
                k70Var.e = this.t;
            }
        }
        g70 g70Var = this.M;
        g70Var.getClass();
        ArrayList arrayList3 = new ArrayList(g70Var.a.values());
        int size3 = arrayList3.size();
        int i5 = 0;
        while (true) {
            z = true;
            if (i5 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i5);
            i5++;
            h60 h60Var3 = (h60) obj3;
            if (hashMap2.get(h60Var3.u) == null) {
                if (G(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + h60Var3 + " that was not found in the set of active Fragments " + e70Var.p);
                }
                this.M.d(h60Var3);
                h60Var3.H = this;
                k70 k70Var2 = new k70(n8Var, y4Var, h60Var3);
                k70Var2.e = 1;
                k70Var2.k();
                h60Var3.B = true;
                k70Var2.k();
            }
        }
        ArrayList arrayList4 = e70Var.q;
        ((ArrayList) y4Var.p).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                String str3 = (String) obj4;
                h60 k = y4Var.k(str3);
                if (k == null) {
                    t0.o(ev.p("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + k);
                }
                y4Var.c(k);
            }
        }
        if (e70Var.r != null) {
            this.d = new ArrayList(e70Var.r.length);
            int i7 = 0;
            while (true) {
                kb[] kbVarArr = e70Var.r;
                if (i7 >= kbVarArr.length) {
                    break;
                }
                kb kbVar = kbVarArr[i7];
                ArrayList arrayList5 = kbVar.q;
                jb jbVar = new jb(this);
                int[] iArr = kbVar.p;
                int i8 = 0;
                int i9 = 0;
                while (i8 < iArr.length) {
                    o70 o70Var = new o70();
                    int i10 = i8 + 1;
                    int i11 = i;
                    o70Var.a = iArr[i8];
                    if (G(i11)) {
                        Log.v("FragmentManager", "Instantiate " + jbVar + " op #" + i9 + " base fragment #" + iArr[i10]);
                    }
                    o70Var.h = mj0.values()[kbVar.r[i9]];
                    o70Var.i = mj0.values()[kbVar.s[i9]];
                    int i12 = i8 + 2;
                    o70Var.c = iArr[i10] != 0 ? z : false;
                    int i13 = iArr[i12];
                    o70Var.d = i13;
                    int i14 = iArr[i8 + 3];
                    o70Var.e = i14;
                    int i15 = i8 + 5;
                    int i16 = iArr[i8 + 4];
                    o70Var.f = i16;
                    i8 += 6;
                    int[] iArr2 = iArr;
                    int i17 = iArr2[i15];
                    o70Var.g = i17;
                    jbVar.b = i13;
                    jbVar.c = i14;
                    jbVar.d = i16;
                    jbVar.e = i17;
                    jbVar.b(o70Var);
                    i9++;
                    i = i11;
                    iArr = iArr2;
                    z = true;
                }
                int i18 = i;
                jbVar.f = kbVar.t;
                jbVar.h = kbVar.u;
                jbVar.g = true;
                jbVar.i = kbVar.w;
                jbVar.j = kbVar.x;
                jbVar.k = kbVar.y;
                jbVar.l = kbVar.z;
                jbVar.m = kbVar.A;
                jbVar.n = kbVar.B;
                jbVar.o = kbVar.C;
                jbVar.r = kbVar.v;
                for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                    String str4 = (String) arrayList5.get(i19);
                    if (str4 != null) {
                        ((o70) jbVar.a.get(i19)).b = y4Var.k(str4);
                    }
                }
                jbVar.c(1);
                if (G(i18)) {
                    StringBuilder t = fo.t(i7, "restoreAllState: back stack #", " (index ");
                    t.append(jbVar.r);
                    t.append("): ");
                    t.append(jbVar);
                    Log.v("FragmentManager", t.toString());
                    PrintWriter printWriter = new PrintWriter(new bm0());
                    jbVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(jbVar);
                i7++;
                i = i18;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(e70Var.s);
        String str5 = e70Var.t;
        if (str5 != null) {
            h60 k2 = y4Var.k(str5);
            this.x = k2;
            q(k2);
        }
        ArrayList arrayList6 = e70Var.u;
        if (arrayList6 != null) {
            while (i2 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i2), (lb) e70Var.v.get(i2));
                i2++;
            }
        }
        this.D = new ArrayDeque(e70Var.w);
    }

    public final Bundle T() {
        int i;
        ArrayList arrayList;
        kb[] kbVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            fu fuVar = (fu) it.next();
            if (fuVar.e) {
                if (G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                fuVar.e = false;
                fuVar.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((fu) it2.next()).e();
        }
        y(true);
        this.F = true;
        this.M.f = true;
        y4 y4Var = this.c;
        y4Var.getClass();
        HashMap hashMap = (HashMap) y4Var.q;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it3 = hashMap.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            k70 k70Var = (k70) it3.next();
            if (k70Var != null) {
                h60 h60Var = k70Var.c;
                h60 h60Var2 = k70Var.c;
                j70 j70Var = new j70(h60Var2);
                if (h60Var2.p <= -1 || j70Var.B != null) {
                    j70Var.B = h60Var2.q;
                } else {
                    Bundle bundle2 = new Bundle();
                    h60Var2.A(bundle2);
                    h60Var2.h0.b(bundle2);
                    bundle2.putParcelable("android:support:fragments", h60Var2.J.T());
                    k70Var.a.v(false);
                    Bundle bundle3 = bundle2.isEmpty() ? null : bundle2;
                    if (h60Var2.W != null) {
                        k70Var.o();
                    }
                    if (h60Var2.r != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putSparseParcelableArray("android:view_state", h60Var2.r);
                    }
                    if (h60Var2.s != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBundle("android:view_registry_state", h60Var2.s);
                    }
                    if (!h60Var2.Y) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBoolean("android:user_visible_hint", h60Var2.Y);
                    }
                    j70Var.B = bundle3;
                    if (h60Var2.x != null) {
                        if (bundle3 == null) {
                            j70Var.B = new Bundle();
                        }
                        j70Var.B.putString("android:target_state", h60Var2.x);
                        int i2 = h60Var2.y;
                        if (i2 != 0) {
                            j70Var.B.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(h60Var.u);
                if (G(2)) {
                    Log.v("FragmentManager", "Saved state of " + h60Var + ": " + h60Var.q);
                }
            }
        }
        y4 y4Var2 = this.c;
        y4Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) y4Var2.r).values());
        if (!arrayList3.isEmpty()) {
            y4 y4Var3 = this.c;
            synchronized (((ArrayList) y4Var3.p)) {
                try {
                    if (((ArrayList) y4Var3.p).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) y4Var3.p).size());
                        ArrayList arrayList4 = (ArrayList) y4Var3.p;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj = arrayList4.get(i3);
                            i3++;
                            h60 h60Var3 = (h60) obj;
                            arrayList.add(h60Var3.u);
                            if (G(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + h60Var3.u + "): " + h60Var3);
                            }
                        }
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                kbVarArr = null;
            } else {
                kbVarArr = new kb[size];
                for (int i4 = 0; i4 < size; i4++) {
                    kbVarArr[i4] = new kb((jb) this.d.get(i4));
                    if (G(2)) {
                        StringBuilder t = fo.t(i4, "saveAllState: adding back stack #", ": ");
                        t.append(this.d.get(i4));
                        Log.v("FragmentManager", t.toString());
                    }
                }
            }
            e70 e70Var = new e70();
            e70Var.t = null;
            ArrayList arrayList6 = new ArrayList();
            e70Var.u = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            e70Var.v = arrayList7;
            e70Var.p = arrayList2;
            e70Var.q = arrayList;
            e70Var.r = kbVarArr;
            e70Var.s = this.i.get();
            h60 h60Var4 = this.x;
            if (h60Var4 != null) {
                e70Var.t = h60Var4.u;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            e70Var.w = new ArrayList(this.D);
            bundle.putParcelable("state", e70Var);
            for (String str : this.k.keySet()) {
                bundle.putBundle(fo.l("result_", str), (Bundle) this.k.get(str));
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj2 = arrayList3.get(i);
                i++;
                j70 j70Var2 = (j70) obj2;
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("state", j70Var2);
                bundle.putBundle("fragment_" + j70Var2.q, bundle4);
            }
        } else if (G(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void U() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.u.y.removeCallbacks(this.N);
                    this.u.y.post(this.N);
                    c0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void V(h60 h60Var, boolean z) {
        ViewGroup C = C(h60Var);
        if (C == null || !(C instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) C).setDrawDisappearingViewsLast(!z);
    }

    public final void W(h60 h60Var, mj0 mj0Var) {
        if (h60Var == this.c.k(h60Var.u) && (h60Var.I == null || h60Var.H == this)) {
            h60Var.d0 = mj0Var;
        } else {
            w31.l("Fragment ", h60Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void X(h60 h60Var) {
        if (h60Var != null) {
            if (h60Var != this.c.k(h60Var.u) || (h60Var.I != null && h60Var.H != this)) {
                w31.l("Fragment ", h60Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        h60 h60Var2 = this.x;
        this.x = h60Var;
        q(h60Var2);
        q(this.x);
    }

    public final void Y(h60 h60Var) {
        ViewGroup C = C(h60Var);
        if (C != null) {
            g60 g60Var = h60Var.Z;
            if ((g60Var == null ? 0 : g60Var.e) + (g60Var == null ? 0 : g60Var.d) + (g60Var == null ? 0 : g60Var.c) + (g60Var == null ? 0 : g60Var.b) > 0) {
                if (C.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    C.setTag(R.id.visible_removing_fragment_view_tag, h60Var);
                }
                h60 h60Var2 = (h60) C.getTag(R.id.visible_removing_fragment_view_tag);
                g60 g60Var2 = h60Var.Z;
                boolean z = g60Var2 != null ? g60Var2.a : false;
                if (h60Var2.Z == null) {
                    return;
                }
                h60Var2.d().a = z;
            }
        }
    }

    public final k70 a(h60 h60Var) {
        String str = h60Var.c0;
        if (str != null) {
            m70.c(h60Var, str);
        }
        if (G(2)) {
            Log.v("FragmentManager", "add: " + h60Var);
        }
        k70 f = f(h60Var);
        h60Var.H = this;
        y4 y4Var = this.c;
        y4Var.x(f);
        if (!h60Var.P) {
            y4Var.c(h60Var);
            h60Var.B = false;
            if (h60Var.W == null) {
                h60Var.a0 = false;
            }
            if (H(h60Var)) {
                this.E = true;
            }
        }
        return f;
    }

    public final void a0() {
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            k70 k70Var = (k70) obj;
            h60 h60Var = k70Var.c;
            if (h60Var.X) {
                if (this.b) {
                    this.I = true;
                } else {
                    h60Var.X = false;
                    k70Var.k();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(l60 l60Var, vs vsVar, h60 h60Var) {
        if (this.u != null) {
            t0.o("Already attached");
            return;
        }
        this.u = l60Var;
        this.v = vsVar;
        this.w = h60Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        if (h60Var != 0) {
            copyOnWriteArrayList.add(new x60(h60Var));
        } else if (l60Var != null) {
            copyOnWriteArrayList.add(l60Var);
        }
        if (this.w != null) {
            c0();
        }
        if (l60Var != null) {
            ju0 onBackPressedDispatcher = l60Var.A.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            onBackPressedDispatcher.a(h60Var != 0 ? h60Var : l60Var, this.h);
        }
        int i = 0;
        if (h60Var != 0) {
            g70 g70Var = h60Var.H.M;
            HashMap hashMap = g70Var.b;
            g70 g70Var2 = (g70) hashMap.get(h60Var.u);
            if (g70Var2 == null) {
                g70Var2 = new g70(g70Var.d);
                hashMap.put(h60Var.u, g70Var2);
            }
            this.M = g70Var2;
        } else if (l60Var != null) {
            dn1 viewModelStore = l60Var.A.getViewModelStore();
            viewModelStore.getClass();
            pp ppVar = pp.b;
            ppVar.getClass();
            y4 y4Var = new y4(viewModelStore, g70.g, ppVar);
            fi a = x11.a(g70.class);
            String b = a.b();
            if (b == null) {
                t0.k("Local and anonymous classes can not be ViewModels");
                return;
            }
            this.M = (g70) y4Var.v(a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b));
        } else {
            this.M = new g70(false);
        }
        g70 g70Var3 = this.M;
        int i2 = 1;
        g70Var3.f = this.F || this.G;
        this.c.s = g70Var3;
        l60 l60Var2 = this.u;
        int i3 = 2;
        if (l60Var2 != null && h60Var == 0) {
            h51 savedStateRegistry = l60Var2.A.getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new i60(this, i3));
            Bundle a2 = savedStateRegistry.a("android:support:fragments");
            if (a2 != null) {
                S(a2);
            }
        }
        l60 l60Var3 = this.u;
        if (l60Var3 != null) {
            j3 activityResultRegistry = l60Var3.A.getActivityResultRegistry();
            String concat = "FragmentManager:".concat(h60Var != 0 ? fo.s(new StringBuilder(), h60Var.u, ":") : "");
            this.A = activityResultRegistry.c(concat.concat("StartActivityForResult"), new d3(i3), new t60(this, i2));
            this.B = activityResultRegistry.c(concat.concat("StartIntentSenderForResult"), new d3(4), new t60(this, i3));
            this.C = activityResultRegistry.c(concat.concat("RequestPermissions"), new d3(i), new t60(this, i));
        }
        l60 l60Var4 = this.u;
        if (l60Var4 != null) {
            l60Var4.A.addOnConfigurationChangedListener(this.o);
        }
        l60 l60Var5 = this.u;
        if (l60Var5 != null) {
            l60Var5.A.addOnTrimMemoryListener(this.p);
        }
        l60 l60Var6 = this.u;
        if (l60Var6 != null) {
            l60Var6.A.addOnMultiWindowModeChangedListener(this.q);
        }
        l60 l60Var7 = this.u;
        if (l60Var7 != null) {
            l60Var7.A.addOnPictureInPictureModeChangedListener(this.r);
        }
        l60 l60Var8 = this.u;
        if (l60Var8 == null || h60Var != 0) {
            return;
        }
        l60Var8.A.addMenuProvider(this.s);
    }

    public final void b0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new bm0());
        l60 l60Var = this.u;
        if (l60Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            l60Var.A.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void c(h60 h60Var) {
        if (G(2)) {
            Log.v("FragmentManager", "attach: " + h60Var);
        }
        if (h60Var.P) {
            h60Var.P = false;
            if (h60Var.A) {
                return;
            }
            this.c.c(h60Var);
            if (G(2)) {
                Log.v("FragmentManager", "add from attach: " + h60Var);
            }
            if (H(h60Var)) {
                this.E = true;
            }
        }
    }

    public final void c0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.h.setEnabled(true);
                    return;
                }
                u60 u60Var = this.h;
                ArrayList arrayList = this.d;
                u60Var.setEnabled((arrayList != null ? arrayList.size() : 0) > 0 && K(this.w));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.K.clear();
        this.J.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            ViewGroup viewGroup = ((k70) obj).c.V;
            if (viewGroup != null) {
                hashSet.add(fu.f(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final k70 f(h60 h60Var) {
        String str = h60Var.u;
        y4 y4Var = this.c;
        k70 k70Var = (k70) ((HashMap) y4Var.q).get(str);
        if (k70Var != null) {
            return k70Var;
        }
        k70 k70Var2 = new k70(this.m, y4Var, h60Var);
        k70Var2.m(this.u.x.getClassLoader());
        k70Var2.e = this.t;
        return k70Var2;
    }

    public final void g(h60 h60Var) {
        if (G(2)) {
            Log.v("FragmentManager", "detach: " + h60Var);
        }
        if (h60Var.P) {
            return;
        }
        h60Var.P = true;
        if (h60Var.A) {
            if (G(2)) {
                Log.v("FragmentManager", "remove from detach: " + h60Var);
            }
            y4 y4Var = this.c;
            synchronized (((ArrayList) y4Var.p)) {
                ((ArrayList) y4Var.p).remove(h60Var);
            }
            h60Var.A = false;
            if (H(h60Var)) {
                this.E = true;
            }
            Y(h60Var);
        }
    }

    public final void h(boolean z) {
        if (z && this.u != null) {
            b0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null) {
                h60Var.U = true;
                if (z) {
                    h60Var.J.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.t >= 1) {
            for (h60 h60Var : this.c.t()) {
                if (h60Var != null) {
                    if (!h60Var.O ? h60Var.J.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.t < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null && J(h60Var)) {
                if (h60Var.O ? false : (h60Var.S && h60Var.T) | h60Var.J.j()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(h60Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                h60 h60Var2 = (h60) this.e.get(i);
                if (arrayList == null || !arrayList.contains(h60Var2)) {
                    h60Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() {
        boolean z = true;
        this.H = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((fu) it.next()).e();
        }
        l60 l60Var = this.u;
        y4 y4Var = this.c;
        if (l60Var != null) {
            z = ((g70) y4Var.s).e;
        } else {
            g7 g7Var = l60Var.x;
            if (g7Var != null) {
                z = true ^ g7Var.isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((lb) it2.next()).p;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    g70 g70Var = (g70) y4Var.s;
                    g70Var.getClass();
                    if (G(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    g70Var.c(str);
                }
            }
        }
        t(-1);
        l60 l60Var2 = this.u;
        if (l60Var2 != null) {
            l60Var2.A.removeOnTrimMemoryListener(this.p);
        }
        l60 l60Var3 = this.u;
        if (l60Var3 != null) {
            l60Var3.A.removeOnConfigurationChangedListener(this.o);
        }
        l60 l60Var4 = this.u;
        if (l60Var4 != null) {
            l60Var4.A.removeOnMultiWindowModeChangedListener(this.q);
        }
        l60 l60Var5 = this.u;
        if (l60Var5 != null) {
            l60Var5.A.removeOnPictureInPictureModeChangedListener(this.r);
        }
        l60 l60Var6 = this.u;
        if (l60Var6 != null) {
            l60Var6.A.removeMenuProvider(this.s);
        }
        this.u = null;
        this.v = null;
        this.w = null;
        if (this.g != null) {
            this.h.remove();
            this.g = null;
        }
        i3 i3Var = this.A;
        if (i3Var != null) {
            i3Var.b();
            this.B.b();
            this.C.b();
        }
    }

    public final void l(boolean z) {
        if (z && this.u != null) {
            b0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null) {
                h60Var.U = true;
                if (z) {
                    h60Var.J.l(true);
                }
            }
        }
    }

    public final void m(boolean z) {
        if (z && this.u != null) {
            b0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null && z) {
                h60Var.J.m(true);
            }
        }
    }

    public final void n() {
        ArrayList r = this.c.r();
        int size = r.size();
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            h60 h60Var = (h60) obj;
            if (h60Var != null) {
                h60Var.o();
                h60Var.J.n();
            }
        }
    }

    public final boolean o() {
        if (this.t >= 1) {
            for (h60 h60Var : this.c.t()) {
                if (h60Var != null) {
                    if (!h60Var.O ? h60Var.J.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.t < 1) {
            return;
        }
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null && !h60Var.O) {
                h60Var.J.p();
            }
        }
    }

    public final void q(h60 h60Var) {
        if (h60Var != null) {
            if (h60Var != this.c.k(h60Var.u)) {
                return;
            }
            h60Var.H.getClass();
            boolean K = K(h60Var);
            Boolean bool = h60Var.z;
            if (bool == null || bool.booleanValue() != K) {
                h60Var.z = Boolean.valueOf(K);
                d70 d70Var = h60Var.J;
                d70Var.c0();
                d70Var.q(d70Var.x);
            }
        }
    }

    public final void r(boolean z) {
        if (z && this.u != null) {
            b0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null && z) {
                h60Var.J.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.t < 1) {
            return false;
        }
        boolean z = false;
        for (h60 h60Var : this.c.t()) {
            if (h60Var != null && J(h60Var)) {
                if (h60Var.O ? false : h60Var.J.s() | (h60Var.S && h60Var.T)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (k70 k70Var : ((HashMap) this.c.q).values()) {
                if (k70Var != null) {
                    k70Var.e = i;
                }
            }
            L(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((fu) it.next()).e();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        h60 h60Var = this.w;
        if (h60Var != null) {
            sb.append(h60Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.w)));
            sb.append("}");
        } else {
            l60 l60Var = this.u;
            if (l60Var != null) {
                sb.append(l60Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.u)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.I) {
            this.I = false;
            a0();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String o = ev.o(str, "    ");
        y4 y4Var = this.c;
        ArrayList arrayList = (ArrayList) y4Var.p;
        String o2 = ev.o(str, "    ");
        HashMap hashMap = (HashMap) y4Var.q;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (k70 k70Var : hashMap.values()) {
                printWriter.print(str);
                if (k70Var != null) {
                    h60 h60Var = k70Var.c;
                    printWriter.println(h60Var);
                    h60Var.c(o2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                h60 h60Var2 = (h60) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(h60Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                h60 h60Var3 = (h60) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(h60Var3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                jb jbVar = (jb) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(jbVar.toString());
                jbVar.f(o, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (a70) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.u);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.v);
        if (this.w != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.w);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.t);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.F);
        printWriter.print(" mStopped=");
        printWriter.print(this.G);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.H);
        if (this.E) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.E);
        }
    }

    public final void w(a70 a70Var, boolean z) {
        if (!z) {
            if (this.u == null) {
                if (this.H) {
                    t0.o("FragmentManager has been destroyed");
                    return;
                } else {
                    t0.o("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (this.F || this.G) {
                t0.o("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.u == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(a70Var);
                    U();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            t0.o("FragmentManager is already executing transactions");
            return;
        }
        if (this.u == null) {
            if (this.H) {
                t0.o("FragmentManager has been destroyed");
                return;
            } else {
                t0.o("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.u.y.getLooper()) {
            t0.o("Must be called from main thread of fragment host");
            return;
        }
        if (!z && (this.F || this.G)) {
            t0.o("Can not perform this action after onSaveInstanceState");
        } else if (this.J == null) {
            this.J = new ArrayList();
            this.K = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean z2;
        ArrayList arrayList;
        x(z);
        boolean z3 = false;
        while (true) {
            ArrayList arrayList2 = this.J;
            ArrayList arrayList3 = this.K;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        z2 = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            z2 |= ((a70) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                        }
                        arrayList.clear();
                        this.u.y.removeCallbacks(this.N);
                    } finally {
                    }
                }
            }
            if (!z2) {
                c0();
                u();
                ((HashMap) this.c.q).values().removeAll(Collections.singleton(null));
                return z3;
            }
            z3 = true;
            this.b = true;
            try {
                R(this.J, this.K);
            } finally {
                d();
            }
        }
    }

    public final void z(jb jbVar, boolean z) {
        if (z && (this.u == null || this.H)) {
            return;
        }
        x(z);
        jbVar.a(this.J, this.K);
        this.b = true;
        try {
            R(this.J, this.K);
            d();
            c0();
            u();
            ((HashMap) this.c.q).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }
}
