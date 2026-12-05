package com.taver;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ImageSpan;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;

public final class LogoTitle {
    public static CharSequence create(Context context) {
        Drawable drawable = context.getResources().getDrawable(R.drawable.taver_telegram_logo);
        drawable.setBounds(0, 0, AndroidUtilities.dp(124), AndroidUtilities.dp(40));
        SpannableString title = new SpannableString(" ");
        title.setSpan(new ImageSpan(drawable, ImageSpan.ALIGN_BOTTOM), 0, 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return title;
    }
}
