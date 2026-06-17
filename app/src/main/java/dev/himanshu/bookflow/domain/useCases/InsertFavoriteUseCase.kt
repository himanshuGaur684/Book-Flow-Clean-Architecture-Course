package dev.himanshu.bookflow.domain.useCases

import dev.himanshu.bookflow.domain.model.FavBook
import dev.himanshu.bookflow.domain.repository.FavoriteRepository
import javax.inject.Inject

class InsertFavoriteUseCase @Inject constructor(private val favoriteRepository: FavoriteRepository) {

    suspend operator fun invoke(favBook: FavBook) = favoriteRepository.insert(favBook)

}