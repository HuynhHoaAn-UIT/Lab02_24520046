package com.example.th5;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends Activity {
    // Bốn hình món ăn nằm trong res/drawable, không cần Internet.
    private final int[] images = {R.drawable.pizza, R.drawable.burger,
        R.drawable.noodles, R.drawable.sushi};
    private final String[] imageNames = {"Pizza", "Burger", "Mì ramen", "Sushi"};
    private final ArrayList<Food> foods = new ArrayList<>();

    static class Food {
        String name;
        int image;
        boolean promotion;
        Food(String name, int image, boolean promotion) {
            this.name = name;
            this.image = image;
            this.promotion = promotion;
        }
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(12), dp(12), dp(12), dp(8));
        root.setBackgroundColor(Color.WHITE);

        TextView header = new TextView(this);
        header.setText("24520046 | Food management");
        header.setTextColor(Color.WHITE);
        header.setTextSize(20);
        header.setPadding(dp(12), dp(12), dp(12), dp(12));
        header.setBackgroundColor(Color.rgb(0, 128, 0));
        root.addView(header);

        EditText name = new EditText(this);
        name.setHint("Tên món ăn");
        name.setSingleLine(true);
        root.addView(name);

        // Spinner chọn một trong bốn hình có sẵn.
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        TextView label = new TextView(this);
        label.setText("Chọn hình: ");
        row.addView(label);
        Spinner spinner = new Spinner(this);
        ArrayAdapter<String> choices = new ArrayAdapter<>(this,
            android.R.layout.simple_spinner_item, imageNames);
        choices.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(choices);
        row.addView(spinner, new LinearLayout.LayoutParams(0, dp(48), 1));
        ImageView preview = new ImageView(this);
        preview.setScaleType(ImageView.ScaleType.FIT_CENTER);
        preview.setImageResource(images[0]);
        row.addView(preview, new LinearLayout.LayoutParams(dp(58), dp(48)));
        root.addView(row);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                preview.setImageResource(images[pos]);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        CheckBox promotion = new CheckBox(this);
        promotion.setText("Khuyến mãi");
        root.addView(promotion);
        Button add = new Button(this);
        add.setText("Thêm món ăn");
        root.addView(add);

        // Dữ liệu mẫu: mở ứng dụng là có hình món ăn ngay.
        if (state != null && state.containsKey("names")) {
            ArrayList<String> names = state.getStringArrayList("names");
            int[] savedImages = state.getIntArray("images");
            boolean[] promotions = state.getBooleanArray("promotions");
            if (names != null && savedImages != null && promotions != null) {
                for (int i = 0; i < names.size(); i++)
                    foods.add(new Food(names.get(i), savedImages[i], promotions[i]));
            }
        } else {
            for (int i = 0; i < images.length; i++)
                foods.add(new Food(imageNames[i], images[i], i == 0 || i == 2));
        }

        // GridView hiển thị danh sách món ăn theo hai cột.
        GridView grid = new GridView(this);
        grid.setNumColumns(2);
        grid.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
        grid.setHorizontalSpacing(dp(8));
        grid.setVerticalSpacing(dp(8));
        root.addView(grid, new LinearLayout.LayoutParams(-1, 0, 1));
        FoodAdapter adapter = new FoodAdapter();
        grid.setAdapter(adapter);
        setContentView(root);

        // Khi bấm Thêm: tạo Food và báo adapter cập nhật giao diện.
        add.setOnClickListener(v -> {
            String value = name.getText().toString().trim();
            if (value.isEmpty()) {
                name.setError("Nhập tên món ăn");
                return;
            }
            foods.add(new Food(value, images[spinner.getSelectedItemPosition()], promotion.isChecked()));
            adapter.notifyDataSetChanged();
            name.setText("");
            promotion.setChecked(false);
            ((android.view.inputmethod.InputMethodManager) getSystemService(INPUT_METHOD_SERVICE))
                .hideSoftInputFromWindow(name.getWindowToken(), 0);
            name.clearFocus();
            grid.smoothScrollToPosition(foods.size() - 1);
        });
    }

    @Override protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        ArrayList<String> names = new ArrayList<>();
        int[] savedImages = new int[foods.size()];
        boolean[] promotions = new boolean[foods.size()];
        for (int i = 0; i < foods.size(); i++) {
            Food food = foods.get(i);
            names.add(food.name);
            savedImages[i] = food.image;
            promotions[i] = food.promotion;
        }
        out.putStringArrayList("names", names);
        out.putIntArray("images", savedImages);
        out.putBooleanArray("promotions", promotions);
    }

    // Adapter nối dữ liệu Food với từng ô GridView.
    private class FoodAdapter extends BaseAdapter {
        @Override public int getCount() { return foods.size(); }
        @Override public Food getItem(int position) { return foods.get(position); }
        @Override public long getItemId(int position) { return position; }
        @Override public View getView(int position, View recycled, ViewGroup parent) {
            Food food = getItem(position);
            LinearLayout tile = new LinearLayout(MainActivity.this);
            tile.setOrientation(LinearLayout.VERTICAL);
            tile.setGravity(Gravity.CENTER);
            tile.setPadding(dp(6), dp(6), dp(6), dp(8));
            tile.setBackgroundColor(Color.rgb(245, 245, 245));

            ImageView image = new ImageView(MainActivity.this);
            image.setImageResource(food.image);
            image.setContentDescription(food.name);
            image.setScaleType(ImageView.ScaleType.FIT_CENTER);
            tile.addView(image, new LinearLayout.LayoutParams(-1, dp(118)));

            TextView title = new TextView(MainActivity.this);
            title.setText(food.name + (food.promotion ? " ★" : ""));
            title.setTextSize(16);
            title.setGravity(Gravity.CENTER);
            title.setTextColor(Color.DKGRAY);
            tile.addView(title);
            return tile;
        }
    }
    private int dp(int n) { return (int) (n * getResources().getDisplayMetrics().density + 0.5f); }
}
