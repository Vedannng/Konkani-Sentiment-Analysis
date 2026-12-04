package com.google.konkani_sentiment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SearchActivity extends AppCompatActivity {

    private ImageButton homeButton, userButton, historyButton;
    private Button backButton;
    private EditText displayText;
    private TextView sentimentBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);

        // Initialize UI components
        homeButton = findViewById(R.id.home);
        userButton = findViewById(R.id.user);
        historyButton = findViewById(R.id.history);
        backButton = findViewById(R.id.BackBtn);
        displayText = findViewById(R.id.displayText);
        sentimentBox = findViewById(R.id.sentimentBox);

        // Get user input from HomeActivity
        Intent intent = getIntent();
        String userInput = intent.getStringExtra("user_text");

        if (userInput != null) {
            displayText.setText(userInput);
            String sentiment = getKeywordBasedSentiment(userInput);
            sentimentBox.setText(sentiment); // ✅ Display result inside the white box
        }

        // Navigation buttons
        homeButton.setOnClickListener(v -> {
            Intent intent1 = new Intent(SearchActivity.this, HomeActivity.class);
            startActivity(intent1);
        });

        userButton.setOnClickListener(v -> {
            Intent intent1 = new Intent(SearchActivity.this, UserActivity.class);
            startActivity(intent1);
        });

        historyButton.setOnClickListener(v -> {
            Intent intent1 = new Intent(SearchActivity.this, HistoryActivity.class);
            startActivity(intent1);
        });

        backButton.setOnClickListener(v -> {
            Intent intent1 = new Intent(SearchActivity.this, HomeActivity.class);
            startActivity(intent1);
        });
    }

    // ✅ Simple keyword-based sentiment logic
    private String getKeywordBasedSentiment(String text) {
        String lower = text.toLowerCase();

        String[] positive = {"sukhi", "khush", "anandit", "sukhvant", "mog", "thand", "shant", "premal", "aramvat",
                "asha", "prerit", "santusht", "garv", "anand", "anandmay", "dayalu", "khare", "satya", "vafadar",
                "vishwasu", "udaar", "namra", "vinamra", "budhivant", "mahatvakankshi", "abhari", "karuna", "utsahi",
                "romanchit", "uthavlele", "yashvant", "upyogi", "srujanshil", "upkari", "adarvant", "stheer", "vishrant",
                "shantmay", "prembharit", "anandkar", "nirmal", "sudh", "satkarni", "sajjan", "vishvasvant", "samadhan",
                "suyogi", "samarth", "yogy", "vijayvant", "aadarniy", "krutajny", "aashavadi", "saksham", "paripurn",
                "protsahit", "parangat", "vishvasbharit", "aadarbharit", "sadbhav", "positiv", "dhanvant", "shanticho",
                "naitik", "uchit", "nyayvant", "anandbharit", "anandachyo", "snehi", "premacho", "premkar", "snehbharit",
                "karunamay", "sudharak", "anandbhari", "ullasit", "utsahbharit", "premicho", "vishranti", "vishwasvant",
                "samrudh", "nirmalman", "aramicho", "shantmaye", "upyukt", "anukul", "anandmaye", "pramodit", "santrupt",
                "ashavadi", "vikasit", "parivartanshil", "srujanmay", "samadhanbharit", "samadhanik", "prerana",
                "vishvasvant", "uttam", "sadbhavi", "sukhkar", "prembharit", "adarniyo", "samadhanvant", "sukhad",
                "anukulkar", "anandmayi", "santulit", "vishwasniy", "sukhicho", "anandacho", "prashansha", "vishvasbharit",
                "bhavuk", "vishvasvant", "anandkarak", "prempurna", "shantikar", "sukhdai", "anandkarni", "preritkar",
                "dayaalu", "vishrambharit", "samadhanmay", "vishvasbharit", "anugrahit", "anandarupi", "utsavmay",
                "samadhanpurna", "anandpurna", "prempurna", "bare","sukhmay", "shantpurna", "asa"};


        String[] negative = {"asabhya", "khote", "fals", "baro nah", "aalshi", "nah", "na", "kuske", "paade", "ahankari", "swarthi", "lobhi",
                "bejababdar", "krur", "murkh", "fodo", "hatti", "raag", "raagavlo", "beparva", "asabhbursoya", "niradayi",
                "beizzat", "dukhi", "radta", "nirasha", "chinta", "bekar", "trast", "nirash", "dukhavlo", "andhar",
                "asantusht", "bhilo", "bhiyalo", "chor", "ladday", "addata", "dvesh", "vaad", "harlo", "bhitro", "vayt",
                "kathin", "dusht", "tutlo", "melo", "melelo", "kapat", "lobhi", "bebdo", "dukhicho", "uddas", "ragar",
                "niras", "ashant", "asukh", "dukhad", "krupit", "vyathit", "trastit", "asantulit", "vishvasghati", "krodhit",
                "shokakulik", "dukhbharit", "beiman", "akrutajny", "asamadhan", "dukhmay", "nirbhaykar", "vair", "dveshkar",
                "bhaykar", "bhitri", "dukhvay", "ashantmay", "uljal", "aghat", "vedanakar", "dukhadayak", "bhayvant",
                "dukhkar", "asantosh", "ragarbharit", "rogi", "kamzor", "aayushkha", "kleshkar", "nirbal", "krodhkar",
                "akrur", "asamarth", "aasur", "naitiknahin", "khinn", "udasskar", "akrurkar", "galti", "avidyavant", "galat",
                "falskar", "durbhagvant", "bhaykar", "asukhkar", "khinnmay", "ashantikar", "uljhit", "ragarit", "dukhbharit",
                "asamadhanmay", "nirasvant", "bhaymay", "dveshmay", "dushman", "kapati", "kleshmay", "bhaykarit",
                "ashantvant", "uljhitkar", "bhaykarak", "kalmash", "dukhit", "vedanamay", "niradar", "dukhkarit", "ragarit",
                "asamadhanpurna", "dushkar", "dukhpurna", "bhaypurna", "asantoshkar", "beimanik", "falsvant", "asukhvant",
                "ragaracho", "uljhitvant", "bhaykaracho", "dukhicho", "nirbhag", "trastmay", "asamadhanik", "uljhalit",
                "bhaykarni", "asukhbhari", "niradarit", "bhayachyo", "vairkar", "nindakar", "asabhvayt", "ashanticho",
                "akruracho", "asamadhanik", "durbhag", "dukhavlikar", "bhayvant", "ashantpurna", "bhitri", "aakrant",
                "niraspurna", "aadarrahit", "durbhagkar", "khinnkar", "bhaykarit", "vedanabhari", "dukhakulik", "bhayachit",
                "asantulitkar", "dushkarni", "bhaykarik", "aashant", "ragarik", "asukhicho"};

        for (String word : positive) {
            if (lower.contains(word)) {
                return "Positive 😀";
            }
        }

        for (String word : negative) {
            if (lower.contains(word)) {
                return "Negative 😞";
            }
        }

        return "Neutral 😐";
    }
}
