package com.example.ffguide;

import com.example.ffguide.data.AppOpenAdManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class FFGuideApp_MembersInjector implements MembersInjector<FFGuideApp> {
  private final Provider<AppOpenAdManager> appOpenAdManagerProvider;

  public FFGuideApp_MembersInjector(Provider<AppOpenAdManager> appOpenAdManagerProvider) {
    this.appOpenAdManagerProvider = appOpenAdManagerProvider;
  }

  public static MembersInjector<FFGuideApp> create(
      Provider<AppOpenAdManager> appOpenAdManagerProvider) {
    return new FFGuideApp_MembersInjector(appOpenAdManagerProvider);
  }

  @Override
  public void injectMembers(FFGuideApp instance) {
    injectAppOpenAdManager(instance, appOpenAdManagerProvider.get());
  }

  @InjectedFieldSignature("com.example.ffguide.FFGuideApp.appOpenAdManager")
  public static void injectAppOpenAdManager(FFGuideApp instance,
      AppOpenAdManager appOpenAdManager) {
    instance.appOpenAdManager = appOpenAdManager;
  }
}
