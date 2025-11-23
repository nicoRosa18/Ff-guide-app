package com.example.ffguide.data;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class DailyRewardManager_Factory implements Factory<DailyRewardManager> {
  private final Provider<Context> contextProvider;

  private final Provider<PointsManager> pointsManagerProvider;

  public DailyRewardManager_Factory(Provider<Context> contextProvider,
      Provider<PointsManager> pointsManagerProvider) {
    this.contextProvider = contextProvider;
    this.pointsManagerProvider = pointsManagerProvider;
  }

  @Override
  public DailyRewardManager get() {
    return newInstance(contextProvider.get(), pointsManagerProvider.get());
  }

  public static DailyRewardManager_Factory create(Provider<Context> contextProvider,
      Provider<PointsManager> pointsManagerProvider) {
    return new DailyRewardManager_Factory(contextProvider, pointsManagerProvider);
  }

  public static DailyRewardManager newInstance(Context context, PointsManager pointsManager) {
    return new DailyRewardManager(context, pointsManager);
  }
}
