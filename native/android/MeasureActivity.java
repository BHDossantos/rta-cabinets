package com.rtacabinets.measure.preview;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.*;
import java.text.NumberFormat;

public final class MeasureActivity extends Activity {
    private EditText input;
    private Spinner unit;
    private TextView result;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        float density = getResources().getDisplayMetrics().density;
        form.setPadding((int)(24 * density), (int)(56 * density), (int)(24 * density), (int)(32 * density));
        scroll.addView(form);
        form.addView(label("RTA Measure", 28));
        form.addView(label("Convert a measurement", 20));
        unit = new Spinner(this);
        unit.setContentDescription("Input unit");
        unit.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, new String[]{"Inches", "Millimeters"}));
        form.addView(unit);
        input = new EditText(this);
        input.setId(View.generateViewId());
        input.setSingleLine(true);
        input.setHint("Measurement");
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        form.addView(input);
        Button convert = new Button(this);
        convert.setText("Convert");
        convert.setOnClickListener(v -> showResult());
        form.addView(convert);
        result = label("Enter a measurement to convert.", 20);
        result.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        form.addView(result);
        form.addView(label("Measure at more than one point and note obstructions. This tool converts units only. Verify clearances and all dimensions before ordering.", 16));
        setContentView(scroll);
        if (state != null) {
            input.setText(state.getString("measurement", ""));
            unit.setSelection(state.getInt("unit", 0));
            showResult();
        }
    }

    @Override protected void onSaveInstanceState(Bundle state) {
        state.putString("measurement", input.getText().toString());
        state.putInt("unit", unit.getSelectedItemPosition());
        super.onSaveInstanceState(state);
    }

    private TextView label(String value, int size) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setPadding(0, 12, 0, 12);
        return text;
    }

    private void showResult() {
        String raw = input.getText().toString().trim().replace(',', '.');
        String invalid = "Use a positive decimal up to 10,000 mm or its equivalent.";
        if (!raw.matches("[0-9]+(\\.[0-9]+)?")) { result.setText(invalid); return; }
        double value;
        try { value = Double.parseDouble(raw); }
        catch (NumberFormatException e) { result.setText(invalid); return; }
        boolean inches = unit.getSelectedItemPosition() == 0;
        double mm = inches ? value * 25.4 : value;
        if (mm <= 0 || !Double.isFinite(mm) || mm > 10_000) { result.setText(invalid); return; }
        NumberFormat format = NumberFormat.getNumberInstance();
        format.setMaximumFractionDigits(2);
        result.setText(format.format(inches ? mm : mm / 25.4) + (inches ? " mm" : " in"));
    }
}
