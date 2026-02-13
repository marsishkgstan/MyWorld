package com.example.myworld;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

public class DraggableSunView extends View {

    private Paint paint;

    private float sunX = 200;
    private float sunY = 200;
    private float sunRadius = 80;

    private boolean isDragging = false;

    // Конструкторы для XML и кода
    public DraggableSunView(Context context) {
        super(context);
        init();
    }

    public DraggableSunView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(Color.YELLOW);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // рисуем солнце
        canvas.drawCircle(sunX, sunY, sunRadius, paint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float touchX = event.getX();
        float touchY = event.getY();

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                // проверяем, нажали ли на солнце
                float dx = touchX - sunX;
                float dy = touchY - sunY;
                if (dx * dx + dy * dy <= sunRadius * sunRadius) {
                    isDragging = true;
                }
                break;

            case MotionEvent.ACTION_MOVE:
                if (isDragging) {
                    sunX = touchX;
                    sunY = touchY;
                    invalidate(); // перерисовать
                }
                break;

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                isDragging = false;
                break;
        }

        return true; // говорим, что событие обработано
    }
}
