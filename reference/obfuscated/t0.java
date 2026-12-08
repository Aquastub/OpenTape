package defpackage;

import android.util.Log;
import android.util.SizeF;
import android.view.View;
import com.google.android.datatransport.Transformer;
import com.google.android.gms.internal.ads.zzbtp;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.firebase.abt.component.AbtComponent;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import com.google.firebase.components.Lazy;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.google.firebase.sessions.EventGDTLogger;
import com.google.firebase.sessions.SessionEvent;
import com.google.firebase.sessions.SessionEvents;
import com.owner.tapee.MainActivity;
import com.superwall.sdk.debug.DebugViewActivity;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class t0 implements ComponentFactory, ConsentInformation.OnConsentInfoUpdateFailureListener, ConsentInformation.OnConsentInfoUpdateSuccessListener, ComponentRegistrarProcessor, Transformer, bu0, d20, h20 {
    public final /* synthetic */ int p;

    public /* synthetic */ t0(EventGDTLogger eventGDTLogger) {
        this.p = 21;
    }

    public static /* synthetic */ void f() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void g(long j, String str) {
        throw new IllegalArgumentException((str + j).toString());
    }

    public static /* synthetic */ void h(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void i(Object obj, Object obj2, Object obj3, Object obj4) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        sb.append(obj4);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void k(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void l(String str, float f, Object obj, float f2) {
        throw new IllegalStateException(str + f + obj + f2 + ((Object) ")"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(String str, int i, int i2) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    public static /* synthetic */ void n(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void o(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void p(String str) {
        throw new h71(str);
    }

    public static /* synthetic */ void r(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void s(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override // defpackage.d20
    public c30 a(MainActivity mainActivity, String str) {
        switch (this.p) {
            case 27:
                c30 c30Var = new c30(mainActivity, str);
                c30Var.G(0.003f, 0.0018f, 1.0f, 1.0f);
                c30Var.R();
                c30Var.W(xm0.k);
                c30Var.U();
                c30Var.S("boostLevel", 2.0f);
                c30Var.L("v2random", "$E$O0WMRVQFfDp48diC3n0s+3f96IWLLeY1jwagU7nIX3PuxVhIIAMoXezp1DHHpoCt5fNLxCki9TNUqOKaGwUSKwoR/8iDbmqUzWGAX7zObHBT62g0NT/gfZ9RXmlsF3xl7zhGs7tqWp2R35G9ilC2Drz7Qle9XhADhsKpdBj+YEK69JZDu6dAfxU29Ahu2qWLbZZKOqa1onBgYSL1il8qV6pzmdHscXTkLBQ5HuDVwh4kB2QLT2VUnZ1RvYCR56/MmLLEqOWuHe/K+SlMGgwQIVS+tZ1cH5f2CqpjLgTuQ5Zb5myOkKlDK/ZLgf5pgZpDoUBP1+UMlMlY2lXUgMqMY+ULokhoiOiRQ6OpIYd0SLRHj/UrE/blpyodT6PpXyz6NTo9TiwWVAXR28vvJRZKKQdHF2hhOAkr4k0eSHaG4BB2t42nCiQGHlSEyL1EoOT4EoP8bQvpqTD+83S+7+iDJAavybEnWbaAcdeOPeWz5ofm1op27b/GGsuCAXMNuRzAf9PbYufsVg58oh4DQfa1bx3qNmiYSAOinx+D9VC2VBb4BDbG5iRt+NRBiq5tkR4Rpl2+3pE67RDKaKIHcprxmA9Q+KB8S7CkvpF0g4IjiM0=");
                c30Var.i0.a("$E$7ov/ppoyhLN1dmjYZ1fDc4EMo0BWEcwEEs+MtZB8Y97X4tNV1Lb0cBu3xAwrqSMi3XWiBQzDNgrA/WdhXQr4bkSQo+LhCw0kW+gykPSbIKGJr6kJzkr1ZiOXqxCf+HPhI5b/0ZHhnMh0kD603VFkh2f9G3aySdaKxl+zillPOzuHd9Af1bX4lTQFDZku02OECYAQRnY88WlE4m0zDM3hAZLRelXU3Nv+JVIhTdHWm3HyVTwLD8eXSZMx2XRrexScCzI7e26k2DfOCXphYNERNTMItb9ZvwOOSUCKrUHYVDkdawA7oWDTZLi4msDPaI5T2JC3vo0Xrr7hrQzkw3WKKQZ3hyHTJcEePGxu7Ho9JMq5gqtV5iFrRqMXyI6qt0jQk7eP9jouqX2YG6tGwjPajbd56wdSHVadCTMnRMZ0E1ZUbhJvQiB80NtCLfrp1tlw2qOQi7Kq3xsVe7WwnYImlyleo6ZAV2jl8oHaPbLvFrT5C9V/UYCOvfmZjbFBwn9kViZ4ppE5O0WUDiwW5WGxs/9qiwikmbl7AFCI9hroTPJME4HiBopi5tJ33Pj9qaJ81TTNjG32U6b9yblJ49jO3i4WQWVaTys55/RU8xgcxhDtz4X6Y/1olGk3Oh/WejxvxvKhvpKxrH78Db2hF2q6PgAOKOlkL9r0bOTbaAMBrJXt9FevwRe1avxFLZ49NIcL9EXvYBEg3V+ZtPycDnuwFYDQu9vjpW1nTZvNHiMbsbT7Pf+vOCdAq9nMY0Oq8PzE1En4ibOviNCFS933MFtWqsOqc75euSNzdGAzAmQv10c=");
                c30Var.I(2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.1f, 0.6f);
                c30Var.H();
                c30Var.V();
                return c30Var;
            default:
                c30 c30Var2 = new c30(mainActivity, str);
                c30Var2.G(0.003f, 0.0018f, 1.0f, 1.0f);
                c30Var2.X("size", 0.45f, 1.4f, 0.87f);
                c30Var2.D0.g(new k20("motion", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true));
                c30Var2.X("motion_strength", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 1.3f);
                c30Var2.K();
                c30Var2.R();
                c30Var2.W(xm0.b);
                c30Var2.U();
                c30Var2.N();
                c30Var2.J();
                c30Var2.i0.a("$E$cfkko9uq/p2Ah0mHOF7RKp2voGUgKGoemKKdXzKYgEDdownv36m9xLRZggg6CzgL2a/DFkAUTfsAFnI2tl9cMRPIEcp5H5iIu/OM18WZf1VmELDXZGDOIZOesrfSW17k6mwf+qdwD/Mm4DPKGnl44zdiAcokNCr5Nzp7GmoJuMRjpOPeNH6rHnyajIZLgGl9fAfeEdOYbCQN2wPLk6j0ivz3iZJ8mqd8zqn+SxEocmXcll/OAfD/eqwiys1Ho0sichgK1mQRhOAuabmDfJlqVu+o97ROBlUEod4UIT181lCejreddc8CW7lXsYghoDASJvAT6uiCp5/iMTkijgYAkb5B3kYvUA6+8pViA3QnKpHeQg+C86FSuv+kCABs6d/sfIgQNy3eLKimwree/ncgWl04MiOpTr/0zj4Dy9vKnD7pLwCbFTjBYDbxobHpmObzq4QFFdCMrRIwPT6NKbhcj9js0i/LSwgbylPVdMJXzheRLN1pXVPKEiIPuwid4hHgjyx1Tx0zJjrtO87thLcS1568XE2dYdryhOJ/2A//yuv0kPJxcs3AhRyNHfHjfoGkGCQgDLQZXYQAYgByWNVXBy3KWGLm2tBPVgAvNe00fVFlsb+6B+HrGvhgqUOjhjMKfltM0gCIMioQcR5PbhkS4+/cs6rE+v6SfM9wlTFij0kszpuCFWIs1WljIgaKTIJmXQxeIv0EeigJOqlDk0VyTA7AkQvIwBUkiLd5sC34c72vJYm/1hq4naIN7YTjhrrJtD260kQfNE1iyGNZOGNga0mmRSVKIZkTIh80Ne3jnKiM6yyiRUvC87WIX83zQM3NBhUAtXA9w/iXgKR/JZuoZokDNjzYdsHAxnCtJLdOQQ4y0de+4FI+P/66eVUG/cz3iJGZB8F45vhe+t8CXXByMxmJf/DCaeDU46tbfuxCBWAUHpzAfws38MgVd64m2zVAIbdaRXaoXufVTVsw+ev75fbZtRJ8c8wavmiglVuRUcuRK1f6rS4yH0ILTQ88KS+oFHmD+m+bMu1iNc3uoWPjfKXOY7Nwjs1PwIdRNHgxlxMNiWbUkacsuvpGyKEvtQ637P4k85LrUVOTCxOyM2BJxPRx6vhb+yO8MDPgmlEIQ8PdPwnoLHMa5q9zTbKsZsk3GnsHbFMW61ztMozqZfBiov0BB8OdZGYHpzvdldvreYEkcrX92mDLQamZpvD8a0Ca+esL+yl3P5Q4kzL3wxECsYdYpHDi9anvVAaLiVrJlyRhd1hYzMXAOnuQwLB8GeRvckbztqhXOIrhjnJYil6oXrFHpxhSqb/dZ60N5AgXRdWEBhg4VVDYjyr8u9JJ7QMsN7bbqaRm4xK7gENy0NTfDT889ER5aykr3Rsw6bQMdTq/iuQavVW6DcmYQCDR0l97E2Ed8H4Bkl4BXeC3zq7DWXkzEip6ybQoHV/82hRzoNZSLxxdt1He5ioZNIWQlLKNpFlUadB68jGQk1PRlMXmVMhnMSXIJMrzW4fb/q1pnGXMRUH7nMMv8+Ad5rnWiyYkwwrvZMDWheDHFaikOv7ECpftmn4bbh5CY905cbGPpfFJODqj4/P4moqnDcgiOFBB25T/8QRDr90hnNWidix6Xh5zldL0hU87FmgW5e0WZrItASrOuwxAflYJDxI0maUD6UprpdyXdBWpbfIDPKgeSahnseU/hF/CK42guH6OnWsl+GA+kPPBnUao6gxtAXxFGTNv+DholzoiGk4dLRaPvveQWLImJav4cjc2rWHfLUSXYDEmri6oZRXooIzTc6+pr57gPMZXLnesutMXL4WHOYIqp72yEHYPfoe17bZ8RN6hL4DRp7DSTK85qsd5UgfbN3A9/PRHOZgq0SkI9hcl4ENlgkFa8qFWlFfthZDESqa18cK7ZRFRTOftmxid1lu78ThJkl1mwHkeT3ztfsd5YW6Zd4k26tBD6VLbIlvYGl03HKQ/8WFI71jtNu1Ynm1gZK3dLatigvj7CxYH9pUR0IHaIXSfu5LG8460HusQBJb8q3/CuDVYKzgSWmdEJEGlTXP7oxedj+U4On7BDOVRhoRMHgJoyn+DAb0rQwnGAZ6bGQ5NTHX9SiwZPlQDJl/3Ari1YvuiNgsvFYqQC5oPiTF9JVIdaJnn7zuF0hQi0JnrRWTChlQHbwTD6mDJLeWdoPQT4EDuaFDpWLUGwtn7bLUGXnWPLdgXDmo0Rrl2OR7dg0fmxHNkyV9b6hEVwLd3DLAZE2D9Zjbc9+6dLAlbIOJEumLu8Wxe+CxfNN0E/4K2g2oLmg20C8SCK7TRe7guJkjwHxV7wEZ4++R13cGIOWqO0ipJPicU2ZJs7gVEpL/EW+t/ambXSpzXkgKWsXHh3czPybVI6zEUGfGu1QvodcMWGcxGavCrwihcpOIM5BKL5/2TfiyIhxv6Y2ZwI37SSDvFe5G+oZxEG31j8DAqkD+/5AW7ws3B8WeGn8N/K6s5UsU4PsRVaBTUPoiHuMPPCowP6Hk0AD4B8eCCSa3N2U20/Q/n2ygJF9HAcpxqEQ6ZIpuG6rioNcmQPsEfmlUG09Whby65olVZ5nbwNou7CwT96t2ADThzmZDgWo000XWXV8TMB3LqDi3dgBe2A9zcGbXIuN2e33DgsJ7rGf4QCS8efFEYHF5foBglJjQI1TbLVYvyzvS00ZNLoBaVONDwvsG+Ck9DA0y+sqE+bS72RXlMLokGBVkR/E4h7FPlduJj14fscB4XDv3VT0wvksO2VANHqHezaCCV8dC4Op0RMLaKyxb/AzD5yjJ+LjcdfPkt8wTH0C53VimykmdtlsHarVrYlmDTAO0vHbzm4RDHWWWlxlY00LJ8fWY/TuMnsTyWadPShHEWCX8mpoFmcJhlJjcwwK3sWhE7oNoXlhugRHQBi2tJaAbHyKnc9O22Z8BF/UGoCYTJjIFusEbCgBBfqB9vh07HG4P8qnLO0koGfHjmzTZFA6SJeWYsvP8hrvVA3v2bE/3Yotpnt9RgLiEF4ofQTt+8mISVLW/ySIIPd7KewpKfX2DVW3Cn5vN+DX/lfl2L/r/ctVEWEdAl3Yv8Ho5cgvCOpVlP8j2md9mBzWqUoO5XuyUDR/VukcUBJi190vh4wf+OmDwuFJI8fJ+grsBQ5jLIKNwV0o3H5pX6nnQBqRHotu6nh7Lj4CZECewcbFulzWLh3tP0BWTbGCQ28z1yKa99W9G+QrokEQdcJ8vdkMZyLDDBmKvUXQXAdz51igA+cvljv9WUroZO8j+uyH6NFpQgR/oFjHkfTfbHqy/uDR44v3lecevyRDU2siR5hmjZAodYjuDBfuSI56oBP1O+EDcjFBiBCeDoqB8/nCNqf2by4Fz6rjFF6pNkcsoHUpn1w52p7VHzJeDwT/JAjgnHZKPxQYYHewopQhvyszgOd82BcuwOoYlekI2GkoKP0F9widdY+NkIWJy0h+2HVeRLksUF6zCDspeN5kIZsseLu4J6s4xVA+YYXeX0NslwoiR+mWTIj7lCCiyrhUYX9d75OO0hawgzc+qOsRUYoRUpSPkwC7iJ8E2R4ZqvNIUPaogPDHElBRQUvGRKltRXTDQYxRSpUKrDpsh2JVkslMsN/Nx8zu85dBEJSt6uXoBVm/6y3tDZScOKWKbXkm6pKVsFkAdxjS6cnqTECvbq//+ewohWIcfRIjEGw2LRRNpCVWU6MQGm5K7ym3Te9A14Q73gFgpV+CQooGGom8TyYCFRuaDzyGtC1rqIrf/aVNxNQ7zn66T2YbxDYjDOtxmtBDHgF8jtVtGliW9CAcuK36GRqZ+gw2oyYWIkoSWhZ1P8MdMDKkGSNOUUG7zQvSVH");
                c30Var2.I(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 0.1f);
                c30Var2.H();
                c30Var2.V();
                return c30Var2;
        }
    }

    @Override // com.google.android.datatransport.Transformer
    public Object apply(Object obj) {
        switch (this.p) {
            case 14:
                DataTransportCrashlyticsReportSender.c.getClass();
                return CrashlyticsReportJsonTransform.a.b((CrashlyticsReport) obj).getBytes(Charset.forName("UTF-8"));
            default:
                SessionEvent sessionEvent = (SessionEvent) obj;
                String b = SessionEvents.b.b(sessionEvent);
                b.getClass();
                sessionEvent.getClass();
                Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
                byte[] bytes = b.getBytes(gh.a);
                bytes.getClass();
                return bytes;
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List b(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object c(ComponentContainer componentContainer) {
        AbtComponent lambda$getComponents$0;
        switch (this.p) {
            case 0:
                lambda$getComponents$0 = AbtRegistrar.lambda$getComponents$0(componentContainer);
                return lambda$getComponents$0;
            case 22:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 23:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 24:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                Lazy lazy = ExecutorsRegistrar.a;
                return UiExecutor.p;
        }
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
    public void d() {
        zzbtp zzbtpVar = z4.a;
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
    public void e(FormError formError) {
        switch (this.p) {
            case 1:
                Log.w("AdsManager", "Consent refresh failed: " + formError.a);
                break;
            default:
                Log.w("AdsManager", "Consent refresh failed: " + formError.a);
                break;
        }
    }

    @Override // defpackage.bu0
    public hq1 q(View view, hq1 hq1Var) {
        hq1 onCreate$lambda$1;
        onCreate$lambda$1 = DebugViewActivity.onCreate$lambda$1(view, hq1Var);
        return onCreate$lambda$1;
    }

    public /* synthetic */ t0(int i) {
        this.p = i;
    }

    @Override // defpackage.h20
    /* renamed from: a */
    public fl1 mo0a(MainActivity mainActivity, String str) {
        fl1 fl1Var = new fl1(str);
        fl1Var.Y();
        fl1Var.d0("vertical_resolution", 1.0f, 0.85f);
        fl1Var.Z();
        fl1Var.U();
        fl1Var.a0(0.002f);
        fl1Var.K();
        fl1Var.S();
        fl1Var.N();
        fl1Var.C(0.12f, 0.1f);
        fl1Var.I(new SizeF(0.9f, 0.93f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        fl1Var.Q(new SizeF(1.0f, 3.0f));
        fl1Var.b0();
        return fl1Var;
    }
}
