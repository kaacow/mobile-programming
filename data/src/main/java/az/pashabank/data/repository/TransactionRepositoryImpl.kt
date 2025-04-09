package az.pashabank.data.repository

import az.pashabank.data.local.transaction.TransactionLocalDataSource
import az.pashabank.data.mapper.toDomain
import az.pashabank.data.mapper.toLocal
import az.pashabank.data.remote.TransactionApi
import az.pashabank.domain.model.customer.Transaction
import az.pashabank.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TransactionRepositoryImpl(
    private val api: TransactionApi,
    private val transactionLocalDataSource: TransactionLocalDataSource,
) : TransactionRepository {

    override fun observeTransactions(cardId: String): Flow<List<Transaction>> {
        return transactionLocalDataSource.observeTransactions(cardId)
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun syncTransactions(customerId: String, cardId: String) {
        val remoteTransactions =
            api.getTransactions(customerId, cardId)
        val localTransactions = remoteTransactions.map { it.toLocal() }
        transactionLocalDataSource.insertTransactions(cardId, localTransactions)
    }

}