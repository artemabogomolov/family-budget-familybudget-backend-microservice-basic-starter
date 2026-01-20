package ru.bogomolov.familybudget.backend.service.config

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.web.filter.ForwardedHeaderFilter

@SpringBootTest(classes = [SpringDocConfiguration::class])
internal class SpringDocConfigurationTest {
  @Autowired
  private val forwardedHeaderFilter: ForwardedHeaderFilter? = null

  @Test
  fun shouldBeConfigUp() {
    forwardedHeaderFilter!!
  }
}