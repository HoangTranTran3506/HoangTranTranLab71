package hoangtran.tran.n01613506.lab71;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;
public class HomeFragment extends Fragment {
    private int counter = 0;
    private ProgressBar progressBar;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        progressBar = view.findViewById(R.id.hoa_progressBar);
        ImageButton imageButton = view.findViewById(R.id.hoa_imageButton);

        imageButton.setOnClickListener(v -> {
            counter++;
            Toast.makeText(getContext(), getString(R.string.hoang_tran) + counter, Toast.LENGTH_SHORT).show();

            if (counter <= 4) {
                progressBar.setProgress(progressBar.getProgress() + 20);
            }
            if (counter == 5) {
                progressBar.setVisibility(View.GONE);
            }
            if (counter == 7) {
                requireActivity().finish();
            }
        });

        return view;
    }
}
