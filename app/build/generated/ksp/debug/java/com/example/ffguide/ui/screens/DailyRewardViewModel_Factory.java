package com.example.ffguide.ui.screens;

import com.example.ffguide.data.DailyRewardManager;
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
public final class DailyRewardViewModel_Factory implements Factory<DailyRewardViewModel> {
  private final Provider<DailyRewardManager> dailyRewardManagerProvider;

  public DailyRewardViewModel_Factory(Provider<DailyRewardManager> dailyRewardManagerProvider) {
    this.dailyRewardManagerProvider = dailyRewardManagerProvider;
  }

  @Override
  public DailyRewardViewModel get() {
    return newInstance(dailyRewardManagerProvider.get());
  }

  public static DailyRewardViewModel_Factory create(
      Provider<DailyRewardManager> dailyRewardManagerProvider) {
    return new DailyRewardViewModel_Factory(dailyRewardManagerProvider);
  }

  public static DailyRewardViewModel newInstance(DailyRewardManager dailyRewardManager) {
    return new DailyRewardViewModel(dailyRewardManager);
  }
}
