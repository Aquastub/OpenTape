package defpackage;

import android.database.sqlite.SQLiteProgram;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class z70 implements xc1 {
    public final SQLiteProgram p;

    public z70(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.p = sQLiteProgram;
    }

    @Override // defpackage.xc1
    public final void a0(int i, String str) {
        str.getClass();
        this.p.bindString(i, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.p.close();
    }

    @Override // defpackage.xc1
    public final void j0(int i, long j) {
        this.p.bindLong(i, j);
    }

    @Override // defpackage.xc1
    public final void l0(int i, byte[] bArr) {
        this.p.bindBlob(i, bArr);
    }

    @Override // defpackage.xc1
    public final void x(int i, double d) {
        this.p.bindDouble(i, d);
    }

    @Override // defpackage.xc1
    public final void y0(int i) {
        this.p.bindNull(i);
    }
}
