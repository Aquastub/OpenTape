package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import com.google.android.gms.ads.MobileAds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class zg1 {
    public final TopicsManager a;

    public zg1(TopicsManager topicsManager) {
        topicsManager.getClass();
        this.a = topicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object d(defpackage.zg1 r4, defpackage.fa0 r5, defpackage.rn r6) {
        /*
            boolean r0 = r6 instanceof defpackage.yg1
            if (r0 == 0) goto L13
            r0 = r6
            yg1 r0 = (defpackage.yg1) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            yg1 r0 = new yg1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.q
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            zg1 r4 = r0.p
            defpackage.kr1.K(r6)
            goto L5d
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.kr1.K(r6)
            android.adservices.topics.GetTopicsRequest r5 = r4.a(r5)
            r0.p = r4
            r0.s = r2
            tf r6 = new tf
            rn r0 = defpackage.oi1.D(r0)
            r6.<init>(r2, r0)
            r6.r()
            android.adservices.topics.TopicsManager r0 = r4.a
            x9 r1 = new x9
            r1.<init>(r2)
            tn r2 = new tn
            r2.<init>(r6)
            defpackage.xg1.k(r0, r5, r1, r2)
            java.lang.Object r6 = r6.q()
            vo r5 = defpackage.vo.p
            if (r6 != r5) goto L5d
            return r5
        L5d:
            android.adservices.topics.GetTopicsResponse r5 = defpackage.xg1.d(r6)
            ga0 r4 = r4.b(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg1.d(zg1, fa0, rn):java.lang.Object");
    }

    public GetTopicsRequest a(fa0 fa0Var) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest build;
        fa0Var.getClass();
        adsSdkName = v2.e().setAdsSdkName(MobileAds.ERROR_DOMAIN);
        build = adsSdkName.build();
        build.getClass();
        return build;
    }

    public ga0 b(GetTopicsResponse getTopicsResponse) {
        List topics;
        long taxonomyVersion;
        long modelVersion;
        int topicId;
        getTopicsResponse.getClass();
        ArrayList arrayList = new ArrayList();
        topics = getTopicsResponse.getTopics();
        Iterator it = topics.iterator();
        while (it.hasNext()) {
            Topic i = v2.i(it.next());
            taxonomyVersion = i.getTaxonomyVersion();
            modelVersion = i.getModelVersion();
            topicId = i.getTopicId();
            arrayList.add(new ug1(taxonomyVersion, modelVersion, topicId));
        }
        return new ga0(arrayList, xy.p);
    }

    public Object c(fa0 fa0Var, rn rnVar) {
        return d(this, fa0Var, rnVar);
    }
}
