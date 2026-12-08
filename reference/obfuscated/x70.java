package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class x70 extends SQLiteOpenHelper {
    public static final /* synthetic */ int w = 0;
    public final Context p;
    public final u70 q;
    public final mh r;
    public final boolean s;
    public boolean t;
    public final jy0 u;
    public boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x70(Context context, String str, final u70 u70Var, final mh mhVar, boolean z) {
        super(context, str, null, mhVar.b, new DatabaseErrorHandler() { // from class: v70
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                mh.this.getClass();
                int i = x70.w;
                sQLiteDatabase.getClass();
                u70 u70Var2 = u70Var;
                t70 t70Var = (t70) u70Var2.q;
                if (t70Var == null || !t70Var.p.equals(sQLiteDatabase)) {
                    t70Var = new t70(sQLiteDatabase);
                    u70Var2.q = t70Var;
                }
                SQLiteDatabase sQLiteDatabase2 = t70Var.p;
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + t70Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        mh.n(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> list = null;
                try {
                    try {
                        list = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                mh.n((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                mh.n(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    t70Var.close();
                } catch (IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            }
        });
        String str2;
        context.getClass();
        mhVar.getClass();
        this.p = context;
        this.q = u70Var;
        this.r = mhVar;
        this.s = z;
        if (str == null) {
            str2 = UUID.randomUUID().toString();
            str2.getClass();
        } else {
            str2 = str;
        }
        this.u = new jy0(context.getCacheDir(), str2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        jy0 jy0Var = this.u;
        try {
            HashMap hashMap = jy0.d;
            jy0Var.getClass();
            jy0Var.a(false);
            super.close();
            this.q.q = null;
            this.v = false;
        } finally {
            jy0Var.b();
        }
    }

    public final uc1 g(boolean z) {
        jy0 jy0Var = this.u;
        try {
            jy0Var.a((this.v || getDatabaseName() == null) ? false : true);
            this.t = false;
            SQLiteDatabase j = j(z);
            if (!this.t) {
                t70 i = i(j);
                jy0Var.b();
                return i;
            }
            close();
            uc1 g = g(z);
            jy0Var.b();
            return g;
        } catch (Throwable th) {
            jy0Var.b();
            throw th;
        }
    }

    public final t70 i(SQLiteDatabase sQLiteDatabase) {
        u70 u70Var = this.q;
        u70Var.getClass();
        t70 t70Var = (t70) u70Var.q;
        if (t70Var != null && t70Var.p.equals(sQLiteDatabase)) {
            return t70Var;
        }
        t70 t70Var2 = new t70(sQLiteDatabase);
        u70Var.q = t70Var2;
        return t70Var2;
    }

    public final SQLiteDatabase j(boolean z) {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.v;
        Context context = this.p;
        if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            readableDatabase3.getClass();
            return readableDatabase3;
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase2 = getWritableDatabase();
                    readableDatabase2.getClass();
                } else {
                    readableDatabase2 = getReadableDatabase();
                    readableDatabase2.getClass();
                }
                return readableDatabase2;
            } catch (Throwable th) {
                super.close();
                if (th instanceof w70) {
                    w70 w70Var = th;
                    int A = fo.A(w70Var.p);
                    Throwable th2 = w70Var.q;
                    if (A == 0 || A == 1 || A == 2 || A == 3) {
                        throw th2;
                    }
                    if (!(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else {
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                    if (databaseName == null || !this.s) {
                        throw th;
                    }
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z) {
                        readableDatabase = getWritableDatabase();
                        readableDatabase.getClass();
                    } else {
                        readableDatabase = getReadableDatabase();
                        readableDatabase.getClass();
                    }
                    return readableDatabase;
                } catch (w70 e) {
                    throw e.q;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.t;
        mh mhVar = this.r;
        if (!z && mhVar.b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            i(sQLiteDatabase);
            mhVar.getClass();
        } catch (Throwable th) {
            throw new w70(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.r.z(i(sQLiteDatabase));
        } catch (Throwable th) {
            throw new w70(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.t = true;
        try {
            this.r.B(i(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new w70(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.t) {
            try {
                this.r.A(i(sQLiteDatabase));
            } catch (Throwable th) {
                throw new w70(5, th);
            }
        }
        this.v = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.t = true;
        try {
            this.r.B(i(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new w70(3, th);
        }
    }
}
