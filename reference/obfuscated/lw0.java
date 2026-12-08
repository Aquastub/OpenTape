package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class lw0 {
    public static final lw0[] d = {new lw0(1, new String[]{"............................", "............................", "............................", "...########################.", "...#......................#.", "...#......................#.", ".###......................#.", ".###......................#.", ".###......................#.", ".###......................#.", ".###......................#.", "...#......................#.", "...#......................#.", "...########################."}), new lw0(1, new String[]{"............................", "............................", "............................", "...########################.", "...#......................#.", "...#...............######.#.", ".###...............######.#.", ".###...............######.#.", ".###...............######.#.", ".###...............######.#.", ".###...............######.#.", "...#...............######.#.", "...#......................#.", "...########################."}), new lw0(1, new String[]{"............................", "............................", "............................", "...########################.", "...#......................#.", "...#........######.######.#.", ".###........######.######.#.", ".###........######.######.#.", ".###........######.######.#.", ".###........######.######.#.", ".###........######.######.#.", "...#........######.######.#.", "...#......................#.", "...########################."}), new lw0(1, new String[]{"............................", "............................", "............................", "...########################.", "...#......................#.", "...#.######.######.######.#.", ".###.######.######.######.#.", ".###.######.######.######.#.", ".###.######.######.######.#.", ".###.######.######.######.#.", ".###.######.######.######.#.", "...#.######.######.######.#.", "...#......................#.", "...########################."})};
    public static final lw0[] e = {new lw0(1, new String[]{"............................", "............................", ".########################...", ".#......................#...", ".#......................#...", ".#......................#...", ".#......................###.", ".#......................###.", ".#......................###.", ".#......................###.", ".#......................#...", ".#......................#...", ".#......................#...", ".########################..."}), new lw0(1, new String[]{"............................", "............................", ".########################...", ".########...............#...", ".########...............#...", ".########...............#...", ".########...............###.", ".########...............###.", ".########...............###.", ".########...............###.", ".########...............#...", ".########...............#...", ".########...............#...", ".########################..."}), new lw0(1, new String[]{"............................", "............................", ".########################...", ".################.......#...", ".################.......#...", ".################.......#...", ".################.......###.", ".################.......###.", ".################.......###.", ".################.......###.", ".################.......#...", ".################.......#...", ".################.......#...", ".########################..."}), new lw0(1, new String[]{"............................", "............................", ".########################...", ".########################...", ".########################...", ".########################...", ".##########################.", ".##########################.", ".##########################.", ".##########################.", ".########################...", ".########################...", ".########################...", ".########################..."})};
    public static final lw0 f = new lw0(1, new String[]{"......................", "......................", ".####################.", ".####################.", ".####################.", ".####xxx######xxx####.", ".###xxxxx####xx#xx###.", ".##xxxxxxx##xx###xx##.", ".##xxxxxxx##x#####x##.", ".##xxxxxxx##xx###xx##.", ".###xxxxx####xx#xx###.", ".####xxxxxxxxxxxx####.", ".####################.", ".####################."});
    public static final lw0 g = new lw0(1, new String[]{"#.............", "###...........", "#####.........", "#######.......", "#########.....", "###########...", "#############.", "#############.", "###########...", "#########.....", "#######.......", "#####.........", "###...........", "#............."});
    public static final lw0 h = new lw0(1, new String[]{"..................", "..................", ".################.", ".#..............#.", ".#..............#.", ".#...########...#.", ".#..#..#..#..#..#.", ".#..#..#..#..#..#.", ".#...##....##...#.", ".#..............#.", ".#..............#.", ".################.", "..................", ".................."});
    public static final lw0 i = new lw0(1, new String[]{".............", ".###########.", ".............", "..####.####..", ".##....##.##.", ".##....##.##.", ".##....##.##.", "..###..####..", "....##.##....", "....##.##....", "....##.##....", ".####..##....", ".............", ".###########."});
    public static final lw0 j = new lw0(1, new String[]{".............", ".###########.", ".............", ".##....####..", ".##....##.##.", ".##....##.##.", ".##....##.##.", ".##....####..", ".##....##....", ".##....##....", ".##....##....", ".#####.##....", ".............", ".###########."});
    public static final lw0 k = new lw0(1, new String[]{"....................", "....................", "..........##........", "..........##........", "....................", ".#######..##.#####..", ".##.##.##.##.##..##.", ".##.##.##.##.##..##.", ".##.##.##.##.##..##.", ".##.##.##.##.##..##.", ".##.##.##.##.##..##.", ".##.##.##.##.##..##.", ".##.##.##.##.##..##.", ".##.##.##.##.##..##."});
    public static final lw0 l = new lw0(1, new String[]{".##########.", ".###xxxx###.", ".##xxxxxx##.", ".#xxx##xxx#.", ".#xx####xx#.", ".#xxx##xxx#.", ".##xxxxxx##.", ".##xxxxxx##.", ".#xxx##xxx#.", ".#xx####xx#.", ".#xxx##xxx#.", ".##xxxxxx##.", ".###xxxx###.", ".##########."});
    public static final lw0 m = new lw0(1, new String[]{".##.....##.##.##########.", ".##.....##.##.###xxxx###.", ".##.....##.##.##xxxxxx##.", ".##.....##....#xxx##xxx#.", ".##.....##....#xx####xx#.", ".##.....##.##.#xxx##xxx#.", ".##.....##.##.##xxxxxx##.", ".#####..##.##.##xxxxxx##.", ".#####..##.##.#xxx##xxx#.", ".##.....##.##.#xx####xx#.", ".##.....##.##.#xxx##xxx#.", ".##.....##.##.##xxxxxx##.", ".##.....##.##.###xxxx###.", ".##.....##.##.##########."});
    public static final lw0 n = new lw0(2, new String[]{"..#############..####............", "..#############..#####...........", "..#########.........##...........", "..#########..........#####.......", "..########............#####......", "..#######.............#####......", "..#######.............#######....", "..#######.............#######....", "..#######.............#######....", "..#######.............#######....", "..#######.............#######....", "..#######.............#########..", "..#########..........##########..", "..#########.........###########..", "..#############..##############..", "..#############..##############..", "..#########.........###########..", "..#########.........###########..", "..#######.............#########..", "..#######.............#########..", "..#######.............#########..", "..#######.............########...", "..#######.............#######....", "..#######.............#######....", "..#######.............#######....", "..#######.............#######....", "..#######.............#####......", "..#######.............#####......", "..#########..........#####.......", "..#########.........######.......", "..#############..#####...........", "..#############..####............"});
    public static final lw0 o = new lw0(1, new String[]{".##...##.", "#..###..#", "#..#.#..#", ".##...##."});
    public static final lw0[] p = new lw0[FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS];
    public final /* synthetic */ int a;
    public int b;
    public Object c;

    public lw0(int i2) {
        this.a = i2;
        switch (i2) {
            case 3:
                break;
            default:
                this.b = 1;
                this.c = Collections.singletonList(null);
                break;
        }
    }

    public static lw0 j(int i2) {
        int max = Math.max(0, Math.min(100, i2));
        lw0[] lw0VarArr = p;
        lw0 lw0Var = lw0VarArr[max];
        if (lw0Var != null) {
            return lw0Var;
        }
        float f2 = max / 100.0f;
        char[][] cArr = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 14, 21);
        for (char[] cArr2 : cArr) {
            Arrays.fill(cArr2, '.');
        }
        int i3 = 4;
        while (i3 <= 9) {
            int i4 = 0;
            while (i4 <= 2) {
                cArr[i3][i4] = (i3 == 4 || i3 == 9 || i4 == 0) ? '#' : 'x';
                i4++;
            }
            i3++;
        }
        int i5 = 2;
        while (i5 <= 11) {
            int i6 = 3;
            while (i6 <= 20) {
                cArr[i5][i6] = (i5 == 2 || i5 == 11 || i6 == 3 || i6 == 20) ? '#' : 'x';
                i6++;
            }
            i5++;
        }
        for (int i7 = 0; i7 < 6; i7++) {
            for (int max2 = Math.max(5, Math.min(19, Math.round(((i7 * 3) / 5.0f) + (((1.0f - f2) * 17.0f) - 3.0f)) + 5)); max2 <= 18; max2++) {
                cArr[9 - i7][max2] = '#';
            }
        }
        String[] strArr = new String[14];
        for (int i8 = 0; i8 < 14; i8++) {
            strArr[i8] = new String(cArr[i8]);
        }
        lw0 lw0Var2 = new lw0(1, strArr);
        lw0VarArr[max] = lw0Var2;
        return lw0Var2;
    }

    public void a(Path path, float f2, float f3, float f4, char c) {
        float f5 = (0.05f * f4) / this.b;
        String[] strArr = (String[]) this.c;
        float length = f3 - (strArr.length * f5);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            int i3 = 0;
            while (i3 < str.length()) {
                if (str.charAt(i3) != c) {
                    i3++;
                } else {
                    int i4 = i3;
                    while (i4 < str.length() && str.charAt(i4) == c) {
                        i4++;
                    }
                    path.addRect((i3 * f5) + f2, (i2 * f5) + length, (i4 * f5) + f2, ((i2 + 1) * f5) + length, Path.Direction.CW);
                    i3 = i4;
                }
            }
        }
    }

    public float b(float f2) {
        return ((((String[]) this.c)[0].length() * 0.05f) * f2) / this.b;
    }

    public j5 c() {
        e5 e5Var = (e5) this.c;
        j5 j5Var = new j5(e5Var.a, this.b);
        View view = e5Var.e;
        h5 h5Var = j5Var.u;
        if (view != null) {
            h5Var.w = view;
        } else {
            CharSequence charSequence = e5Var.d;
            if (charSequence != null) {
                h5Var.d = charSequence;
                TextView textView = h5Var.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                h5Var.c.setTitle(charSequence);
            }
            Drawable drawable = e5Var.c;
            if (drawable != null) {
                h5Var.s = drawable;
                ImageView imageView = h5Var.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    h5Var.t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = e5Var.f;
        if (charSequence2 != null) {
            h5Var.e = charSequence2;
            TextView textView2 = h5Var.v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = e5Var.g;
        if (charSequence3 != null) {
            h5Var.c(-1, charSequence3, e5Var.h);
        }
        CharSequence charSequence4 = e5Var.i;
        if (charSequence4 != null) {
            h5Var.c(-2, charSequence4, e5Var.j);
        }
        String str = e5Var.k;
        if (str != null) {
            h5Var.c(-3, str, e5Var.l);
        }
        if (e5Var.o != null || e5Var.p != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) e5Var.b.inflate(h5Var.A, (ViewGroup) null);
            int i2 = e5Var.s ? h5Var.B : h5Var.C;
            ListAdapter listAdapter = e5Var.p;
            if (listAdapter == null) {
                listAdapter = new g5(e5Var.a, i2, R.id.text1, e5Var.o);
            }
            h5Var.x = listAdapter;
            h5Var.y = e5Var.t;
            if (e5Var.q != null) {
                alertController$RecycleListView.setOnItemClickListener(new d5(e5Var, h5Var));
            }
            if (e5Var.s) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            h5Var.f = alertController$RecycleListView;
        }
        View view2 = e5Var.r;
        if (view2 != null) {
            h5Var.g = view2;
            h5Var.h = false;
        }
        j5Var.setCancelable(e5Var.m);
        if (e5Var.m) {
            j5Var.setCanceledOnTouchOutside(true);
        }
        j5Var.setOnCancelListener(null);
        j5Var.setOnDismissListener(null);
        np0 np0Var = e5Var.n;
        if (np0Var != null) {
            j5Var.setOnKeyListener(np0Var);
        }
        return j5Var;
    }

    public void d(int i2, int i3) {
        int i4 = i3 + i2;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i4) {
            int i5 = i2 * 2;
            if (i4 < i5) {
                i4 = i5;
            }
            this.c = Arrays.copyOf(cArr, i4);
        }
    }

    public boolean e() {
        return this.b < ((ArrayList) this.c).size();
    }

    public void f() {
        ch chVar = ch.c;
        char[] cArr = (char[]) this.c;
        chVar.getClass();
        cArr.getClass();
        synchronized (chVar) {
            int i2 = chVar.b;
            if (cArr.length + i2 < ka.a) {
                chVar.b = i2 + cArr.length;
                chVar.a.addLast(cArr);
            }
        }
    }

    public lw0 g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        e5 e5Var = (e5) this.c;
        e5Var.i = charSequence;
        e5Var.j = onClickListener;
        return this;
    }

    public lw0 h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        e5 e5Var = (e5) this.c;
        e5Var.g = charSequence;
        e5Var.h = onClickListener;
        return this;
    }

    public void i() {
        c().show();
    }

    public void k(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        d(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    public String toString() {
        switch (this.a) {
            case 3:
                return new String((char[]) this.c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public lw0(byte[] bArr) {
        this.a = 5;
        Objects.requireNonNull(bArr);
        this.c = null;
        this.b = 1;
    }

    public lw0(ArrayList arrayList) {
        this.a = 4;
        this.c = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lw0(Context context) {
        this(context, j5.f(context, 0));
        this.a = 1;
    }

    public lw0(Context context, int i2) {
        this.a = 1;
        this.c = new e5(new ContextThemeWrapper(context, j5.f(context, i2)));
        this.b = i2;
    }

    public lw0(int i2, String[] strArr) {
        this.a = 0;
        this.b = i2;
        this.c = strArr;
    }

    public /* synthetic */ lw0(int i2, Serializable serializable) {
        this.a = i2;
        this.b = 0;
        this.c = serializable;
    }
}
