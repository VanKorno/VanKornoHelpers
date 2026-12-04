package com.vankorno.vankornohelpers.convenience

interface EnumWithCode { val code: String }

inline fun <reified T> enumFromCode(                                                code: String
): T
    where T : Enum<T>, T : EnumWithCode {
    return enumValues<T>().firstOrNull { it.code == code } ?: enumValues<T>().first()
}








