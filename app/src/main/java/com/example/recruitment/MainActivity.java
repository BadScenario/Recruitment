package com.example.recruitment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.recruitment.databinding.ActivityMainBinding;
import com.example.recruitment.models.Person;

import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {

    private Person person;
    private static List<Person> personList = new ArrayList<>();
    private ActivityMainBinding binding;
    private ArrayAdapter adapterList;
    String[] roles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.mainToolbar);
        getSupportActionBar().setTitle("ПОДБОР ПЕРСОНАЛА");

        roles = getResources().getStringArray(R.array.roles);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, roles);
        binding.spinnerRoles.setAdapter(adapter);

        binding.saveBTN.setOnClickListener(v -> {
            if (binding.firstNameEV.getText().toString().isEmpty() ||
                    binding.lastNameEV.getText().toString().isEmpty() ||
                    binding.ageET.getText().toString().isEmpty() ||
                    binding.spinnerRoles.getSelectedItemPosition() == 0) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            } else {
                person = new Person(binding.firstNameEV.getText().toString(),
                        binding.lastNameEV.getText().toString(),
                        Integer.parseInt(binding.ageET.getText().toString()), binding.spinnerRoles.getSelectedItem().toString());
                personList.add(person);

                adapterList = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, personList);
                adapterList.notifyDataSetChanged();
                binding.personListLV.setAdapter(adapterList);

                binding.firstNameEV.setText("");
                binding.lastNameEV.setText("");
                binding.ageET.setText("");
                binding.spinnerRoles.setSelection(0);
            }
        });

        binding.personListLV.setOnItemClickListener(((parent, view, position, id) -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Внимание")
                    .setMessage("Удалить сотрудника?")
                    .setCancelable(false)
                    .setNegativeButton("Нет", (DialogInterface, i) -> {
                        DialogInterface.cancel();
                    })
                    .setPositiveButton("Да", (DialogInterface, i) -> {
                        personList.remove(position);
                        adapterList.notifyDataSetChanged();
                    }).create();
            builder.show();
        }));

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        MenuItem item = menu.findItem(R.id.spinnerSort);
        Spinner spinner = (Spinner) item.getActionView();
        roles = getResources().getStringArray(R.array.sort);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, roles);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String roleSort = parent.getItemAtPosition(position).toString();
                sortRole(roleSort);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        return true;
    }
    private void sortRole(String roleSort) {
        if (personList == null || personList.isEmpty()) return;
        ArrayList<Person> sortPerson = new ArrayList<>();
        for (Person e : personList) {
            if (roleSort.equals(e.role)) {
                sortPerson.add(e);
            }
        }
        adapterList = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, sortPerson);
        binding.personListLV.setAdapter(adapterList);
        adapterList.notifyDataSetChanged();

        if (roleSort.equals("Сбросить фильтр")) {
            adapterList = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, personList);
            binding.personListLV.setAdapter(adapterList);
            adapterList.notifyDataSetChanged();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.exit) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}