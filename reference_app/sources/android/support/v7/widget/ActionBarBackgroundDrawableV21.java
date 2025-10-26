package android.support.v7.widget;

import android.annotation.TargetApi;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;

@TargetApi(21)
@RequiresApi(21)
class ActionBarBackgroundDrawableV21 extends ActionBarBackgroundDrawable {
    public ActionBarBackgroundDrawableV21(ActionBarContainer actionBarContainer) {
        super(actionBarContainer);
    }

    public void getOutline(@NonNull Outline outline) {
        Drawable drawable;
        if (this.mContainer.mIsSplit) {
            if (this.mContainer.mSplitBackground != null) {
                drawable = this.mContainer.mSplitBackground;
            } else {
                return;
            }
        } else if (this.mContainer.mBackground != null) {
            drawable = this.mContainer.mBackground;
        } else {
            return;
        }
        drawable.getOutline(outline);
    }
}
