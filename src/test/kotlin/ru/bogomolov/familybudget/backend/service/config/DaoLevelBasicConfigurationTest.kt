package ru.bogomolov.familybudget.backend.service.config

import org.assertj.core.api.Assertions
import org.junit.jupiter.api.Test
import org.mybatis.spring.boot.autoconfigure.MybatisProperties
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.liquibase.autoconfigure.LiquibaseProperties
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.SpringBootTest.UseMainMethod

@SpringBootTest(
  classes = [DaoLevelBasicConfiguration::class, LiquibaseProperties::class],
  useMainMethod = UseMainMethod.NEVER,
)
internal class DaoLevelBasicConfigurationTest {
  @Autowired
  private val liquibaseProperties: LiquibaseProperties? = null

  @Test
  fun shouldBeSetLiquibaseSecureParsingToFalse() {
    val propertyValue = System.getProperty("liquibase.secureParsing")
    propertyValue!!
    Assertions.assertThat(propertyValue).isEqualToIgnoringCase("false")
  }

  @Test
  fun shouldBeSetLiquibasePropertiesToExcepted() {
    liquibaseProperties!!
    Assertions
      .assertThat(liquibaseProperties)
      .extracting(LiquibaseProperties::getChangeLog)
      .isEqualTo("classpath:sql/schema/db-changelog-master.xml")
    Assertions
      .assertThat(liquibaseProperties)
      .extracting(LiquibaseProperties::getContexts)
      .isNull()
  }
}