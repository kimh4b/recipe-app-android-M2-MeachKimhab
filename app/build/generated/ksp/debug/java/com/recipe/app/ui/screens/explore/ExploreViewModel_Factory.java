package com.recipe.app.ui.screens.explore;

import com.recipe.app.data.repository.MealRepository;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class ExploreViewModel_Factory implements Factory<ExploreViewModel> {
  private final Provider<MealRepository> repositoryProvider;

  public ExploreViewModel_Factory(Provider<MealRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ExploreViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ExploreViewModel_Factory create(Provider<MealRepository> repositoryProvider) {
    return new ExploreViewModel_Factory(repositoryProvider);
  }

  public static ExploreViewModel newInstance(MealRepository repository) {
    return new ExploreViewModel(repository);
  }
}
