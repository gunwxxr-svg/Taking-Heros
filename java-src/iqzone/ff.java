package iqzone;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: DropListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class ff extends BaseAdapter {
    private static final Logger a = null;
    private boolean c;
    private kw<Void, Integer> e;
    private List<fd> b = new ArrayList();
    private final Set<Integer> d = new HashSet();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ff;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ff;-><clinit>()V");
            safedk_ff_clinit_3a5129482239b333cb315882bb87f532();
            startTimeStats.stopMeasure("Liqzone/ff;-><clinit>()V");
        }
    }

    static void safedk_ff_clinit_3a5129482239b333cb315882bb87f532() {
        a = LoggerFactory.getLogger(ff.class);
    }

    public void a(kw<Void, Integer> rowSelected) {
        this.e = rowSelected;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fd getItem(int position) {
        return this.b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.b.get(position).a();
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View recycle, ViewGroup parent) {
        fd container = this.b.get(position);
        RelativeLayout top = new RelativeLayout(parent.getContext());
        TextView title = new TextView(parent.getContext());
        title.setText(container.b());
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
        params.addRule(9);
        if (title != null) {
            top.addView(title, params);
        }
        if (!this.c) {
            CheckBox check = new CheckBox(parent.getContext());
            check.setFocusable(false);
            check.setChecked(this.d.contains(Integer.valueOf(position)));
            check.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: iqzone.ff.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton arg0, boolean checked) {
                    if (checked) {
                        ff.this.d.add(Integer.valueOf(position));
                    } else {
                        ff.this.d.remove(Integer.valueOf(position));
                    }
                    ff.this.e.a(Integer.valueOf(position));
                }
            });
            RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
            params2.addRule(11);
            if (check != null) {
                top.addView(check, params2);
            }
        } else {
            CheckBox radio = new CheckBox(parent.getContext());
            radio.setFocusable(false);
            a.debug("settting checked " + this.d.contains(Integer.valueOf(position)));
            radio.setChecked(this.d.contains(Integer.valueOf(position)));
            radio.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: iqzone.ff.2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton arg0, boolean checked) {
                    ff.a.debug("checked " + checked);
                    if (checked) {
                        ff.this.d.add(Integer.valueOf(position));
                    } else {
                        ff.this.d.remove(Integer.valueOf(position));
                    }
                    ff.this.e.a(Integer.valueOf(position));
                    ff.this.notifyDataSetInvalidated();
                }
            });
            RelativeLayout.LayoutParams params3 = new RelativeLayout.LayoutParams(-2, -2);
            params3.addRule(11);
            if (radio != null) {
                top.addView(radio, params3);
            }
        }
        return top;
    }

    public Set<Integer> a() {
        return new HashSet(this.d);
    }

    public void a(List<fd> containers, boolean isMultiple) {
        this.b = new ArrayList(containers);
        this.c = isMultiple;
        notifyDataSetChanged();
    }

    public boolean b() {
        return this.c;
    }

    public void b(int position) {
        this.d.add(Integer.valueOf(position));
        notifyDataSetInvalidated();
    }

    public void c(int position) {
        this.d.remove(Integer.valueOf(position));
        notifyDataSetInvalidated();
    }
}
