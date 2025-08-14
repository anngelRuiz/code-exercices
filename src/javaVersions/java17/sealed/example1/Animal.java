package javaVersions.java17.sealed.example1;

public sealed class Animal permits Dog, Cat {
}

final class Dog extends Animal{}

sealed class Cat extends Animal permits PersianCat{}

final class PersianCat extends Cat{}
