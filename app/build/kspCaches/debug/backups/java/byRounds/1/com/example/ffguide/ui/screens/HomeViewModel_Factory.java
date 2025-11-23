package com.example.ffguide.ui.screens;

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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<PointsManager> pointsManagerProvider;

  public HomeViewModel_Factory(Provider<PointsManager> pointsManagerProvider) {
    this.pointsManagerProvider = pointsManagerProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(pointsManagerProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<PointsManager> pointsManagerProvider) {
    return new HomeViewModel_Factory(pointsManagerProvider);
  }

  public static HomeViewModel newInstance(PointsManager pointsManager) {
    return new HomeViewModel(pointsManager);
  }
}
