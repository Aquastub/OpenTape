package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import com.sun.jna.Function;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class mh {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public final Serializable e;
    public Object f;

    public mh(String str) {
        this.a = 2;
        str.getClass();
        j8 j8Var = new j8();
        j8Var.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        j8Var.d = iArr;
        j8Var.b = -1;
        this.c = j8Var;
        this.e = new StringBuilder();
        this.f = str;
    }

    public static void n(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = ef0.X(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public static /* synthetic */ void q(mh mhVar, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = mhVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        mhVar.p(i, str, str2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A(defpackage.t70 r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.d
            x31 r0 = (defpackage.x31) r0
            java.io.Serializable r1 = r7.e
            java.lang.String r1 = (java.lang.String) r1
            n8 r2 = new n8
            r3 = 24
            java.lang.String r4 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            r5 = 0
            r2.<init>(r3, r4, r5)
            android.database.Cursor r2 = r8.t(r2)
            boolean r4 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L25
            r6 = 0
            if (r4 == 0) goto L27
            int r4 = r2.getInt(r6)     // Catch: java.lang.Throwable -> L25
            if (r4 == 0) goto L27
            r4 = 1
            goto L28
        L25:
            r7 = move-exception
            goto L88
        L27:
            r4 = r6
        L28:
            r2.close()
            if (r4 == 0) goto L6c
            n8 r2 = new n8
            java.lang.String r4 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r2.<init>(r3, r4, r5)
            android.database.Cursor r2 = r8.t(r2)
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L45
            java.lang.String r3 = r2.getString(r6)     // Catch: java.lang.Throwable -> L43
            goto L46
        L43:
            r7 = move-exception
            goto L66
        L45:
            r3 = r5
        L46:
            r2.close()
            boolean r2 = r1.equals(r3)
            if (r2 != 0) goto L7a
            java.lang.Object r2 = r7.f
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L5a
            goto L7a
        L5a:
            java.lang.String r7 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            java.lang.String r8 = ", found: "
            java.lang.String r7 = defpackage.ev.q(r7, r1, r8, r3)
            defpackage.t0.o(r7)
            return
        L66:
            throw r7     // Catch: java.lang.Throwable -> L67
        L67:
            r8 = move-exception
            defpackage.sc.s(r2, r7)
            throw r8
        L6c:
            y31 r1 = r0.onValidateSchema(r8)
            boolean r2 = r1.a
            if (r2 == 0) goto L80
            r0.onPostMigrate(r8)
            r7.L(r8)
        L7a:
            r0.onOpen(r8)
            r7.c = r5
            return
        L80:
            java.lang.String r7 = "Pre-packaged database has an invalid schema: "
            java.lang.String r8 = r1.b
            defpackage.w31.i(r8, r7)
            return
        L88:
            throw r7     // Catch: java.lang.Throwable -> L89
        L89:
            r8 = move-exception
            defpackage.sc.s(r2, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh.A(t70):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0081 A[EDGE_INSN: B:61:0x0081->B:44:0x0081 BREAK  A[LOOP:1: B:23:0x0022->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void B(defpackage.t70 r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh.B(t70, int, int):void");
    }

    public String C(String str, boolean z) {
        str.getClass();
        int i = this.b;
        try {
            if (g() == 6 && ef0.J(E(z), str)) {
                this.d = null;
                if (g() == 5) {
                    return E(z);
                }
            }
            return null;
        } finally {
            this.b = i;
            this.d = null;
        }
    }

    public byte D() {
        String str = (String) this.f;
        int i = this.b;
        while (true) {
            int F = F(i);
            if (F == -1) {
                this.b = F;
                return (byte) 10;
            }
            char charAt = str.charAt(F);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                this.b = F;
                return kr1.e(charAt);
            }
            i = F + 1;
        }
    }

    public String E(boolean z) {
        String k;
        byte D = D();
        if (z) {
            if (D != 1 && D != 0) {
                return null;
            }
            k = l();
        } else {
            if (D != 1) {
                return null;
            }
            k = k();
        }
        this.d = k;
        return k;
    }

    public int F(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public int G() {
        char charAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.f;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    public boolean H() {
        int G = G();
        String str = (String) this.f;
        if (G >= str.length() || G == -1 || str.charAt(G) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public boolean I(boolean z) {
        int F = F(G());
        String str = (String) this.f;
        int length = str.length() - F;
        if (length >= 4 && F != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(F + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || kr1.e(str.charAt(F + 4)) != 0) {
                    if (z) {
                        this.b = F + 4;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void J(char c) {
        String str = (String) this.f;
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String l = l();
                this.b = i;
                if (ef0.J(l, "null")) {
                    p(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        String L = kr1.L(kr1.e(c));
        int i2 = this.b;
        int i3 = i2 - 1;
        q(this, fo.n("Expected ", L, ", but had '", (i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public void K(View view) {
        if (((ArrayList) this.e).remove(view)) {
            s01 s01Var = (s01) this.c;
            g M = RecyclerView.M(view);
            if (M != null) {
                M.onLeftHiddenState(s01Var.p);
            }
        }
    }

    public void L(t70 t70Var) {
        SQLiteDatabase sQLiteDatabase = t70Var.p;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) this.e) + "')");
    }

    public void a(View view, int i, boolean z) {
        RecyclerView recyclerView = ((s01) this.c).p;
        int childCount = i < 0 ? recyclerView.getChildCount() : u(i);
        ((lh) this.d).e(childCount, z);
        if (z) {
            x(view);
        }
        recyclerView.addView(view, childCount);
        g M = RecyclerView.M(view);
        c cVar = recyclerView.B;
        if (cVar == null || M == null) {
            return;
        }
        cVar.onViewAttachedToWindow(M);
    }

    public int b(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.e).append((char) (r(charSequence, i + 3) + (r(charSequence, i) << 12) + (r(charSequence, i + 1) << 8) + (r(charSequence, i + 2) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return b(charSequence, this.b);
        }
        q(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = ((s01) this.c).p;
        int childCount = i < 0 ? recyclerView.getChildCount() : u(i);
        ((lh) this.d).e(childCount, z);
        if (z) {
            x(view);
        }
        g M = RecyclerView.M(view);
        if (M != null) {
            if (!M.isTmpDetached() && !M.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(M);
                te0.n(sb, recyclerView.B());
                return;
            } else {
                if (RecyclerView.R0) {
                    Log.d("RecyclerView", "reAttach " + M);
                }
                M.clearTmpDetachFlag();
            }
        } else if (RecyclerView.Q0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            String B = recyclerView.B();
            sb2.append(", index: ");
            sb2.append(childCount);
            sb2.append(B);
            throw new IllegalArgumentException(sb2.toString());
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public boolean d() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i;
                return (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public void e(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i < str.length()) {
            q(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                q(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public String f() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        i('\"');
        int i = this.b;
        int x0 = nb1.x0(str2, '\"', i, 4);
        if (x0 == -1) {
            l();
            int i2 = this.b;
            q(this, ev.p("Expected quotation mark '\"', but had '", (i2 == str2.length() || i2 < 0) ? "EOF" : String.valueOf(str2.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        int i3 = i;
        while (i3 < x0) {
            if (str2.charAt(i3) == '\\') {
                int i4 = this.b;
                char charAt = str2.charAt(i3);
                boolean z = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        sb.append((CharSequence) str2, i4, i3);
                        int F = F(i3 + 1);
                        if (F == -1) {
                            q(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int i5 = F + 1;
                        char charAt2 = str2.charAt(F);
                        if (charAt2 == 'u') {
                            i5 = b(str2, i5);
                        } else {
                            char c = charAt2 < 'u' ? eh.a[charAt2] : (char) 0;
                            if (c == 0) {
                                q(this, "Invalid escaped char '" + charAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i4 = F(i5);
                        if (i4 == -1) {
                            q(this, "Unexpected EOF", i4, null, 4);
                            throw null;
                        }
                    } else {
                        i3++;
                        if (i3 >= str2.length()) {
                            sb.append((CharSequence) str2, i4, i3);
                            i4 = F(i3);
                            if (i4 == -1) {
                                q(this, "Unexpected EOF", i4, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str2.charAt(i3);
                        }
                    }
                    i3 = i4;
                    z = true;
                    charAt = str2.charAt(i3);
                }
                if (z) {
                    sb.append((CharSequence) str2, i4, i3);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    str = sb2;
                } else {
                    str = str2.subSequence(i4, i3).toString();
                }
                this.b = i3 + 1;
                return str;
            }
            i3++;
        }
        this.b = x0 + 1;
        return str2.substring(i, x0);
    }

    public byte g() {
        String str = (String) this.f;
        int i = this.b;
        while (i != -1 && i < str.length()) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i2;
                return kr1.e(charAt);
            }
            i = i2;
        }
        this.b = str.length();
        return (byte) 10;
    }

    public byte h(byte b) {
        String str = (String) this.f;
        byte g = g();
        if (g == b) {
            return g;
        }
        String L = kr1.L(b);
        int i = this.b;
        int i2 = i - 1;
        q(this, fo.n("Expected ", L, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public void i(char c) {
        int i = this.b;
        if (i == -1) {
            J(c);
            throw null;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i2;
                if (charAt == c) {
                    return;
                }
                J(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        J(c);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x018a, code lost:
    
        if (r14 == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x018c, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0191, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0194, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0195, code lost:
    
        q(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0199, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0165, code lost:
    
        q(r21, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x017e, code lost:
    
        q(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0183, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0146, code lost:
    
        if (r11 != true) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0148, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0184, code lost:
    
        defpackage.te0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0187, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0188, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x019a, code lost:
    
        q(r21, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x019f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0108, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e9, code lost:
    
        q(r21, "Unexpected symbol '" + r15 + "' in numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0101, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0104, code lost:
    
        if (r12 == r1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0106, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0109, code lost:
    
        if (r1 == r12) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r14 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010f, code lost:
    
        if (r1 == (r12 - 1)) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0116, code lost:
    
        if (r20 == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0118, code lost:
    
        if (r3 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0120, code lost:
    
        if (r2.charAt(r12) != '\"') goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0122, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0125, code lost:
    
        q(r21, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x012c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x012d, code lost:
    
        q(r21, "EOF", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0132, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0133, code lost:
    
        r21.b = r12;
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0137, code lost:
    
        if (r13 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0139, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x013c, code lost:
    
        if (r11 != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x013e, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x014d, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0152, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0158, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0160, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0162, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long j() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh.j():long");
    }

    public String k() {
        String str = (String) this.d;
        if (str == null) {
            return f();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public String l() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        String str3 = (String) this.d;
        if (str3 != null) {
            str3.getClass();
            this.d = null;
            return str3;
        }
        int G = G();
        if (G >= str2.length() || G == -1) {
            q(this, "EOF", G, null, 4);
            throw null;
        }
        byte e = kr1.e(str2.charAt(G));
        if (e == 1) {
            return k();
        }
        if (e != 0) {
            q(this, "Expected beginning of the string, but got " + str2.charAt(G), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (kr1.e(str2.charAt(G)) == 0) {
            G++;
            if (G >= str2.length()) {
                sb.append((CharSequence) str2, this.b, G);
                int F = F(G);
                if (F == -1) {
                    this.b = G;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                G = F;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str2, i, G);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, G).toString();
        }
        this.b = G;
        return str;
    }

    public String m() {
        String l = l();
        if (!ef0.J(l, "null") || ((String) this.f).charAt(this.b - 1) == '\"') {
            return l;
        }
        q(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public void o(int i) {
        int u = u(i);
        ((lh) this.d).g(u);
        RecyclerView recyclerView = ((s01) this.c).p;
        View childAt = recyclerView.getChildAt(u);
        if (childAt != null) {
            g M = RecyclerView.M(childAt);
            if (M != null) {
                if (M.isTmpDetached() && !M.shouldIgnore()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(M);
                    te0.n(sb, recyclerView.B());
                    return;
                } else {
                    if (RecyclerView.R0) {
                        Log.d("RecyclerView", "tmpDetach " + M);
                    }
                    M.addFlags(Function.MAX_NARGS);
                }
            }
        } else if (RecyclerView.Q0) {
            throw new IllegalArgumentException("No view at offset " + u + recyclerView.B());
        }
        recyclerView.detachViewFromParent(u);
    }

    public void p(int i, String str, String str2) {
        str2.getClass();
        String concat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder w = ev.w(str, " at path: ");
        w.append(((j8) this.c).c());
        w.append(concat);
        throw xc.c(i, (String) this.f, w.toString());
    }

    public int r(CharSequence charSequence, int i) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        q(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public View s(int i) {
        return ((s01) this.c).p.getChildAt(u(i));
    }

    public int t() {
        return ((s01) this.c).p.getChildCount() - ((ArrayList) this.e).size();
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return ((lh) this.d).toString() + ", hidden list:" + ((ArrayList) this.e).size();
            case 1:
            default:
                return super.toString();
            case 2:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.f);
                sb.append("', currentPosition=");
                sb.append(this.b);
                sb.append(')');
                return sb.toString();
        }
    }

    public int u(int i) {
        lh lhVar = (lh) this.d;
        if (i < 0) {
            return -1;
        }
        int childCount = ((s01) this.c).p.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int b = i - (i2 - lhVar.b(i2));
            if (b == 0) {
                while (lhVar.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += b;
        }
        return -1;
    }

    public View v(int i) {
        return ((s01) this.c).p.getChildAt(i);
    }

    public int w() {
        return ((s01) this.c).p.getChildCount();
    }

    public void x(View view) {
        ((ArrayList) this.e).add(view);
        s01 s01Var = (s01) this.c;
        g M = RecyclerView.M(view);
        if (M != null) {
            M.onEnteredHiddenState(s01Var.p);
        }
    }

    public void z(t70 t70Var) {
        x31 x31Var = (x31) this.d;
        Cursor t = t70Var.t(new n8(24, "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'", (Object) null));
        try {
            boolean z = false;
            if (t.moveToFirst()) {
                if (t.getInt(0) == 0) {
                    z = true;
                }
            }
            t.close();
            x31Var.createAllTables(t70Var);
            if (!z) {
                y31 onValidateSchema = x31Var.onValidateSchema(t70Var);
                if (!onValidateSchema.a) {
                    w31.i(onValidateSchema.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            L(t70Var);
            x31Var.onCreate(t70Var);
        } finally {
        }
    }

    public void y(t70 t70Var) {
    }

    public mh(s01 s01Var) {
        this.a = 0;
        this.b = 0;
        this.c = s01Var;
        this.d = new lh();
        this.e = new ArrayList();
    }

    public mh(sr srVar, x31 x31Var, String str, String str2) {
        this.a = 1;
        srVar.getClass();
        int i = x31Var.version;
        this.a = 1;
        this.b = i;
        this.c = srVar;
        this.d = x31Var;
        this.e = str;
        this.f = str2;
    }
}
