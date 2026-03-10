package com.nfc.bottomnavigation;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.nfc.bottomnavigation.ui.AlbumFragment;
import com.nfc.bottomnavigation.ui.ArtistsFragment;
import com.nfc.bottomnavigation.ui.SongsFragment;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;
    int currentitem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        bottomNavigationView = findViewById(R.id.Botom_Nav_Bar);

        BadgeDrawable badge = bottomNavigationView.getOrCreateBadge(R.id.song_menu_id);

        badge.setVisible(true);
        badge.setNumber(125);
        badge.setMaxCharacterCount(3); // shows 99+ if exceeded

        badge.setBackgroundColor(getResources().getColor(R.color.purple_500));
        badge.setBadgeTextColor(getResources().getColor(android.R.color.white));

        badge.setBadgeGravity(BadgeDrawable.TOP_END);
        badge.setHorizontalOffset(15);
        badge.setVerticalOffset(10);
        badge.setAlpha(255); // full opacity


        MaterialToolbar materialToolbar = findViewById(R.id.materialToolbar);
        materialToolbar.setTitle("Song Gallary");
        materialToolbar.setTitleCentered(true);
        materialToolbar.setTitleTextColor(getResources().getColor(R.color.white));
        materialToolbar.setSubtitle("Music Hub");
        materialToolbar.setSubtitleTextColor(getResources().getColor(R.color.white));













        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.artists_menu_id);
            MyFramentHolder(new ArtistsFragment());
        }


        bottomNavigationView.setOnItemSelectedListener(item -> {


            if (currentitem == item.getItemId()) {
                return false;
            }

            currentitem = item.getItemId();
             Fragment fragment = null;

//




            if (currentitem== R.id.artists_menu_id) {
                fragment = new ArtistsFragment();
                Toast.makeText(this, "Artists", Toast.LENGTH_SHORT).show();

            } else if (currentitem== R.id.song_menu_id) {
                fragment = new SongsFragment();
                Toast.makeText(this, "Songs", Toast.LENGTH_SHORT).show();

            } else if (currentitem == R.id.albums_menu_id) {
                fragment = new AlbumFragment();
                    Toast.makeText(this, "Albums", Toast.LENGTH_SHORT).show();
            }

            MyFramentHolder(fragment);
            return true;
        });


    }




    public  void  MyFramentHolder(Fragment fragment){

       getSupportFragmentManager().
               beginTransaction().
               replace(R.id.fragmentContainer, fragment).commit();

    }


}