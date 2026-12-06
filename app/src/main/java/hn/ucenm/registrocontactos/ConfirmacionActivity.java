package hn.ucenm.registrocontactos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class ConfirmacionActivity extends ActividadConLog {
    @Override protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        setContentView(R.layout.activity_confirmacion);
        Contacto contacto = Contacto.leerDe(getIntent());

        TextView datos = findViewById(R.id.datos);
        datos.setText(getString(R.string.detalles, contacto.nombre, contacto.correo,
                contacto.telefono, contacto.categoria));

        findViewById(R.id.volver).setOnClickListener(v -> finish());
        findViewById(R.id.confirmar).setOnClickListener(v -> {
            v.setEnabled(false);
            setResult(RESULT_OK, contacto.escribirEn(new Intent()));
            finish();
        });
    }
}
