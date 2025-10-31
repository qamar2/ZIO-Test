package qamar

import qamar.Entity
import zio.json.{DeriveJsonCodec, JsonCodec}

final case class User(id: Int, name: String, email: String) extends Entity(id) derives JsonCodec
//object User {
//  implicit val codec: JsonCodec[User] = DeriveJsonCodec.gen[User]
//}
