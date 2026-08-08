package com.cleanarchitecture.cliente.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.cleanarchitecture.cliente")
public class ArchitectureTest {

    // usecase é o núcleo de regras de negócio — não pode conhecer o controller (camada de entrada)
    @ArchTest
    static final ArchRule usecaseNaoDependeDeController =
        noClasses().that().resideInAPackage("..usecase..")
            .should().dependOnClassesThat().resideInAPackage("..controller..");

    // model é só dado — não pode depender de regra de negócio nem de persistência
    @ArchTest
    static final ArchRule modelNaoDependeDeRepositoryOuUsecase =
        noClasses().that().resideInAPackage("..model..")
            .should().dependOnClassesThat().resideInAnyPackage("..repository..", "..usecase..");

    // controller deve falar só com usecase, nunca acessar repository diretamente
    @ArchTest
    static final ArchRule controllerNaoDependeDeRepositoryDireto =
        noClasses().that().resideInAPackage("..controller..")
            .should().dependOnClassesThat().resideInAPackage("..repository..");
}
