

AppConfig1: `@Configuration(proxyBeanMethods = true)` - default
 Configuration class is proxied. 
 You can pass a call to one `@Bean`-annotated method to the another `@Bean` method body,
 and instead of treating it as a normal Java method call, Spring will get the corresponding bean
 from Spring Factory and inject it. 

AppConfig2: `@Configuration(proxyBeanMethods = false)` - no proxy
 in this case the call to method is just a call for method. Instead of bean injecting, the new instance
 of class is created. IDEA reports this as a bug. 
 If there is no proxy, inject bean as a `@Bean` method parameter to get the correct results

AppConfig3: `@Bean` methods inside `@Component` - 'lite mode'
 No proxy is created in this case, so you should use the same syntax as in the non-proxied `@Configuration`

