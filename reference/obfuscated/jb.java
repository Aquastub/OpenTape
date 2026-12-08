package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jb implements a70 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public final c70 p;
    public boolean q;
    public int r;

    public jb(c70 c70Var) {
        c70Var.D();
        l60 l60Var = c70Var.u;
        if (l60Var != null) {
            l60Var.x.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.r = -1;
        this.p = c70Var;
    }

    @Override // defpackage.a70
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (c70.G(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        c70 c70Var = this.p;
        if (c70Var.d == null) {
            c70Var.d = new ArrayList();
        }
        c70Var.d.add(this);
        return true;
    }

    public final void b(o70 o70Var) {
        this.a.add(o70Var);
        o70Var.d = this.b;
        o70Var.e = this.c;
        o70Var.f = this.d;
        o70Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (c70.G(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                o70 o70Var = (o70) arrayList.get(i2);
                h60 h60Var = o70Var.b;
                if (h60Var != null) {
                    h60Var.G += i;
                    if (c70.G(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + o70Var.b + " to " + o70Var.b.G);
                    }
                }
            }
        }
    }

    public final int d(boolean z) {
        if (this.q) {
            t0.o("commit already called");
            return 0;
        }
        if (c70.G(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new bm0());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.q = true;
        boolean z2 = this.g;
        c70 c70Var = this.p;
        if (z2) {
            this.r = c70Var.i.getAndIncrement();
        } else {
            this.r = -1;
        }
        c70Var.w(this, z);
        return this.r;
    }

    public final void e(int i, h60 h60Var, String str, int i2) {
        String str2 = h60Var.c0;
        if (str2 != null) {
            m70.c(h60Var, str2);
        }
        Class<?> cls = h60Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = h60Var.N;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(h60Var);
                sb.append(": was ");
                t0.o(ev.t(sb, h60Var.N, " now ", str));
                return;
            }
            h60Var.N = str;
        }
        if (i != 0) {
            if (i == -1) {
                te0.t("Can't add fragment ", h60Var, " with tag ", str, " to container view with no id");
                return;
            }
            int i3 = h60Var.L;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(h60Var);
                int i4 = h60Var.L;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            h60Var.L = i;
            h60Var.M = i;
        }
        b(new o70(i2, h60Var));
        h60Var.H = this.p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.q);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            o70 o70Var = (o70) arrayList.get(i);
            switch (o70Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + o70Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(o70Var.b);
            if (z) {
                if (o70Var.d != 0 || o70Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(o70Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(o70Var.e));
                }
                if (o70Var.f != 0 || o70Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(o70Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(o70Var.g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.r >= 0) {
            sb.append(" #");
            sb.append(this.r);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
