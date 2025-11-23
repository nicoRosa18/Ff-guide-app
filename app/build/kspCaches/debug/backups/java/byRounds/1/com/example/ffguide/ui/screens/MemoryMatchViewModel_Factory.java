package com.example.ffguide.ui.screens;

import com.example.ffguide.data.AdMobManager;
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

  public MemoryMatchViewModel_Factory(Provider<AdMobManager> adMobManagerProvider) {
    this.adMobManagerProvider = adMobManagerProvider;
  }

  @Override
  public MemoryMatchViewModel get() {
    return newInstance(adMobManagerProvider.get());
  }

  public static MemoryMatchViewModel_Factory create(Provider<AdMobManager> adMobManagerProvider) {
    return new MemoryMatchViewModel_Factory(adMobManagerProvider);
  }

  public static MemoryMatchViewModel newInstance(AdMobManager adMobManager) {
    return new MemoryMatchViewModel(adMobManager);
  }
}
