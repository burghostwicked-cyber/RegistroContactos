package hn.ucenm.registrocontactos;

import android.os.Bundle;
import android.util.Log;
import androidx.activity.ComponentActivity;

public abstract class ActividadConLog extends ComponentActivity {
    private void registrar(String evento) {
        Log.d("RegistroContactos", getClass().getSimpleName() + "." + evento);
    }

    @Override protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        registrar("onCreate");
    }

    @Override protected void onStart() {
        super.onStart();
        registrar("onStart");
    }

    @Override protected void onResume() {
        super.onResume();
        registrar("onResume");
    }

    @Override protected void onPause() {
        super.onPause();
        registrar("onPause");
    }

    @Override protected void onStop() {
        super.onStop();
        registrar("onStop");
    }

    @Override protected void onRestart() {
        super.onRestart();
        registrar("onRestart");
    }

    @Override protected void onDestroy() {
        super.onDestroy();
        registrar("onDestroy");
    }
}
