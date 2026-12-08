package com.owner.tapee.Controls;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.owner.tapee.R;
import defpackage.mi;
import defpackage.ni;
import defpackage.rz0;
import defpackage.us1;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class ModeSwitch extends LinearLayout {
    public final TextView p;
    public final ImageView q;
    public final ImageView r;
    public final LinearLayout s;
    public boolean t;
    public boolean u;

    public ModeSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str;
        this.u = true;
        setOrientation(1);
        setGravity(17);
        setClickable(true);
        setFocusable(true);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz0.a);
            str = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
        } else {
            str = null;
        }
        TextView c = CamKey.c(context);
        this.p = c;
        c.setText(str);
        addView(c);
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(0);
        int b = b(3);
        linearLayout.setPadding(b, b, b, b);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.ic_cam_video);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        int b2 = b(5);
        imageView.setPadding(b2, b2, b2, b2);
        imageView.setImportantForAccessibility(2);
        this.q = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_cam_photo);
        imageView2.setScaleType(scaleType);
        int b3 = b(5);
        imageView2.setPadding(b3, b3, b3, b3);
        imageView2.setImportantForAccessibility(2);
        this.r = imageView2;
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(0, -1, 1.0f));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(0, -1, 1.0f));
        addView(linearLayout);
        a();
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams = this.t ? new LinearLayout.LayoutParams(-1, -1) : new LinearLayout.LayoutParams(b(60), b(34));
        LinearLayout linearLayout = this.s;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setBackground(us1.P(getContext(), b(this.t ? 14 : 10)));
        setVideo(this.u);
    }

    public final int b(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    public final void c(ImageView imageView, boolean z) {
        ni niVar;
        mi miVar = us1.t;
        if (!z) {
            niVar = null;
        } else if (this.t) {
            niVar = us1.S(getContext(), miVar, b(11));
        } else {
            Context context = getContext();
            float b = b(7);
            float f = context.getResources().getDisplayMetrics().density;
            niVar = new ni(miVar, b, f, f);
        }
        imageView.setBackground(niVar);
        imageView.setImageTintList(ColorStateList.valueOf(z ? -1 : -1711276033));
    }

    public void setCompact(boolean z) {
        if (z == this.t) {
            return;
        }
        this.t = z;
        this.p.setVisibility(z ? 8 : 0);
        a();
    }

    public void setVideo(boolean z) {
        this.u = z;
        c(this.q, z);
        c(this.r, !z);
    }
}
