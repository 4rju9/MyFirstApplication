package cf.arjun.dev.myfirstapplication;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupUIViews();
        initUIViews();

    }

    private void setupUIViews () {

        bottomNav = (BottomNavigationView) findViewById(R.id.bottomNavigationBar);

    }

    @SuppressLint("NonConstantResourceId")
    private void initUIViews () {

        // making the home fragment layout as the initial activity.
        // which means when the app launches for the first time it will be displayed.

        getSupportFragmentManager().beginTransaction().replace(R.id.main_container, new HomeFragment()).commit();

        // selecting the home icon in the bottom navigation.
        // which means first home icon is selected by default.

        bottomNav.setSelectedItemId(R.id.navHome);

        // finally comes the on navigation item selected listener.

        bottomNav.setOnNavigationItemSelectedListener( item -> {

            Fragment fragment;

            int itemId = item.getItemId();

            if (itemId == R.id.navHome) {
                fragment = new HomeFragment();
            } else if (itemId == R.id.navFav) {
                fragment = new FavoriteFragment();
            } else if (itemId == R.id.navSettings) {
                fragment = new SettingsFragment();
            } else if (itemId == R.id.navShortcut) {
                fragment = new ShortcutFragment();
            } else if (itemId == R.id.navOthers) {
                fragment = new OthersFragment();
            } else {
                fragment = null;
            }


            if (fragment != null) {
                getSupportFragmentManager().beginTransaction().replace(R.id.main_container, fragment).commit();
            }

            return true;

        });

    }

}