package ricardosornosa.a2025_2026dam2cpmdmsimulacroe1coches.adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ricardosornosa.a2025_2026dam2cpmdmsimulacroe1coches.R;
import ricardosornosa.a2025_2026dam2cpmdmsimulacroe1coches.models.CocheModel;

public class CocheAdapter extends RecyclerView.Adapter<CocheAdapter.CocheVH> {
    private List<CocheModel> objects;
    private int resource;
    private Context context;

    public CocheAdapter(List<CocheModel> objects, int resource, Context context) {
        this.objects = objects;
        this.resource = resource;
        this.context = context;
    }

    @NonNull
    @Override
    public CocheVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View cocheView = LayoutInflater.from(context).inflate(resource, null);
        RecyclerView.LayoutParams lp = new RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        cocheView.setLayoutParams(lp);
        return new CocheVH(cocheView);
    }

    @Override
    public void onBindViewHolder(@NonNull CocheVH holder, int position) {
        CocheModel c = objects.get(position);
        holder.lblPiloto.setText(c.getPiloto());
        holder.lblModelo.setText(c.getModelo());
        holder.lblVueltas.setText(String.valueOf(c.getVueltasCompletadas()));

        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmarEliminar(holder.getBindingAdapterPosition()).show();
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                modificarCoche(c).show();
            }
        });
    }

    private AlertDialog modificarCoche(CocheModel c) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.alert_update_titulo);
        builder.setCancelable(false);

        View cocheViewAlert = LayoutInflater.from(context).inflate(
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
                                context,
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

        txtPiloto.setText(c.getPiloto());
        txtModelo.setText(c.getModelo());
        txtVueltas.setText(String.valueOf(c.getVueltasCompletadas()));

        builder.setNegativeButton(R.string.cancel, null);
        builder.setPositiveButton(R.string.alert_update_update, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String piloto = txtPiloto.getText().toString();
                String modelo = txtModelo.getText().toString();
                String vueltasS = txtVueltas.getText().toString();

                if (!piloto.isEmpty() && !modelo.isEmpty() &&
                        !vueltasS.isEmpty()) {
                    int vueltas = Integer.parseInt(vueltasS);
                    c.setPiloto(piloto);
                    c.setModelo(modelo);
                    c.setVueltasCompletadas(vueltas);
                    notifyItemChanged(objects.indexOf(c));
                }
            }
        });

        return builder.create();
    }

    private AlertDialog confirmarEliminar(int posicion) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.alert_delete_titulo);
        builder.setCancelable(true);

        builder.setNegativeButton(R.string.cancel, null);
        builder.setPositiveButton(R.string.alert_delete_delete, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                objects.remove(posicion);
                notifyItemRemoved(posicion);
            }
        });

        return builder.create();
    }

    @Override
    public int getItemCount() {
        return objects.size();
    }

    public class CocheVH extends RecyclerView.ViewHolder {
        TextView lblPiloto;
        TextView lblModelo;
        TextView lblVueltas;
        ImageButton btnEliminar;

        public CocheVH(@NonNull View itemView) {
            super(itemView);
            lblPiloto = itemView.findViewById(R.id.lblPilotoCocheViewModel);
            lblModelo = itemView.findViewById(R.id.lblModeloCocheViewModel);
            lblVueltas = itemView.findViewById(R.id.lblVueltasCocheViewModel);
            btnEliminar = itemView.findViewById(R.id.btnEliminarCocheViewModel);
        }
    }
}
