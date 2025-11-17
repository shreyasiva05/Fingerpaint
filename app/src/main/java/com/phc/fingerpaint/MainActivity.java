package com.phc.fingerpaint;
//package name
//importing android applications
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.nex3z.fingerpaintview.FingerPaintView;

//public class for Mainactivity
public class MainActivity extends AppCompatActivity {

    private FingerPaintView fpv;
    private Paint paint;
    //3 static variables for the color
    public static final int BUTTON_RED = 101;
    public static final int BUTTON_BLUE = 102;
    public static final int BUTTON_GREEN = 103;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //using activity_main xml file
        setContentView(R.layout.activity_main);

        // Associate FingerPaintView and buttons
        //finding ids for the buttons
        fpv = findViewById(R.id.fpv);
        RadioGroup radioGroup = findViewById(R.id.radioGroup);
        Button btnClear = findViewById(R.id.btn_clear);

        //creating new paint object
        paint = new Paint();
        //set style
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(20);
        paint.setColor(Color.RED); // Default color
        fpv.setPen(paint);
        //finding id for red radio
        RadioButton red = findViewById(R.id.red);
        red.setId(BUTTON_RED);
        //and setting button red color to the red radio
//finding id for blue radio
        RadioButton rbBlue = findViewById(R.id.blue);
        rbBlue.setId(BUTTON_BLUE);
//finding id for green radio
        RadioButton rbGreen = findViewById(R.id.green);
        rbGreen.setId(BUTTON_GREEN);

        // Handle Radio Button Selection
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                //different cases for red, blue and green
               case BUTTON_RED:
                    paint.setColor(Color.RED);
                    paint.setStrokeWidth(28);
                    break;//break after it is switched to different color
                case BUTTON_BLUE:
                    paint.setColor(Color.BLUE);
                    paint.setStrokeWidth(36);
                    break;
                case BUTTON_GREEN:
                    paint.setColor(Color.GREEN);
                    paint.setStrokeWidth(48);
                    break;
            }
            fpv.setPen(paint);
        });

        // Clear Button Action
        btnClear.setOnClickListener(v -> fpv.clear());
    }
}
