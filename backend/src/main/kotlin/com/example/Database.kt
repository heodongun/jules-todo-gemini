package com.example

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.ktor.server.application.*
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.transactions.transaction
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.update
import org.jetbrains.exposed.sql.deleteWhere

object DatabaseFactory {

    fun init(environment: ApplicationEnvironment) {
        val config = environment.config
        val driverClassName = config.property("ktor.database.driverClassName").getString()
        val jdbcUrl = config.property("ktor.database.jdbcUrl").getString()
        val user = config.property("ktor.database.user").getString()
        val password = config.property("ktor.database.password").getString()
        
        Database.connect(createHikariDataSource(jdbcUrl, driverClassName, user, password))

        transaction {
            SchemaUtils.create(Posts)
        }
    }

    private fun createHikariDataSource(
        url: String,
        driver: String,
        user: String,
        password: String
    ) : HikariDataSource {
        val hikariConfig = HikariConfig().apply {
            driverClassName = driver
            jdbcUrl = url
            username = user
            this.password = password
            maximumPoolSize = 3
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }
        return HikariDataSource(hikariConfig)
    }

    suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    suspend fun createPost(post: Post): Post = dbQuery {
        val insertStatement = Posts.insert {
            it[title] = post.title
            it[content] = post.content
        }
        insertStatement.resultedValues?.singleOrNull()?.let(::resultRowToPost)!!
    }

    suspend fun getAllPosts(): List<Post> = dbQuery {
        Posts.selectAll().map(::resultRowToPost)
    }

    suspend fun getPostById(id: Int): Post? = dbQuery {
        Posts.select { Posts.id eq id }
            .map(::resultRowToPost)
            .singleOrNull()
    }

    suspend fun updatePost(id: Int, post: Post): Boolean = dbQuery {
        Posts.update({ Posts.id eq id }) {
            it[title] = post.title
            it[content] = post.content
        } > 0
    }

    suspend fun deletePost(id: Int): Boolean = dbQuery {
        Posts.deleteWhere { Posts.id eq id } > 0
    }
}

private fun resultRowToPost(row: ResultRow) = Post(
    id = row[Posts.id],
    title = row[Posts.title],
    content = row[Posts.content]
)

object Posts : Table() {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 255)
    val content = text("content")

    override val primaryKey = PrimaryKey(id)
}
