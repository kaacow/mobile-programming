package az.pashabank.domain.usecase.transaction

import az.pashabank.domain.base.BaseUseCase
import az.pashabank.domain.exceptions.ErrorConverter
import az.pashabank.domain.repository.CustomerRepository
import az.pashabank.domain.repository.TransactionRepository
import kotlin.coroutines.CoroutineContext

class SyncTransactionsUseCase(
    context: CoroutineContext,
    converter: ErrorConverter,
    private val repository: TransactionRepository,
    private val customerRepository: CustomerRepository
) : BaseUseCase<SyncTransactionsUseCase.Param, Unit>(context, converter) {

    override suspend fun executeOnBackground(params: Param) {
        repository.syncTransactions(
            customerId = customerRepository.getCustomerId(),
            cardId = params.cardId
        )
    }

    data class Param(val cardId: String)
}