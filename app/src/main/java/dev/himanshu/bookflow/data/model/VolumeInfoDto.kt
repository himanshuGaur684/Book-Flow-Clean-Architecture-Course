package dev.himanshu.bookflow.data.model

data class VolumeInfoDto(
    val allowAnonLogging: Boolean,
    val authors: List<String>?,
    val averageRating: Int,
    val canonicalVolumeLink: String?,
    val categories: List<String>?,
    val contentVersion: String?,
    val description: String?,
    val imageLinks: ImageLinksDto?,
    val industryIdentifiers: List<IndustryIdentifierDto>?,
    val infoLink: String?,
    val language: String?,
    val maturityRating: String?,
    val pageCount: Int,
    val panelizationSummary: PanelizationSummaryDto?,
    val previewLink: String?,
    val printType: String?,
    val publishedDate: String?,
    val publisher: String?,
    val ratingsCount: Int,
    val readingModes: ReadingModesDto?,
    val subtitle: String?,
    val title: String?
)