package com.example.initsample;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import com.eftsolutions.internalapptoappclient.IOnTerminalInitCompleteListener;
import com.eftsolutions.internalapptoappclient.helper.InternalAppToAppClientHelper;

public class mainActivity extends AppCompatActivity {
    private IOnTerminalInitCompleteListener initCompleteListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button init = (Button) findViewById(R.id.initButton);

        IOnTerminalInitCompleteListener initCompleteListener = new IOnTerminalInitCompleteListener() {
            @Override
            public void onComplete(String s) {
                Log.e("MAIN", "Init Complete Listener:" + s);
            }
        };

        init.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                InternalAppToAppClientHelper.getInstance().initProfile(view.getContext(),"1231902830913",initCompleteListener);
            }
        });
    }
}
