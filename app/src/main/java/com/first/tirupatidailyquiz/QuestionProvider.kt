package com.first.tirupatidailyquiz

object QuestionProvider {

    fun getRandomNormalQuestion(): Question {
        val questions = listOf(

            Question(
                "India ki capital kya hai?",
                listOf("Delhi", "Mumbai", "Pune", "Chennai"),
                0
            ),

            Question(
                "National animal of India kaunsa hai?",
                listOf("Lion", "Tiger", "Elephant", "Leopard"),
                1
            ),

            Question(
                "Taj Mahal kis shehar me hai?",
                listOf("Delhi", "Agra", "Jaipur", "Lucknow"),
                1
            ),

            Question(
                "Indian Constitution kab lagu hui?",
                listOf("1945", "1947", "1950", "1952"),
                2
            ),

            Question(
                "World ka sabse bada ocean kaunsa hai?",
                listOf("Indian", "Atlantic", "Pacific", "Arctic"),
                2
            ),

            Question(
                "Father of Computer kaun hai?",
                listOf("Alan Turing", "Charles Babbage", "Bill Gates", "Steve Jobs"),
                1
            ),

            Question(
                "UNO ka full form kya hai?",
                listOf(
                    "United Nation Organisation",
                    "Universal Nation Office",
                    "Union of Nations",
                    "None"
                ),
                0
            ),

            Question(
                "Currency of Japan kya hai?",
                listOf("Dollar", "Won", "Yen", "Peso"),
                2
            ),

            Question(
                "2, 4, 8, 16, ?",
                listOf("18", "24", "32", "20"),
                2
            ),

            Question(
                "5, 10, 20, 40, ?",
                listOf("60", "70", "80", "90"),
                2
            ),

            Question(
                "Odd one out:",
                listOf("Apple", "Banana", "Carrot", "Mango"),
                2
            ),

            Question(
                "A is brother of B, B is sister of C. A is what of C?",
                listOf("Brother", "Sister", "Cousin", "Father"),
                0
            ),

            Question(
                "1, 4, 9, 16, ?",
                listOf("20", "25", "30", "36"),
                1
            ),

            Question(
                "If CAT = 24, DOG = ?",
                listOf("26", "30", "34", "36"),
                1
            ),

            Question(
                "Find the missing number: 3, 6, 9, ?",
                listOf("10", "12", "15", "18"),
                1
            ),

            Question(
                "Which one is different?",
                listOf("Pen", "Pencil", "Eraser", "Paper"),
                3
            ),
            Question(
                "India ka national bird kaunsa hai?",
                listOf("Peacock", "Parrot", "Eagle", "Sparrow"),
                0
            ),

            Question(
                "Red Planet kise kaha jaata hai?",
                listOf("Earth", "Mars", "Jupiter", "Venus"),
                1
            ),

            Question(
                "Who was the first Prime Minister of India?",
                listOf("Mahatma Gandhi", "Jawaharlal Nehru", "Sardar Patel", "Subhash Bose"),
                1
            ),

            Question(
                "Which gas is most abundant in the atmosphere?",
                listOf("Oxygen", "Hydrogen", "Nitrogen", "Carbon Dioxide"),
                2
            ),

            Question(
                "Indian National Anthem kisne likha?",
                listOf("Bankim Chandra", "Rabindranath Tagore", "Sarojini Naidu", "Subhash Bose"),
                1
            ),

            Question(
                "How many continents are there?",
                listOf("5", "6", "7", "8"),
                2
            ),

            Question(
                "Currency of UK kya hai?",
                listOf("Dollar", "Euro", "Pound", "Yen"),
                2
            ),

            Question(
                "Which is the largest desert in the world?",
                listOf("Thar", "Sahara", "Gobi", "Kalahari"),
                1
            ),

            Question(
                "1, 3, 6, 10, ?",
                listOf("13", "14", "15", "16"),
                2
            ),

            Question(
                "4, 9, 16, 25, ?",
                listOf("30", "36", "40", "49"),
                1
            ),

            Question(
                "Odd one out:",
                listOf("Dog", "Cat", "Cow", "Car"),
                3
            ),

            Question(
                "If 2 + 3 = 10, 3 + 4 = 21, then 4 + 5 = ?",
                listOf("30", "36", "41", "45"),
                2
            ),

            Question(
                "A is father of B, B is father of C. A is what of C?",
                listOf("Father", "Brother", "Grandfather", "Uncle"),
                2
            ),

            Question(
                "Find the missing number: 7, 14, 21, ?",
                listOf("25", "28", "30", "35"),
                1
            ),

            Question(
                "Which one is different?",
                listOf("Triangle", "Square", "Circle", "Cube"),
                3
            ),

            Question(
                "5, 15, 45, ?",
                listOf("90", "120", "135", "180"),
                2
            ),
            Question(
                "India ka national flower kya hai?",
                listOf("Rose", "Lotus", "Lily", "Sunflower"),
                1
            ),

            Question(
                "Which planet is closest to the Sun?",
                listOf("Earth", "Venus", "Mercury", "Mars"),
                2
            ),

            Question(
                "Gateway of India kis city me hai?",
                listOf("Delhi", "Mumbai", "Chennai", "Kolkata"),
                1
            ),

            Question(
                "Indian Space Research Organisation (ISRO) ka headquarters kaha hai?",
                listOf("Mumbai", "Bengaluru", "Hyderabad", "Chennai"),
                1
            ),

            Question(
                "Which river is the longest in the world?",
                listOf("Amazon", "Nile", "Yangtze", "Mississippi"),
                1
            ),

            Question(
                "Who is known as the Iron Man of India?",
                listOf("Bhagat Singh", "Subhash Bose", "Sardar Patel", "Nehru"),
                2
            ),

            Question(
                "How many states are there in India (2025)?",
                listOf("27", "28", "29", "30"),
                1
            ),

            Question(
                "Which vitamin is produced when skin is exposed to sunlight?",
                listOf("Vitamin A", "Vitamin B", "Vitamin C", "Vitamin D"),
                3
            ),

            Question(
                "6, 12, 18, ?, 30",
                listOf("20", "22", "24", "26"),
                2
            ),

            Question(
                "Find the odd one out:",
                listOf("Chair", "Table", "Bed", "Carpet"),
                3
            ),

            Question(
                "If BOOK is written as CPPL, then PEN is written as?",
                listOf("QFO", "QFN", "QEO", "PFN"),
                1
            ),

            Question(
                "A is sister of B, B is brother of C. A is what of C?",
                listOf("Sister", "Brother", "Cousin", "Mother"),
                0
            ),

            Question(
                "3, 9, 27, ?",
                listOf("54", "72", "81", "108"),
                2
            ),

            Question(
                "Find the missing number: 11, 22, 33, ?",
                listOf("44", "55", "66", "77"),
                0
            ),

            Question(
                "Which one is different?",
                listOf("Gold", "Silver", "Iron", "Plastic"),
                3
            ),

            Question(
                "If ALL = 36, BALL = ?",
                listOf("48", "52", "56", "60"),
                1
            ),
            Question(
                "India ka sabse bada state area ke hisab se kaunsa hai?",
                listOf("Madhya Pradesh", "Rajasthan", "Maharashtra", "Uttar Pradesh"),
                1
            ),

            Question(
                "Which gas is most abundant in Earth's atmosphere?",
                listOf("Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"),
                2
            ),

            Question(
                "Who wrote the National Anthem of India?",
                listOf("Bankim Chandra", "Rabindranath Tagore", "Sarojini Naidu", "Gandhi"),
                1
            ),

            Question(
                "Which continent is known as the Dark Continent?",
                listOf("Asia", "Africa", "Europe", "Australia"),
                1
            ),

            Question(
                "Which organ purifies blood in human body?",
                listOf("Heart", "Lungs", "Kidney", "Liver"),
                2
            ),

            Question(
                "Which Indian city is known as Silicon Valley of India?",
                listOf("Pune", "Hyderabad", "Chennai", "Bengaluru"),
                3
            ),

            Question(
                "Taj Mahal kis nadi ke kinare sthit hai?",
                listOf("Ganga", "Yamuna", "Godavari", "Narmada"),
                1
            ),

            Question(
                "Which day is celebrated as World Environment Day?",
                listOf("5 June", "8 March", "15 August", "2 October"),
                0
            ),

            Question(
                "2, 4, 8, 16, ?",
                listOf("18", "24", "32", "64"),
                2
            ),

            Question(
                "Find the odd one out:",
                listOf("Pen", "Pencil", "Eraser", "Notebook"),
                3
            ),

            Question(
                "If CAT = DBU, then DOG = ?",
                listOf("EPH", "EOG", "DPH", "FOH"),
                0
            ),

            Question(
                "Rahul is older than Amit but younger than Suresh. Who is the oldest?",
                listOf("Rahul", "Amit", "Suresh", "Cannot say"),
                2
            ),

            Question(
                "5, 10, 20, 40, ?",
                listOf("45", "60", "80", "100"),
                2
            ),

            Question(
                "Find the missing number: 7, 14, 21, ?",
                listOf("24", "28", "30", "35"),
                1
            ),

            Question(
                "Which one does not belong?",
                listOf("Apple", "Banana", "Potato", "Mango"),
                2
            ),

            Question(
                "If A = 1, B = 2, then Z = ?",
                listOf("24", "25", "26", "27"),
                2
            ),
            Question(
                "Which planet is known as the Red Planet?",
                listOf("Earth", "Mars", "Jupiter", "Venus"),
                1
            ),

            Question(
                "Who was the first President of India?",
                listOf("Dr. Rajendra Prasad", "Jawaharlal Nehru", "APJ Abdul Kalam", "Dr. Ambedkar"),
                0
            ),

            Question(
                "Which vitamin is produced in human skin in sunlight?",
                listOf("Vitamin A", "Vitamin B", "Vitamin C", "Vitamin D"),
                3
            ),

            Question(
                "Which country gifted the Statue of Liberty to USA?",
                listOf("France", "Germany", "Canada", "Italy"),
                0
            ),

            Question(
                "Which is the smallest continent?",
                listOf("Europe", "Africa", "Australia", "Antarctica"),
                2
            ),

            Question(
                "Who invented the telephone?",
                listOf("Thomas Edison", "Alexander Graham Bell", "Newton", "Einstein"),
                1
            ),

            Question(
                "Which Indian river is the longest?",
                listOf("Ganga", "Yamuna", "Godavari", "Krishna"),
                0
            ),

            Question(
                "Which metal is liquid at room temperature?",
                listOf("Iron", "Mercury", "Silver", "Copper"),
                1
            ),

            Question(
                "3, 6, 9, 12, ?",
                listOf("14", "15", "18", "21"),
                1
            ),

            Question(
                "Find the odd one out:",
                listOf("Car", "Bus", "Train", "Aeroplane"),
                2
            ),

            Question(
                "If 1 = 3, 2 = 6, 3 = 9 then 4 = ?",
                listOf("10", "12", "14", "16"),
                1
            ),

            Question(
                "Which word cannot be formed from 'TEACHER'?",
                listOf("REACH", "HEART", "EACH", "TRACE"),
                3
            ),

            Question(
                "10, 20, 40, 80, ?",
                listOf("100", "120", "160", "200"),
                2
            ),

            Question(
                "Find the missing number: 1, 4, 9, 16, ?",
                listOf("20", "24", "25", "30"),
                2
            ),

            Question(
                "If South-East becomes North, then what will West become?",
                listOf("South", "North", "East", "South-East"),
                3
            ),

            Question(
                "Which one is different?",
                listOf("Circle", "Triangle", "Square", "Cube"),
                3
            ),
            Question(
                "Which gas is known as laughing gas?",
                listOf("Oxygen", "Nitrogen", "Nitrous Oxide", "Carbon Dioxide"),
                2
            ),

            Question(
                "Who wrote the Indian National Anthem?",
                listOf("Bankim Chandra Chatterjee", "Rabindranath Tagore", "Subhash Chandra Bose", "Sarojini Naidu"),
                1
            ),

            Question(
                "Which organ purifies blood in human body?",
                listOf("Heart", "Liver", "Kidney", "Lungs"),
                2
            ),

            Question(
                "Which is the hardest natural substance?",
                listOf("Gold", "Iron", "Diamond", "Platinum"),
                2
            ),

            Question(
                "Which Indian state has the longest coastline?",
                listOf("Tamil Nadu", "Andhra Pradesh", "Gujarat", "Kerala"),
                2
            ),

            Question(
                "Which instrument measures earthquake?",
                listOf("Barometer", "Seismograph", "Thermometer", "Anemometer"),
                1
            ),

            Question(
                "Which planet has maximum moons?",
                listOf("Earth", "Mars", "Saturn", "Venus"),
                2
            ),

            Question(
                "Which currency is used in Japan?",
                listOf("Yen", "Won", "Dollar", "Peso"),
                0
            ),

            Question(
                "2, 5, 10, 17, ?",
                listOf("24", "26", "28", "30"),
                1
            ),

            Question(
                "Find the odd one out:",
                listOf("Pen", "Pencil", "Eraser", "Notebook"),
                3
            ),

            Question(
                "If CAT = 24, then DOG = ?",
                listOf("26", "27", "28", "29"),
                2
            ),

            Question(
                "Which number comes next? 1, 1, 2, 3, 5, ?",
                listOf("6", "7", "8", "9"),
                2
            ),

            Question(
                "A is taller than B, B is taller than C. Who is shortest?",
                listOf("A", "B", "C", "Cannot say"),
                2
            ),

            Question(
                "Find the missing term: Z, X, V, T, ?",
                listOf("R", "Q", "P", "O"),
                0
            ),

            Question(
                "Which one does not belong?",
                listOf("Rose", "Lotus", "Mango", "Lily"),
                2
            ),

            Question(
                "If Monday is coded as 1, Tuesday as 2, then Sunday is?",
                listOf("6", "7", "5", "4"),
                1
            ),
            Question(
                "Which vitamin is produced when skin is exposed to sunlight?",
                listOf("Vitamin A", "Vitamin B", "Vitamin C", "Vitamin D"),
                3
            ),

            Question(
                "Who is known as the Missile Man of India?",
                listOf("APJ Abdul Kalam", "Vikram Sarabhai", "Homi Bhabha", "Rakesh Sharma"),
                0
            ),

            Question(
                "Which country gifted the Statue of Liberty to USA?",
                listOf("France", "Germany", "Canada", "UK"),
                0
            ),

            Question(
                "What is the national tree of India?",
                listOf("Neem", "Peepal", "Banyan", "Mango"),
                2
            ),

            Question(
                "Which blood group is known as universal donor?",
                listOf("A", "B", "AB", "O"),
                3
            ),

            Question(
                "Which continent is called the Dark Continent?",
                listOf("Asia", "Africa", "Australia", "Europe"),
                1
            ),

            Question(
                "Which is the largest desert in the world?",
                listOf("Sahara", "Gobi", "Thar", "Antarctica"),
                3
            ),

            Question(
                "Which Indian city is known as Silicon Valley of India?",
                listOf("Hyderabad", "Pune", "Bengaluru", "Chennai"),
                2
            ),

            Question(
                "Which metal is liquid at room temperature?",
                listOf("Iron", "Mercury", "Silver", "Aluminium"),
                1
            ),

            Question(
                "Which festival is called the Festival of Lights?",
                listOf("Holi", "Eid", "Diwali", "Christmas"),
                2
            ),

            Question(
                "3, 9, 27, ?, 243",
                listOf("54", "81", "90", "108"),
                1
            ),

            Question(
                "Find the odd one out:",
                listOf("Circle", "Triangle", "Square", "Cube"),
                3
            ),

            Question(
                "If 5 + 3 = 28, 9 + 1 = 910, then 8 + 2 = ?",
                listOf("810", "82", "102", "820"),
                0
            ),

            Question(
                "Which number comes next? 11, 22, 44, 88, ?",
                listOf("99", "121", "176", "180"),
                2
            ),

            Question(
                "A is brother of B, B is sister of C. How is A related to C?",
                listOf("Brother", "Sister", "Cousin", "Cannot say"),
                0
            ),

            Question(
                "Find the missing number: 2, 6, 12, 20, ?",
                listOf("28", "30", "32", "36"),
                0
            ),

            Question(
                "Which word does not belong?",
                listOf("Dog", "Cat", "Cow", "Chair"),
                3
            ),

            Question(
                "If APPLE = 50, then ORANGE = ?",
                listOf("60", "65", "66", "70"),
                2
            ),

            Question(
                "Which number is odd one out?",
                listOf("121", "131", "144", "161"),
                2
            ),

            Question(
                "Pointing to a girl, Ram said: She is daughter of my mother’s only son. Who is the girl?",
                listOf("Sister", "Daughter", "Wife", "Cousin"),
                1
            ),

            Question(
                "Which planet is closest to the Sun?",
                listOf("Venus", "Earth", "Mercury", "Mars"),
                2
            ),

            Question(
                "Complete the series: A, C, F, J, ?",
                listOf("M", "N", "O", "P"),
                1
            ),

            Question(
                "Which river is known as the Ganga of the South?",
                listOf("Godavari", "Krishna", "Kaveri", "Narmada"),
                2
            ),

            Question(
                "If 1 = Sunday, then 7 = ?",
                listOf("Saturday", "Friday", "Monday", "Sunday"),
                0
            ),

            Question(
                "Which gas is essential for respiration?",
                listOf("Nitrogen", "Oxygen", "Carbon Dioxide", "Hydrogen"),
                1
            ),

            Question(
                "Find the missing letter: B, E, H, K, ?",
                listOf("L", "M", "N", "O"),
                1
            ),

            Question(
                "Which is the smallest prime number?",
                listOf("0", "1", "2", "3"),
                2
            ),

            Question(
                "Which shape has four equal sides?",
                listOf("Rectangle", "Triangle", "Square", "Circle"),
                2
            ),

            Question(
                "What comes next? 100, 90, 80, ?",
                listOf("75", "70", "65", "60"),
                1
            ),

            Question(
                "Which one is not a programming language?",
                listOf("Java", "Python", "HTML", "Banana"),
                3
            )
        )
        return questions.random()
    }
}
