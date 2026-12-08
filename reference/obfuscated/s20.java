package defpackage;

import android.widget.TextView;
import java.util.function.Consumer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s20 implements Consumer {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ CharSequence[] b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ s20(TextView textView, CharSequence[] charSequenceArr, String[] strArr) {
        this.a = textView;
        this.b = charSequenceArr;
        this.c = strArr;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = (String) obj;
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.c;
            if (i2 >= strArr.length) {
                break;
            }
            if (strArr[i2].equals(str)) {
                i = i2;
                break;
            }
            i2++;
        }
        this.a.setText(this.b[i]);
    }
}
