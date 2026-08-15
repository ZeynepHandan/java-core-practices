# Java Core & Data Structures Practices

TR

Bu depo, Java programlama dili, Nesne Yönelimli Programlama (OOP) prensipleri, Swing GUI geliştirme ve temel Veri Yapıları algoritmaları üzerine geliştirdiğim projeleri ve pratik çalışmalarını içermektedir.

---

## Projeler

01. abstract-shape-calculator (Soyut Sınıf & Geometri)

Abstract sınıf yapısı kullanılarak geometrik şekillerin (daire, dikdörtgen vb.) alan ve çevre hesaplamalarını polimorfik olarak gerçekleştiren sınıf mimarisi.

02. encapsulated-rectangle (Kapsülleme & Veri Doğrulama)

Kapsülleme (Encapsulation) prensibi ile geçersiz kenar uzunluklarını kontrol eden (getter/setter), güvenli alan ve çevre hesaplama uygulaması.

03. integer-set-class (Boolean Küme Veri Yapısı) 

0-99 arasındaki tam sayıları boolean dizisi (boolean[]) olarak temsil eden IntegerSet sınıfı. İki küme arasında birleşim, kesişim ve eşitlik gibi mantıksal küme işlemlerini yürütür.

04. huge-integer-class (Büyük Sayılar Veri Yapısı)

Standart veri tiplerinin sınırlarını aşan 40 basamaklı büyük tam sayıları temsil etmek için geliştirilmiş HugeInteger sınıfı. Sayılar üzerinde karşılaştırma (isEqualTo, isGreaterThan, vb.) operasyonlarını gerçekleştirir.

05. student-grade-evaluator (Not Değerlendirme Sistemi)

Öğrenci harf notlarını ve başarı kriterlerini kıyaslayarak öğrencinin durumunu (başarılı/başarısız) analiz eden karar yapısı fonksiyonu.

06. data-structures-practices (Temel Algoritmalar)

BinarySearchRotated: Döndürülmüş sıralı dizilerde O(\log n) zaman karmaşıklığı ile arama yapan İkili Arama (Binary Search) algoritması.

binom: Binom katsayılarını özyinelemeli (recursive) ve dinamik yaklaşımla hesaplayan fonksiyon.

esitlikTesti: Nesne ve veri yapılarının içerik bazlı eşitliğini doğrulayan test metodu.

insertionSort: Eklemeli sıralama (Insertion Sort) algoritması.

mergeSort: Böl ve yönet (Divide and Conquer) yaklaşımıyla çalışan Birleştirmeli Sıralama (Merge Sort) algoritması.

quickSort: Hızlı sıralama (Quick Sort) algoritması.

07. linked-list-polynomial-operations (Bağlı Liste ile Polinom İşlemleri)

Tek yönlü bağlı liste (Singly Linked List) yapısı kullanılarak polinom ifadelerini temsil eden, bu ifadeler arasında toplama, çıkarma ve çarpma operasyonlarını gerçekleştiren dinamik sistem.

08. game-project (Masaüstü Kutudaki Şans Oyunu)

Çeşitli Java fonksiyonları ve rastgelelik mantığı (Random) kullanılarak geliştirilmiş, etkileşimli kutu açma simülasyonu.

09. drawing-project (Java Swing Çizim Tahtası)

Java Swing ve AWT grafik kütüphaneleri kullanılarak geliştirilmiş; fare olaylarını (MouseListener / MouseMotionListener) dinleyerek serbest çizim yapılmasına olanak tanıyan mini çizim uygulaması.

---

## Kullanılan Teknolojiler

Dil: Java

Yaklaşımlar: OOP (Encapsulation, Abstraction, Polymorphism), Yinelemeli, Arama & ve Sıralama Algoritmaları, Linked Lists

---

EN

# Java Core & Data Structures Practices

This repository contains personal projects and practice codes focusing on the Java programming language, Object-Oriented Programming (OOP) principles, Swing GUI development, and fundamental Data Structures and Algorithms.

---

## Projects

01. abstract-shape-calculator (Abstract Class & Geometry)

A class architecture that polymorphically calculates the area and perimeter of geometric shapes (circle, rectangle, etc.) using abstract classes.

02. encapsulated-rectangle (Encapsulation & Data Validation)

A secure area and perimeter calculation application that validates edge lengths using encapsulation (getters/setters).

03. integer-set-class (Boolean Set Data Structure)

An IntegerSet class representing integers from 0 to 99 as a boolean array (boolean[]). It performs logical set operations such as union, intersection, and equality checks between two sets.

04. huge-integer-class (Large Numbers Data Structure)

A custom HugeInteger class designed to handle 40-digit integers exceeding standard primitive data type limits. Performs comparison operations (isEqualTo, isGreaterThan, etc.) on large numbers.

05. student-grade-evaluator (Grade Evaluation System)

A decision-structure function that compares student letter grades against achievement criteria to evaluate student performance (pass/fail status).

06. data-structures-practices (Fundamental Algorithms)

BinarySearchRotated: A Binary Search algorithm performing target searches on rotated sorted arrays with O(\log n) time complexity.

binom: A function calculating binomial coefficients using both recursive and dynamic programming approaches.

esitlikTesti: A test method validating content-based equality for objects and data structures.

insertionSort: Implementation of the Insertion Sort algorithm.

mergeSort: Implementation of the Merge Sort algorithm using a Divide and Conquer strategy.

quickSort: Implementation of the Quick Sort algorithm.

07. linked-list-polynomial-operations (Polynomial Operations with Linked List)

A dynamic system using a Singly Linked List to represent polynomial expressions and perform addition, subtraction, and multiplication operations on them.

08. game-project (Desktop Box Opening Game)

An interactive box-opening simulation built using various Java functions and randomness logic (Random class).

09. drawing-project (Java Swing Drawing Canvas)

A mini desktop drawing application developed with Java Swing and AWT graphics libraries, listening to mouse events (MouseListener / MouseMotionListener) to enable freehand drawing.

## Technologies Used

Language: Java

Concepts & Approaches: OOP (Encapsulation, Abstraction, Polymorphism), Recursion, Sorting & Searching Algorithms, Linked Lists