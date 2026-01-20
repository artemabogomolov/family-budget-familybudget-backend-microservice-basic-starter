package ru.bogomolov.familybudget.backend.service.config

import org.mybatis.spring.annotation.MapperScan
import org.springframework.boot.autoconfigure.AutoConfigureBefore
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication
import org.springframework.boot.liquibase.autoconfigure.LiquibaseAutoConfiguration
import org.springframework.boot.liquibase.autoconfigure.LiquibaseProperties

/**
 * Конфигурация для работы приложений с базой данных.
 */
@AutoConfigureBefore(LiquibaseAutoConfiguration::class)
@ConditionalOnWebApplication
@MapperScan("ru.bogomolov.familybudget.dao.mappers.domain")
class DaoLevelBasicConfiguration(
  liquibaseProperties: LiquibaseProperties,
) {
  init {
    System.setProperty(
      "liquibase.secureParsing",
      "false",
    )
    liquibaseProperties.changeLog = "classpath:sql/schema/db-changelog-master.xml"
  }
}