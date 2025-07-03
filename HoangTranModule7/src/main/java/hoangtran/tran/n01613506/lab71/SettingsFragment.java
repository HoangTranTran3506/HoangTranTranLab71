package hoangtran.tran.n01613506.lab71;

import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class SettingsFragment extends Fragment {
    private TextView clockTextView;
    private TextView indexTextView;
    private Handler handler;
    private Runnable runnable;
    private TextView provinceTextView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        clockTextView = view.findViewById(R.id.hoa_clockTextView);
        provinceTextView = view.findViewById(R.id.hoa_provinceTextView);
        indexTextView = view.findViewById(R.id.hoa_indexTextView);

        startClock();

        getParentFragmentManager().setFragmentResultListener(getString(R.string.key), this, (requestKey, result) -> {
            String province = result.getString(getString(R.string.province));
            int index = result.getInt(getString(R.string.index));

            if (provinceTextView != null) {
                provinceTextView.setText(province);
            }
            if (indexTextView != null) {
                indexTextView.setText(String.valueOf(index));
                assert province != null;
                setIndexColor(province);
            }
        });

        return view;
    }

    private void startClock() {
        handler = new Handler(Looper.getMainLooper());
        runnable = new Runnable() {
            @Override
            public void run() {
                updateClock();
                handler.postDelayed(this, 500);
            }
        };
        handler.post(runnable);
    }

    private void updateClock() {
        SimpleDateFormat sdf = new SimpleDateFormat(getString(R.string.dd_mm_yyyy_hh_mm_ss), Locale.getDefault());
        String currentTime = sdf.format(new Date());
        clockTextView.setText(currentTime);
    }

    private void setIndexColor(String province) {
        int color;
        int provinceIndex = -1;
        String[] provinces = getResources().getStringArray(R.array.provinces);
        for (int i = 0; i < provinces.length; i++) {
            if (provinces[i].equals(province)) {
                provinceIndex = i;
                break;
            }
        }
        switch (provinceIndex) {
            case 0:
                color = Color.RED;
                break;
            case 1:
                color = Color.GREEN;
                break;
            case 2:
                color = Color.BLUE;
                break;
            case 3:
                color = Color.YELLOW;
                break;
            case 4:
                color = Color.MAGENTA;
                break;
            case 5:
                color = Color.CYAN;
                break;
            case 6:
                color = Color.rgb(255, 165, 0);
                break;
            case 7:
                color = Color.rgb(128, 0, 128);
                break;
            case 8:
                color = Color.rgb(0, 128, 0);
                break;
            case 9:
                color = Color.rgb(165, 42, 42);
                break;
            case 10:
                color = Color.rgb(0, 0, 128);
                break;
            case 11:
                color = Color.rgb(128, 128, 128);
                break;
            case 12:
                color = Color.rgb(128, 0, 0);
                break;
            default:
                color = Color.BLACK;
                break;
        }

        indexTextView.setTextColor(color);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
