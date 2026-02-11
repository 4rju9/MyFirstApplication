package cf.arjun.dev.myfirstapplication;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private HomeAdapter adapter;
    private List<PokedexModel> data = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        setupUIViews(view);
        setupRecyclerView();

        return view;

    }

    private void setupUIViews (View v) {

        recyclerView = v.findViewById(R.id.rvHome);

    }

    private void setupRecyclerView () {

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new HomeAdapter();
        recyclerView.setAdapter(adapter);

        getData();

    }

    private void getData () {

        try {

            String packageName = getContext().getPackageName();
            Scanner sc = new Scanner(getResources().openRawResource(getResources().getIdentifier("pokedex", "raw", packageName)));
            int index = 0;
            while (sc.hasNext()) {
                String line = sc.nextLine();
                String[] items = line.split("-");
                int imageId = getResources().getIdentifier("pokemon"+index++, "raw", packageName);
                PokedexModel model = new PokedexModel(imageId, items[0], items[1], items[2], items[3], items[4]);
                data.add(model);
            }

        } catch (Exception ignore) {
        }

        adapter.notifyDataSetChanged();

    }

    private void handleDetails (PokedexModel model) {

        if (getActivity().getResources().getConfiguration().orientation == Configuration.ORIENTATION_PORTRAIT) {
            Intent intent = new Intent(getContext(), DetailsActivity.class);
            intent.putExtra("image", model.getImage());
            intent.putExtra("name", model.getName());
            intent.putExtra("category", model.getCategory());
            intent.putExtra("type", model.getType());
            intent.putExtra("weaknesses", model.getWeaknesses());
            intent.putExtra("description", model.getDescription());
            getContext().startActivity(intent);
        } else {
            DetailsFragment fragment = (DetailsFragment) getChildFragmentManager().findFragmentById(R.id.fragDetailsContainer);
            fragment.initUI(model);
        }

    }

    class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.Holder> {

        @NonNull
        @Override
        public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.single_item_home, parent, false);
            return new Holder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull Holder holder, int position) {

            PokedexModel model = data.get(position);

            holder.image.setImageResource(model.getImage());
            holder.name.setText(model.getName());

            holder.itemView.setOnClickListener( v -> handleDetails(model));

        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        public class Holder extends RecyclerView.ViewHolder {

            ImageView image;
            TextView name;

            public Holder(@NonNull View itemView) {
                super(itemView);

                image = itemView.findViewById(R.id.ivHomeSingleItem);
                name = itemView.findViewById(R.id.tvHomeSingleItem);

            }

        }

    }

}