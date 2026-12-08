package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hr0 extends aj0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ kr0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr0(kr0 kr0Var, int i) {
        super(0);
        this.p = i;
        this.q = kr0Var;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        int i = this.p;
        kr0 kr0Var = this.q;
        switch (i) {
            case 0:
                File file = new File(kr0Var.b.getAbsolutePath() + kr0Var.e);
                kr0.f(kr0Var, file);
                return file;
            case 1:
                System.loadLibrary("datastore_shared_counter");
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open((File) new hr0(kr0Var, 0).invoke(), 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = l81.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) != 0) {
                            throw new IOException("Failed to truncate counter file");
                        }
                        long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                        if (nativeCreateSharedCounter < 0) {
                            throw new IOException("Failed to mmap counter file");
                        }
                        l81 l81Var = new l81(nativeCreateSharedCounter);
                        parcelFileDescriptor.close();
                        return l81Var;
                    } catch (Throwable th) {
                        th = th;
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptor = null;
                }
            default:
                File file2 = new File(kr0Var.b.getAbsolutePath() + kr0Var.d);
                kr0.f(kr0Var, file2);
                return file2;
        }
    }
}
