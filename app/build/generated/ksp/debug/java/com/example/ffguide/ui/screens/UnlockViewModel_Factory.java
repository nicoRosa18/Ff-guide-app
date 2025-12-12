package com.example.ffguide.ui.screens;

import com.example.ffguide.data.AdMobManager;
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
public final class UnlockViewModel_Factory implements Factory<UnlockViewModel> {
  private final Provider<UnlockManager> unlockManagerProvider;

  private final Provider<AdMobManager> adMobManagerProvider;

  public UnlockViewModel_Factory(Provider<UnlockManager> unlockManagerProvider,
      Provider<AdMobManager> adMobManagerProvider) {
    this.unlockManagerProvider = unlockManagerProvider;
    this.adMobManagerProvider = adMobManagerProvider;
  }

  @Override
  public UnlockViewModel get() {
    return newInstance(unlockManagerProvider.get(), adMobManagerProvider.get());
  }

  public static UnlockViewModel_Factory create(Provider<UnlockManager> unlockManagerProvider,
      Provider<AdMobManager> adMobManagerProvider) {
    return new UnlockViewModel_Factory(unlockManagerProvider, adMobManagerProvider);
  }

  public static UnlockViewModel newInstance(UnlockManager unlockManager,
      AdMobManager adMobManager) {
    return new UnlockViewModel(unlockManager, adMobManager);
  }
}
