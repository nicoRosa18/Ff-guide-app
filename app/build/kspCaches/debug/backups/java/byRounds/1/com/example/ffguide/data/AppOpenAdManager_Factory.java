package com.example.ffguide.data;

import android.app.Application;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppOpenAdManager_Factory implements Factory<AppOpenAdManager> {
  private final Provider<Application> applicationProvider;

  public AppOpenAdManager_Factory(Provider<Application> applicationProvider) {
    this.applicationProvider = applicationProvider;
  }

  @Override
  public AppOpenAdManager get() {
    return newInstance(applicationProvider.get());
  }

  public static AppOpenAdManager_Factory create(Provider<Application> applicationProvider) {
    return new AppOpenAdManager_Factory(applicationProvider);
  }

  public static AppOpenAdManager newInstance(Application application) {
    return new AppOpenAdManager(application);
  }
}
