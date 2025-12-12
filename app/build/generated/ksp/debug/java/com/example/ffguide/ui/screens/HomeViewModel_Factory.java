package com.example.ffguide.ui.screens;

import com.example.ffguide.data.PointsManager;
import com.example.ffguide.data.UnlockManager;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<PointsManager> pointsManagerProvider;

  private final Provider<UnlockManager> unlockManagerProvider;

  public HomeViewModel_Factory(Provider<PointsManager> pointsManagerProvider,
      Provider<UnlockManager> unlockManagerProvider) {
    this.pointsManagerProvider = pointsManagerProvider;
    this.unlockManagerProvider = unlockManagerProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(pointsManagerProvider.get(), unlockManagerProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<PointsManager> pointsManagerProvider,
      Provider<UnlockManager> unlockManagerProvider) {
    return new HomeViewModel_Factory(pointsManagerProvider, unlockManagerProvider);
  }

  public static HomeViewModel newInstance(PointsManager pointsManager,
      UnlockManager unlockManager) {
    return new HomeViewModel(pointsManager, unlockManager);
  }
}
