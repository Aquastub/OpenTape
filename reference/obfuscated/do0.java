package defpackage;

import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.android.material.color.utilities.ToneDeltaPair;
import java.util.function.Function;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class do0 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ do0(MaterialDynamicColors materialDynamicColors, int i) {
        this.a = i;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        MaterialDynamicColors materialDynamicColors = this.b;
        switch (i) {
            case 0:
                materialDynamicColors.e();
                materialDynamicColors.d();
                return new ToneDeltaPair();
            case 1:
                materialDynamicColors.i();
                materialDynamicColors.h();
                return new ToneDeltaPair();
            case 2:
                materialDynamicColors.g();
                materialDynamicColors.f();
                return new ToneDeltaPair();
            case 3:
                materialDynamicColors.e();
                materialDynamicColors.d();
                return new ToneDeltaPair();
            case 4:
                return materialDynamicColors.d();
            case 5:
                return materialDynamicColors.a();
            case 6:
                return materialDynamicColors.e();
            case 7:
                materialDynamicColors.i();
                materialDynamicColors.h();
                return new ToneDeltaPair();
            case 8:
                return materialDynamicColors.f();
            case 9:
                materialDynamicColors.g();
                materialDynamicColors.f();
                return new ToneDeltaPair();
            case 10:
                return materialDynamicColors.h();
            case 11:
                return materialDynamicColors.i();
            case 12:
                return materialDynamicColors.g();
            case 13:
                materialDynamicColors.b();
                materialDynamicColors.a();
                return new ToneDeltaPair();
            case 14:
                return materialDynamicColors.b();
            default:
                materialDynamicColors.b();
                materialDynamicColors.a();
                return new ToneDeltaPair();
        }
    }
}
