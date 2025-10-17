package com.example.life_cycle;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;


public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener {

    DisplayFragment displayFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Load InputFragment by default
        if (getSupportFragmentManager().findFragmentById(R.id.fragmentContainer) == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, new InputFragment())
                    .commit();
        }

        Button btnSendToFragment = findViewById(R.id.btnSendToFragment);
        btnSendToFragment.setOnClickListener(v -> {
            FragmentManager fm = getSupportFragmentManager();
            Fragment currentFragment = fm.findFragmentById(R.id.fragmentContainer);

            if (currentFragment instanceof InputFragment) {
                // If InputFragment is visible, just send the data.
                ((InputFragment) currentFragment).updateEditText("Data from Activity");
            } else if (fm.getBackStackEntryCount() > 0) {
                // If another fragment (like DisplayFragment) is visible, pop the back stack to return to InputFragment.
                fm.popBackStackImmediate();

                // After popping, find the now-visible InputFragment and send the data.
                Fragment returnedFragment = fm.findFragmentById(R.id.fragmentContainer);
                if (returnedFragment instanceof InputFragment) {
                    ((InputFragment) returnedFragment).updateEditText("Data from Activity (Returned)");
                }
            }
        });
    }

    @Override
    public void sendInput(String input) {
        // When receiving data from InputFragment → replace with DisplayFragment
        displayFragment = new DisplayFragment();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, displayFragment)
                .addToBackStack(null)
                .commit();
        new Handler().postDelayed(() -> {
            if (displayFragment != null && displayFragment.isAdded()) {
                displayFragment.updateText("Data from Fragment: " + input);
            }
        }, 100);

    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Lifecycle", "onStart called");
    }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Lifecycle", "onResume called");
    }
    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Lifecycle", "onPause called");
    }
    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Lifecycle", "onStop called");
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("Lifecycle", "onRestart called");
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Lifecycle", "onDestroy called");
    }

}
