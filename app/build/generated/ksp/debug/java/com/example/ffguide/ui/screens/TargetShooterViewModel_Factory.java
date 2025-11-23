package com.example.ffguide.ui.screens;

import com.example.ffguide.data.AdMobManager;
import com.example.ffguide.data.DailyLimitManager;
import com.example.ffguide.data.PointsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class TargetShooterViewModel_Factory implements Factory<TargetShooterViewModel> {
  private final Provider<DailyLimitManager> dailyLimitManagerProvider;

  private final Provider<PointsManager> pointsManagerProvider;

  private final Provider<AdMobManager> adMobManagerProvider;

  public TargetShooterViewModel_Factory(Provider<DailyLimitManager> dailyLimitManagerProvider,
      Provider<PointsManager> pointsManagerProvider, Provider<AdMobManager> adMobManagerProvider) {
    this.dailyLimitManagerProvider = dailyLimitManagerProvider;
    this.pointsManagerProvider = pointsManagerProvider;
    this.adMobManagerProvider = adMobManagerProvider;
  }

  @Override
  public TargetShooterViewModel get() {
    return newInstance(dailyLimitManagerProvider.get(), pointsManagerProvider.get(), adMobManagerProvider.get());
  }

  public static TargetShooterViewModel_Factory create(
      Provider<DailyLimitManager> dailyLimitManagerProvider,
      Provider<PointsManager> pointsManagerProvider, Provider<AdMobManager> adMobManagerProvider) {
    return new TargetShooterViewModel_Factory(dailyLimitManagerProvider, pointsManagerProvider, adMobManagerProvider);
  }

  public static TargetShooterViewModel newInstance(DailyLimitManager dailyLimitManager,
      PointsManager pointsManager, AdMobManager adMobManager) {
    return new TargetShooterViewModel(dailyLimitManager, pointsManager, adMobManager);
  }
}
