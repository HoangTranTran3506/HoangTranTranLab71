package hoangtran.tran.n01613506.lab71;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class PersonFragment extends Fragment {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_person, container, false);
        RadioGroup radioGroup = view.findViewById(R.id.hoa_radioGroup);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selectedRadioButton = view.findViewById(checkedId);
            AlertDialog.Builder dialog = new AlertDialog.Builder(requireContext());
            dialog.setIcon(R.drawable.custom_icon)
                    .setTitle(getString(R.string.hoang_tran_tran))
                    .setMessage(selectedRadioButton.getText().toString())
                    .setPositiveButton(getString(R.string.ok), (dialog1, which) -> dialog1.dismiss())
                    .setCancelable(false)
                    .create()
                    .show();
        });

        return view;
    }
}