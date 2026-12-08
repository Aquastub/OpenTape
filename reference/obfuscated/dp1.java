package defpackage;

import android.app.UiModeManager;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.work.impl.WorkDatabase_Impl;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class dp1 implements nr1 {
    public final /* synthetic */ int a;
    public final Object b;

    public dp1(eh1 eh1Var) {
        this.a = 1;
        eh1Var.getClass();
        sb sbVar = new sb(eh1Var.a, 0);
        sb sbVar2 = new sb(eh1Var.b);
        sb sbVar3 = new sb(eh1Var.d, 4);
        sm smVar = eh1Var.c;
        this.b = gj.r0(sbVar, sbVar2, sbVar3, new sb(smVar, 2), new sb(smVar, 3), new ns0(smVar), new ms0(smVar));
    }

    public JSONObject a(View view) {
        int currentModeType;
        switch (this.a) {
            case 3:
                JSONObject a = ft1.a(0, 0, 0, 0);
                UiModeManager uiModeManager = zu0.r;
                try {
                    a.put("noOutputDevice", et1.a[fo.A((uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) ? 2 : oi1.m)] == 1);
                } catch (JSONException e) {
                    Log.e("OMIDLIB", "Error with setting output device status", e);
                }
                return a;
            default:
                int[] iArr = (int[]) this.b;
                if (view == null) {
                    return ft1.a(0, 0, 0, 0);
                }
                int width = view.getWidth();
                int height = view.getHeight();
                view.getLocationOnScreen(iArr);
                return ft1.a(iArr[0], iArr[1], width, height);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(View view, JSONObject jSONObject, vh1 vh1Var, boolean z, boolean z2) {
        int i = 0;
        switch (this.a) {
            case 3:
                ArrayList arrayList = new ArrayList();
                gt1 gt1Var = gt1.c;
                if (gt1Var != null) {
                    Collection unmodifiableCollection = Collections.unmodifiableCollection(gt1Var.b);
                    IdentityHashMap identityHashMap = new IdentityHashMap((unmodifiableCollection.size() * 2) + 3);
                    Iterator it = unmodifiableCollection.iterator();
                    while (it.hasNext()) {
                        View view2 = (View) ((zs1) it.next()).d.get();
                        if (view2 != null && view2.isAttachedToWindow() && view2.isShown()) {
                            View view3 = view2;
                            while (true) {
                                if (view3 == null) {
                                    View rootView = view2.getRootView();
                                    if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                        identityHashMap.put(rootView, rootView);
                                        float z3 = rootView.getZ();
                                        int size = arrayList.size();
                                        while (size > 0 && ((View) arrayList.get(size - 1)).getZ() > z3) {
                                            size--;
                                        }
                                        arrayList.add(size, rootView);
                                    }
                                } else {
                                    if (view3.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                        break;
                                    }
                                    Object parent = view3.getParent();
                                    view3 = parent instanceof View ? (View) parent : null;
                                }
                            }
                        }
                    }
                }
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    vh1Var.a((View) obj, (dp1) this.b, jSONObject, z2);
                }
                break;
            default:
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (z) {
                        HashMap hashMap = new HashMap();
                        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                            View childAt = viewGroup.getChildAt(i2);
                            ArrayList arrayList2 = (ArrayList) hashMap.get(Float.valueOf(childAt.getZ()));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                hashMap.put(Float.valueOf(childAt.getZ()), arrayList2);
                            }
                            arrayList2.add(childAt);
                        }
                        ArrayList arrayList3 = new ArrayList(hashMap.keySet());
                        Collections.sort(arrayList3);
                        int size3 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj2 = arrayList3.get(i3);
                            i3++;
                            ArrayList arrayList4 = (ArrayList) hashMap.get((Float) obj2);
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj3 = arrayList4.get(i4);
                                i4++;
                                vh1Var.a((View) obj3, this, jSONObject, z2);
                            }
                        }
                        break;
                    } else {
                        while (i < viewGroup.getChildCount()) {
                            vh1Var.a(viewGroup.getChildAt(i), this, jSONObject, z2);
                            i++;
                        }
                        break;
                    }
                }
                break;
        }
    }

    public boolean c(ur1 ur1Var) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            am amVar = (am) obj;
            amVar.getClass();
            if (amVar.b(ur1Var) && amVar.c(amVar.a.a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            cm0.e().a(uq1.a, "Work " + ur1Var.a + " constrained by " + fj.M0(arrayList, null, null, null, h10.v, 31));
        }
        return arrayList.isEmpty();
    }

    public /* synthetic */ dp1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public dp1(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 2;
        this.b = workDatabase_Impl;
        new av(workDatabase_Impl, 3);
    }

    public dp1() {
        this.a = 4;
        this.b = new int[2];
    }
}
