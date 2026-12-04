package com.itera.pam.p7.data
import com.itera.pam.p7.db.AppDatabase
object DatabaseProvider {
    lateinit var database: AppDatabase
        private set
    fun initialize(factory: DatabaseDriverFactory) { if (!::database.isInitialized) database = AppDatabase(factory.createDriver()) }
}
