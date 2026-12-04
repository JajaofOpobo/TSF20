package com.tsf.extend.base.b.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.tsf.extend.base.j.FileIOUtils;
import com.tsf.extend.base.j.StorageUtils;
import com.tsf.extend.base.j.MD5Utils;
import com.tsf.extend.base.j.HandlerUtils;
import com.tsf.extend.AppContextHolder;
import com.tsf.extend.theme.diy.c;
import com.tsf.extend.theme.ThemeDataProvider;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: C:\Users\Jaja\AndroidStudioProjects\TSF20\resources-Prime\classes.dex */
public class BitmapCacheHelper {
    private static BitmapCacheHelper d = null;
    private long a = 604800000;
    private File b;
    private File c;

    public static synchronized BitmapCacheHelper a() {
        if (d == null) {
            d = new BitmapCacheHelper();
            d.b();
        }
        return d;
    }

    private BitmapCacheHelper() {
        this.b = null;
        this.c = null;
        Context contextB = h.b();
        String strA = p.a(contextB);
        strA = TextUtils.isEmpty(strA) ? p.b(contextB) : strA;
        if (!TextUtils.isEmpty(strA)) {
            String str = (strA + File.separator) + "TsfTheme";
            this.b = new File(str + "/.data");
            this.c = new File(str + "/.image");
        }
        if (c()) {
            if (!this.b.exists()) {
                this.b.mkdirs();
            }
            if (!this.c.exists()) {
                this.c.mkdirs();
            }
        }
    }

    public void b() {
        z.a(8, new Runnable() { // from class: com.tsf.extend.base.b.a.BitmapCacheHelper.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                if (BitmapCacheHelper.this.c != null && BitmapCacheHelper.this.c.exists() && (fileArrListFiles = BitmapCacheHelper.this.c.listFiles()) != null) {
                    for (File file : fileArrListFiles) {
                        if (System.currentTimeMillis() - file.lastModified() > BitmapCacheHelper.this.a) {
                            file.delete();
                        }
                    }
                }
            }
        });
    }

    public Object a(String str) {
        if (TextUtils.isEmpty(str) || !c()) {
            return null;
        }
        try {
            String strA = r.a(str.getBytes("utf-8"));
            if (c(str)) {
                return l.a(new File(this.b, strA));
            }
            try {
                File file = new File(this.c, strA);
                if (file.exists()) {
                    return BitmapFactory.decodeFile(file.getAbsolutePath());
                }
                return null;
            } catch (OutOfMemoryError e) {
                LruCacheManager.a().b();
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean a(String str, Object obj) {
        return a(str, obj, -1L);
    }

    public boolean a(String str, Object obj, long j) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3 = null;
        if (TextUtils.isEmpty(str) || obj == null || !c()) {
            return false;
        }
        try {
            String strA = r.a(str.getBytes("utf-8"));
            if (obj instanceof byte[]) {
                try {
                    fileOutputStream2 = new FileOutputStream(new File(this.b, strA));
                } catch (FileNotFoundException e) {
                    fileOutputStream = null;
                } catch (IOException e2) {
                } catch (IllegalStateException e3) {
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    fileOutputStream2.write((byte[]) obj);
                    fileOutputStream2.close();
                    if (fileOutputStream2 == null) {
                        return true;
                    }
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (IOException e4) {
                        return true;
                    }
                } catch (FileNotFoundException e5) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                        }
                    }
                    return false;
                } catch (IOException e7) {
                    fileOutputStream3 = fileOutputStream2;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e8) {
                        }
                    }
                    return false;
                } catch (IllegalStateException e9) {
                    fileOutputStream3 = fileOutputStream2;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e10) {
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream3 = fileOutputStream2;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e11) {
                        }
                    }
                    throw th;
                }
            }
            if (obj instanceof Serializable) {
                return l.a((Serializable) obj, new File(this.b, strA));
            }
            if (!(obj instanceof Bitmap) || ((Bitmap) obj).isRecycled()) {
                return false;
            }
            try {
                FileOutputStream fileOutputStream4 = new FileOutputStream(new File(this.c, strA));
                try {
                    boolean zCompress = ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream4);
                    if (fileOutputStream4 == null) {
                        return zCompress;
                    }
                    try {
                        fileOutputStream4.close();
                        return zCompress;
                    } catch (IOException e12) {
                        return zCompress;
                    }
                } catch (FileNotFoundException e13) {
                    fileOutputStream3 = fileOutputStream4;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e14) {
                        }
                    }
                    return false;
                } catch (IllegalStateException e15) {
                    fileOutputStream3 = fileOutputStream4;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e16) {
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream3 = fileOutputStream4;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e17) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e18) {
            } catch (IllegalStateException e19) {
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (UnsupportedEncodingException e20) {
            e20.printStackTrace();
            return false;
        }
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str) || !c()) {
            return false;
        }
        try {
            String strA = r.a(str.getBytes("utf-8"));
            if (c(str)) {
                return new File(this.b, strA).delete();
            }
            return new File(this.c, strA).delete();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean c(String str) {
        return com.tsf.extend.wallpaper.z.b(str) || c.a(str) || v.j(str) || com.tsf.extend.keyboard.KeyboardDataProvider.b(str);
    }

    private boolean c() {
        return (this.b != null && ((this.b.exists() || this.b.mkdirs()) && this.b.isDirectory())) && this.c != null && (this.c.exists() || this.c.mkdirs()) && this.c.isDirectory();
    }
}
