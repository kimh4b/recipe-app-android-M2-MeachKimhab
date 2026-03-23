package com.recipe.app.di;

import com.recipe.app.data.local.RecipeDatabase;
import com.recipe.app.data.local.dao.FavouriteDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideFavouriteDaoFactory implements Factory<FavouriteDao> {
  private final Provider<RecipeDatabase> dbProvider;

  public AppModule_ProvideFavouriteDaoFactory(Provider<RecipeDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public FavouriteDao get() {
    return provideFavouriteDao(dbProvider.get());
  }

  public static AppModule_ProvideFavouriteDaoFactory create(Provider<RecipeDatabase> dbProvider) {
    return new AppModule_ProvideFavouriteDaoFactory(dbProvider);
  }

  public static FavouriteDao provideFavouriteDao(RecipeDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideFavouriteDao(db));
  }
}
