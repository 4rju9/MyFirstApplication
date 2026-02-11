package cf.arjun.dev.myfirstapplication;
import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class OthersFragment extends Fragment {

    private EditText edit;
    private Button next;
    private ViewGroup container;
    private SQLiteDatabase database;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        View v = inflater.inflate(R.layout.fragment_others, container, false);
        setupUIViews(v);
        initFetchData();
        initButton();

        return v;
    }

    private void setupUIViews (View v) {

        edit = v.findViewById(R.id.editTextNotesOthers);
        next = v.findViewById(R.id.buttonNextOthers);
        container = v.findViewById(R.id.notesOthersContainer);
        database = getActivity().openOrCreateDatabase("NotesDatabase", Context.MODE_PRIVATE, null);
        database.execSQL("CREATE TABLE IF NOT EXISTS " +
                "Notes (id INTEGER, content TEXT, " +
                getString(R.string.primary_key_id_autoincrement));

    }

    private void initButton () {

        next.setOnClickListener( v -> {

            // Manage what happens when the next button is clicked.

            String content = edit.getText().toString();

            if (content.isEmpty()) edit.setError("this field can't be empty !");
            else {
                database.execSQL(
                        "INSERT INTO " +
                                "Notes (content) " +
                                "values ('" + content + "')"
                );
                initFetchData();
            }

            edit.setText("");

        });

    }

    @SuppressLint({"Range", "UseCompatLoadingForDrawables"})
    private void initFetchData () {

        container.removeAllViews();

        Cursor result = database.rawQuery("SELECT * FROM Notes ORDER BY id DESC", null);

        while (result.moveToNext()) {

            String contentString = result.getString(result.getColumnIndex("content"));
            int id = result.getInt(result.getColumnIndex("id"));

            TextView content = new TextView(getActivity());
            ConstraintLayout.LayoutParams params = new ConstraintLayout.LayoutParams(
                    ConstraintLayout.LayoutParams.MATCH_PARENT,
                    ConstraintLayout.LayoutParams.WRAP_CONTENT
            );
            params.leftMargin = 20;
            params.rightMargin = 20;
            params.bottomMargin = 20;
            content.setLayoutParams(params);

            content.setText(contentString);
            content.setBackground(getActivity().getDrawable(R.drawable.rounded_corner));
            content.setTextColor(getActivity().getColor(R.color.black));
            content.setTextSize(25.0f);
            content.setPadding(40, 8, 20, 8);

            content.setOnLongClickListener( v -> {

                database.execSQL("DELETE FROM Notes WHERE id = '" + id + "'");
                initFetchData();

                return true;
            });

            container.addView(content);

        }

        result.close();

    }

}