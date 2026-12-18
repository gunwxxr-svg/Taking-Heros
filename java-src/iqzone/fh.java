package iqzone;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: OverlayDropDownMenu.java */
/* JADX INFO: loaded from: classes3.dex */
public class fh implements fg {
    private final ev a;
    private final ff b;
    private Button c;
    private Button d;

    public fh(Context context, final fe coreWrapper, Executor bulkThreads) {
        RelativeLayout top = new RelativeLayout(context);
        ListView list = new ListView(context);
        this.b = new ff();
        list.setAdapter((ListAdapter) this.b);
        this.c = new Button(context);
        this.d = new Button(context);
        this.c.setText("Ok");
        this.d.setText("Cancel");
        LinearLayout buttonHolder = new LinearLayout(context);
        Button button = this.c;
        if (button != null) {
            buttonHolder.addView(button);
        }
        Button button2 = this.d;
        if (button2 != null) {
            buttonHolder.addView(button2);
        }
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -2);
        params.addRule(12);
        buttonHolder.setId(88);
        if (buttonHolder != null) {
            top.addView(buttonHolder, params);
        }
        RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-1, -1);
        params2.addRule(10);
        params2.addRule(2, 88);
        if (list != null) {
            top.addView(list, params2);
        }
        this.a = new ev(context, top, ev.b.a, true, bulkThreads);
        this.c.setOnClickListener(new View.OnClickListener() { // from class: iqzone.fh.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SparseBooleanArray array = new SparseBooleanArray();
                Set<Integer> selected = fh.this.b.a();
                for (Integer position : selected) {
                    array.append(position.intValue(), true);
                }
                coreWrapper.a(fh.this.b.getCount(), array);
                fh.this.a.c();
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: iqzone.fh.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                coreWrapper.a();
                fh.this.a.c();
            }
        });
        this.b.a(new kw<Void, Integer>() { // from class: iqzone.fh.3
            @Override // iqzone.kw
            public Void a(Integer value) {
                if (!fh.this.b.b()) {
                    coreWrapper.a((int) fh.this.b.getItemId(value.intValue()));
                    fh.this.a.c();
                    return null;
                }
                return null;
            }
        });
        top.setBackgroundColor(-16777216);
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: iqzone.fh.4
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long id) {
                Set<Integer> currentSelection = fh.this.b.a();
                if (!fh.this.b.b()) {
                    coreWrapper.a((int) id);
                    fh.this.a.c();
                } else if (!currentSelection.contains(Integer.valueOf(position))) {
                    fh.this.b.b(position);
                } else {
                    fh.this.b.c(position);
                }
            }
        });
        this.a.d(-1);
        this.a.c(-1);
        this.a.a(0);
        this.a.b(0);
    }

    @Override // iqzone.fg
    public void a() {
        this.a.b();
    }

    @Override // iqzone.fg
    public void a(List<fd> containers, boolean isMultiple) {
        this.b.a(containers, isMultiple);
        if (!isMultiple) {
            this.d.setVisibility(8);
            this.c.setVisibility(8);
        } else {
            this.d.setVisibility(0);
            this.c.setVisibility(0);
        }
    }
}
