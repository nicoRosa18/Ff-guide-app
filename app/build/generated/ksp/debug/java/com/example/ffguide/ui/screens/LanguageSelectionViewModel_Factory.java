package com.example.ffguide.ui.screens;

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
public final class LanguageSelectionViewModel_Factory implements Factory<LanguageSelectionViewModel> {
  private final Provider<LanguageManager> languageManagerProvider;

  public LanguageSelectionViewModel_Factory(Provider<LanguageManager> languageManagerProvider) {
    this.languageManagerProvider = languageManagerProvider;
  }

  @Override
  public LanguageSelectionViewModel get() {
    return newInstance(languageManagerProvider.get());
  }

  public static LanguageSelectionViewModel_Factory create(
      Provider<LanguageManager> languageManagerProvider) {
    return new LanguageSelectionViewModel_Factory(languageManagerProvider);
  }

  public static LanguageSelectionViewModel newInstance(LanguageManager languageManager) {
    return new LanguageSelectionViewModel(languageManager);
  }
}
