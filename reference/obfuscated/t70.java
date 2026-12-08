package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t70 implements uc1 {
    public static final String[] q = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] r = new String[0];
    public final SQLiteDatabase p;

    public t70(SQLiteDatabase sQLiteDatabase) {
        this.p = sQLiteDatabase;
    }

    @Override // defpackage.uc1
    public final boolean A0() {
        return this.p.inTransaction();
    }

    @Override // defpackage.uc1
    public final void D() {
        this.p.setTransactionSuccessful();
    }

    @Override // defpackage.uc1
    public final void E() {
        this.p.beginTransactionNonExclusive();
    }

    @Override // defpackage.uc1
    public final boolean F0() {
        return this.p.isWriteAheadLoggingEnabled();
    }

    @Override // defpackage.uc1
    public final void H() {
        this.p.endTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.p.close();
    }

    @Override // defpackage.uc1
    public final zc1 d0(String str) {
        SQLiteStatement compileStatement = this.p.compileStatement(str);
        compileStatement.getClass();
        return new a80(compileStatement);
    }

    public final void g(Object[] objArr) {
        objArr.getClass();
        this.p.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    @Override // defpackage.uc1
    public final boolean isOpen() {
        return this.p.isOpen();
    }

    @Override // defpackage.uc1
    public final Cursor k0(yc1 yc1Var, CancellationSignal cancellationSignal) {
        String g = yc1Var.g();
        r70 r70Var = new r70(yc1Var, 0);
        g.getClass();
        Cursor rawQueryWithFactory = this.p.rawQueryWithFactory(r70Var, g, r, null, cancellationSignal);
        rawQueryWithFactory.getClass();
        return rawQueryWithFactory;
    }

    @Override // defpackage.uc1
    public final Cursor q0(String str) {
        return t(new n8(24, str, (Object) null));
    }

    @Override // defpackage.uc1
    public final void r() {
        this.p.beginTransaction();
    }

    @Override // defpackage.uc1
    public final Cursor t(yc1 yc1Var) {
        Cursor rawQueryWithFactory = this.p.rawQueryWithFactory(new r70(new s70(yc1Var), 1), yc1Var.g(), r, null);
        rawQueryWithFactory.getClass();
        return rawQueryWithFactory;
    }

    @Override // defpackage.uc1
    public final void u(String str) {
        this.p.execSQL(str);
    }
}
