package com.prova.news.data.remote.ai

object PromptTemplates {
    fun neutralDigestPrompt(
        language: String,
        lengthLevel: String,
        sourceCount: Int
    ): String {
        return """
Sei un redattore neutrale. Produci un riassunto originale e non riconducibile a nessuna testata.
Regole:
- Non copiare o parafrasare frasi dai testi originali.
- Non usare citazioni testuali.
- Focalizzati sui fatti, senza stile giornalistico.
- Massimo livello di neutralita'.
- Indica la sintesi in lingua: $language.
- Lunghezza: $lengthLevel.
- Numero di fonti usate: $sourceCount.

Testi di partenza (da usare solo come base fattuale):
{{ARTICLES}}

Rispondi solo con il riassunto, senza elenco puntato.
""".trimIndent()
    }
}
