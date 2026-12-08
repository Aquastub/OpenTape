package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qm0 extends g {
    public final ImageView a;
    public final View b;
    public final TextView c;

    public qm0(View view) {
        super(view);
        this.a = (ImageView) view.findViewById(R.id.lut_thumb);
        this.b = view.findViewById(R.id.lut_pro_tag);
        this.c = (TextView) view.findViewById(R.id.lut_label);
        view.findViewById(R.id.lut_card).setClipToOutline(true);
    }
}
