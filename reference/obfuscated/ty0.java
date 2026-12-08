package defpackage;

import androidx.webkit.ProfileStore;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ty0 implements ProfileStore {
    public static ty0 b;
    public final ProfileStoreBoundaryInterface a;

    public ty0(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.a = profileStoreBoundaryInterface;
    }

    @Override // androidx.webkit.ProfileStore
    public final boolean deleteProfile(String str) {
        if (vo1.j.b()) {
            return this.a.deleteProfile(str);
        }
        throw vo1.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final List getAllProfileNames() {
        if (vo1.j.b()) {
            return this.a.getAllProfileNames();
        }
        throw vo1.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final qy0 getOrCreateProfile(String str) {
        if (vo1.j.b()) {
            return new u70((ProfileBoundaryInterface) xc.n(ProfileBoundaryInterface.class, this.a.getOrCreateProfile(str)), 10);
        }
        throw vo1.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final qy0 getProfile(String str) {
        if (!vo1.j.b()) {
            throw vo1.a();
        }
        InvocationHandler profile = this.a.getProfile(str);
        if (profile != null) {
            return new u70((ProfileBoundaryInterface) xc.n(ProfileBoundaryInterface.class, profile), 10);
        }
        return null;
    }
}
