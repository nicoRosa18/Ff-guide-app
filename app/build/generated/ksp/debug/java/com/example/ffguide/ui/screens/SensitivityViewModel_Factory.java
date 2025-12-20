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
public final class SensitivityViewModel_Factory implements Factory<SensitivityViewModel> {
  private final Provider<UnlockManager> unlockManagerProvider;

  private final Provider<AdMobManager> adMobManagerProvider;

  public SensitivityViewModel_Factory(Provider<UnlockManager> unlockManagerProvider,
      Provider<AdMobManager> adMobManagerProvider) {
    this.unlockManagerProvider = unlockManagerProvider;
    this.adMobManagerProvider = adMobManagerProvider;
  }

  @Override
  public SensitivityViewModel get() {
    return newInstance(unlockManagerProvider.get(), adMobManagerProvider.get());
  }

  public static SensitivityViewModel_Factory create(Provider<UnlockManager> unlockManagerProvider,
      Provider<AdMobManager> adMobManagerProvider) {
    return new SensitivityViewModel_Factory(unlockManagerProvider, adMobManagerProvider);
  }

  public static SensitivityViewModel newInstance(UnlockManager unlockManager,
      AdMobManager adMobManager) {
    return new SensitivityViewModel(unlockManager, adMobManager);
  }
}
