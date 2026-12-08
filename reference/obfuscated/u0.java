package defpackage;

import android.os.SystemClock;
import com.superwall.sdk.models.attribution.AttributionProvider;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELArithmeticOp;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELAtom;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELExpression;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELMember;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELRelationOp;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELUnaryOp;
import com.superwall.sdk.store.AutomaticPurchaseController;
import com.superwall.sdk.store.Entitlements;
import com.superwall.sdk.store.abstractions.product.ApiStoreProduct;
import com.superwall.sdk.store.abstractions.product.BasePlanType;
import com.unity3d.services.core.properties.SdkProperties;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u0 implements d80 {
    public final /* synthetic */ int p;

    public /* synthetic */ u0(int i) {
        this.p = i;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        long elapsedRealtimeNanos;
        String locale_delegate$lambda$47;
        String languageCode_delegate$lambda$48;
        String regionCode_delegate$lambda$52;
        vi0 _init_$_anonymous_;
        Entitlements _init_$lambda$0;
        Set _init_$lambda$1;
        vi0 _init_$_anonymous_2;
        vi0 _init_$_anonymous_3;
        vi0 _init_$_anonymous_4;
        vi0 _init_$_anonymous_5;
        vi0 _init_$_anonymous_6;
        vi0 _init_$_anonymous_7;
        vi0 _init_$_anonymous_8;
        vi0 _init_$_anonymous_9;
        vi0 _init_$_anonymous_10;
        vi0 _init_$_anonymous_11;
        vi0 _init_$_anonymous_12;
        vi0 _init_$_anonymous_13;
        vi0 _init_$_anonymous_14;
        vi0 _init_$_anonymous_15;
        vi0 _init_$_anonymous_16;
        vi0 _init_$_anonymous_17;
        vi0 _init_$_anonymous_18;
        vi0 _init_$_anonymous_19;
        vi0 _init_$_anonymous_20;
        vi0 _init_$_anonymous_21;
        vi0 _init_$_anonymous_22;
        switch (this.p) {
            case 0:
                elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                break;
            case 1:
                locale_delegate$lambda$47 = ApiStoreProduct.locale_delegate$lambda$47();
                return locale_delegate$lambda$47;
            case 2:
                languageCode_delegate$lambda$48 = ApiStoreProduct.languageCode_delegate$lambda$48();
                return languageCode_delegate$lambda$48;
            case 3:
                regionCode_delegate$lambda$52 = ApiStoreProduct.regionCode_delegate$lambda$52();
                return regionCode_delegate$lambda$52;
            case 4:
                elapsedRealtimeNanos = SystemClock.elapsedRealtime();
                break;
            case 5:
                elapsedRealtimeNanos = SdkProperties.getInitializationTime();
                break;
            case 6:
                _init_$_anonymous_ = AttributionProvider._init_$_anonymous_();
                return _init_$_anonymous_;
            case 7:
                _init_$lambda$0 = AutomaticPurchaseController._init_$lambda$0();
                return _init_$lambda$0;
            case 8:
                _init_$lambda$1 = AutomaticPurchaseController._init_$lambda$1();
                return _init_$lambda$1;
            case 9:
                _init_$_anonymous_2 = BasePlanType._init_$_anonymous_();
                return _init_$_anonymous_2;
            case 10:
                _init_$_anonymous_3 = CELArithmeticOp._init_$_anonymous_();
                return _init_$_anonymous_3;
            case 11:
                _init_$_anonymous_4 = CELArithmeticOp.Add._init_$_anonymous_();
                return _init_$_anonymous_4;
            case 12:
                _init_$_anonymous_5 = CELArithmeticOp.Divide._init_$_anonymous_();
                return _init_$_anonymous_5;
            case 13:
                _init_$_anonymous_6 = CELArithmeticOp.Modulus._init_$_anonymous_();
                return _init_$_anonymous_6;
            case 14:
                _init_$_anonymous_7 = CELArithmeticOp.Multiply._init_$_anonymous_();
                return _init_$_anonymous_7;
            case 15:
                _init_$_anonymous_8 = CELArithmeticOp.Subtract._init_$_anonymous_();
                return _init_$_anonymous_8;
            case 16:
                _init_$_anonymous_9 = CELAtom._init_$_anonymous_();
                return _init_$_anonymous_9;
            case 17:
                _init_$_anonymous_10 = CELAtom.Null._init_$_anonymous_();
                return _init_$_anonymous_10;
            case 18:
                _init_$_anonymous_11 = CELExpression._init_$_anonymous_();
                return _init_$_anonymous_11;
            case 19:
                _init_$_anonymous_12 = CELMember._init_$_anonymous_();
                return _init_$_anonymous_12;
            case 20:
                _init_$_anonymous_13 = CELRelationOp._init_$_anonymous_();
                return _init_$_anonymous_13;
            case 21:
                _init_$_anonymous_14 = CELRelationOp.Equals._init_$_anonymous_();
                return _init_$_anonymous_14;
            case 22:
                _init_$_anonymous_15 = CELRelationOp.GreaterThan._init_$_anonymous_();
                return _init_$_anonymous_15;
            case 23:
                _init_$_anonymous_16 = CELRelationOp.GreaterThanEq._init_$_anonymous_();
                return _init_$_anonymous_16;
            case 24:
                _init_$_anonymous_17 = CELRelationOp.In._init_$_anonymous_();
                return _init_$_anonymous_17;
            case 25:
                _init_$_anonymous_18 = CELRelationOp.LessThan._init_$_anonymous_();
                return _init_$_anonymous_18;
            case 26:
                _init_$_anonymous_19 = CELRelationOp.LessThanEq._init_$_anonymous_();
                return _init_$_anonymous_19;
            case 27:
                _init_$_anonymous_20 = CELRelationOp.NotEquals._init_$_anonymous_();
                return _init_$_anonymous_20;
            case 28:
                _init_$_anonymous_21 = CELUnaryOp._init_$_anonymous_();
                return _init_$_anonymous_21;
            default:
                _init_$_anonymous_22 = CELUnaryOp.DoubleMinus._init_$_anonymous_();
                return _init_$_anonymous_22;
        }
        return Long.valueOf(elapsedRealtimeNanos);
    }
}
