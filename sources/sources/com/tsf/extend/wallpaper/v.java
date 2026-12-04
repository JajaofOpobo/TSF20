package com.tsf.extend.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.google.android.collect.Lists;
import com.tsf.extend.base.actstru.model.activi.PageActivity;
import com.tsf.extend.base.d.BaseDataProvider;
import com.tsf.extend.base.widget.pulltorefresh.PullToRefreshAndLoadMoreListView;
import com.tsf.extend.ResourceIds;
import com.tsf.extend.wallpaper.PersonalizationActivity;
import com.tsf.extend.wallpaper.ad;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\Jaja\AndroidStudioProjects\TSF20\resources-Prime\classes.dex */
public class v extends FrameLayout implements View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener, p {
    protected boolean a;
    protected b b;
    protected long c;
    public com.tsf.extend.base.b.PagedListModel d;
    private PageActivity e;
    private PullToRefreshAndLoadMoreListView f;
    private View g;
    private A h;
    private List<w> i;
    private List<BaseDataProvider.b> j;
    private String k;
    private q l;
    private boolean m;
    private PersonalizationActivity.i n;
    private boolean o;
    private long p;

    public v(Context context, PageActivity pageActivity, PersonalizationActivity.i iVar) {
        super(context);
        this.a = true;
        this.m = false;
        this.n = null;
        this.o = false;
        this.p = 0L;
        this.n = iVar;
        this.e = pageActivity;
        this.g = LayoutInflater.from(getContext()).inflate(ResourceIds.C0052f.retry_item, (ViewGroup) null);
        ((TextView) this.g.findViewById(ResourceIds.e.retry_text)).setTextColor(getResources().getColorStateList(ResourceIds.d.wallpaper_list_retry_text_color));
        this.g.setOnClickListener(this);
        this.j = Lists.newArrayList();
        this.k = getResources().getString(ResourceIds.g.wallpaper_people_praise);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(ResourceIds.c.wallpaper_category_list_item_padding);
        ad.a aVar = new ad.a(dimensionPixelSize, dimensionPixelSize);
        this.f = (PullToRefreshAndLoadMoreListView) LayoutInflater.from(getContext()).inflate(ResourceIds.C0052f.wallpaper_list, (ViewGroup) null);
        this.ResourceIds.setHeaderResizeEnabled(true);
        this.ResourceIds.setDivider(aVar);
        addView(this.f, new FrameLayout.LayoutParams(-1, -1));
        this.ResourceIds.setCanLoadMore(false);
        this.h = new A();
        this.ResourceIds.setAdapter(this.h);
        this.ResourceIds.setOnLoadListener(new PullToRefreshAndLoadMoreListView.a() { // from class: com.tsf.extend.wallpaper.v.1
            @Override // com.tsf.extend.base.widget.pulltorefresh.PullToRefreshAndLoadMoreListView.a
            public void a() {
                v.this.c = System.currentTimeMillis();
                BaseDataProvider.b bVar = v.this.a ? BaseDataProvider.b.LoadCache : BaseDataProvider.b.Refresh;
                v.this.b = v.this.new b(bVar);
                z.h().a(v.this.b, bVar);
            }

            @Override // com.tsf.extend.base.widget.pulltorefresh.PullToRefreshAndLoadMoreListView.a
            public void b() {
            }
        });
        com.tsf.extend.base.b.PagedListModel aVarJ = z.h().j();
        if (aVarJ != null && aVarJ.a() != null) {
            this.a = false;
            b(aVarJ.a(), false);
        } else {
            this.ResourceIds.k();
        }
        this.ResourceIds.setOnItemClickListener(this);
        this.ResourceIds.setOnScrollListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final List<w> list, final boolean z) {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        if (jCurrentTimeMillis > 200) {
            j = 0;
        } else {
            j = 200 - jCurrentTimeMillis;
        }
        com.tsf.extend.base.j.HandlerUtils.a(0, new Runnable() { // from class: com.tsf.extend.wallpaper.v.2
            @Override // java.lang.Runnable
            public void run() {
                v.this.ResourceIds.j();
            }
        }, j);
        com.tsf.extend.base.j.HandlerUtils.a(0, new Runnable() { // from class: com.tsf.extend.wallpaper.v.3
            @Override // java.lang.Runnable
            public void run() {
                v.this.b(list, z);
            }
        }, j + 150);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<w> list, boolean z) {
        if (z || this.i == null) {
            this.i = list;
            if (list == null) {
                this.g.setVisibility(0);
                this.ResourceIds.setEmptyView(this.g);
                return;
            } else {
                this.h.notifyDataSetChanged();
                return;
            }
        }
        HashMap map = new HashMap();
        for (int i = 0; i < this.i.size(); i++) {
            w wVar = this.i.get(i);
            wVar.b(list.get(i).b());
            map.put(Integer.valueOf(wVar.a()), wVar.b());
        }
        ListView listView = this.ResourceIds.getListView();
        int childCount = listView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            BaseDataProvider.b bVar = (BaseDataProvider.b) listView.getChildAt(i2).getTag();
            if (bVar != null) {
                bVar.d.setText(((String) map.get(Integer.valueOf(bVar.a.a()))) + " " + this.k);
            }
        }
    }

    @Override // android.view.View
    public void setScrollY(int i) {
        this.m = true;
        if (this.f != null) {
            int top = 0;
            int firstVisiblePosition = this.ResourceIds.getListView().getFirstVisiblePosition();
            if (i <= WallpaperPager.c + WallpaperPager.d) {
                if (firstVisiblePosition == 0) {
                    View childAt = this.ResourceIds.getListView().getChildAt(1);
                    if (childAt != null) {
                        top = childAt.getTop();
                    }
                    if (top > WallpaperPager.c + WallpaperPager.d) {
                        this.ResourceIds.getListView().setSelectionFromTop(1, WallpaperPager.c + WallpaperPager.d);
                        return;
                    }
                    return;
                }
                return;
            }
            View childAt2 = this.ResourceIds.getListView().getChildAt(1);
            if (childAt2 != null) {
                top = childAt2.getTop();
            }
            if (top != i || Build.VERSION.SDK_INT >= 19) {
                this.ResourceIds.getListView().setSelectionFromTop(1, i);
            }
        }
    }

    @Override // com.tsf.extend.wallpaper.p
    public void setScrollListener(q qVar) {
        this.l = qVar;
    }

    @Override // com.tsf.extend.wallpaper.p
    public void setHeadViewHeight(int i) {
        if (this.f != null) {
            this.ResourceIds.getHeaderFrame().addView(new View(getContext()), new FrameLayout.LayoutParams(-1, i));
        }
    }

    private class b implements BaseDataProvider.InterfaceC0048a<com.tsf.extend.base.b.PagedListModel> {
        private BaseDataProvider.b b;

        public b(BaseDataProvider.b bVar) {
            this.b = bVar;
        }

        @Override // com.tsf.extend.base.d.BaseDataProvider.InterfaceC0048a
        public void a(JSONObject jSONObject, com.tsf.extend.base.b.PagedListModel aVar) {
            v.this.a = false;
            boolean z = v.this.d == null || aVar == null || TextUtils.isEmpty(aVar.e()) || !aVar.e().equals(v.this.d.e());
            v.this.d = aVar;
            v.this.a(aVar.a(), z);
        }

        @Override // com.tsf.extend.base.d.BaseDataProvider.InterfaceC0048a
        public void a(JSONObject jSONObject, int i, com.tsf.extend.base.b.PagedListModel aVar) {
            v.this.a = false;
            boolean z = v.this.d == null || aVar == null || TextUtils.isEmpty(aVar.e()) || !aVar.e().equals(v.this.d.e());
            v.this.d = aVar;
            v.this.a(aVar == null ? null : aVar.a(), z);
        }
    }

    class A extends BaseAdapter {
        private C0072a b = new C0072a();

        public A() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (v.this.i != null) {
                return v.this.i.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w getItem(int i) {
            if (v.this.i != null) {
                return (w) v.this.i.get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                b bVar = new b();
                view = View.inflate(v.this.getContext(), ResourceIds.C0052f.wallpaper_categories_item, null);
                v.this.j.add(bVar);
                bVar.b = (WallpaperCategoryImageView) view.findViewById(ResourceIds.e.category_img);
                bVar.c = (TextView) view.findViewById(ResourceIds.e.category);
                bVar.d = (TextView) view.findViewById(ResourceIds.e.category_praise);
                view.setTag(bVar);
            }
            b bVar2 = (b) view.getTag();
            w item = getItem(i);
            bVar2.a = item;
            bVar2.c.setText(z.h().a(v.this.getContext(), item.a()).toUpperCase());
            bVar2.d.setText(item.b() + " " + v.this.k);
            bVar2.b.setBackgroundResource(ResourceIds.b.personal_list_item_bg);
            bVar2.b.setBitmap(null);
            if (!TextUtils.isEmpty(item.c())) {
                z.h().a(item.c(), this.b);
            }
            return view;
        }

        public class b {
            w a;
            WallpaperCategoryImageView b;
            TextView c;
            TextView d;

            public b() {
            }
        }

        /* JADX INFO: renamed from: com.tsf.extend.wallpaper.v$a$a, reason: collision with other inner class name */
        class C0072a implements BaseDataProvider.InterfaceC0048a<Pair<String, Bitmap>> {
            C0072a() {
            }

            @Override // com.tsf.extend.base.d.BaseDataProvider.InterfaceC0048a
            public void a(JSONObject jSONObject, Pair<String, Bitmap> pair) {
                a(pair);
            }

            private void a(Pair<String, Bitmap> pair) {
                if (pair != null) {
                    String str = (String) pair.first;
                    if (!TextUtils.isEmpty(str)) {
                        if (pair.second != null) {
                        }
                        for (b bVar : v.this.j) {
                            if (bVar.a != null) {
                                String strC = bVar.a.c();
                                if (!TextUtils.isEmpty(strC) && strC.equals(str)) {
                                    bVar.b.setBitmap((Bitmap) pair.second);
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.tsf.extend.base.d.BaseDataProvider.InterfaceC0048a
            public void a(JSONObject jSONObject, int i, Pair<String, Bitmap> pair) {
                a(pair);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ResourceIds.e.retry) {
            this.g.setVisibility(8);
            this.ResourceIds.k();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(this.p - jCurrentTimeMillis) >= 1000) {
            this.p = jCurrentTimeMillis;
            BaseDataProvider.b bVar = (BaseDataProvider.b) view.getTag();
            if (bVar != null && bVar.a != null) {
                WallpaperCategoryList wallpaperCategoryList = (WallpaperCategoryList) LayoutInflater.from(this.e).inflate(ResourceIds.C0052f.wallpaper_category_list, (ViewGroup) null);
                wallpaperCategoryList.a(this.e, bVar.a, this.o);
                this.e.a(wallpaperCategoryList);
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (this.n != null) {
            this.n.a(absListView, i);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        View childAt;
        int height = absListView.getHeight();
        Iterator<BaseDataProvider.b> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().b.a(height);
        }
        if (this.l != null && (childAt = absListView.getChildAt(1)) != null) {
            int top = i == 0 ? childAt.getTop() : 0;
            if (top >= 0 && !this.m) {
                this.l.a(this, top);
            }
            this.m = false;
        }
    }

    public void setChooseWallpaperOnLine(boolean z) {
        this.o = z;
    }

    public void a() {
        this.i = new ArrayList();
        if (this.h != null) {
            this.h.notifyDataSetChanged();
        }
        if (this.f != null) {
            this.ResourceIds.setOnScrollListener(null);
            this.ResourceIds.removeAllViews();
        }
        if (this.j != null) {
            for (BaseDataProvider.b bVar : this.j) {
                if (bVar.b != null) {
                    bVar.b.setBitmap(null);
                }
            }
            this.j.clear();
        }
    }
}
