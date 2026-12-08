package defpackage;

import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import java.io.FileOutputStream;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z5(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String flush$lambda$7;
        switch (this.a) {
            case 0:
                flush$lambda$7 = AndroidDiagnosticEventRepository.flush$lambda$7((AndroidDiagnosticEventRepository) this.b, (List) this.c);
                return flush$lambda$7;
            default:
                ConfigCacheClient configCacheClient = (ConfigCacheClient) this.b;
                ConfigContainer configContainer = (ConfigContainer) this.c;
                ConfigStorageClient configStorageClient = configCacheClient.b;
                synchronized (configStorageClient) {
                    FileOutputStream openFileOutput = configStorageClient.a.openFileOutput(configStorageClient.b, 0);
                    try {
                        openFileOutput.write(configContainer.a.toString().getBytes("UTF-8"));
                    } finally {
                        openFileOutput.close();
                    }
                }
                return null;
        }
    }
}
