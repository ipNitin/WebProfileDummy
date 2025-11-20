//@file:OptIn(ExperimentalWasmJsInterop::class)
//package org.example.project.components
//
//import kotlinx.coroutines.await
//import kotlinx.serialization.Serializable
//import kotlinx.serialization.json.Json
//import org.example.project.models.AboutData
//import org.example.project.models.Certificate
//import org.example.project.models.Contact
//import org.example.project.models.Education
//import org.example.project.models.Hobbies
//import org.example.project.models.Policy
//import org.example.project.models.Project
//import org.example.project.models.Skills
//import kotlin.js.ExperimentalWasmJsInterop
//import kotlin.js.JsAny
//import kotlin.js.Promise
//import kotlin.js.definedExternally
//
//// maps to the inline JS function
//external fun __fetchResource(url: String, opts: JsAny? = definedExternally): Promise<JsAny?>
//external fun __getResourceSync(url: String): JsAny?
//external fun __onResource(url: String, callback: (JsAny?) -> Unit)
//
//
//external object JSON {
//    fun stringify(value: Any?): String?
//}
//
//fun jsAnyToJsonString(value: JsAny?): String {
//    if (value == null) return ""
//    return try {
//        JSON.stringify(value) ?: value.toString()
//    } catch (e: Throwable) {
//        value.toString()
//    }
//}
//
////private val json = Json { ignoreUnknownKeys = true }
//@Serializable
//data class AboutDTO(
//    val aboutData: AboutData,
//    val contacts: List<Contact>,
//    val terms: List<Policy>
//)
//
//@Serializable
//data class SiteDTO(
//    val project: List<Project>,
//    val hobbies: List<Hobbies>,
//    val certificate: List<Certificate>,
//    val skill: List<Skills>,
//    val education: List<Education>
//)
//private val jsonParser = Json { ignoreUnknownKeys = true }
//
//suspend fun fetchAboutDTO(url: String): AboutDTO{
//    val res: JsAny? = __fetchResource(url).await()
//    val json = jsAnyToJsonString(res)
//    return jsonParser.decodeFromString<AboutDTO>(json)
//
//}
//suspend fun siteDTO(url: String): SiteDTO {
//    val res: JsAny? = __fetchResource(url).await()
//    val json = jsAnyToJsonString(res)
//    return jsonParser.decodeFromString<SiteDTO>(json)
//}
