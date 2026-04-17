package ru.kalachikova.backgrounddemo;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

public class NotificationDemoActivity extends AppCompatActivity {
    private static final String CHANNEL_ID = "demo_channel";
    private static final String CHANNEL_NAME = "Демонстрационный канал";
    private static final int NOTIFICATION_ID = 1001;

    private NotificationManager mNotificationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification_demo);
        mNotificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        // Создаём канал уведомлений (для Android 8.0+)
        createNotificationChannel();
        initButtons();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            channel.setDescription("Канал для демонстрации уведомлений");
            mNotificationManager.createNotificationChannel(channel);
        }
    }

    private void initButtons() {
        Button simpleButton = findViewById(R.id.simple_notification_button);
        Button actionButton = findViewById(R.id.action_notification_button);
        Button progressButton = findViewById(R.id.progress_notification_button);
        Button bigTextButton = findViewById(R.id.big_text_notification_button);
        Button cancelButton = findViewById(R.id.cancel_notification_button);

        simpleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSimpleNotification();
            }
        });

        actionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showActionNotification();
            }
        });

        progressButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showProgressNotification();
            }
        });

        bigTextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBigTextNotification();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mNotificationManager.cancel(NOTIFICATION_ID);
            }
        });
    }

    private void showSimpleNotification() {
        // Создаём Intent для открытия приложения при нажатии
        Intent intent = new Intent(this, NotificationDemoActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Простое уведомление")
                .setContentText("Это пример простого уведомления")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        mNotificationManager.notify(NOTIFICATION_ID, builder.build());
    }

    private void showActionNotification() {
        // Intent для кнопки "OK"
        Intent okIntent = new Intent(this, NotificationDemoActivity.class);
        okIntent.putExtra("action", "OK");
        PendingIntent okPendingIntent = PendingIntent.getActivity(
                this, 1, okIntent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Intent для кнопки "Отмена" (просто закрывает уведомление)
        Intent cancelIntent = new Intent(this, NotificationDemoActivity.class);
        cancelIntent.putExtra("action", "CANCEL");
        PendingIntent cancelPendingIntent = PendingIntent.getActivity(
                this, 2, cancelIntent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Уведомление с действиями")
                .setContentText("Выберите действие")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .addAction(android.R.drawable.ic_menu_more, "OK", okPendingIntent)
                .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Отмена", cancelPendingIntent)
                .setAutoCancel(true);

        mNotificationManager.notify(NOTIFICATION_ID, builder.build());
    }

    private void showProgressNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Загрузка файла")
                .setContentText("Идёт загрузка...")
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setProgress(100, 0, false);

        mNotificationManager.notify(NOTIFICATION_ID, builder.build());

        // Эмулируем прогресс
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                updateProgress(30);
            }
        }, 1000);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                updateProgress(60);
            }
        }, 2000);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                updateProgress(100);
                showProgressComplete();
            }
        }, 3000);
    }

    private void updateProgress(int progress) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Загрузка файла")
                .setContentText("Загружено " + progress + "%")
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setProgress(100, progress, false);

        mNotificationManager.notify(NOTIFICATION_ID, builder.build());
    }

    private void showProgressComplete() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Загрузка завершена")
                .setContentText("Файл успешно загружен")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setProgress(0, 0, false)
                .setAutoCancel(true);

        mNotificationManager.notify(NOTIFICATION_ID, builder.build());
    }

    private void showBigTextNotification() {
        String longText = "Это очень длинный текст уведомления. " +
                "Обычное уведомление показывает только первую строку, " +
                "но если использовать BigTextStyle, можно показать весь текст. " +
                "Пользователь может развернуть уведомление, чтобы увидеть полное содержимое. " +
                "Это полезно для отображения подробных сообщений, логов или ошибок.";

        NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle()
                .bigText(longText)
                .setBigContentTitle("Большое уведомление")
                .setSummaryText("Дополнительная информация");

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Уведомление с большим текстом")
                .setContentText(longText.substring(0, 50) + "...")
                .setStyle(bigTextStyle)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        mNotificationManager.notify(NOTIFICATION_ID, builder.build());
    }
}

