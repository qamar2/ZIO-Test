package qamar

import org.apache.pekko.http.scaladsl.marshalling.{Marshaller, ToEntityMarshaller}
import org.apache.pekko.http.scaladsl.unmarshalling.{FromEntityUnmarshaller, Unmarshaller}
import org.apache.pekko.http.scaladsl.model.MediaTypes
import org.apache.pekko.http.scaladsl.model.HttpEntity
import org.apache.pekko.http.scaladsl.model.ContentTypes
import zio.json._
import scala.util.{Try, Success, Failure}

object JsonSupport {
  implicit def zioJsonUnmarshaller[T: JsonDecoder]: FromEntityUnmarshaller[T] =
    Unmarshaller.stringUnmarshaller.forContentTypes(MediaTypes.`application/json`).map { data =>
      data.fromJson[T] match {
        case Right(value) => value
        case Left(error)  => throw new IllegalArgumentException(s"JSON decoding error: $error")
      }
    }

  implicit def zioJsonMarshaller[T: JsonEncoder]: ToEntityMarshaller[T] =
    Marshaller.withFixedContentType(ContentTypes.`application/json`) { value =>
      HttpEntity(ContentTypes.`application/json`, value.toJson)
    }
    
  implicit def str2List: JsonEncoder[(String, List[String])] =
    JsonEncoder.map[String, List[String]].contramap(t => Map(t._1 -> t._2))
    
  implicit def str2List2: JsonEncoder[(String, List[User])] =
    JsonEncoder.map[String, List[User]].contramap(t => Map(t._1 -> t._2))
}
