package com.example.ffguide.navigation;

import com.example.ffguide.data.LanguageManager;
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
public final class AppNavigationViewModel_Factory implements Factory<AppNavigationViewModel> {
  private final Provider<LanguageManager> languageManagerProvider;

  public AppNavigationViewModel_Factory(Provider<LanguageManager> languageManagerProvider) {
    this.languageManagerProvider = languageManagerProvider;
  }

  @Override
  public AppNavigationViewModel get() {
    return newInstance(languageManagerProvider.get());
  }

  public static AppNavigationViewModel_Factory create(
      Provider<LanguageManager> languageManagerProvider) {
    return new AppNavigationViewModel_Factory(languageManagerProvider);
  }

  public static AppNavigationViewModel newInstance(LanguageManager languageManager) {
    return new AppNavigationViewModel(languageManager);
  }
}
