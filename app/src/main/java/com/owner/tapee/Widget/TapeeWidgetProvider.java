package com.owner.tapee.Widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.SizeF;
import android.widget.RemoteViews;
import com.owner.tapee.R;
import com.owner.tapee.SplashActivity;
import com.unity3d.services.UnityAdsConstants;
import defpackage.h6;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class TapeeWidgetProvider extends AppWidgetProvider {
    public static int a(float f, float f2) {
        return (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? (f < 130.0f || f < 1.25f * f2) ? f2 >= 100.0f ? R.layout.widget_vertical : R.layout.widget_rec : R.layout.widget_horizontal : R.layout.widget_horizontal;
    }

    public static void b(Context context, AppWidgetManager appWidgetManager, int i) {
        RemoteViews remoteViews;
        ArrayList parcelableArrayList;
        Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i);
        PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) SplashActivity.class).setAction("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").addFlags(270532608), 201326592);
        if (Build.VERSION.SDK_INT < 31 || appWidgetOptions == null || (parcelableArrayList = appWidgetOptions.getParcelableArrayList("appWidgetSizes")) == null || parcelableArrayList.isEmpty()) {
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), a(appWidgetOptions != null ? appWidgetOptions.getInt("appWidgetMinWidth") : 0, appWidgetOptions != null ? appWidgetOptions.getInt("appWidgetMaxHeight") : 0));
            remoteViews2.setOnClickPendingIntent(android.R.id.background, activity);
            remoteViews = remoteViews2;
        } else {
            ArrayMap arrayMap = new ArrayMap();
            int size = parcelableArrayList.size();
            while (r3 < size) {
                Object obj = parcelableArrayList.get(r3);
                r3++;
                SizeF sizeF = (SizeF) obj;
                RemoteViews remoteViews3 = new RemoteViews(context.getPackageName(), a(sizeF.getWidth(), sizeF.getHeight()));
                remoteViews3.setOnClickPendingIntent(android.R.id.background, activity);
                arrayMap.put(sizeF, remoteViews3);
            }
            remoteViews = h6.r(arrayMap);
        }
        appWidgetManager.updateAppWidget(i, remoteViews);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        b(context, appWidgetManager, i);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i : iArr) {
            b(context, appWidgetManager, i);
        }
    }
}
