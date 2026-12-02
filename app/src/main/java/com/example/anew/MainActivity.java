package com.example.anew;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spLanguage, spSize;

    TextView txtTitle, txtLanguageLabel, txtSizeLabel;
    TextView txtLessonTitle, txtContent;

    SharedPreferences preferences;

    int selectedLanguage;
    int selectedSize;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML elements
        spLanguage = findViewById(R.id.spLanguage);
        spSize = findViewById(R.id.spSize);

        txtTitle = findViewById(R.id.txtTitle);
        txtLanguageLabel = findViewById(R.id.txtLanguageLabel);
        txtSizeLabel = findViewById(R.id.txtSizeLabel);
        txtLessonTitle = findViewById(R.id.txtLessonTitle);
        txtContent = findViewById(R.id.txtContent);

        // Initialize SharedPreferences
        preferences = getSharedPreferences(
                "UserSettings", MODE_PRIVATE);

        // Retrieve saved preferences
        selectedLanguage = preferences.getInt("language", 0);
        selectedSize = preferences.getInt("textSize", 1);

        // Language options
        String[] languages = {"العربية", "English"};

        ArrayAdapter<String> languageAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item,
                        languages);

        languageAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spLanguage.setAdapter(languageAdapter);

        // Text size options
        String[] sizes = {"Small", "Medium", "Large"};

        ArrayAdapter<String> sizeAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item,
                        sizes);

        sizeAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spSize.setAdapter(sizeAdapter);

        // Restore saved selections
        spLanguage.setSelection(selectedLanguage);
        spSize.setSelection(selectedSize);

        // Display saved settings
        updateInterface();

        // Language selection listener
        spLanguage.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        selectedLanguage = position;

                        preferences.edit()
                                .putInt("language", selectedLanguage)
                                .apply();

                        updateInterface();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        // Text size selection listener
        spSize.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        selectedSize = position;

                        preferences.edit()
                                .putInt("textSize", selectedSize)
                                .apply();

                        updateInterface();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });
    }

    // Update application language and text size
    private void updateInterface() {

        if (selectedLanguage == 0) {

            txtTitle.setText("التعلم الذكي");
            txtLanguageLabel.setText("اختر اللغة");
            txtSizeLabel.setText("حجم النص");
            txtLessonTitle.setText("مقدمة في البرمجة");

            txtContent.setText(
                    "البرمجة هي عملية كتابة مجموعة من التعليمات " +
                            "التي تخبر الحاسوب بكيفية تنفيذ المهام. " +
                            "تساعد البرمجة على تطوير التطبيقات والمواقع " +
                            "وحل المشكلات باستخدام التكنولوجيا."
            );

        } else {

            txtTitle.setText("Smart Learning");
            txtLanguageLabel.setText("Select Language");
            txtSizeLabel.setText("Text Size");
            txtLessonTitle.setText("Introduction to Programming");

            txtContent.setText(
                    "Programming is the process of writing " +
                            "instructions that tell a computer how to " +
                            "perform tasks. Programming helps us develop " +
                            "applications, websites and solve problems " +
                            "using technology."
            );
        }

        // Apply selected text size
        float[] textSizes = {14f, 18f, 24f};

        txtContent.setTextSize(textSizes[selectedSize]);
    }
}
