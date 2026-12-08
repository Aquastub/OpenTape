package defpackage;

import android.util.JsonReader;
import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.Optional;
import java.util.function.Function;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mp implements Function {
    public final /* synthetic */ int a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                File file = (File) obj;
                try {
                    CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = CrashlyticsReportPersistence.g;
                    String f = CrashlyticsReportPersistence.f(file);
                    crashlyticsReportJsonTransform.getClass();
                    try {
                        JsonReader jsonReader = new JsonReader(new StringReader(f));
                        try {
                            CrashlyticsReport.ProfilingManagerInfo h = CrashlyticsReportJsonTransform.h(jsonReader);
                            jsonReader.close();
                            return Optional.of(h);
                        } finally {
                        }
                    } catch (IllegalStateException e) {
                        throw new IOException(e);
                    }
                } catch (IOException e2) {
                    Logger.a.f("Unable to read the Profiling Manager file ", e2);
                    return Optional.empty();
                }
            case 1:
                ((DynamicScheme) obj).getClass();
                return null;
            case 2:
                ((DynamicScheme) obj).getClass();
                throw null;
            case 3:
                ((DynamicScheme) obj).getClass();
                return null;
            case 4:
                ((DynamicScheme) obj).getClass();
                throw null;
            case 5:
                ((DynamicScheme) obj).getClass();
                return null;
            case 6:
                throw null;
            case 7:
                ((DynamicScheme) obj).getClass();
                return null;
            case 8:
                throw null;
            case 9:
                ((DynamicScheme) obj).getClass();
                return null;
            case 10:
                throw null;
            case 11:
                ((DynamicScheme) obj).getClass();
                return null;
            case 12:
                throw null;
            case 13:
                ((DynamicScheme) obj).getClass();
                return null;
            case 14:
                throw null;
            case 15:
                throw null;
            case 16:
                ((DynamicScheme) obj).getClass();
                return null;
            case 17:
                throw null;
            case 18:
                throw null;
            case 19:
                ((DynamicScheme) obj).getClass();
                return null;
            case 20:
                ((DynamicScheme) obj).getClass();
                throw null;
            case 21:
                ((DynamicScheme) obj).getClass();
                return null;
            case 22:
                throw null;
            case 23:
                ((DynamicScheme) obj).getClass();
                return null;
            case 24:
                ((DynamicScheme) obj).getClass();
                return null;
            case 25:
                throw null;
            case 26:
                ((DynamicScheme) obj).getClass();
                return null;
            case 27:
                throw null;
            case 28:
                return new DynamicColor("background", new mp(21), new mp(22), true, null, null, null);
            default:
                ((DynamicScheme) obj).getClass();
                return null;
        }
    }

    public /* synthetic */ mp(int i) {
        this.a = i;
    }
}
