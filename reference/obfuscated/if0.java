package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class if0 extends IOException {
    public boolean p;

    public static if0 a() {
        return new if0("Protocol message had invalid UTF-8.");
    }

    public static hf0 b() {
        return new hf0("Protocol message tag had invalid wire type.");
    }

    public static if0 c() {
        return new if0("CodedInputStream encountered a malformed varint.");
    }

    public static if0 d() {
        return new if0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static if0 e() {
        return new if0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
