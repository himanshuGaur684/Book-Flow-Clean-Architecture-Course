package dev.himanshu.bookflow.domain.useCases

import dev.himanshu.bookflow.domain.repository.FavoriteRepository
import javax.inject.Inject

class GetAllFavoritesUseCase @Inject constructor(private val favoriteRepository: FavoriteRepository) {
    operator fun invoke() = favoriteRepository.getFavBooks()
}