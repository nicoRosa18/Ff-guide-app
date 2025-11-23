package com.example.ffguide.ui.screens;

import com.example.ffguide.data.AdMobManager;
import com.example.ffguide.data.LootCrateManager;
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
public final class LootCrateViewModel_Factory implements Factory<LootCrateViewModel> {
  private final Provider<LootCrateManager> lootCrateManagerProvider;

  private final Provider<PointsManager> pointsManagerProvider;

  private final Provider<AdMobManager> adMobManagerProvider;

  public LootCrateViewModel_Factory(Provider<LootCrateManager> lootCrateManagerProvider,
      Provider<PointsManager> pointsManagerProvider, Provider<AdMobManager> adMobManagerProvider) {
    this.lootCrateManagerProvider = lootCrateManagerProvider;
    this.pointsManagerProvider = pointsManagerProvider;
    this.adMobManagerProvider = adMobManagerProvider;
  }

  @Override
  public LootCrateViewModel get() {
    return newInstance(lootCrateManagerProvider.get(), pointsManagerProvider.get(), adMobManagerProvider.get());
  }

  public static LootCrateViewModel_Factory create(
      Provider<LootCrateManager> lootCrateManagerProvider,
      Provider<PointsManager> pointsManagerProvider, Provider<AdMobManager> adMobManagerProvider) {
    return new LootCrateViewModel_Factory(lootCrateManagerProvider, pointsManagerProvider, adMobManagerProvider);
  }

  public static LootCrateViewModel newInstance(LootCrateManager lootCrateManager,
      PointsManager pointsManager, AdMobManager adMobManager) {
    return new LootCrateViewModel(lootCrateManager, pointsManager, adMobManager);
  }
}
