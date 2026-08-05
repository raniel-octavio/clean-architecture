package com.cleanarchitecture.gateway.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.cleanarchitecture.gateway")
public class ArchitectureTest {

    // dto é só formato de dado trafegado — não deve depender de config (rest clients) nem de resource (endpoints)
    @ArchTest
    static final ArchRule dtoNaoDependeDeConfigOuResource =
        noClasses().that().resideInAPackage("..dto..")
            .should().dependOnClassesThat().resideInAnyPackage("..config..", "..resource..");

    // config (rest clients tipo ClienteService) não deve depender de resource — é infraestrutura de saída, não de entrada
    @ArchTest
    static final ArchRule configNaoDependeDeResource =
        noClasses().that().resideInAPackage("..config..")
            .should().dependOnClassesThat().resideInAPackage("..resource..");
}