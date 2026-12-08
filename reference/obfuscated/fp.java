package defpackage;

import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fp implements FilenameFilter {
    public final /* synthetic */ int a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                Charset charset = CrashlyticsReportPersistence.e;
                break;
            case 2:
                Charset charset2 = CrashlyticsReportPersistence.e;
                if (!str.startsWith("event") || str.endsWith("_")) {
                    break;
                }
                break;
            default:
                if (!str.toLowerCase().endsWith(".hprof") && !str.toLowerCase().endsWith(".perfetto-java-heap-dump")) {
                    break;
                }
                break;
        }
        return false;
    }
}
