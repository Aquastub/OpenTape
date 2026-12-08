package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gg extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gg(int i, Class cls, String str) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((SwitchCompat) obj).O);
            case 6:
                return Float.valueOf(jn1.a.m0((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                jg jgVar = (jg) obj;
                PointF pointF = (PointF) obj2;
                jgVar.getClass();
                jgVar.a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                jgVar.b = round;
                int i = jgVar.f + 1;
                jgVar.f = i;
                if (i == jgVar.g) {
                    jn1.a(jgVar.e, jgVar.a, round, jgVar.c, jgVar.d);
                    jgVar.f = 0;
                    jgVar.g = 0;
                    break;
                }
                break;
            case 1:
                jg jgVar2 = (jg) obj;
                PointF pointF2 = (PointF) obj2;
                jgVar2.getClass();
                jgVar2.c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                jgVar2.d = round2;
                int i2 = jgVar2.g + 1;
                jgVar2.g = i2;
                if (jgVar2.f == i2) {
                    jn1.a(jgVar2.e, jgVar2.a, jgVar2.b, jgVar2.c, round2);
                    jgVar2.f = 0;
                    jgVar2.g = 0;
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                jn1.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                jn1.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                jn1.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                break;
            case 5:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 6:
                float floatValue = ((Float) obj2).floatValue();
                jn1.a.D0((View) obj, floatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
