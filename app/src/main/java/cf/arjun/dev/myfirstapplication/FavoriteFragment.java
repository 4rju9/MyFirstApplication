package cf.arjun.dev.myfirstapplication;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class FavoriteFragment extends Fragment {

    private ImageView currentImage;
    private TextView currentTitle;
    private ImageButton skipPrev, skipNext, play;
    private LinearLayout musicListContainer;
    private List<MusicModel> musicList = new ArrayList<>();
    private int currentMusic = 0;
    private boolean isFirst = true, playing = false;
    private MediaPlayer media;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_favorite, container, false);

        setupUIViews(view);
        setupData();
        initButtons();
        initDynamicUI();

        return view;

    }

    private void setupUIViews (View v) {

        // Initialize the views.

        currentImage = v.findViewById(R.id.musicImage);
        currentTitle = v.findViewById(R.id.musicTitle);
        skipPrev = v.findViewById(R.id.skipPrevButton);
        skipNext = v.findViewById(R.id.skipNextButton);
        play = v.findViewById(R.id.playButton);
        musicListContainer = v.findViewById(R.id.musicListContainer);

    }

    private void setupData () {

        // Get and Set the data in here.

        musicList.clear();
        musicList.add(new MusicModel("Not For Nothing", R.drawable.image3, R.raw.not_for_nothing));
        musicList.add(new MusicModel("Swim", R.drawable.image2, R.raw.swim));
        musicList.add(new MusicModel("This Could Be Us", R.drawable.image1, R.raw.this_could_be_us));

        if (isFirst) {
            initCurrentMusic(currentMusic);
            isFirst = false;
        }

    }

    private void initCurrentMusic (int index) {

        MusicModel model = musicList.get(index);
        currentImage.setImageResource(model.getImage());
        currentTitle.setText(model.getTitle());
        play.setImageResource(R.drawable.ic_play);

    }

    private void initMedia () {
        // getting rid of the current playing song.
        if (media != null) {
            media.stop();
            media = null;
        }

        // setting up new media player with new song.
        media = MediaPlayer.create(getActivity(), musicList.get(currentMusic).getSong());
        media.setOnCompletionListener( v -> playNextSong());


        if (playing) { // if a song is playing then stop playing that song.
            play.setImageResource(R.drawable.ic_play);
            media.stop();
            playing = false;
        } else { // if a song is not playing then start playing the song.
            play.setImageResource(R.drawable.ic_pause);
            media.start();
            playing = true;
        }
    }

    private void initMediaTwo () {
        playing = false;
        initMedia();
    }

    private void initButtons () {

        // Handle Playing Buttons in here.

        skipPrev.setOnClickListener( v -> {
            if (!musicList.isEmpty()) {
                if (currentMusic == 0) currentMusic = musicList.size() - currentMusic - 1;
                else currentMusic--;
                initCurrentMusic(currentMusic);
                initMediaTwo();
            }
        });

        play.setOnClickListener( v -> {
            initMedia();
        });

        skipNext.setOnClickListener( v -> playNextSong());

    }

    private void playNextSong () {
        currentMusic = (currentMusic + 1) % musicList.size();
        initCurrentMusic(currentMusic);
        initMediaTwo();
    }

    private void initDynamicUI () {

        // Handle Layout Inflater.

        for (int i=0; i<musicList.size(); i++) {

            MusicModel model = musicList.get(i);
            final boolean[] clicked = {false};

            View item = LayoutInflater.from(getActivity()).inflate(R.layout.single_item_favorite, null);
            ConstraintLayout.LayoutParams params = new ConstraintLayout.LayoutParams(
                    ConstraintLayout.LayoutParams.MATCH_PARENT,
                    ConstraintLayout.LayoutParams.WRAP_CONTENT
            );
            params.leftMargin = 20;
            params.rightMargin = 20;
            params.bottomMargin = 20;
            item.setLayoutParams(params);
            ImageView iv = item.findViewById(R.id.musicImageSingleItem);
            @SuppressLint({"MissingInflatedId", "LocalSuppress"})
            TextView tv = item.findViewById(R.id.tvMusicTitleSingleItem);
            iv.setImageResource(model.getImage());
            tv.setText(model.getTitle());
            int finalI = i;
            item.setOnClickListener(v -> {
                currentMusic = finalI;
                initCurrentMusic(finalI);
                initMediaTwo();
            });
            musicListContainer.addView(item);

        }

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (media != null) {
            media.stop();
            media = null;
        }
    }
}