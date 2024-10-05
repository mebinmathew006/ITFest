package com.example.itfest;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class user_registration extends AppCompatActivity implements JsonResponse{
    final int CAMERA_PIC_REQUEST = 0, GALLERY_CODE = 201;
    public static String encodedImage = "", path = "";

    EditText e1,e2,e3,e4,e5,e6,e7;
    RadioButton r1,r2;
    ImageButton i1;
    Spinner s;
    String fname,lname,place,phone,email,uname,pass,collegeid;
    String[] str,college,college_id;

    private Uri mImageCaptureUri;
    byte[] byteArray = null;
    Button b1;

    public user_registration(String[] str) {
        this.str = str;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_registration);
        e1=(EditText)findViewById(R.id.etf);
        e2=(EditText)findViewById(R.id.etl);
        e3=(EditText)findViewById(R.id.etpl);
        e4=(EditText)findViewById(R.id.etph);
        e6=(EditText)findViewById(R.id.etu);
        e7=(EditText)findViewById(R.id.etpas);
        b1=(Button)findViewById(R.id.btn);
        s=(Spinner)findViewById(R.id.spiii);
        i1=(ImageButton)findViewById(R.id.dfgdfgfdg);
        s.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        collegeid=college_id[i];
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
});
        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) user_registration.this;
        String q = "/view_college" ;
        q = q.replace(" ", "%20");
        JR.execute(q);

        i1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImageOption();
            }
        });
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fname=e1.getText().toString();
                lname=e2.getText().toString();
                place=e3.getText().toString();
                phone=e4.getText().toString();
                uname=e6.getText().toString();
                pass=e7.getText().toString();
                if(fname.equalsIgnoreCase("")||!fname.matches("[A-Za-z]+"))
                {
                    e1.setError("Enter your first name");
                    e1.setFocusable(true);
                }
                else if(lname.equalsIgnoreCase("")||!lname.matches("[A-Za-z]+"))
                {
                    e2.setError("Enter your last name");
                    e2.setFocusable(true);
                }
//                else if(dateob.equalsIgnoreCase("")||!dateob.matches("[0-9\\-0-9\\-0-9]+"))
//                {
//                    lname.setError("Enter your last name");
//                    lname.setFocusable(true);
//                }
//                else if(housename.equalsIgnoreCase(""))
//                {
//                    house.setError("Enter your House name");
//                    house.setFocusable(true);
//                }
                else if(place.equalsIgnoreCase(""))
                {
                    e3.setError("Enter your Place");
                    e3.setFocusable(true);
                }
//                else if(pin.equalsIgnoreCase("")||!pin.matches("[0-9]+"))
//                {
//                    pincode.setError("Enter your Pin code");
//                    pincode.setFocusable(true);
//                }
                else if(phone.equalsIgnoreCase("")|| phone.length()!=10 )
                {
                    e4.setError("Enter Phone number");
                    e4.setFocusable(true);
                }
                else if(email.equalsIgnoreCase("") || !email.matches("[a-zA-Z0-9._-]+@[a-z]+\\.[a-z]+"))
                {
                    e5.setError("Enter your email");
                    e5.setFocusable(true);
                }
                else if(uname.equalsIgnoreCase("")){
                    e6.setError("Enter user name");
                    e6.setFocusable(true);
                }
                else if(pass.equalsIgnoreCase(""))
                {
                    e7.setError("Enter Password");
                    e7.setFocusable(true);
                }
                else
                {
//                    JsonReq JR = new JsonReq();
//                    JR.json_response = (JsonResponse) user_registration.this;
//                    String q = "/user_registration?firstname=" + fname + "&password=" + pass + "&lastname="+lname + "&place="+place +"&phone="+phone+"&email="+email+"&username="+uname ;
//                    q = q.replace(" ", "%20");
//                    JR.execute(q);
                    sendAttach();
                }
            }
        });


    }

    @Override
    public void response(JSONObject jo) {
        try {

            String method = jo.getString("method");
            if (method.equalsIgnoreCase("user_registration")) {

                try {
                    String status = jo.getString("status");
                    Log.d("pearl", status);

                    if (status.equalsIgnoreCase("duplicate")) {
                        Toast.makeText(this, "This username and password is already taken", Toast.LENGTH_SHORT).show();
                    } else if (status.equalsIgnoreCase("success")) {
                        Toast.makeText(getApplicationContext(), "ADDED SUCCESSFULLY", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(getApplicationContext(), login.class));

                    } else {

                        Toast.makeText(getApplicationContext(), " failed.TRY AGAIN!!", Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    // TODO: handle exception
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
                }

                if (method.equalsIgnoreCase("view_college")) {

                    try {


                        String status = jo.getString("status");
                        Log.d("pearl", status);


                        if (status.equalsIgnoreCase("success")) {
                            JSONArray ja1 = (JSONArray) jo.getJSONArray("data");
                            college_id = new String[ja1.length()];
                            college = new String[ja1.length()];


//

                            for (int i = 0; i < ja1.length(); i++) {
                                college_id[i] = ja1.getJSONObject(i).getString("college_id");

                                college[i] = ja1.getJSONObject(i).getString("college");
                                str[i] = ja1.getJSONObject(i).getString("college");

                            }
                            ArrayAdapter<String> adap = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, str);
                            adap.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                            s.setAdapter(adap);

                        }
                    } catch (Exception e) {
                        // TODO: handle exception
                        e.printStackTrace();
                        Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();

                    }
                }
            }
        }catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
//            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }

    }

    private void sendAttach() {
        try {
            SharedPreferences sh = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
            String q = "http://" + sh.getString("ip", "") + "/api/user_registration";
//

            Map<String, byte[]> aa = new HashMap<>();
            aa.put("file",byteArray);
            aa.put("lastname",lname.getBytes());
            aa.put("firstname",fname.getBytes());
            aa.put("place", place.getBytes());
            aa.put("phone", phone.getBytes());
            aa.put("username", uname.getBytes());
            aa.put("password", pass.getBytes());
            aa.put("collegeid", collegeid.getBytes());


            FileUploadAsync fua = new FileUploadAsync(q);
            fua.json_response = (JsonResponse) user_registration.this;
            fua.execute(aa);
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Exception upload : " + e, Toast.LENGTH_SHORT).show();
        }
    }

    private void selectImageOption() {

		/*Android 10+ gallery code
        android:requestLegacyExternalStorage="true"*/

        final CharSequence[] items = {"Choose from files", "Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(user_registration.this);
        builder.setTitle("Take Photo!");
        builder.setItems(items, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int item) {

                if (items[item].equals("Capture Photo")) {
                    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    //intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
                    startActivityForResult(intent, CAMERA_PIC_REQUEST);

                } else if (items[item].equals("Choose from files")) {
                    Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    startActivityForResult(i, GALLERY_CODE);

//                    Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
//                    intent.setType("*/*"); // Set MIME type to all types of files
//                    intent.addCategory(Intent.CATEGORY_OPENABLE);
//                    startActivityForResult(Intent.createChooser(intent, "Select File"), FILE_PICKER_CODE);


                } else if (items[item].equals("Cancel")) {
                    dialog.dismiss();
                }
            }
        });
        builder.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == GALLERY_CODE && resultCode == RESULT_OK && null != data) {

            mImageCaptureUri = data.getData();
            System.out.println("Gallery Image URI : " + mImageCaptureUri);
            //   CropingIMG();

            Uri uri = data.getData();
            Log.d("File Uri", "File Uri: " + uri.toString());
            // Get the path
            //String path = null;
            try {
                path = FileUtils.getPath(this, uri);
                Toast.makeText(getApplicationContext(), "path : " + path, Toast.LENGTH_LONG).show();

                File fl = new File(path);
                int ln = (int) fl.length();

                InputStream inputStream = new FileInputStream(fl);
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] b = new byte[ln];
                int bytesRead = 0;

                while ((bytesRead = inputStream.read(b)) != -1) {
                    bos.write(b, 0, bytesRead);
                }
                inputStream.close();
                byteArray = bos.toByteArray();

                Bitmap bit = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
//                i1.setImageBitmap(bit);

                String str = Base64.encodeToString(byteArray, Base64.DEFAULT);
                encodedImage = str;
            } catch (Exception e) {
                Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
            }
        } else if (requestCode == CAMERA_PIC_REQUEST && resultCode == Activity.RESULT_OK) {

            try {
                Bitmap thumbnail = (Bitmap) data.getExtras().get("data");
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                thumbnail.compress(Bitmap.CompressFormat.JPEG, 100, baos);
//                i1.setImageBitmap(thumbnail);
                byteArray = baos.toByteArray();

                String str = Base64.encodeToString(byteArray, Base64.DEFAULT);
                encodedImage = str;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}