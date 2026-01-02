package com.example.lab8;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText rus = findViewById(R.id.inputRus);
        EditText math = findViewById(R.id.input_math);
        EditText social = findViewById(R.id.inputSocial);
        EditText info = findViewById(R.id.input_info);
        EditText chemistry = findViewById(R.id.inputChemistry);
        EditText phys = findViewById(R.id.input_physics);
        EditText lang = findViewById(R.id.inputLang);
        EditText geo = findViewById(R.id.input_geo);

        rus.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        rus.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        rus.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });
        math.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        math.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        math.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });
        social.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        social.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        social.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });
        info.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        info.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        info.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });
        chemistry.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        chemistry.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        chemistry.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });
        phys.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        phys.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        phys.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });
        lang.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        lang.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        lang.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });
        geo.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    if (Integer.parseInt(s.toString()) > 100) {
                        s = "100";
                        geo.setText(s);
                    } else if (Integer.parseInt(s.toString()) < 0) {
                        s = "0";
                        geo.setText(s);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

        });

        Button btn = findViewById(R.id.button);

        btn.setOnClickListener(v -> {
            boolean needAlert = false;

            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Ошибка");
            String message = "";

            if (String.valueOf(rus.getText()).isEmpty()) {
                needAlert = true;
                message += "Поле \"Русский язык\" обязательно к заполнению\n";
            }

            if (String.valueOf(math.getText()).isEmpty()) {
                needAlert = true;
                message += "Поле \"Математика\" обязательно к заполнению\n";
            }

            if (needAlert) {
                builder.setMessage(message);
                builder.show();
            } else {
                int rus_bal = Integer.parseInt(String.valueOf(rus.getText()));
                int math_bal = Integer.parseInt(String.valueOf(math.getText()));
                int social_bal;
                int info_bal;
                int chemistry_bal;
                int phys_bal;
                int lang_bal;
                int geo_bal;


                if (String.valueOf(social.getText()).isEmpty()) {
                    social_bal = 0;
                }
                else {
                    social_bal = Integer.parseInt(String.valueOf(social.getText()));
                }
                if (String.valueOf(info.getText()).isEmpty()) {
                    info_bal = 0;
                }
                else {
                    info_bal = Integer.parseInt(String.valueOf(info.getText()));
                }
                if (String.valueOf(chemistry.getText()).isEmpty()) {
                    chemistry_bal = 0;
                }
                else {
                    chemistry_bal = Integer.parseInt(String.valueOf(chemistry.getText()));
                }
                if (String.valueOf(phys.getText()).isEmpty()) {
                    phys_bal = 0;
                }
                else {
                    phys_bal = Integer.parseInt(String.valueOf(phys.getText()));
                }
                if (String.valueOf(lang.getText()).isEmpty()) {
                    lang_bal = 0;
                }
                else {
                    lang_bal = Integer.parseInt(String.valueOf(lang.getText()));
                }
                if (String.valueOf(geo.getText()).isEmpty()) {
                    geo_bal = 0;
                }
                else {
                    geo_bal = Integer.parseInt(String.valueOf(geo.getText()));
                }

                MediaType JSON = MediaType.get("application/json; charset=utf-8");
                String jsonRequest = String.format("{\"math\":%d,\"inform\":%d,\"social\":%d,\"rus\":%d,\"chemistry\":%d,\"physics\":%d,\"eng\":%d,\"geo\":%d}", math_bal, info_bal, social_bal, rus_bal, chemistry_bal, phys_bal, lang_bal, geo_bal);

                OkHttpClient client = new OkHttpClient();
                RequestBody body = RequestBody.create(jsonRequest, JSON);
                Request.Builder requestBuilder = new Request.Builder().url("https://nti.urfu.ru/ege-calc/json").post(body);
                Request request = requestBuilder.build();

                client.newCall(request).enqueue(new Callback() {
                    @Override
                    public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                        if (!response.isSuccessful()) {
                            runOnUiThread(() -> {
                                Toast.makeText(MainActivity.this,
                                        "Ошибка сервера: " + response.code(), Toast.LENGTH_SHORT).show();
                            });
                            response.close();
                            return;
                        }

                        assert response.body() != null;
                        String responseBody = response.body().string();

                        runOnUiThread(() -> {
                            Gson gson = new Gson();
                            ResponseModels[] specialities = gson.fromJson(responseBody, ResponseModels[].class);

                            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                            builder.setTitle("Подходящие специальности");
                            StringBuilder message = new StringBuilder();

                            if (specialities.length == 0) {
                                message = new StringBuilder("Подходящих специальностей не найдено");
                            }
                            else {
                                for (ResponseModels s: specialities) {
                                    message.append(s.getName()).append("\n");
                                }
                            }

                            builder.setMessage(message);
                            builder.show();
                        });

                        response.close();
                    }

                    @Override
                    public void onFailure(@NonNull Call call, @NonNull IOException e) {
                        runOnUiThread(() -> {
                            Toast.makeText(MainActivity.this, "Нет интернета или сервер недоступен", Toast.LENGTH_LONG).show();
                        });
                    }
                });
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}