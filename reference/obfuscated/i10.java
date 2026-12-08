package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i10 extends aj0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i10(Object obj, int i) {
        super(0);
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        x70 x70Var;
        zc1 compileStatement;
        switch (this.p) {
            case 0:
                Object obj = j10.e;
                File file = (File) this.q;
                synchronized (obj) {
                    j10.d.remove(file.getAbsolutePath());
                }
                return ak1.a;
            case 1:
                y70 y70Var = (y70) this.q;
                String str = y70Var.q;
                if (str == null || !y70Var.s) {
                    x70Var = new x70(y70Var.p, y70Var.q, new u70(0), y70Var.r, y70Var.t);
                } else {
                    Context context = y70Var.p;
                    context.getClass();
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    noBackupFilesDir.getClass();
                    x70Var = new x70(y70Var.p, new File(noBackupFilesDir, str).getAbsolutePath(), new u70(0), y70Var.r, y70Var.t);
                }
                x70Var.setWriteAheadLoggingEnabled(y70Var.v);
                return x70Var;
            case 2:
                return (List) this.q;
            case 3:
                try {
                    return (List) ((d80) this.q).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return xy.p;
                }
            case 4:
                ((gw) this.q).e();
                return ak1.a;
            case 5:
                File file2 = (File) ((yl) this.q).invoke();
                String name = file2.getName();
                name.getClass();
                if (!nb1.M0(name, '.', "").equals("preferences_pb")) {
                    te0.v(file2, " does not match required extension for Preferences file: preferences_pb", "File extension for file: ");
                    return null;
                }
                File absoluteFile = file2.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case 6:
                compileStatement = r11.database.compileStatement(((z81) this.q).createQuery());
                return compileStatement;
            default:
                return new dn[((t30[]) this.q).length];
        }
    }
}
