package dev.himanshu.bookflow.data.model

data class AccessInfoDto(
    val accessViewStatus: String?,
    val country: String?,
    val embeddable: Boolean,
    val epub: EpubDto?,
    val pdf: PdfDto?,
    val publicDomain: Boolean,
    val quoteSharingAllowed: Boolean,
    val textToSpeechPermission: String?,
    val viewability: String?,
    val webReaderLink: String?
)