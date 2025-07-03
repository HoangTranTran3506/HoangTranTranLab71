package hoangtran.tran.n01613506.lab71;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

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
        ListView listView = view.findViewById(R.id.hoa_listView);

        String[] provinces = getResources().getStringArray(R.array.provinces);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_activated_1, provinces);
        listView.setAdapter(adapter);

        listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        listView.setSelector(android.R.color.holo_blue_dark);

        listView.setOnItemClickListener((parent, view1, position, id) -> {
            listView.setItemChecked(position, true);

            Bundle bundle = new Bundle();
            bundle.putString(getString(R.string.province), provinces[position]);
            bundle.putInt(getString(R.string.index), position + 1);

            getParentFragmentManager().setFragmentResult(getString(R.string.key), bundle);
        });
        return view;
    }
}
