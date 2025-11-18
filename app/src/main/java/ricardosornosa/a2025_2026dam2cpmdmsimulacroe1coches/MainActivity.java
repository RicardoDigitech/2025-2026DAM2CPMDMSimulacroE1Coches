package ricardosornosa.a2025_2026dam2cpmdmsimulacroe1coches;

import android.content.DialogInterface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

import ricardosornosa.a2025_2026dam2cpmdmsimulacroe1coches.adapters.CocheAdapter;
import ricardosornosa.a2025_2026dam2cpmdmsimulacroe1coches.databinding.ActivityMainBinding;
import ricardosornosa.a2025_2026dam2cpmdmsimulacroe1coches.models.CocheModel;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private ArrayList<CocheModel> cocheList;
    private CocheAdapter adapter;
    private RecyclerView.LayoutManager lm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        cocheList = new ArrayList<>();
        adapter = new CocheAdapter(cocheList, R.layout.coche_view_model, this);
        lm = new LinearLayoutManager(this);

        binding.contentMain.contenedorMain.setAdapter(adapter);
        binding.contentMain.contenedorMain.setLayoutManager(lm);

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                crearCoche().show();
            }
        });
    }

    private AlertDialog crearCoche() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.alert_crear_titulo);
        builder.setCancelable(false);

        View cocheViewAlert = LayoutInflater.from(this).inflate(
                R.layout.coche_view_alert, null
        );
        EditText txtPiloto = cocheViewAlert.findViewById(
                R.id.txtPilotoCocheViewAlert
        );
        EditText txtModelo = cocheViewAlert.findViewById(
                R.id.txtModeloCocheViewAlert
        );
        EditText txtVueltas = cocheViewAlert.findViewById(
                R.id.txtVueltasCocheViewAlert
        );
        TextView lblCifras = cocheViewAlert.findViewById(
                R.id.lblCifrasCocheViewAlert
        );
        builder.setView(cocheViewAlert);

        txtVueltas.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                try {
                    String vueltasS = s.toString();
                    int vueltas = Integer.parseInt(vueltasS);
                    lblCifras.setText(String.valueOf(vueltasS.length()));
                    if (vueltas >= 100) {
                        Toast.makeText(
                                MainActivity.this,
                                R.string._99,
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                } catch (Exception ignored) {
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });

        builder.setNegativeButton(R.string.cancel, null);
        builder.setPositiveButton(R.string.create, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String piloto = txtPiloto.getText().toString();
                String modelo = txtModelo.getText().toString();
                String vueltasS = txtVueltas.getText().toString();

                if (!piloto.isEmpty() && !modelo.isEmpty() &&
                        !vueltasS.isEmpty()) {
                    int vueltas = Integer.parseInt(vueltasS);
                    CocheModel c = new CocheModel(piloto, modelo, vueltas);
                    cocheList.add(0, c);
                    adapter.notifyItemInserted(0);
                }
            }
        });

        return builder.create();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(getString(R.string.key_list), cocheList);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ArrayList<CocheModel> auxiliar =
                (ArrayList<CocheModel>) savedInstanceState
                        .getSerializable(getString(R.string.key_list));
        cocheList.addAll(auxiliar);
        adapter.notifyItemRangeInserted(0, cocheList.size());
    }
}