package br.com.rory.electro.d.a.a;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import br.com.rory.electro.R;
import com.rory.electro.p000native.NativeLoader;
import java.util.List;

public class a extends RecyclerView.Adapter<b> {
    private List<b> a;
    /* access modifiers changed from: private */
    public C0002a b;

    /* renamed from: br.com.rory.electro.d.a.a.a$a  reason: collision with other inner class name */
    public interface C0002a {
        void a(int i);
    }

    public static class b extends RecyclerView.ViewHolder {
        TextView a;
        TextView b;
        Button c;

        public b(@NonNull View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.userName);
            this.b = (TextView) view.findViewById(R.id.userEmail);
            this.c = (Button) view.findViewById(R.id.btnRemove);
        }
    }

    static {
        NativeLoader.classesInit0(299);
    }

    public a(List<b> list, C0002a aVar) {
        this.a = list;
        this.b = aVar;
    }

    @NonNull
    /* renamed from: a */
    public native b onCreateViewHolder(ViewGroup viewGroup, int i);

    /* renamed from: a */
    public native void onBindViewHolder(b bVar, int i);

    public native int getItemCount();
}
