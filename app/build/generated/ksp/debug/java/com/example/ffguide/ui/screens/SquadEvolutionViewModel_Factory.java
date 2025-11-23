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
public final class SquadEvolutionViewModel_Factory implements Factory<SquadEvolutionViewModel> {
  private final Provider<PointsManager> pointsManagerProvider;

  private final Provider<DailyLimitManager> dailyLimitManagerProvider;

  private final Provider<AdMobManager> adMobManagerProvider;

  public SquadEvolutionViewModel_Factory(Provider<PointsManager> pointsManagerProvider,
      Provider<DailyLimitManager> dailyLimitManagerProvider,
      Provider<AdMobManager> adMobManagerProvider) {
    this.pointsManagerProvider = pointsManagerProvider;
    this.dailyLimitManagerProvider = dailyLimitManagerProvider;
    this.adMobManagerProvider = adMobManagerProvider;
  }

  @Override
  public SquadEvolutionViewModel get() {
    return newInstance(pointsManagerProvider.get(), dailyLimitManagerProvider.get(), adMobManagerProvider.get());
  }

  public static SquadEvolutionViewModel_Factory create(
      Provider<PointsManager> pointsManagerProvider,
      Provider<DailyLimitManager> dailyLimitManagerProvider,
      Provider<AdMobManager> adMobManagerProvider) {
    return new SquadEvolutionViewModel_Factory(pointsManagerProvider, dailyLimitManagerProvider, adMobManagerProvider);
  }

  public static SquadEvolutionViewModel newInstance(PointsManager pointsManager,
      DailyLimitManager dailyLimitManager, AdMobManager adMobManager) {
    return new SquadEvolutionViewModel(pointsManager, dailyLimitManager, adMobManager);
  }
}
