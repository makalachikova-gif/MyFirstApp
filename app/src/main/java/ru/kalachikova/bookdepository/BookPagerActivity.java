package ru.kalachikova.bookdepository;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.List;
import java.util.UUID;

public class BookPagerActivity extends AppCompatActivity {

    private static final String EXTRA_BOOK_ID = "ru.kalachikova.bookdepository.book_id";
    private ViewPager2 mViewPager;
    private List<Book> mBooks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_pager);

        UUID bookId = (UUID) getIntent().getSerializableExtra(EXTRA_BOOK_ID);
        mBooks = BookLab.get(this).getBooks();
        if (mBooks.isEmpty()) {
            finish(); // или показать сообщение об ошибке
        }

        mViewPager = findViewById(R.id.activity_book_pager_view_pager);
        mViewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                return BookFragment.newInstance(mBooks.get(position).getId());
            }

            @Override
            public int getItemCount() {
                return mBooks.size();
            }
        });

        // Установим нужную страницу
        for (int i = 0; i < mBooks.size(); i++) {
            if (mBooks.get(i).getId().equals(bookId)) {
                mViewPager.setCurrentItem(i);
                break;
            }
        }
    }

    public static Intent newIntent(Context packageContext, UUID bookId) {
        Intent intent = new Intent(packageContext, BookPagerActivity.class);
        intent.putExtra(EXTRA_BOOK_ID, bookId);
        return intent;
    }
}
