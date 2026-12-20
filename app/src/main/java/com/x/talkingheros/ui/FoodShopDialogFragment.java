package com.x.talkingheros.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.x.talkingheros.MainActivity;
import com.x.talkingheros.R;
import com.x.talkingheros.ads.AdConfig;
import com.x.talkingheros.ads.AdManager;
import com.x.talkingheros.game.FoodManager;

/**
 * Port of original FoodBuyView + FoodBuyState + WardrobeHeader:
 * Appears automatically when Chai Wala runs out of food or from Info -> Get Free Food.
 * Lets player watch a Google AdMob Rewarded Video (+10 food) or claim +5 Daily Gift.
 */
public final class FoodShopDialogFragment extends DialogFragment {

    private static final String ARG_OUT_OF_FOOD = "out_of_food";

    private TextView tvFoodCount;
    private Button btnWatchAd;
    private ProgressBar pbWatchAd;
    private View cardDailyBonus;

    public static FoodShopDialogFragment newInstance(boolean outOfFood) {
        FoodShopDialogFragment f = new FoodShopDialogFragment();
        Bundle args = new Bundle();
        args.putBoolean(ARG_OUT_OF_FOOD, outOfFood);
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_food_shop, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog d = getDialog();
        if (d != null && d.getWindow() != null) {
            d.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int maxW = (int) (420f * getResources().getDisplayMetrics().density);
            int width = Math.min(getResources().getDisplayMetrics().widthPixels, maxW);
            d.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        boolean outOfFood = getArguments() != null && getArguments().getBoolean(ARG_OUT_OF_FOOD, false);

        TextView tvTitle = v.findViewById(R.id.tvShopTitle);
        tvTitle.setText(outOfFood ? R.string.out_of_food_title : R.string.get_more_food_title);

        tvFoodCount = v.findViewById(R.id.tvShopFoodCount);
        btnWatchAd = v.findViewById(R.id.btnWatchAdFood);
        pbWatchAd = v.findViewById(R.id.pbWatchAd);
        cardDailyBonus = v.findViewById(R.id.cardDailyBonus);
        Button btnClaimDaily = v.findViewById(R.id.btnClaimDaily);

        v.findViewById(R.id.btnCloseFoodShop).setOnClickListener(view -> dismissAllowingStateLoss());

        refreshState();

        btnWatchAd.setOnClickListener(view -> onWatchAdClicked());
        btnClaimDaily.setOnClickListener(view -> onDailyBonusClicked());
    }

    private void refreshState() {
        MainActivity main = getHostMain();
        if (main == null) return;
        FoodManager fm = main.getFoodManager();
        tvFoodCount.setText(String.valueOf(fm.getFoodCount()));
        cardDailyBonus.setVisibility(fm.canClaimDailyBonus() ? View.VISIBLE : View.GONE);
    }

    private void onWatchAdClicked() {
        MainActivity main = getHostMain();
        if (main == null || main.isFinishing()) return;
        AdManager ads = main.getAdManager();
        if (!ads.isRewardedReady()) {
            ads.preloadRewarded();
            pbWatchAd.setVisibility(View.VISIBLE);
            btnWatchAd.setVisibility(View.INVISIBLE);
            btnWatchAd.postDelayed(() -> {
                if (!isAdded()) return;
                pbWatchAd.setVisibility(View.GONE);
                btnWatchAd.setVisibility(View.VISIBLE);
                if (ads.isRewardedReady()) {
                    launchRewardedAd(main);
                } else {
                    Toast.makeText(main, R.string.ad_not_ready_msg, Toast.LENGTH_SHORT).show();
                }
            }, 1500L);
            return;
        }
        launchRewardedAd(main);
    }

    private void launchRewardedAd(@NonNull MainActivity main) {
        main.getAdManager().showRewarded(main, new AdManager.RewardListener() {
            @Override
            public void onRewardEarned(int foodAmount) {
                if (!isAdded()) return;
                main.onFoodRewardEarned(foodAmount);
                refreshState();
                dismissAllowingStateLoss();
            }

            @Override
            public void onAdClosedWithoutReward() {
                if (!isAdded()) return;
                Toast.makeText(main, R.string.ad_closed_early_msg, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAdNotReady() {
                if (!isAdded()) return;
                Toast.makeText(main, R.string.ad_not_ready_msg, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void onDailyBonusClicked() {
        MainActivity main = getHostMain();
        if (main == null) return;
        int added = main.getFoodManager().claimDailyBonus(AdConfig.DAILY_FREE_FOOD);
        if (added > 0) {
            main.showFoodRewardCelebration(added, false);
            refreshState();
            dismissAllowingStateLoss();
        }
    }

    @Nullable
    private MainActivity getHostMain() {
        return (getActivity() instanceof MainActivity) ? (MainActivity) getActivity() : null;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        return dialog;
    }
}
