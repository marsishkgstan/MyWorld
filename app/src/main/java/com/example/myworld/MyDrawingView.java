package com.example.myworld;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

public class MyDrawingView extends View {

    private Paint paint;

    public MyDrawingView(Context context) {
        super(context);
        init();
    }

    public MyDrawingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setAntiAlias(true);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // ===== Градиентный фон =====
        LinearGradient skyGradient = new LinearGradient(
                0, 0,
                0, getHeight(),
                Color.rgb(135, 206, 250), // светло-голубой
                Color.rgb(25, 25, 112),   // темно-синий
                Shader.TileMode.CLAMP
        );

        paint.setShader(skyGradient);
        canvas.drawRect(0, 0, getWidth(), getHeight(), paint);
        paint.setShader(null);

        // ===== Облака =====
        paint.setColor(Color.WHITE);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawOval(300, 100, 500, 180, paint);
        canvas.drawOval(350, 70, 550, 160, paint);
        canvas.drawOval(420, 100, 620, 180, paint);

        // ===== Земля =====
        paint.setColor(Color.GREEN);
        canvas.drawRect(0, 600, getWidth(), getHeight(), paint);

        // ===== Дом =====
        // стены
        paint.setColor(Color.rgb(210, 180, 140));
        canvas.drawRect(200, 350, 500, 600, paint);

        // крыша (треугольник)
        Path roof = new Path();
        roof.moveTo(180, 350);
        roof.lineTo(350, 200);
        roof.lineTo(520, 350);
        roof.close();

        paint.setColor(Color.RED);
        canvas.drawPath(roof, paint);

        // дверь (roundRect)
        paint.setColor(Color.DKGRAY);
        canvas.drawRoundRect(320, 450, 380, 600, 20, 20, paint);

        // ===== Дерево =====
        // ствол
        paint.setColor(Color.rgb(139, 69, 19));
        canvas.drawRect(600, 420, 650, 600, paint);

        // крона
        paint.setColor(Color.GREEN);
        canvas.drawCircle(625, 380, 70, paint);

        // ===== Трава (линии) =====
        paint.setColor(Color.rgb(0, 100, 0));
        paint.setStrokeWidth(5);
        paint.setStyle(Paint.Style.STROKE);
        for (int x = 0; x < getWidth(); x += 40) {
            canvas.drawLine(x, 600, x + 10, 560, paint);
        }
    }
}

