package com.example.medicalapi.util;

import com.example.medicalapi.exception.BadRequestException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Encodage/Décodage de token de pagination (cursor).
 *
 * <p>Implémentation simple: token = Base64UrlSansPadding(lastId).</p>
 */
public final class PageTokenUtil {

  private PageTokenUtil() {}

  /** Encode un identifiant (dernier id de la page courante) en token. */
  public static String encode(Long lastId) {
    if (lastId == null) {
      return null;
    }
    return Base64.getUrlEncoder()
        .withoutPadding()
        .encodeToString(String.valueOf(lastId).getBytes(StandardCharsets.UTF_8));
  }

  /** Decode un token en identifiant. Retourne null si token null/vide. */
  public static Long decode(String token) {
    if (token == null || token.isBlank()) {
      return null;
    }
    try {
      byte[] decoded = Base64.getUrlDecoder().decode(token);
      String s = new String(decoded, StandardCharsets.UTF_8).trim();
      if (s.isEmpty()) {
        return null;
      }
      return Long.parseLong(s);
    } catch (Exception ex) {
      throw new BadRequestException("Token de page invalide.");
    }
  }
}
