package com.example.quotegenerator

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {


    private val quoteList = listOf(
        "Education is the most powerful weapon which you can use to change the world." to "Nelson Mandela",
        "The beautiful thing about learning is that no one can take it from you." to "B.B. King",
        "Live as if you were to die tomorrow. Learn as if you were to live forever." to "Mahatma Gandhi",
        "An investment in knowledge pays the best interest." to "Benjamin Franklin",
        "The expert in anything was once a beginner." to "Helen Hayes",
        "Learning never exhausts the mind." to "Leonardo da Vinci",
        "You don't have to be great to start, but you have to start to be great." to "Zig Ziglar",
        "The more that you read, the more things you will know. The more that you learn, the more places you'll go." to "Dr. Seuss",
        "Education is not preparation for life; education is life itself." to "John Dewey",
        "Develop a passion for learning. If you do, you will never cease to grow." to "Anthony J. D'Angelo",
        "The capacity to learn is a gift; the ability to learn is a skill; the willingness to learn is a choice." to "Brian Herbert",
        "Tell me and I forget, teach me and I may remember, involve me and I learn." to "Benjamin Franklin",
        "I am always doing that which I cannot do, in order that I may learn how to do it." to "Pablo Picasso",
        "The only person who is educated is the one who has learned how to learn and change." to "Carl Rogers",
        "Study hard what interests you the most in the most undisciplined, irreverent and original manner possible." to "Richard Feynman",
        "Learning is not attained by chance, it must be sought for with ardor and attended to with diligence." to "Abigail Adams",
        "Education is the passport to the future, for tomorrow belongs to those who prepare for it today." to "Malcolm X",
        "The roots of education are bitter, but the fruit is sweet." to "Aristotle",
        "Do not wait to strike till the iron is hot; but make it hot by striking." to "William Butler Yeats",
        "It is not that I'm so smart. But I stay with the questions much longer." to "Albert Einstein",
        "Success is no accident. It is hard work, perseverance, learning, studying, sacrifice." to "Pele",
        "The mind is not a vessel to be filled, but a fire to be kindled." to "Plutarch",
        "Self-education is, I firmly believe, the only kind of education there is." to "Isaac Asimov",
        "Anyone who stops learning is old, whether at twenty or eighty." to "Henry Ford",
        "The great aim of education is not knowledge but action." to "Herbert Spencer",
        "Formal education will make you a living; self-education will make you a fortune." to "Jim Rohn",
        "Nine-tenths of education is encouragement." to "Anatole France",
        "Learning is a treasure that will follow its owner everywhere." to "Chinese Proverb",
        "A person who won't read has no advantage over one who can't read." to "Mark Twain",
        "Children must be taught how to think, not what to think." to "Margaret Mead",
        "The whole purpose of education is to turn mirrors into windows." to "Sydney J. Harris",
        "Education is the ability to listen to almost anything without losing your temper or your self-confidence." to "Robert Frost",
        "It is the mark of an educated mind to be able to entertain a thought without accepting it." to "Aristotle",
        "The function of education is to teach one to think intensively and to think critically." to "Martin Luther King Jr.",
        "Education breeds confidence. Confidence breeds hope. Hope breeds peace." to "Confucius",
        "He who opens a school door, closes a prison." to "Victor Hugo",
        "The philosophy of the school room in one generation will be the philosophy of government in the next." to "Abraham Lincoln",
        "Intelligence plus character—that is the goal of true education." to "Martin Luther King Jr.",
        "Learning starts with failure; the first failure is the beginning of education." to "John Hersey",
        "Mistakes are the portals of discovery." to "James Joyce",
        "I have not failed. I've just found 10,000 ways that won't work." to "Thomas Edison",
        "Failure is simply the opportunity to begin again, this time more intelligently." to "Henry Ford",
        "Our greatest glory is not in never failing, but in rising every time we fail." to "Confucius",
        "The only real mistake is the one from which we learn nothing." to "Henry Ford",
        "Doubt kills more dreams than failure ever will." to "Suzy Kassem",
        "If you are not willing to learn, no one can help you. If you are determined to learn, no one can stop you." to "Zig Ziglar",
        "Wisdom is not a product of schooling but of the lifelong attempt to acquire it." to "Albert Einstein",
        "The more I live, the more I learn. The more I learn, the more I realize, the less I know." to "Michel Legrand",
        "Real knowledge is to know the extent of one's ignorance." to "Confucius",
        "The illiterate of the 21st century will not be those who cannot read and write, but those who cannot learn, unlearn, and relearn." to "Alvin Toffler",
        "Change is the end result of all true learning." to "Leo Buscaglia",
        "You cannot open a book without learning something." to "Confucius",
        "A good teacher can inspire hope, ignite the imagination, and instill a love of learning." to "Brad Henry",
        "Teaching is the greatest act of optimism." to "Colleen Wilcox",
        "The art of teaching is the art of assisting discovery." to "Mark Van Doren",
        "What we learn with pleasure we never forget." to "Alfred Mercier",
        "Education is not the filling of a pail, but the lighting of a fire." to "W.B. Yeats",
        "To learn to read is to light a fire; every syllable that is spelled out is a spark." to "Victor Hugo",
        "The best teachers are those who show you where to look but don't tell you what to see." to "Alexandra K. Trenfor",
        "Curiosity is the wick in the candle of learning." to "William Arthur Ward",
        "Study the past if you would define the future." to "Confucius",
        "The purpose of learning is growth, and our minds, unlike our bodies, can continue growing as we continue to live." to "Mortimer Adler",
        "Learning is the only thing the mind never exhausts, never fears, and never regrets." to "Leonardo da Vinci",
        "Knowledge is power. Information is liberating. Education is the premise of progress." to "Kofi Annan",
        "The goal of education is the advancement of knowledge and the dissemination of truth." to "John F. Kennedy",
        "Without education, we are in a horrible and deadly danger of taking educated people seriously." to "G.K. Chesterton",
        "The object of education is to prepare the young to educate themselves throughout their lives." to "Robert M. Hutchins",
        "Education is what remains after one has forgotten what one has learned in school." to "Albert Einstein",
        "It is impossible for a man to learn what he thinks he already knows." to "Epictetus",
        "The man who asks a question is a fool for a minute, the man who does not ask is a fool for life." to "Confucius",
        "He who learns but does not think, is lost! He who thinks but does not learn is in great danger." to "Confucius",
        "By three methods we may learn wisdom: First, by reflection, which is noblest; Second, by imitation, which is easiest; and third by experience, which is the bitterest." to "Confucius",
        "Learning without thought is labor lost; thought without learning is perilous." to "Confucius",
        "Education without values, as useful as it is, seems rather to make man a more clever devil." to "C.S. Lewis",
        "The highest result of education is tolerance." to "Helen Keller",
        "Education is a progressive discovery of our own ignorance." to "Will Durant",
        "The aim of education should be to teach us rather how to think, than what to think." to "James Beattie",
        "The only thing that interferes with my learning is my education." to "Albert Einstein",
        "I never teach my pupils, I only provide the conditions in which they can learn." to "Albert Einstein",
        "Education is not to reform students or amuse them or to make them expert technicians. It is to unsettle their minds, widen their horizons, inflame their intellects, teach them to think straight." to "Robert M. Hutchins",
        "The job of an educator is to teach students to see vitality in themselves." to "Joseph Campbell",
        "A teacher affects eternity; he can never tell where his influence stops." to "Henry Adams",
        "Good teaching is one-fourth preparation and three-fourths theatre." to "Gail Godwin",
        "The mediocre teacher tells. The good teacher explains. The superior teacher demonstrates. The great teacher inspires." to "William Arthur Ward",
        "In learning you will teach, and in teaching you will learn." to "Phil Collins",
        "The best way to predict your future is to create it." to "Abraham Lincoln",
        "Your education is a dress rehearsal for a life that is yours to lead." to "Nora Ephron",
        "Don't let what you cannot do interfere with what you can do." to "John Wooden",
        "Believe in yourself and all that you are. Know that there is something inside you that is greater than any obstacle." to "Christian D. Larson",
        "The future belongs to those who believe in the beauty of their dreams." to "Eleanor Roosevelt",
        "Start where you are. Use what you have. Do what you can." to "Arthur Ashe",
        "It always seems impossible until it's done." to "Nelson Mandela",
        "The secret of getting ahead is getting started." to "Mark Twain",
        "Don't watch the clock; do what it does. Keep going." to "Sam Levenson",
        "You are never too old to set another goal or to dream a new dream." to "C.S. Lewis",
        "The way to get started is to quit talking and begin doing." to "Walt Disney",
        "Quality is not an act, it is a habit." to "Aristotle",
        "We are what we repeatedly do. Excellence, then, is not an act, but a habit." to "Will Durant",
        "The beautiful thing about learning is nobody can take it away from you." to "B.B. King",
        "If you think education is expensive, try ignorance." to "Andy McIntyre",
        "The learning process is something you can incite, literally incite, like a riot." to "Audre Lorde",
        "Education is the key to unlock the golden door of freedom." to "George Washington Carver"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val tvQuoteText = findViewById<TextView>(R.id.tvQuoteText)
        val tvAuthor = findViewById<TextView>(R.id.tvAuthor)
        val btnNewQuote = findViewById<Button>(R.id.btnNewQuote)


        fun showRandomQuote() {
            val randomIndex = Random.nextInt(quoteList.size)
            val randomQuote = quoteList[randomIndex]
            tvQuoteText.text = randomQuote.first
            tvAuthor.text = "- ${randomQuote.second}"
        }


        showRandomQuote()

        btnNewQuote.setOnClickListener {
            showRandomQuote()
        }
    }
}