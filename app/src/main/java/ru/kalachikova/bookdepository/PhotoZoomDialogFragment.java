package ru.kalachikova.bookdepository;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import java.io.File;

public class PhotoZoomDialogFragment extends DialogFragment {
    private static final String ARG_PHOTO_PATH = "photo_path";

    public static PhotoZoomDialogFragment newInstance(String photoPath) {
        Bundle args = new Bundle();
        args.putString(ARG_PHOTO_PATH, photoPath);
        PhotoZoomDialogFragment fragment = new PhotoZoomDialogFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        String path = requireArguments().getString(ARG_PHOTO_PATH);
        File photoFile = new File(path);

        View v = LayoutInflater.from(getActivity())
                .inflate(R.layout.dialog_photo_zoom, null);
        ImageView imageView = v.findViewById(R.id.dialog_photo_zoom_image);

        if (photoFile.exists()) {
            Bitmap bitmap = PictureUtils.getScaledBitmap(photoFile.getPath(), getActivity());
            imageView.setImageBitmap(bitmap);
        }

        return new AlertDialog.Builder(getActivity())
                .setView(v)
                .setPositiveButton(android.R.string.ok, null)
                .create();
    }
}
