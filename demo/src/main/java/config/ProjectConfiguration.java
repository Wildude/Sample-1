package config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
//import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Bean;
//import org.springframework.beans.factory.annotation.Value;

//import com.zaxxer.hikari.HikariDataSource;

//import javax.sql.DataSource;

@Configuration
@ComponentScan(
    basePackages = {"services", "aspects", "controllers", "repositories"}
)
@EnableAspectJAutoProxy // enables aspects
public class ProjectConfiguration {
  /*
    // for custom data source configuration,
    // we can use @Value to inject properties from application.properties
  @Value ("${custom.datasource.url}")
  private String dataSourceUrl;
  @Value ("${custom.datasource.username}")
  private String dataSourceUsername;
  @Value ("${custom.datasource.password}")
  private String dataSourcePassword;
  // defining custom data source bean
  @Bean
  public DataSource dataSource() {
    HikariDataSource dataSource = new HikariDataSource();
    dataSource.setJdbcUrl(dataSourceUrl);
    dataSource.setUsername(dataSourceUsername);
    dataSource.setPassword(dataSourcePassword);
    dataSource.setConnectionTimeout(1000);
    return dataSource;
  }
  */
  
}
