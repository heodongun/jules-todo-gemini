package com.example.plugins

import com.example.DatabaseFactory.createPost
import com.example.DatabaseFactory.deletePost
import com.example.DatabaseFactory.getAllPosts
import com.example.DatabaseFactory.getPostById
import com.example.DatabaseFactory.updatePost
import com.example.Post
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        route("/posts") {
            get {
                val posts = getAllPosts()
                call.respond(posts)
            }
            get("/{id}") {
                val id = call.parameters["id"]?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@get
                }
                val post = getPostById(id)
                if (post == null) {
                    call.respond(HttpStatusCode.NotFound)
                } else {
                    call.respond(post)
                }
            }
            post {
                val post = call.receive<Post>()
                val createdPost = createPost(post)
                call.respond(HttpStatusCode.Created, createdPost)
            }
            put("/{id}") {
                val id = call.parameters["id"]?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@put
                }
                val post = call.receive<Post>()
                val updated = updatePost(id, post)
                if (updated) {
                    call.respond(HttpStatusCode.OK)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }
            delete("/{id}") {
                val id = call.parameters["id"]?.toIntOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                    return@delete
                }
                val deleted = deletePost(id)
                if (deleted) {
                    call.respond(HttpStatusCode.NoContent)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }
        }
    }
}
