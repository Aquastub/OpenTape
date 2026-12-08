package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.io.InputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class h00 extends d00 {
    public h00(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.p.mark(DescriptorProtos.Edition.EDITION_MAX_VALUE);
        } else {
            t0.k("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void i(long j) {
        int i = this.q;
        if (i > j) {
            this.q = 0;
            this.p.reset();
        } else {
            j -= i;
        }
        g((int) j);
    }

    public h00(byte[] bArr) {
        super(bArr);
        this.p.mark(DescriptorProtos.Edition.EDITION_MAX_VALUE);
    }
}
