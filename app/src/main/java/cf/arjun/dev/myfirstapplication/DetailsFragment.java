package cf.arjun.dev.myfirstapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailsFragment extends Fragment {

    private ImageView imageView;
    private TextView nameText, catText, typeText, weakText, descText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_details, container, false);

        setupUIViews(v);

        return v;

    }

    private void setupUIViews (View v) {

        imageView = (ImageView) v.findViewById(R.id.ivDetails);
        nameText = (TextView) v.findViewById(R.id.namedetails);
        catText = (TextView) v.findViewById(R.id.categoryDetails);
        typeText = (TextView) v.findViewById(R.id.typeDetails);
        weakText = (TextView) v.findViewById(R.id.weaknessesDetails);
        descText = (TextView) v.findViewById(R.id.descriptionDetails);

    }

    public void initUI (PokedexModel model) {

        imageView.setImageResource(model.getImage());
        nameText.setText(model.getName());
        catText.setText(model.getCategory());
        typeText.setText(model.getType());
        weakText.setText(model.getWeaknesses());
        descText.setText(model.getDescription());

    }

}