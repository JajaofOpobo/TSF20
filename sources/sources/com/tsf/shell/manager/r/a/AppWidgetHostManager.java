package com.tsf.shell.manager.r.a;

import android.annotation.SuppressLint;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import com.tsf.shell.f.i.c.AppPreviewLabel;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import com.censivn.C3DEngine.api.element.info.LauncherAppWidgetInfo;

import com.tsf.shell.Home;
import com.tsf.shell.ShellProvider;
import com.tsf.shell.e.TSFAppWidgetHostView;
import com.tsf.shell.e.CellLayout;
import com.tsf.shell.f.e.WidgetFreeResizeController;
import com.tsf.shell.f.f.WorkspacePage;
import com.tsf.shell.f.i.c.AppPreviewLabel;
import com.tsf.shell.manager.bind.ShellModel;

/* JADX INFO: loaded from: C:\Users\Jaja\AndroidStudioProjects\TSF20\resources-Prime\classes.dex */
public class AppWidgetHostManager implements com.censivn.C3DEngine.b.c.ActivityResultBridge.InterfaceC0025a {
    static final Uri a = Uri.parse("content://" + ShellProvider.a + "/appWidgetReset");
    private int b;
    private int c;
    private int d;
    private AppWidgetManager f;
    private final ContentObserver g;
    private int h;
    private int i;
    private com.tsf.shell.e.WidgetContainer j;
    private Context k = com.censivn.C3DEngine.C3DEngine.d();
    private WidgetFreeResizeController.b l = new WidgetFreeResizeController.b() { // from class: com.tsf.shell.manager.r.a.AppWidgetHostManager.1
        @Override // com.tsf.shell.f.e.WidgetFreeResizeController.b
        public void a() {
            com.tsf.shell.manager.app.WidgetManager.AppWidgetHostManager.templeteShow();
        }
    };
    private com.tsf.shell.e.TSFAppWidgetHost e = new com.tsf.shell.e.TSFAppWidgetHost(this.k, 1024);

    /* JADX INFO: renamed from: com.tsf.shell.manager.r.a.AppWidgetHostManager$a, reason: collision with other inner class name */
    class C0143a extends ContentObserver {
        public C0143a(Handler handler) {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            try {
                AppWidgetHostManager.this.e.startListening();
            } catch (Exception e) {
            }
        }
    }

    public static float[] a(com.tsf.shell.f.i.PageItem bVar, float f, float f2) { return null; }

    public AppWidgetHostManager() {
        try {
            this.f = AppWidgetManager.getInstance(this.k);
            this.e.startListening();
        } catch (Exception e) {
        }
        this.g = new C0143a();
        this.k.getContentResolver().registerContentObserver(a, true, this.g);
    }

    public int a() {
        return this.e.allocateAppWidgetId();
    }

    public void a(int i) {
        this.e.deleteAppWidgetId(i);
    }

    @SuppressLint({"NewApi"})
    public void a(com.tsf.shell.e.WidgetContainer bVar) {
        this.j = bVar;
        if (Build.VERSION.SDK_INT >= 16 && bVar != null && bVar.b != null && bVar.WidgetInstanceTracker.K() != null) {
            LauncherAppWidgetInfo launcherAppWidgetInfo = (LauncherAppWidgetInfo) bVar.WidgetInstanceTracker.K();
            if (launcherAppWidgetInfo.providerName != null) {
                try {
                    int iAllocateAppWidgetId = this.e.allocateAppWidgetId();
                    if (!this.AppPreviewLabel.bindAppWidgetIdIfAllowed(iAllocateAppWidgetId, launcherAppWidgetInfo.providerName)) {
                        Intent intent = new Intent("android.appwidget.action.APPWIDGET_BIND");
                        intent.putExtra("appWidgetId", iAllocateAppWidgetId);
                        intent.putExtra("appWidgetProvider", launcherAppWidgetInfo.providerName);
                        this.c = Home.b().a(intent, (com.censivn.C3DEngine.b.c.ActivityResultBridge.InterfaceC0025a) this);
                    } else {
                        a(iAllocateAppWidgetId, 0, 0);
                    }
                    return;
                } catch (Exception e) {
                    C0143a();
                    return;
                }
            }
            C0143a();
            return;
        }
        C0143a();
    }

    @SuppressLint({"NewApi"})
    public void a(final AppWidgetManager appWidgetManager, final AppPreviewLabel fVar, final int i, final int i2) {
        com.censivn.C3DEngine.C3DEngine.a().a(new Runnable() { // from class: com.tsf.shell.manager.r.a.AppWidgetHostManager.2
            @Override // java.lang.Runnable
            public void run() {
                int iA = com.tsf.shell.manager.app.WidgetLayoutManager.AppWidgetHostManager.a();
                try {
                    if (!appWidgetManager.bindAppWidgetIdIfAllowed(iA, fVar.c())) {
                        Intent intent = new Intent("android.appwidget.action.APPWIDGET_BIND");
                        intent.putExtra("appWidgetId", iA);
                        intent.putExtra("appWidgetProvider", fVar.c());
                        AppWidgetHostManager.this.h = i;
                        AppWidgetHostManager.this.i = i2;
                        AppWidgetHostManager.this.d = Home.b().a(intent, (com.censivn.C3DEngine.b.c.ActivityResultBridge.InterfaceC0025a) AppWidgetHostManager.this);
                        return;
                    }
                } catch (Exception e) {
                }
                AppWidgetHostManager.this.a(iA, i, i2);
            }
        });
    }

    public void b() {
        int iAllocateAppWidgetId = this.e.allocateAppWidgetId();
        Intent intent = new Intent("android.appwidget.action.APPWIDGET_PICK");
        intent.putExtra("appWidgetId", iAllocateAppWidgetId);
        this.c = Home.b().a(intent, (com.censivn.C3DEngine.b.c.ActivityResultBridge.InterfaceC0025a) this);
    }

    private void a(Intent intent) {
        a(intent.getIntExtra("appWidgetId", -1), (com.censivn.C3DEngine.b.b.ScreenConstants.v + com.censivn.C3DEngine.b.b.ScreenConstants.x) / 2, com.censivn.C3DEngine.b.b.ScreenConstants.w);
    }

    public void a(int i, int i2, int i3) {
        this.h = i2;
        this.i = i3;
        AppWidgetProviderInfo appWidgetInfo = this.AppPreviewLabel.getAppWidgetInfo(i);
        if (appWidgetInfo != null && appWidgetInfo.configure != null) {
            Intent intent = new Intent("android.appwidget.action.APPWIDGET_CONFIGURE");
            intent.setComponent(appWidgetInfo.configure);
            intent.putExtra("appWidgetId", i);
            this.b = Home.b().a(intent, (com.censivn.C3DEngine.b.c.ActivityResultBridge.InterfaceC0025a) this);
            return;
        }
        b(i, i2, i3);
    }

    @SuppressLint({"NewApi"})
    public void b(int i, int i2, int i3) {
        AppWidgetProviderInfo appWidgetInfo = this.AppPreviewLabel.getAppWidgetInfo(i);
        if (appWidgetInfo != null) {
            if (this.j != null) {
                ((LauncherAppWidgetInfo) this.j.WidgetInstanceTracker.K()).appWidgetId = i;
                ContentValues contentValues = new ContentValues();
                contentValues.put("appWidgetId", Integer.valueOf(i));
                this.j.WidgetInstanceTracker.a(contentValues);
                c cVar = (TSFAppWidgetHostView) this.e.createView(this.k, i, appWidgetInfo);
                cVar.setAppWidget(i, appWidgetInfo);
                this.j.a(cVar);
                Home.b().l().a(this.j);
                this.j = null;
                return;
            }
            final g gVarN = com.tsf.shell.manager.app.StateHub.n();
            d dVarS = gVarN.s();
            if (dVarS == null) {
                this.e.deleteAppWidgetId(i);
                return;
            }
            int[] iArrA = com.tsf.shell.manager.app.StateHub.CellLayout.a(appWidgetInfo.minWidth, appWidgetInfo.minHeight);
            LauncherAppWidgetInfo launcherAppWidgetInfo = new LauncherAppWidgetInfo(i, appWidgetInfo.provider);
            launcherAppWidgetInfo.width = iArrA[0];
            launcherAppWidgetInfo.height = iArrA[1];
            launcherAppWidgetInfo.screen = gVarN.t();
            launcherAppWidgetInfo.providerName = appWidgetInfo.provider;
            int[] iArr = {i2 - (launcherAppWidgetInfo.width / 2), i3 - (launcherAppWidgetInfo.height / 2), iArrA[0], iArrA[1]};
            com.tsf.shell.manager.r.BoundsHelper.c(iArr);
            int i4 = iArr[0];
            launcherAppWidgetInfo.cellXH = i4;
            launcherAppWidgetInfo.cellX = i4;
            int i5 = iArr[1];
            launcherAppWidgetInfo.cellYH = i5;
            launcherAppWidgetInfo.cellY = i5;
            int i6 = iArr[2];
            launcherAppWidgetInfo.widthH = i6;
            launcherAppWidgetInfo.width = i6;
            int i7 = iArr[3];
            launcherAppWidgetInfo.heightH = i7;
            launcherAppWidgetInfo.height = i7;
            launcherAppWidgetInfo.container = -1;
            final com.tsf.shell.f.i.b.b.ItemShell aVar = new com.tsf.shell.f.i.b.WidgetInstanceTracker.ItemShell(launcherAppWidgetInfo, appWidgetInfo.provider.getPackageName());
            aVar.g = new com.tsf.shell.e.WidgetContainer(this.k, (TSFAppWidgetHostView) this.e.createView(this.k, i, appWidgetInfo), aVar);
            aVar.g.AppWidgetHostManager.setAppWidget(i, appWidgetInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                float f = com.censivn.C3DEngine.C3DEngine.d().getResources().getDisplayMetrics().density;
                int i8 = (int) (launcherAppWidgetInfo.width / f);
                int i9 = (int) (launcherAppWidgetInfo.height / f);
                aVar.g.AppWidgetHostManager.updateAppWidgetSize(null, i8, i9, i8, i9);
            }
            Home.b().l().a(aVar.g, dVarS, launcherAppWidgetInfo.cellX, launcherAppWidgetInfo.cellY, launcherAppWidgetInfo.width, launcherAppWidgetInfo.height, Home.b().k());
            aVar.ad();
            com.censivn.C3DEngine.C3DEngine.a().c(new Runnable() { // from class: com.tsf.shell.manager.r.a.AppWidgetHostManager.3
                @Override // java.lang.Runnable
                public void run() {
                    gVarN.a(aVar);
                    aVar.q();
                    WidgetFreeResizeController.a(aVar, AppWidgetHostManager.this.l);
                }
            });
        }
    }

    public void a(LauncherAppWidgetInfo launcherAppWidgetInfo) {
        final g gVarD = com.tsf.shell.manager.app.StateHub.d(launcherAppWidgetInfo.screen);
        if (gVarD == null || gVarD.s() == null) {
            this.e.deleteAppWidgetId(launcherAppWidgetInfo.appWidgetId);
            ShellModel.AppWidgetHostManager.b(launcherAppWidgetInfo);
            return;
        }
        com.tsf.shell.e.Workspace3D fVarL = Home.b().l();
        int i = launcherAppWidgetInfo.appWidgetId;
        AppWidgetProviderInfo appWidgetInfo = this.AppPreviewLabel.getAppWidgetInfo(i);
        String packageName = "";
        if (launcherAppWidgetInfo.providerName != null) {
            packageName = launcherAppWidgetInfo.providerName.getPackageName();
            launcherAppWidgetInfo.packagename = packageName;
        }
        final com.tsf.shell.f.i.b.b.ItemShell aVar = new com.tsf.shell.f.i.b.WidgetInstanceTracker.ItemShell(launcherAppWidgetInfo, packageName);
        aVar.g = new com.tsf.shell.e.WidgetContainer(this.k, (TSFAppWidgetHostView) this.e.createView(this.k, i, appWidgetInfo), aVar);
        aVar.g.AppWidgetHostManager.setAppWidget(i, appWidgetInfo);
        com.censivn.C3DEngine.C3DEngine.a().c(new Runnable() { // from class: com.tsf.shell.manager.r.a.AppWidgetHostManager.4
            @Override // java.lang.Runnable
            public void run() {
                gVarD.a(aVar);
            }
        });
        if (com.censivn.C3DEngine.b.b.ScreenConstants.O) {
            int[] iArr = {launcherAppWidgetInfo.cellX, launcherAppWidgetInfo.cellY, launcherAppWidgetInfo.width, launcherAppWidgetInfo.height};
            if (com.tsf.shell.manager.r.BoundsHelper.c(iArr)) {
                launcherAppWidgetInfo.cellX = iArr[0];
                launcherAppWidgetInfo.cellY = iArr[1];
                launcherAppWidgetInfo.width = iArr[2];
                launcherAppWidgetInfo.height = iArr[3];
                aVar.ad();
            }
            fVarL.a(aVar.g, gVarD.s(), launcherAppWidgetInfo.cellX, launcherAppWidgetInfo.cellY, launcherAppWidgetInfo.width, launcherAppWidgetInfo.height, false);
        } else {
            int[] iArr2 = {launcherAppWidgetInfo.cellXH, launcherAppWidgetInfo.cellYH, launcherAppWidgetInfo.widthH, launcherAppWidgetInfo.heightH};
            if (com.tsf.shell.manager.r.BoundsHelper.c(iArr2)) {
                launcherAppWidgetInfo.cellXH = iArr2[0];
                launcherAppWidgetInfo.cellYH = iArr2[1];
                launcherAppWidgetInfo.widthH = iArr2[2];
                launcherAppWidgetInfo.heightH = iArr2[3];
                aVar.ad();
            }
            fVarL.a(aVar.g, gVarD.s(), launcherAppWidgetInfo.cellXH, launcherAppWidgetInfo.cellYH, launcherAppWidgetInfo.widthH, launcherAppWidgetInfo.heightH, false);
        }
        aVar.k();
    }

    @Override // com.censivn.C3DEngine.b.c.ActivityResultBridge.InterfaceC0025a
    public void onActivityResult(int i, int i2, Intent intent) {
        int intExtra;
        int i3;
        if (intent == null) {
            i2 = 0;
        }
        if (i2 == -1) {
            if (i == this.c) {
                a(intent);
                return;
            }
            if (i == this.b) {
                b(intent.getExtras().getInt("appWidgetId", -1), this.h, this.i);
                return;
            } else {
                if (i == this.d && (i3 = intent.getExtras().getInt("appWidgetId", -1)) != -1) {
                    a(i3, this.h, this.i);
                    return;
                }
                return;
            }
        }
        if (intent != null && (intExtra = intent.getIntExtra("appWidgetId", -1)) != -1) {
            this.e.deleteAppWidgetId(intExtra);
        }
        com.tsf.shell.manager.app.WidgetManager.AppWidgetHostManager.templeteShow();
    }

    public void c() {
        try {
            this.e.stopListening();
        } catch (Exception e) {
        }
        try {
            this.k.getContentResolver().unregisterContentObserver(this.g);
        } catch (Exception e2) {
        }
    }
}
