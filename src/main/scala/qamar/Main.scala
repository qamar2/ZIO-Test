package qamar

import org.apache.pekko.actor.typed.ActorSystem
import org.apache.pekko.actor.typed.scaladsl.Behaviors
import org.apache.pekko.http.scaladsl.Http
import org.apache.pekko.http.scaladsl.model.HttpHeader.ParsingResult.Ok
import org.apache.pekko.http.scaladsl.server.Directives.*
import org.apache.pekko.http.scaladsl.model.{ContentTypes, HttpEntity, StatusCodes}
import org.apache.pekko.http.scaladsl.server.Route
import zio.json.{DeriveJsonCodec, JsonCodec}
import qamar.JsonSupport.*

import scala.concurrent.{ExecutionContextExecutor, Future}
import scala.io.StdIn

trait Entity(id: Int)

class EntityRoutes[T <: Entity](pathName: String, sample: T)(implicit codec: JsonCodec[T]) {
  def route: Route =
    path(pathName) {
      get {
        complete(sample)
      } ~
      put {
        entity(as[T]) { entity =>
          complete(entity)
        }
      }
    }
}

def test: Route =
    get {
      path("test") {
        complete(StatusCodes.OK, "count" -> List("1", "2"))
    } ~ path("test2") {
        complete(StatusCodes.OK, "count" -> 10)
      } ~ path("test3") {
        complete(StatusCodes.OK, List[User]())
      }
  }

object Main {
  def main(args: Array[String]): Unit = {
    implicit val system: ActorSystem[Any] = ActorSystem(Behaviors.empty, "pekko-http-zio-json-system")
    implicit val ec: ExecutionContextExecutor = system.executionContext

    val personRoutes = new EntityRoutes[Person]("person", Person(1, "Alice", 30)).route
    val userRoutes = new EntityRoutes[User]("user", User(1, "Bob", "bob@example.com")).route

    val route: Route = personRoutes ~ userRoutes

    val bindingFuture: Future[Http.ServerBinding] =
      Http().newServerAt("localhost", 8080).bind(route)

    println("Server online at http://localhost:8080/\nPress RETURN to stop...")
    StdIn.readLine()
    bindingFuture
      .flatMap(_.unbind())
      .onComplete(_ => system.terminate())
  }
}
