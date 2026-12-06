package hn.ucenm.registrocontactos;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends ActividadConLog {
    public static class Registros extends ViewModel {
        final ArrayList<Contacto> contactos = new ArrayList<>();
    }

    private EditText nombre;
    private EditText correo;
    private EditText telefono;
    private Spinner categoria;
    private TextView vacio;
    private RecyclerView lista;
    private Registros registros;
    private ContactoAdapter adaptador;

    private final ActivityResultLauncher<Intent> confirmar = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), resultado -> {
                Intent datos = resultado.getData();
                if (resultado.getResultCode() != RESULT_OK || datos == null) {
                    return;
                }

                registros.contactos.add(Contacto.leerDe(datos));
                int posicion = registros.contactos.size() - 1;
                adaptador.notifyItemInserted(posicion);
                vacio.setVisibility(View.GONE);
                lista.scrollToPosition(posicion);
                nombre.setText("");
                correo.setText("");
                telefono.setText("");
                categoria.setSelection(0);
            });

    @Override protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        setContentView(R.layout.activity_main);
        nombre = findViewById(R.id.nombre);
        correo = findViewById(R.id.correo);
        telefono = findViewById(R.id.telefono);
        categoria = findViewById(R.id.categoria);
        vacio = findViewById(R.id.vacio);
        lista = findViewById(R.id.lista);

        registros = new ViewModelProvider(this).get(Registros.class);
        adaptador = new ContactoAdapter(registros.contactos);
        lista.setLayoutManager(new LinearLayoutManager(this));
        lista.setAdapter(adaptador);
        vacio.setVisibility(registros.contactos.isEmpty() ? View.VISIBLE : View.GONE);
        findViewById(R.id.revisar).setOnClickListener(v -> revisar());
    }

    private void revisar() {
        String valorNombre = nombre.getText().toString().trim();
        String valorCorreo = correo.getText().toString().trim();
        String valorTelefono = telefono.getText().toString().trim();
        TextView opcion = (TextView) categoria.getSelectedView();

        nombre.setError(valorNombre.isEmpty() ? "Escribe el nombre" : null);
        correo.setError(valorCorreo.isEmpty() ? "Escribe el correo" :
                !Patterns.EMAIL_ADDRESS.matcher(valorCorreo).matches() ? "Escribe un correo válido" : null);
        telefono.setError(valorTelefono.isEmpty() ? "Escribe el teléfono" :
                !valorTelefono.matches("[0-9]{8}") ? "Escribe exactamente 8 dígitos" : null);
        boolean sinCategoria = categoria.getSelectedItemPosition() == 0;
        opcion.setError(sinCategoria ? "Selecciona una categoría" : null);

        for (EditText campo : new EditText[]{nombre, correo, telefono}) {
            if (campo.getError() != null) {
                campo.requestFocus();
                return;
            }
        }
        if (sinCategoria) {
            categoria.requestFocus();
            categoria.announceForAccessibility("Selecciona una categoría");
            return;
        }

        Contacto contacto = new Contacto(valorNombre, valorCorreo, valorTelefono,
                categoria.getSelectedItem().toString());
        confirmar.launch(contacto.escribirEn(new Intent(this, ConfirmacionActivity.class)));
    }
}
