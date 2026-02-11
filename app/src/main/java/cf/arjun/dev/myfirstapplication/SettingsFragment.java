package cf.arjun.dev.myfirstapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class SettingsFragment extends Fragment {

    private ImageButton doggoButton;
    private EditText editText;
    private Button next;
    private TextView textView;
    private RequestQueue queue;
    public static final String TAG = "doggoRequest";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        setupUIViews(view);
        initButtons();

        return view;

    }

    private void setupUIViews(View v) {

        // initialize all the ui views in here.

        doggoButton = v.findViewById(R.id.doggoImageButton);
        editText = v.findViewById(R.id.editTextSettings);
        next = v.findViewById(R.id.nextButtonSettings);
        textView = v.findViewById(R.id.textSettings);
        queue = Volley.newRequestQueue(getActivity());

    }

    private void initButtons () {

        // handle all the button clicks in here.
        getImage();

        doggoButton.setOnClickListener( v -> getImage());

        next.setOnClickListener( v -> getResponse());

    }

    private void getImage () {

        String URL = "https://random.dog/woof.json";
        StringRequest request = new StringRequest(Request.Method.GET, URL,
                response -> {
                    // do all the processing in here.
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        Glide.with(getContext()).load(jsonObject.getString("url")).into(doggoButton);
                    } catch (Exception e) {
                        Toast.makeText(getActivity(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    }

                },
                error -> {
                    // get the error detail in here.
                    Toast.makeText(getActivity(), error.getMessage(), Toast.LENGTH_SHORT).show();
                });

        request.setTag(TAG);

        queue.add(request);

    }

    private void getResponse () {

        /*
        String question = editText.getText().toString();

        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("model", "text-davinci-003");
            jsonBody.put("prompt", question);
            jsonBody.put("max_tokens", "1000");
            jsonBody.put("temperature", "0");
        } catch (Exception ignore) {}

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                "https://api.openai.com/v1/completions",
                jsonBody,
                response -> {
                    // handle the response.
                    try {
                        JSONArray jsonArray = response.getJSONArray("choices");
                        String answer = jsonArray.getJSONObject(0).getString("text");
                        textView.setText(answer);
                    } catch (Exception error) {
                        Toast.makeText(getContext(), "error occurred inside response listeners\n" + error, Toast.LENGTH_SHORT).show();
                    }

                },
                error -> {
                    // handle the error.

                    if (error == null || error.networkResponse == null) return;

                    String body = "";

                    try {
                        body = new String(error.networkResponse.data, "UTF-8");
                    } catch (Exception ignore) {}

                    String string = "error occurred inside error listeners\n" +
                            "body = " + body;
                    textView.setText(string);
                }) {
                    @Override
                    public Map<String, String> getHeaders()
                    {
                        Map<String, String> headers = new HashMap<>();
                        headers.put("Content-Type", "application/json");
                        headers.put("Authorization", "Bearer key");
                        return headers;
                    }
                };

        request.setTag(TAG);
        queue.add(request);
        */

        String[] data = editText.getText().toString().split(" ");

        final String FORM_URL = "https://formspree.io/f/mpzkjyoq";

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                FORM_URL,
                response -> {
                    // do the success handling.
                    textView.setText("Success.");
                },
                error -> {
                    // do the error handling.
                    textView.setText(error.getMessage().toString());
                }
        ) {
            // override the params.
            @Override
            protected Map<String, String> getParams () {
                Map<String, String> params = new HashMap<>();
                params.put("email", data[0]);
                params.put("message", data[1]);
                return params;
            }
        };
        stringRequest.setTag(TAG);
        queue.add(stringRequest);

    }

    @Override
    public void onStop() {
        super.onStop();
        if (queue != null) {
            queue.cancelAll(TAG);
        }
    }
}