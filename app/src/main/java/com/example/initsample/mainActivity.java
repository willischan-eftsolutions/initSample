package com.example.initsample;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.eftsolutions.apptoappclient.IOnTransCompleteListener;
import com.eftsolutions.apptoappclient.helper.AppToAppClientHelper;
import com.eftsolutions.internalapptoappclient.IOnTerminalInitCompleteListener;
import com.eftsolutions.internalapptoappclient.helper.InternalAppToAppClientHelper;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.OutputStream;
import java.util.Properties;

public class mainActivity extends AppCompatActivity {
    public static final String TAG = "Init Sample";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation (ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_main);
        Button initPos = (Button) findViewById(R.id.initPOSButton);
        Button initKiosk = (Button) findViewById(R.id.initKioskButton);
        Button saleTc = (Button) findViewById(R.id.saleTcButton);
        Button saleEn = (Button) findViewById(R.id.saleEnButton);
        Button saleSys = (Button) findViewById(R.id.saleSysButton);
        Button settle = (Button) findViewById(R.id.settleButton);
        Button enquiry = (Button) findViewById(R.id.enquiryButton);
        Button propUpdate = (Button) findViewById(R.id.update_prop_Button);
        Button wifiOn = (Button) findViewById(R.id.wifi_on_button);
        Button wifiOff = (Button) findViewById(R.id.wifi_off_button);
        EditText oct_ssid = (EditText)findViewById(R.id.input_ssid);
        EditText oct_ssid_pin = (EditText)findViewById(R.id.input_ssid_pin);
        String path = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "CAPA" + File.separator + "eftsolutions.properties" ;
        Button updateDevice = (Button) findViewById(R.id.updateDeviceButton);
        Button getConfig = (Button) findViewById(R.id.getConfigButton);
        Button schemeEnquiry = (Button) findViewById(R.id.schemeEnquiryButton);
        Button reprintButton = (Button) findViewById(R.id.reprintButton);
        CheckBox displayIMG = (CheckBox) findViewById(R.id.checkbox_displayIMG);
//        Button displayImg = (Button) findViewById(R.id.displayImg);

        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(path)) {
            props.load(in);
        } catch (Exception e) {
            Log.e(TAG, "Exception: " + e);
        }
        setTitle("Init Sample (Client ID: " + props.getProperty("SpiralClientid") + ")");

        IOnTransCompleteListener wifiControlCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Sale Complete Listener:" + s);
                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
                            Toast.makeText(getApplicationContext(),"Sale Completed",Toast.LENGTH_LONG).show();
                        else
                            Toast.makeText(getApplicationContext(),"Sale Failed",Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

        IOnTransCompleteListener completeListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Update Device Complete Listener:" + s);
                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
                            Toast.makeText(getApplicationContext(),"Completed",Toast.LENGTH_LONG).show();
                        else
                            Toast.makeText(getApplicationContext(),"Failed",Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

        IOnTransCompleteListener schemeEnquiryCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "scheme Enquiry CompleteListener Complete Listener:" + s);
                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
                            Toast.makeText(getApplicationContext(),"Completed",Toast.LENGTH_LONG).show();
                        else
                            Toast.makeText(getApplicationContext(),"Failed",Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

        IOnTransCompleteListener saleCompleteListener = new IOnTransCompleteListener() {
            @Override
            public void onComplete(String s) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("MAIN", "Sale Complete Listener:" + s);
                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\"")) {
                            Toast.makeText(getApplicationContext(), "Sale Completed", Toast.LENGTH_LONG).show();
                            try {
                                JSONObject jsonObject = new JSONObject(s.substring(32));
                                String lastEcrRef = jsonObject.get("ECRREF").toString();
                                TextView textView = (TextView) findViewById(R.id.reprint_input);
                                textView.setText(lastEcrRef);
                            } catch (JSONException e) {

                            }
                        }
                        else
                            Toast.makeText(getApplicationContext(),"Sale Failed",Toast.LENGTH_LONG).show();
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
                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
                            Toast.makeText(getApplicationContext(),"Settlement Completed",Toast.LENGTH_LONG).show();
                        else
                            Toast.makeText(getApplicationContext(),"Settlement Failed",Toast.LENGTH_LONG).show();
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
                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
                            Toast.makeText(getApplicationContext(),"Enquiry Completed",Toast.LENGTH_LONG).show();
                        else
                            Toast.makeText(getApplicationContext(),"Enquiry Failed",Toast.LENGTH_LONG).show();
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
                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
                            Toast.makeText(getApplicationContext(),"Init Completed",Toast.LENGTH_LONG).show();
                        else
                            Toast.makeText(getApplicationContext(),"Init Failed",Toast.LENGTH_LONG).show();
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
//                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
//                            Toast.makeText(getApplicationContext(),"Init Completed",Toast.LENGTH_LONG).show();
//                        else
//                            Toast.makeText(getApplicationContext(),"Init Failed",Toast.LENGTH_LONG).show();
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
//                        if (s.toUpperCase().contains("\"STATUS\":\"APPROVED\""))
//                            Toast.makeText(getApplicationContext(),"Init Completed",Toast.LENGTH_LONG).show();
//                        else
//                            Toast.makeText(getApplicationContext(),"Init Failed",Toast.LENGTH_LONG).show();
                    }
                });
            }
        };


// internal app2app init
        initInternal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                Toast.makeText(getApplicationContext(),"Init Started",Toast.LENGTH_LONG).show();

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
                InternalAppToAppClientHelper.getInstance().initProfile(view.getContext(), packRequestMessage(msg),initInternalA2ACompleteListener);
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
                EditText text = (EditText)findViewById(R.id.amount_input);
                String inputAmt = "0.1";
                if(!text.getText().toString().isEmpty())
                    inputAmt = text.getText().toString();

                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SALE");
                    msg.put("ECRREF", timestamp.substring(timestamp.length()-5));
                    msg.put("AMT",inputAmt);
                    msg.put("LANG","TC");

                    if(displayIMG.isChecked()) {
                        EditText resId_input = (EditText)findViewById(R.id.resId_input);
                        msg.put("isDisplayImg", true);
                        msg.put("resId", resId_input.getText());
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), saleCompleteListener);
            }
        });

        saleEn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText text = (EditText)findViewById(R.id.amount_input);
                String inputAmt = "0.1";
                if(!text.getText().toString().isEmpty())
                    inputAmt = text.getText().toString();

                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SALE");
                    msg.put("ECRREF", timestamp.substring(timestamp.length()-5));
                    msg.put("AMT",inputAmt);
                    msg.put("LANG","EN");

                    if(displayIMG.isChecked()) {
                        EditText resId_input = (EditText)findViewById(R.id.resId_input);
                        msg.put("isDisplayImg", true);
                        msg.put("resId", resId_input.getText());
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), saleCompleteListener);
            }
        });

        saleSys.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText text = (EditText)findViewById(R.id.amount_input);
                String inputAmt = "0.1";
                if(!text.getText().toString().isEmpty())
                    inputAmt = text.getText().toString();

                JSONObject msg = new JSONObject();
                try {
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SALE");
                    msg.put("ECRREF", timestamp.substring(timestamp.length()-5));
                    msg.put("AMT", inputAmt);

                    if(displayIMG.isChecked()) {
                        EditText resId_input = (EditText)findViewById(R.id.resId_input);
                        msg.put("isDisplayImg", true);
                        msg.put("resId", resId_input.getText());
                    }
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

        // ++ For V3 WIFI control
        wifiOn.setOnClickListener(new View.OnClickListener() {
            //            {"command":"config.set","wifi":"on","ssid":"EFTGroup_Guest","ssidPin":"EFTGroup@14811"}
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
//                    msg.put("command","config.set");
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","config.set");
                    msg.put("wifi","on");
                    msg.put("ssid", oct_ssid.getText());
                    msg.put("ssidPin",oct_ssid_pin.getText());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), wifiControlCompleteListener);
            }
        });

        wifiOff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
//                    msg.put("command","config.set");
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","config.set");
                    msg.put("wifi","off");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), wifiControlCompleteListener);
            }
        });
        // -- For V3 WIFI control

        propUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE,101);

                File file1 = new File(path);

                EditText text = (EditText)findViewById(R.id.Spiral_Cid_input);
                String spiralClientid = text.getText().toString();
                if (!spiralClientid.isEmpty()) {
                    if (spiralClientid.length() != 5)
                        Toast.makeText(getApplicationContext(), "The length of ID must be 5", Toast.LENGTH_LONG).show();
                    else
                        updatePropFile(path, spiralClientid);
                } else {
                    Toast.makeText(getApplicationContext(), "Text Field Empty", Toast.LENGTH_LONG).show();
                }
            }
        });

        updateDevice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","system.upgrade");
                } catch (JSONException e) {
                    e.printStackTrace();
                }

                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), completeListener);
            }
        });

        getConfig.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","config.get");
                } catch (JSONException e) {
                    e.printStackTrace();
                }

                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), completeListener);
            }
        });

        schemeEnquiry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JSONObject msg = new JSONObject();
                try {
                    msg.put("TYPE","OCTOPUS");
                    msg.put("CMD","SCHEME.ENQUIRY");
                } catch (JSONException e) {
                    e.printStackTrace();
                }

                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), schemeEnquiryCompleteListener);
            }
        });

        reprintButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText text = (EditText)findViewById(R.id.reprint_input);
                JSONObject msg = new JSONObject();
                try {
                    msg.put("TYPE","PRINT");
                    msg.put("CMD","PRINTING");
                    msg.put("CONTENT","/sdcard/CAPA/EReceipt/OCTOPUS/" + text.getText() + ".jpg");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), completeListener);
            }
        });

//        displayImg.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                EditText text = (EditText)findViewById(R.id.resId_input);
//                JSONObject msg = new JSONObject();
//                try {
//                    msg.put("TYPE","OCTOPUS");
//                    msg.put("CMD","display.img");
//                    msg.put("resId",text.getText());
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//                AppToAppClientHelper.getInstance().doTrans(view.getContext(), packRequestMessage(msg), completeListener);
//            }
//        });
    }

    public void checkPermission(String permission, int requestCode)
    {
        // Checking if permission is not granted
        if (ContextCompat.checkSelfPermission(mainActivity.this, permission) == PackageManager.PERMISSION_DENIED) {
            ActivityCompat.requestPermissions(mainActivity.this, new String[] { permission }, requestCode);
        }
        else {
//            Toast.makeText(mainActivity.this, "Permission already granted", Toast.LENGTH_SHORT).show();
            Log.e(TAG, "Permission already granted");
        }
    }

    private void updatePropFile (String path, String newClientid) {
        if (checkFileIsExists(new File(path))) {
            Properties props = new Properties();
            try (FileInputStream in = new FileInputStream(path)) {
                props.load(in);
            } catch (Exception e) {
                Log.e(TAG, "Exception: " + e);
            }
            try (OutputStream output = new FileOutputStream(path)) {
                String propsSpiralClientid = props.getProperty("SpiralClientid");
                String propsSpiralApiKey = props.getProperty("SpiralApiKey");
                String propsSftpOctDirectory = props.getProperty("SftpOctDirectory");

                // Update .properties
                props.setProperty("SpiralClientid", replaceLastFive(propsSpiralClientid, newClientid));
                props.setProperty("SpiralApiKey", replaceLastFive(propsSpiralApiKey, newClientid));
                props.setProperty("SftpOctDirectory", replaceLastFive(propsSftpOctDirectory, newClientid));
                props.store(output, null);
                setTitle("Init Sample (Client ID: " + props.getProperty("SpiralClientid") + ")");

                // Make result toast
                String resultString = String.format("SpiralClientid: %s \nSpiralApiKey: %s \nSftpOctDirectory: %s", props.getProperty("SpiralClientid"), props.getProperty("SpiralApiKey"), props.getProperty("SftpOctDirectory"));
                Toast.makeText(getApplicationContext(), "Success!!\n\n" + resultString, Toast.LENGTH_LONG).show();

                // Clear all file in the directory
                File upload = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "com.ocl.arwl" + File.separator + "upload");
                File download = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "com.ocl.arwl" + File.separator + "download");
                deleteRecursive(upload);
                deleteRecursive(download);
                upload.mkdirs();
                download.mkdirs();
            } catch (Exception e) {
                Log.e(TAG, "Exception: " + e);
            }
        } else {

        }
    }

    public void deleteRecursive(File fileOrDirectory) {
        if (fileOrDirectory.isDirectory())
            for (File child : fileOrDirectory.listFiles())
                deleteRecursive(child);

        fileOrDirectory.delete();
    }

    public static String replaceLastFive(String s, String r) {
        int length = s.length();
        //Check whether or not the string contains at least four characters; if not, this method is useless
        if (length < 5) {
            Log.e(TAG, "Error string not long enough");
            return s;
        }
        return s.substring(0, length - 5) + r;
    }

    private boolean checkFileIsExists(File file) {
        if(file.exists()){
            Log.e(TAG, "File exists");
            return true;
        }
        else{
            Log.e(TAG, "File not exists");
            return false;
        }
    }

    public void generateNoteOnSD(Context context, String sFileName, String sBody) {
        try {
            File root = new File(Environment.getExternalStorageDirectory(), "fuck");
            if (!root.exists()) {
                root.mkdirs();
            }
            File gpxfile = new File(root, sFileName + ".properties");
            FileWriter writer = new FileWriter(gpxfile);
            writer.append(sBody);
            writer.flush();
            writer.close();
            Toast.makeText(context, "Saved", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Log.e(TAG, "" + e);
        }
    }

    public String packRequestMessage(JSONObject requestMessage){
        Log.e("MAIN", requestMessage.toString());
        return String.format("%s%s",
                BytesUtil.bytes2HexString(EncryptUtils.encryptMD5(requestMessage.toString().getBytes())),
                requestMessage.toString());
    }
}
