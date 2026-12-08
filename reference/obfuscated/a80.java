package defpackage;

import android.database.sqlite.SQLiteStatement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class a80 extends z70 implements zc1 {
    public final SQLiteStatement q;

    public a80(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.q = sQLiteStatement;
    }

    @Override // defpackage.zc1
    public final long X() {
        return this.q.executeInsert();
    }

    @Override // defpackage.zc1
    public final int v() {
        return this.q.executeUpdateDelete();
    }
}
