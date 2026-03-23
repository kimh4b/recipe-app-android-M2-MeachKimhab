package com.recipe.app.di;

import com.recipe.app.data.remote.api.MealApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class AppModule_ProvideMealApiFactory implements Factory<MealApi> {
  private final Provider<OkHttpClient> clientProvider;

  public AppModule_ProvideMealApiFactory(Provider<OkHttpClient> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public MealApi get() {
    return provideMealApi(clientProvider.get());
  }

  public static AppModule_ProvideMealApiFactory create(Provider<OkHttpClient> clientProvider) {
    return new AppModule_ProvideMealApiFactory(clientProvider);
  }

  public static MealApi provideMealApi(OkHttpClient client) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMealApi(client));
  }
}
