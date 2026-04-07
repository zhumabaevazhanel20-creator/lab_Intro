package com.example.lab_intro;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MyFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my, container, false);

        EditText etInput = view.findViewById(R.id.et_input);
        Button btnClick = view.findViewById(R.id.btn_click);
        TextView tvResult = view.findViewById(R.id.tv_result);

        btnClick.setOnClickListener(v -> {
            String text = etInput.getText().toString();
            if (text.isEmpty()) {
                tvResult.setText("Пожалуйста, введите текст");
            } else {
                tvResult.setText("Вы ввели: " + text);
            }
        });

        return view;
    }
}