package com.example.ffguide.ui.screens;

import com.example.ffguide.data.AdMobManager;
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
public final class MemoryMatchViewModel_Factory implements Factory<MemoryMatchViewModel> {
  private final Provider<AdMobManager> adMobManagerProvider;

  private final Provider<PointsManager> pointsManagerProvider;

  public MemoryMatchViewModel_Factory(Provider<AdMobManager> adMobManagerProvider,
      Provider<PointsManager> pointsManagerProvider) {
    this.adMobManagerProvider = adMobManagerProvider;
    this.pointsManagerProvider = pointsManagerProvider;
  }

  @Override
  public MemoryMatchViewModel get() {
    return newInstance(adMobManagerProvider.get(), pointsManagerProvider.get());
  }

  public static MemoryMatchViewModel_Factory create(Provider<AdMobManager> adMobManagerProvider,
      Provider<PointsManager> pointsManagerProvider) {
    return new MemoryMatchViewModel_Factory(adMobManagerProvider, pointsManagerProvider);
  }

  public static MemoryMatchViewModel newInstance(AdMobManager adMobManager,
      PointsManager pointsManager) {
    return new MemoryMatchViewModel(adMobManager, pointsManager);
  }
}
