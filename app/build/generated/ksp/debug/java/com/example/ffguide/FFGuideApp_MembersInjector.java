package com.example.ffguide;

import com.example.ffguide.data.AppOpenAdManager;
import com.example.ffguide.data.LanguageManager;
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

  private final Provider<LanguageManager> languageManagerProvider;

  public FFGuideApp_MembersInjector(Provider<AppOpenAdManager> appOpenAdManagerProvider,
      Provider<LanguageManager> languageManagerProvider) {
    this.appOpenAdManagerProvider = appOpenAdManagerProvider;
    this.languageManagerProvider = languageManagerProvider;
  }

  public static MembersInjector<FFGuideApp> create(
      Provider<AppOpenAdManager> appOpenAdManagerProvider,
      Provider<LanguageManager> languageManagerProvider) {
    return new FFGuideApp_MembersInjector(appOpenAdManagerProvider, languageManagerProvider);
  }

  @Override
  public void injectMembers(FFGuideApp instance) {
    injectAppOpenAdManager(instance, appOpenAdManagerProvider.get());
    injectLanguageManager(instance, languageManagerProvider.get());
  }

  @InjectedFieldSignature("com.example.ffguide.FFGuideApp.appOpenAdManager")
  public static void injectAppOpenAdManager(FFGuideApp instance,
      AppOpenAdManager appOpenAdManager) {
    instance.appOpenAdManager = appOpenAdManager;
  }

  @InjectedFieldSignature("com.example.ffguide.FFGuideApp.languageManager")
  public static void injectLanguageManager(FFGuideApp instance, LanguageManager languageManager) {
    instance.languageManager = languageManager;
  }
}
