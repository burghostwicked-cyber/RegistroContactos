package hn.ucenm.registrocontactos;

import android.content.Intent;

final class Contacto {
    final String nombre;
    final String correo;
    final String telefono;
    final String categoria;

    Contacto(String nombre, String correo, String telefono, String categoria) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.categoria = categoria;
    }

    Intent escribirEn(Intent intent) {
        return intent.putExtra("nombre", nombre)
                .putExtra("correo", correo)
                .putExtra("telefono", telefono)
                .putExtra("categoria", categoria);
    }

    static Contacto leerDe(Intent intent) {
        return new Contacto(intent.getStringExtra("nombre"), intent.getStringExtra("correo"),
                intent.getStringExtra("telefono"), intent.getStringExtra("categoria"));
    }
}
