package defpackage;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class rm0 extends c {
    public final wm0 a;
    public final sm0 b;
    public final int c;
    public final float d;
    public n8 e;
    public n8 f;
    public String g;
    public int h;

    public rm0(MainActivity mainActivity, wm0 wm0Var, sm0 sm0Var) {
        n8 n8Var = xm0.a;
        this.e = n8Var;
        this.f = n8Var;
        this.a = wm0Var;
        this.b = sm0Var;
        this.c = mainActivity.getColor(R.color.tweakCard);
        this.d = mainActivity.getResources().getDisplayMetrics().density * 10.0f;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return 30;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        qm0 qm0Var = (qm0) gVar;
        n8 n8Var = xm0.m[i];
        ViewGroup.LayoutParams layoutParams = qm0Var.itemView.getLayoutParams();
        int i2 = this.h;
        if (i2 <= 0) {
            i2 = -1;
        }
        if (layoutParams.width != i2) {
            layoutParams.width = i2;
            qm0Var.itemView.setLayoutParams(layoutParams);
        }
        String str = (String) n8Var.q;
        String str2 = (String) n8Var.r;
        Bitmap bitmap = (Bitmap) this.a.d.get(str);
        ImageView imageView = qm0Var.a;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        } else {
            imageView.setImageDrawable(new b91(this.c, this.d));
        }
        qm0Var.c.setText(str2);
        boolean c = fz.c(n8Var, this.f, this.g);
        qm0Var.b.setVisibility(!c ? 0 : 8);
        qm0Var.itemView.setContentDescription(!c ? ev.p("Color ", str2, ", Tapee Pro") : "Color ".concat(str2));
        qm0Var.itemView.setBackgroundResource(n8Var == this.e ? R.drawable.filter_item_selected : 0);
        qm0Var.itemView.setOnClickListener(new hq(6, this, qm0Var));
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new qm0(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_lut, viewGroup, false));
    }
}
