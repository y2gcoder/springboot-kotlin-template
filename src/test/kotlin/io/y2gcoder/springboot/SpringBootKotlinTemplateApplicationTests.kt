package io.y2gcoder.springboot

import io.kotest.core.spec.style.FunSpec
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import

@Import(TestcontainersConfiguration::class)
@SpringBootTest
class SpringBootKotlinTemplateApplicationTests :
    FunSpec({
        test("context loads") {
        }
    })
