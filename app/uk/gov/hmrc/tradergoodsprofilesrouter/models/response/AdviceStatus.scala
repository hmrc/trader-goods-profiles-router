/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.tradergoodsprofilesrouter.models.response

import play.api.libs.json._

enum AdviceStatus(val value: String) {
  case NotRequested extends AdviceStatus("Not Requested")
  case Requested extends AdviceStatus("Requested")
  case InProgress extends AdviceStatus("In progress")
  case InformationRequested extends AdviceStatus("Information Requested")
  case AdviceRequestWithdrawn extends AdviceStatus("Advice request withdrawn")
  case AdviceProvided extends AdviceStatus("Advice Provided")
  case AdviceNotProvided extends AdviceStatus("Advice not provided")
}

object AdviceStatus {

  val AllowedAdviceStatuses: Seq[AdviceStatus] = Seq(NotRequested, AdviceRequestWithdrawn, AdviceNotProvided)

  implicit val format: Format[AdviceStatus] = Format(
    Reads {
      case JsString(value) =>
        values.find(_.value == value) match {
          case Some(status) => JsSuccess(status)
          case None         => JsError("error.expected.validenumvalue")
        }
      case _               => JsError("error.expected.enumstring")
    },
    Writes(status => JsString(status.value))
  )
}
