package br.pucpr.app;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

public class MeuService extends Service {

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d("AppCom", "onStartCommand");

        double primeiro = intent.getDoubleExtra("primeiro", 0.0);
        double segundo = intent.getDoubleExtra("segundo", 0.0);

        double resultado = primeiro + segundo;








        return super.onStartCommand(intent, flags, startId);
    }

    public class LocalBinder extends android.os.Binder {
        public MeuService getService() { return MeuService.this; }
    }

    private final IBinder binder = new LocalBinder();

    @Override public IBinder onBind(Intent intent) {
        // NÃO lance exceção aqui — retorne um Binder
        return binder;
    }

    // Exemplo de método que a Activity pode chamar
    public int somar(int a, int b) { return a + b; }
}
