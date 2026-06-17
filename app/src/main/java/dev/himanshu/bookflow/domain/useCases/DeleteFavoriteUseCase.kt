package dev.himanshu.bookflow.domain.useCases

import dev.himanshu.bookflow.domain.repository.FavoriteRepository
import javax.inject.Inject

class DeleteFavoriteUseCase @Inject constructor(private val favoriteRepository: FavoriteRepository) {

    suspend operator fun invoke(id: String) = favoriteRepository.delete(id)

}