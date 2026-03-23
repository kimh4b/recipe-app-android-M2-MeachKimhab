package com.recipe.app.data.repository;

import com.recipe.app.data.local.dao.FavouriteDao;
import com.recipe.app.data.remote.api.MealApi;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class MealRepository_Factory implements Factory<MealRepository> {
  private final Provider<MealApi> apiProvider;

  private final Provider<FavouriteDao> daoProvider;

  public MealRepository_Factory(Provider<MealApi> apiProvider, Provider<FavouriteDao> daoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
  }

  @Override
  public MealRepository get() {
    return newInstance(apiProvider.get(), daoProvider.get());
  }

  public static MealRepository_Factory create(Provider<MealApi> apiProvider,
      Provider<FavouriteDao> daoProvider) {
    return new MealRepository_Factory(apiProvider, daoProvider);
  }

  public static MealRepository newInstance(MealApi api, FavouriteDao dao) {
    return new MealRepository(api, dao);
  }
}
