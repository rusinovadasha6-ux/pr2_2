package com.example.myapplication2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private FragmentOne fragmentOne;
    private FragmentTwo fragmentTwo;
    private FragmentThree fragmentThree;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Создаем фрагменты (только один раз!)
        fragmentOne = new FragmentOne();
        fragmentTwo = new FragmentTwo();
        fragmentThree = new FragmentThree();

        // Начальная загрузка
        if (savedInstanceState == null) {
            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            transaction.add(R.id.fragment_container_1, fragmentOne, "fragment1");
            transaction.add(R.id.fragment_container_2, fragmentTwo, "fragment2");
            transaction.add(R.id.fragment_container_3, fragmentThree, "fragment3");
            transaction.commit();
        }

        // Кнопки
        Button btn1 = findViewById(R.id.btn_fragment1);
        Button btn2 = findViewById(R.id.btn_fragment2);
        Button btn3 = findViewById(R.id.btn_fragment3);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moveFragmentToTop(1);
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moveFragmentToTop(2);
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moveFragmentToTop(3);
            }
        });
    }

    private void moveFragmentToTop(int fragmentNumber) {
        FragmentManager fm = getSupportFragmentManager();

        // Получаем текущие фрагменты по тегам
        Fragment f1 = fm.findFragmentByTag("fragment1");
        Fragment f2 = fm.findFragmentByTag("fragment2");
        Fragment f3 = fm.findFragmentByTag("fragment3");

        // Проверяем, какой фрагмент сейчас наверху
        Fragment topFragment = f1;
        String topTag = "fragment1";

        // Определяем, какой фрагмент должен стать наверх
        Fragment fragmentToTop = null;
        String newTopTag = "";

        switch (fragmentNumber) {
            case 1:
                fragmentToTop = f1;
                newTopTag = "fragment1";
                break;
            case 2:
                fragmentToTop = f2;
                newTopTag = "fragment2";
                break;
            case 3:
                fragmentToTop = f3;
                newTopTag = "fragment3";
                break;
        }

        // Если фрагмент уже наверху, ничего не делаем
        if (fragmentToTop == f1) {
            Toast.makeText(this, "Фрагмент 1 уже наверху", Toast.LENGTH_SHORT).show();
            return;
        }

        // Создаем новые фрагменты (важно! создаем новые экземпляры)
        FragmentOne newF1 = new FragmentOne();
        FragmentTwo newF2 = new FragmentTwo();
        FragmentThree newF3 = new FragmentThree();

        FragmentTransaction transaction = fm.beginTransaction();

        // Удаляем все старые фрагменты
        if (f1 != null) transaction.remove(f1);
        if (f2 != null) transaction.remove(f2);
        if (f3 != null) transaction.remove(f3);

        // Добавляем в новом порядке в зависимости от выбранного фрагмента
        if (fragmentNumber == 1) {
            // Фрагмент 1 наверху
            transaction.add(R.id.fragment_container_1, newF1, "fragment1");
            transaction.add(R.id.fragment_container_2, newF2, "fragment2");
            transaction.add(R.id.fragment_container_3, newF3, "fragment3");
            Toast.makeText(this, "Фрагмент 1 перемещен наверх", Toast.LENGTH_SHORT).show();
        }
        else if (fragmentNumber == 2) {
            // Фрагмент 2 наверху
            transaction.add(R.id.fragment_container_1, newF2, "fragment1"); // Новый фрагмент 2 получает тег fragment1
            transaction.add(R.id.fragment_container_2, newF1, "fragment2"); // Новый фрагмент 1 получает тег fragment2
            transaction.add(R.id.fragment_container_3, newF3, "fragment3");
            Toast.makeText(this, "Фрагмент 2 перемещен наверх", Toast.LENGTH_SHORT).show();
        }
        else if (fragmentNumber == 3) {
            // Фрагмент 3 наверху
            transaction.add(R.id.fragment_container_1, newF3, "fragment1"); // Новый фрагмент 3 получает тег fragment1
            transaction.add(R.id.fragment_container_2, newF1, "fragment2");
            transaction.add(R.id.fragment_container_3, newF2, "fragment3");
            Toast.makeText(this, "Фрагмент 3 перемещен наверх", Toast.LENGTH_SHORT).show();
        }

        transaction.commit();

        // Обновляем ссылки на новые фрагменты
        fragmentOne = newF1;
        fragmentTwo = newF2;
        fragmentThree = newF3;
    }
}