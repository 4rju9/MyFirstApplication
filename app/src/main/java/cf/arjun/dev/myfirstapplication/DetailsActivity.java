package cf.arjun.dev.myfirstapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import org.w3c.dom.Text;

public class DetailsActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView nameText, catText, typeText, weakText, descText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        setupUIViews();
        initViews();

    }

    private void setupUIViews () {

        imageView = (ImageView) findViewById(R.id.ivDetails);
        nameText = (TextView) findViewById(R.id.namedetails);
        catText = (TextView) findViewById(R.id.categoryDetails);
        typeText = (TextView) findViewById(R.id.typeDetails);
        weakText = (TextView) findViewById(R.id.weaknessesDetails);
        descText = (TextView) findViewById(R.id.descriptionDetails);

    }

    private void initViews () {

        int image;
        String name, category, type, weaknesses, description;

        Bundle bundle = getIntent().getExtras();

        image = bundle.getInt("image");
        name = bundle.getString("name");
        category = bundle.getString("category");
        type = bundle.getString("type");
        weaknesses = bundle.getString("weaknesses");
        description = bundle.getString("description");

        imageView.setImageResource(image);
        nameText.setText(name);
        catText.setText(category);
        typeText.setText(type);
        weakText.setText(weaknesses);
        descText.setText(description);

    }

}