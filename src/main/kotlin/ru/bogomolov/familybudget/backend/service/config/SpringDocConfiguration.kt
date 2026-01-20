package ru.bogomolov.familybudget.backend.service.config

import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication
import org.springframework.context.annotation.Bean
import org.springframework.web.filter.ForwardedHeaderFilter

/**
 * Конфигурация для создания документации к backend приложениям в формате openApi v3.
 */
@ConditionalOnWebApplication
class SpringDocConfiguration {
  /**
   * Фильтр для работы за reverseProxy.
   * Подставляет в документацию необходимые значения заголовков x-proxy из запроса.
   */
  @Bean
  fun forwardedHeaderFilter(): ForwardedHeaderFilter = ForwardedHeaderFilter()
}