package dev.himanshu.bookflow.data.model

data class SaleInfoDto(
    val buyLink: String?,
    val country: String?,
    val isEbook: Boolean,
    val listPrice: ListPriceDto?,
    val offers: List<OfferDto>?,
    val retailPrice: RetailPriceXDto?,
    val saleability: String?
)