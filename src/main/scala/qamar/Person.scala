package qamar

import zio.json.{DeriveJsonCodec, JsonCodec}

final case class Person(id: Int, name: String, age: Int) extends Entity(id) derives zio.json.JsonCodec
//object Person {
//  implicit val codec: JsonCodec[Person] = DeriveJsonCodec.gen[Person]
//}

