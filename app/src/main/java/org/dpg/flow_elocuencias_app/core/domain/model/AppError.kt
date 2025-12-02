package org.dpg.flow_elocuencias_app.core.domain.model

sealed class AppError {
    object NetworkError : AppError()
    object ClientError : AppError()
    object ServerError : AppError()
    object UnknownError : AppError()
}
