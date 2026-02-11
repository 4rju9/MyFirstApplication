package cf.arjun.dev.myfirstapplication;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShortcutFragment extends Fragment {

    private RecyclerView recyclerView;
    private EditText inputField;
    private Button nextButton;
    private ShortcutAdapter adapter;
    private List<String> titles = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_shortcut, container, false);

        setupUIViews (view);
        setupRecyclerView();
        initButtons();

        return view;
    }

    private void setupUIViews (View v) {

        recyclerView = (RecyclerView) v.findViewById(R.id.rvShortcut);
        inputField = (EditText) v.findViewById(R.id.editText);
        nextButton = (Button) v.findViewById(R.id.buttonNext);

    }

    private void setupRecyclerView () {

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ShortcutAdapter();
        recyclerView.setAdapter(adapter);
        readTitles();

    }

    private void readTitles () {

        titles.clear();

        try {

            File path = getContext().getFilesDir();

            Scanner scanner = new Scanner(new File(path, "text.txt"));

            while (scanner.hasNext()) {
                titles.add(scanner.nextLine());
            }
            scanner.close();

            adapter.notifyDataSetChanged();

        } catch (Exception ignore) {}

    }

    private void initButtons () {

        nextButton.setOnClickListener( v -> {

            String title = inputField.getText().toString();

            if (!title.isEmpty()) {

                try {

                    OutputStreamWriter writer = new OutputStreamWriter(getContext().openFileOutput("text.txt", getContext().MODE_APPEND));
                    writer.write(title + "\n");
                    writer.close();
                    readTitles();
                    inputField.setText("");

                } catch (Exception ignore) {
                    inputField.setText("an error occurred !");
                }

            }

        });

    }

    class ShortcutAdapter extends RecyclerView.Adapter<ShortcutAdapter.Holder> {

        @NonNull
        @Override
        public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.single_item, parent, false);
            return new Holder(view);

        }

        @Override
        public void onBindViewHolder(@NonNull Holder holder, int position) {

            String title = titles.get(position);

            holder.title.setText(title);

        }

        @Override
        public int getItemCount() {
            return titles.size();
        }

        public class Holder extends RecyclerView.ViewHolder {

            TextView title;

            public Holder(@NonNull View itemView) {

                super(itemView);

                title = (TextView) itemView.findViewById(R.id.singleItemTitle);

            }
        }

    }

}