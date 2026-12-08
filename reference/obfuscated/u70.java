package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.core.widget.NestedScrollView;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.protobuf.DescriptorProtos;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class u70 implements qv, qy0, ry0, dp, uf, OnCompleteListener, hi1, yo1 {
    public final /* synthetic */ int p;
    public Object q;

    public u70(int i) {
        this.p = i;
        switch (i) {
            case 1:
                this.q = new ArrayList(20);
                break;
            case 15:
                this.q = new LinkedHashSet();
                break;
            default:
                this.q = null;
                break;
        }
    }

    @Override // defpackage.ry0
    public void a() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.qv
    public boolean b(float f) {
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return false;
        }
        g();
        ((NestedScrollView) this.q).j((int) f);
        return true;
    }

    @Override // defpackage.ry0
    public void c(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.q).setResultCode(i);
    }

    @Override // defpackage.yo1
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) xc.n(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.q).createWebView(webView));
    }

    @Override // defpackage.dp
    public Object d(cp cpVar) {
        return ((o80) this.q).invoke(cpVar);
    }

    @Override // defpackage.yo1
    public String[] e() {
        return ((WebViewProviderFactoryBoundaryInterface) this.q).getSupportedFeatures();
    }

    @Override // defpackage.qv
    public float f() {
        return -((NestedScrollView) this.q).getVerticalScrollFactorCompat();
    }

    @Override // defpackage.qv
    public void g() {
        ((NestedScrollView) this.q).s.abortAnimation();
    }

    @Override // defpackage.yo1
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) xc.n(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.q).getProfileStore());
    }

    @Override // defpackage.yo1
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) xc.n(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.q).getStatics());
    }

    @Override // defpackage.yo1
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) xc.n(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.q).getWebkitToCompatConverter());
    }

    public void h(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = (ArrayList) this.q;
        arrayList.add(str);
        arrayList.add(nb1.R0(str2).toString());
    }

    public hb0 i() {
        return new hb0((String[]) ((ArrayList) this.q).toArray(new String[0]));
    }

    public FileChannel j() {
        switch (this.p) {
            case 23:
                return new FileInputStream((File) this.q).getChannel();
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.q;
                if (parcelFileDescriptor.getStatSize() != -1) {
                    return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
                }
                parcelFileDescriptor.close();
                te0.w(parcelFileDescriptor, "Not a file: ");
                return null;
        }
    }

    public void k() {
        View view = (View) this.q;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void l() {
        ((o01) this.q).E();
    }

    public void m(String str) {
        ArrayList arrayList = (ArrayList) this.q;
        int i = 0;
        while (i < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    @Override // defpackage.uf
    public void onCancel() {
        ((ja1) this.q).a();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        tf tfVar = (tf) this.q;
        Exception k = task.k();
        if (k != null) {
            tfVar.resumeWith(new l31(k));
        } else if (task.m()) {
            tfVar.c(null);
        } else {
            tfVar.resumeWith(task.l());
        }
    }

    public /* synthetic */ u70(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    public u70(uj0 uj0Var) {
        this.p = 25;
        this.q = new WeakReference(uj0Var);
    }

    public u70(View view) {
        this.p = 17;
        if (Build.VERSION.SDK_INT >= 30) {
            aa1 aa1Var = new aa1(view, 16);
            aa1Var.r = view;
            this.q = aa1Var;
            return;
        }
        this.q = new u70(view, 16);
    }

    public u70(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.p = 2;
        if (Build.VERSION.SDK_INT >= 25) {
            this.q = new ge0(uri, clipDescription, uri2);
        } else {
            this.q = new t9(uri, clipDescription, uri2);
        }
    }

    public u70(bl1 bl1Var) {
        this.p = 19;
        this.q = new ThreadPoolExecutor(0, DescriptorProtos.Edition.EDITION_MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), bl1Var);
    }

    public /* synthetic */ u70(int i, boolean z) {
        this.p = i;
    }
}
