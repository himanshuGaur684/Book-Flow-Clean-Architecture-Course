package dev.himanshu.bookflow.data.model

data class OfferDto(
    val finskyOfferType: Int,
    val listPrice: ListPriceXDto?,
    val retailPrice: RetailPriceDto?
)