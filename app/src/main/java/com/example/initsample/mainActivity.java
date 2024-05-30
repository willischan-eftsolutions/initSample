package com.example.initsample;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.eftsolutions.apptoappclient.IOnTransCompleteListener;
import com.eftsolutions.apptoappclient.helper.AppToAppClientHelper;
import com.eftsolutions.internalapptoappclient.IOnTerminalInitCompleteListener;
import com.eftsolutions.internalapptoappclient.helper.InternalAppToAppClientHelper;

import org.json.JSONException;
import org.json.JSONObject;

import java.security.Timestamp;

public class mainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button initPos = (Button) findViewById(R.id.initPOSButton);
        Button initKiosk = (Button) findViewById(R.id.initKioskButton);
        Button saleTc = (Button) findViewById(R.id.saleTcButton);
        Button saleEn = (Button) findViewById(R.id.saleEnButton);
        Button saleSys = (Button) findViewById(R.id.saleSysButton);
        Button settle = (Button) findViewById(R.id.settleButton);
        Button enquiry = (Button) findViewById(R.id.enquiryButton);

        IOnTransCompleteListener saleCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Sale Complete Listener:" + s);
                        Toast.makeText(getApplicationContext(),"Sale Completed " + s,Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

        IOnTransCompleteListener settleCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Settlement Complete Listener:" + s);
                        Toast.makeText(getApplicationContext(),"Settlement Completed " + s,Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

        IOnTransCompleteListener enquiryCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Enquiry Complete Listener:" + s);
                        Toast.makeText(getApplicationContext(),"Enquiry Completed " + s,Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

        IOnTransCompleteListener initCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Init Complete Listener:" + s);
                        Toast.makeText(getApplicationContext(),"Init Completed :" + s,Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

        /*
        IOnTransCompleteListener initInternalCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Init Complete Listener:" + s);
                        Toast.makeText(getApplicationContext(),"Init Completed",Toast.LENGTH_LONG).show();
                    }
                });
            }
        };


// internal app2app init
        initInternal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(),"Init Started",Toast.LENGTH_LONG).show();

                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","INIT");
                    msg.put("TOTIME", 30);
                    msg.put("KIOSKMODE","N");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                InternalAppToAppClientHelper.getInstance().initProfile(view.getContext(), packRequestMessage(msg),initCompleteListener);
            }
        });
*/

// normal init
        initPos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(),"Init Started",Toast.LENGTH_LONG).show();

                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","INIT");
                    msg.put("TOTIME", 30);
                    msg.put("KIOSKMODE","N");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                AppToAppClientHelper.getInstance().doTrans(view.getContext(),packRequestMessage(msg),initCompleteListener);
            }
        });

        initKiosk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(),"Init Started",Toast.LENGTH_LONG).show();

                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","INIT");
                    msg.put("TOTIME", 120);
                    msg.put("KIOSKMODE","Y");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                AppToAppClientHelper.getInstance().doTrans(view.getContext(),packRequestMessage(msg),initCompleteListener);
            }
        });


        saleTc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SALE");
                    msg.put("ECRREF", timestamp.substring(timestamp.length()-5));
                    msg.put("AMT","0.1");
                    msg.put("LANG","TC");
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), saleCompleteListener);
            }
        });

        saleEn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SALE");
                    msg.put("ECRREF", timestamp.substring(timestamp.length()-5));
                    msg.put("AMT","0.1");
                    msg.put("LANG","EN");
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), saleCompleteListener);
            }
        });

        saleSys.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SALE");
                    msg.put("ECRREF", timestamp.substring(timestamp.length()-5));
                    msg.put("AMT","0.1");
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), saleCompleteListener);
            }
        });

        settle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SETTLE");
                    msg.put("ACQNAME", "ALL");
                    msg.put("TYPE","OCTOPUS");
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), settleCompleteListener);
            }
        });

        enquiry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","ENQUIRY");
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), enquiryCompleteListener);
            }
        });
    }

    public String packRequestMessage(JSONObject requestMessage){
        Log.e("MAIN", requestMessage.toString());
        return String.format("%s%s",
                BytesUtil.bytes2HexString(EncryptUtils.encryptMD5(requestMessage.toString().getBytes())),
                requestMessage.toString());
    }
}
