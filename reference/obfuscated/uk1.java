package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class uk1 extends UploadDataProvider {
    public volatile FileChannel p;
    public final u70 q;
    public final Object r = new Object();

    public uk1(u70 u70Var) {
        this.q = u70Var;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileChannel fileChannel = this.p;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    public final FileChannel g() {
        if (this.p == null) {
            synchronized (this.r) {
                try {
                    if (this.p == null) {
                        this.p = this.q.j();
                    }
                } finally {
                }
            }
        }
        return this.p;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return g().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            t0.o("Cronet passed a buffer with no bytes remaining");
            return;
        }
        FileChannel g = g();
        int i = 0;
        while (i == 0) {
            int read = g.read(byteBuffer);
            if (read == -1) {
                break;
            } else {
                i += read;
            }
        }
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        g().position(0L);
        uploadDataSink.onRewindSucceeded();
    }
}
