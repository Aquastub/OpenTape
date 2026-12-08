package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.SystemClock;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.util.Calendar;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class rt0 extends iv0 {
    public final /* synthetic */ int L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rt0(Context context, int i) {
        super(context);
        this.L0 = i;
    }

    @Override // defpackage.iv0
    public Typeface D() {
        switch (this.L0) {
            case 0:
                return Typeface.create("sans-serif-medium", 0);
            default:
                return super.D();
        }
    }

    @Override // defpackage.iv0
    public boolean O() {
        switch (this.L0) {
            case 0:
                return false;
            default:
                return super.O();
        }
    }

    @Override // defpackage.iv0
    public boolean W() {
        switch (this.L0) {
            case 1:
                return true;
            default:
                return super.W();
        }
    }

    @Override // defpackage.iv0
    public final void k(Canvas canvas, float f, float f2, float f3, String str, String str2) {
        int i = this.L0;
        lw0 lw0Var = lw0.f;
        switch (i) {
            case 0:
                float f4 = f * 0.9f;
                float f5 = f2 * 0.9f;
                Paint paint = this.s;
                Paint.Align align = Paint.Align.RIGHT;
                paint.setTextAlign(align);
                this.t.setTextAlign(align);
                this.t.setStrokeWidth(1.1f * f3);
                this.s.setAlpha(235);
                float f6 = f3 * 20.0f;
                this.s.setTextSize(f6);
                this.t.setTextSize(f6);
                s(canvas, str, 0, str.length(), f4, f5 - (17.0f * f3));
                float f7 = 13.0f * f3;
                this.s.setTextSize(f7);
                this.t.setTextSize(f7);
                this.s.setAlpha(200);
                s(canvas, str2, 0, str2.length(), f4, f5);
                Paint paint2 = this.s;
                Paint.Align align2 = Paint.Align.LEFT;
                paint2.setTextAlign(align2);
                this.t.setTextAlign(align2);
                M();
                break;
            case 1:
                float f8 = f * 0.9f;
                float q = q(canvas, lw0.n, 0.375f) + (f3 * 20.0f);
                i(canvas, f8 - (c() * 48.0f), q);
                v(canvas, 0.1f * f, q);
                p(canvas);
                Paint paint3 = this.s;
                Paint.Align align3 = Paint.Align.RIGHT;
                paint3.setTextAlign(align3);
                this.t.setTextAlign(align3);
                s(canvas, "16BIT", 0, 5, f8, f2 * 0.9f);
                Paint paint4 = this.s;
                Paint.Align align4 = Paint.Align.LEFT;
                paint4.setTextAlign(align4);
                this.t.setTextAlign(align4);
                M();
                break;
            case 2:
                float f9 = f * 0.1f;
                float f10 = f * 0.9f;
                float f11 = f3 * 20.0f;
                float f12 = (0.1f * f2) + f11;
                float f13 = f2 * 0.9f;
                g(canvas, f9, f12, true);
                float f14 = f12 + f11;
                v(canvas, f9, f14);
                Paint paint5 = this.s;
                Paint.Align align5 = Paint.Align.RIGHT;
                paint5.setTextAlign(align5);
                this.t.setTextAlign(align5);
                String concat = "-".concat(e());
                float w = f10 - w(concat);
                if (V()) {
                    h(canvas, concat, f10, f12);
                }
                s(canvas, "PLAY ", 0, 5, V() ? w : f10, f12);
                Paint paint6 = this.s;
                Paint.Align align6 = Paint.Align.LEFT;
                paint6.setTextAlign(align6);
                this.t.setTextAlign(align6);
                String Y = iv0.Y();
                s(canvas, Y, 0, Y.length(), E("-", 0, 1) + w, f14);
                this.s.setTextAlign(align5);
                this.t.setTextAlign(align5);
                StringBuilder sb = new StringBuilder();
                Calendar calendar = this.W;
                sb.append(iv0.G(calendar.get(11)));
                sb.append(":");
                sb.append(iv0.G(calendar.get(12)));
                String sb2 = sb.toString();
                s(canvas, sb2, 0, sb2.length(), f10, f13 - f11);
                String str3 = iv0.H(calendar.get(5)) + "/" + iv0.H(calendar.get(2) + 1) + "/" + iv0.G(calendar.get(1) % 100);
                s(canvas, str3, 0, str3.length(), f10, f13);
                this.s.setTextAlign(align6);
                this.t.setTextAlign(align6);
                M();
                break;
            case 3:
                float f15 = 0.9f * f2;
                float c = c();
                v(canvas, f * 0.1f, (f3 * 20.0f) + (f2 * 0.1f));
                if (V()) {
                    long elapsedRealtime = (this.X ? SystemClock.elapsedRealtime() - this.Y : 0L) / 1000;
                    String concat2 = "TCR ".concat(iv0.G((int) ((elapsedRealtime / 3600) % 100)) + ":" + iv0.G((int) ((elapsedRealtime / 60) % 60)) + ":" + iv0.G((int) (elapsedRealtime % 60)));
                    float f16 = c * 4.0f;
                    float f17 = f / 2.0f;
                    float E = E(concat2, 0, concat2.length()) / 2.0f;
                    this.u.setColor(-16777216);
                    canvas.drawRect((float) Math.round((f17 - E) - f16), (float) Math.round(f15 - (17.0f * c)), (float) Math.round(E + f17 + f16), (float) Math.round((c * 3.0f) + f15), this.u);
                    Paint paint7 = this.s;
                    Paint.Align align7 = Paint.Align.CENTER;
                    paint7.setTextAlign(align7);
                    this.t.setTextAlign(align7);
                    s(canvas, concat2, 0, concat2.length(), f17, f15);
                    Paint paint8 = this.s;
                    Paint.Align align8 = Paint.Align.LEFT;
                    paint8.setTextAlign(align8);
                    this.t.setTextAlign(align8);
                    M();
                    break;
                }
                break;
            case 4:
                float f18 = f * 0.1f;
                float f19 = f * 0.9f;
                float f20 = f3 * 20.0f;
                float f21 = (f2 * 0.1f) + f20;
                l(canvas, lw0Var, f18, f21);
                float f22 = f21 + f20;
                s(canvas, "TBC", 0, 3, f18, f22);
                v(canvas, f18, (f20 * 2.0f) + f21);
                String concat3 = "-".concat(e());
                float w2 = w(concat3);
                if (V()) {
                    Paint paint9 = this.s;
                    Paint.Align align9 = Paint.Align.RIGHT;
                    paint9.setTextAlign(align9);
                    this.t.setTextAlign(align9);
                    h(canvas, concat3, f19, f22);
                }
                Paint paint10 = this.s;
                Paint.Align align10 = Paint.Align.CENTER;
                paint10.setTextAlign(align10);
                this.t.setTextAlign(align10);
                n(canvas, iv0.Y(), f19 - (w2 / 2.0f), f21);
                Paint paint11 = this.s;
                Paint.Align align11 = Paint.Align.LEFT;
                paint11.setTextAlign(align11);
                this.t.setTextAlign(align11);
                M();
                break;
            case 5:
                float f23 = f * 0.1f;
                float f24 = f * 0.9f;
                float f25 = f3 * 20.0f;
                float f26 = (0.1f * f2) + f25;
                float f27 = f2 * 0.9f;
                String Y2 = iv0.Y();
                s(canvas, Y2, 0, Y2.length(), f23, f26);
                float f28 = f26 + f25;
                v(canvas, f23, f28);
                String B = B();
                s(canvas, B, 0, B.length(), f23, f27 - f25);
                String C = C();
                s(canvas, C, 0, C.length(), f23, f27);
                Paint paint12 = this.s;
                Paint.Align align12 = Paint.Align.RIGHT;
                paint12.setTextAlign(align12);
                this.t.setTextAlign(align12);
                n(canvas, "PLAY", f24, f26);
                if (V()) {
                    h(canvas, e(), f24, f28);
                }
                Paint paint13 = this.s;
                Paint.Align align13 = Paint.Align.LEFT;
                paint13.setTextAlign(align13);
                this.t.setTextAlign(align13);
                M();
                break;
            case 6:
                float f29 = f * 0.1f;
                float f30 = f * 0.9f;
                float f31 = f3 * 20.0f;
                float f32 = (0.1f * f2) + f31;
                float f33 = f2 * 0.9f;
                String str4 = this.X ? "REC" : "STBY";
                float E2 = f30 - E(str4, 0, str4.length());
                Paint.Align textAlign = this.s.getTextAlign();
                Paint paint14 = this.s;
                Paint.Align align14 = Paint.Align.LEFT;
                paint14.setTextAlign(align14);
                this.t.setTextAlign(align14);
                this.s.setColor(this.X ? -50384 : -11737510);
                String str5 = this.X ? "REC" : "STBY";
                s(canvas, str5, 0, str5.length(), E2, f32);
                M();
                this.s.setTextAlign(textAlign);
                this.t.setTextAlign(textAlign);
                String str6 = this.X ? "REC" : "STBY";
                E(str6, 0, str6.length());
                lw0 lw0Var2 = ((SharedPreferences) TapeeApp.v.q).getBoolean("high_resolution", false) ? lw0.i : lw0.j;
                l(canvas, lw0Var2, (E2 - E(" ", 0, 1)) - lw0Var2.b(this.s.getTextSize()), f32);
                if (V()) {
                    Paint paint15 = this.s;
                    Paint.Align align15 = Paint.Align.RIGHT;
                    paint15.setTextAlign(align15);
                    this.t.setTextAlign(align15);
                    h(canvas, e(), f30, f32 + f31);
                    this.s.setTextAlign(align14);
                    this.t.setTextAlign(align14);
                }
                J();
                float F = F(Integer.toString(this.C0));
                float textSize = this.s.getTextSize();
                lw0 lw0Var3 = lw0.h;
                float b = f30 - (lw0Var3.b(textSize) + F);
                float f34 = (f31 * 2.0f) + f32;
                J();
                l(canvas, lw0Var3, j(canvas, Integer.toString(this.C0), b, f34) + b, f34);
                float b2 = lw0.j(a()).b(this.s.getTextSize());
                a();
                float f35 = this.F0;
                int max = f35 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -1 : Math.max(1, Math.min(999, Math.round(f35)));
                if (max >= 0) {
                    b2 = c() + F(Integer.toString(max)) + b2;
                }
                o(canvas, f30 - b2, f33, false);
                v(canvas, f29, f32);
                M();
                break;
            case 7:
                float f36 = f * 0.9f;
                float f37 = 0.9f * f2;
                float f38 = f3 * 20.0f;
                v(canvas, f * 0.1f, (f2 * 0.1f) + f38);
                Paint paint16 = this.s;
                Paint.Align align16 = Paint.Align.RIGHT;
                paint16.setTextAlign(align16);
                this.t.setTextAlign(align16);
                String B2 = B();
                s(canvas, B2, 0, B2.length(), f36, f37 - f38);
                String C2 = C();
                s(canvas, C2, 0, C2.length(), f36, f37);
                Paint paint17 = this.s;
                Paint.Align align17 = Paint.Align.LEFT;
                paint17.setTextAlign(align17);
                this.t.setTextAlign(align17);
                M();
                break;
            case 8:
                float q2 = q(canvas, lw0.l, 0.395f) + (f3 * 20.0f);
                i(canvas, (0.9f * f) - (c() * 48.0f), q2);
                v(canvas, f * 0.1f, q2);
                M();
                break;
            case 9:
                float f39 = f * 0.1f;
                float f40 = f * 0.9f;
                float f41 = f3 * 20.0f;
                float f42 = (0.1f * f2) + f41;
                float f43 = f2 * 0.9f;
                g(canvas, (c() * 4.0f) + l(canvas, lw0Var, f39, f42) + f39, f42, false);
                float f44 = f42 + f41;
                this.s.setColor(-11737510);
                s(canvas, "TBC", 0, 3, f39, f44);
                M();
                v(canvas, f39, (2.0f * f41) + f42);
                Paint paint18 = this.s;
                Paint.Align align18 = Paint.Align.RIGHT;
                paint18.setTextAlign(align18);
                this.t.setTextAlign(align18);
                String Y3 = iv0.Y();
                s(canvas, Y3, 0, Y3.length(), f40, f42);
                if (V()) {
                    h(canvas, e(), f40, f44);
                }
                String B3 = B();
                s(canvas, B3, 0, B3.length(), f40, f43 - f41);
                String C3 = C();
                s(canvas, C3, 0, C3.length(), f40, f43);
                Paint paint19 = this.s;
                Paint.Align align19 = Paint.Align.LEFT;
                paint19.setTextAlign(align19);
                this.t.setTextAlign(align19);
                M();
                break;
            default:
                float q3 = q(canvas, lw0.m, 0.375f) + (f3 * 20.0f);
                i(canvas, (0.9f * f) - (c() * 48.0f), q3);
                v(canvas, f * 0.1f, q3);
                M();
                break;
        }
    }

    @Override // defpackage.iv0
    public final void t(Canvas canvas, float f) {
        switch (this.L0) {
            case 0:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
            case 1:
                u(canvas, f, (this.c * 0.9f) - a0(), (this.d * 0.9f) - (40.0f * f));
                break;
            case 2:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
            case 3:
                u(canvas, f, (this.c * 0.9f) - a0(), (20.0f * f) + (this.d * 0.1f));
                break;
            case 4:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
            case 5:
                u(canvas, f, (this.c * 0.9f) - a0(), this.d * 0.9f);
                break;
            case 6:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
            case 7:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
            case 8:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
            case 9:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
            default:
                u(canvas, f, this.c * 0.1f, this.d * 0.9f);
                break;
        }
    }
}
