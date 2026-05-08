package com.example.app1_musicrecommendation

import android.annotation.SuppressLint
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class HomeActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {
    //Create Media Player
    private lateinit var mediaPlayer: MediaPlayer

    //List of Moods for Mood Spinner
    var listOfMoods = arrayOf(
        "Happy", "Sad", "Energetic", "Chill", "Angry"
    )

    //List of Genres for Genre Spinner
    var listOfGenres = arrayOf(
        "Indie", "Rock", "Pop", "Orchestral", "Dark Cabaret"
    )


    @SuppressLint("SetTextI18n", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        //================== POP UP MODAL ==================

        val dialogBuilder = AlertDialog.Builder(this, R.style.CustomDialog)
        val dialogView = layoutInflater.inflate(R.layout.modal_layout, null)
        dialogBuilder.setView(dialogView)
        dialogBuilder.setCancelable(false)
        val instructionsDialog = dialogBuilder.create()

        instructionsDialog.show()

        val proceedBtn: Button = dialogView.findViewById(R.id.button_proceed)

        proceedBtn.setOnClickListener {
            instructionsDialog.dismiss()
        }


        //================== SPINNERS ==================

        // Get Spinners from activity_home.xml
        val spin = findViewById<Spinner>(R.id.moodSpinner)
        spin.onItemSelectedListener = this
        val spin2 = findViewById<Spinner>(R.id.genreSpinner)
        spin2.onItemSelectedListener = this

        // Create the instances of ArrayAdapters
        val ad: ArrayAdapter<*> = ArrayAdapter<Any?>(
            this,
            R.layout.selected_spinner_item, listOfMoods
        )
        val ad2: ArrayAdapter<*> = ArrayAdapter<Any?>(
            this,
            R.layout.selected_spinner_item, listOfGenres
        )

        // Set Spinner Layout
        ad.setDropDownViewResource(
            R.layout.spinner_items
        )
        ad2.setDropDownViewResource(
            R.layout.spinner_items
        )

        // Set the ArrayAdapters' data on the Spinners, which binds data to spinners
        spin.adapter = ad
        spin2.adapter = ad2


        //Initialize Media PLayer Song
        mediaPlayer = MediaPlayer.create(this, R.raw.kissheryoufool)


        //================== SUBMIT ==================

        //Get submit button from activity_home.xml
        val btnSubmit = findViewById<Button>(R.id.button_submit)

        //Listens for Submit Click
        btnSubmit.setOnClickListener {

            //Avoid overlapping Media Players
            if (mediaPlayer.isPlaying) {
                mediaPlayer.stop()
                mediaPlayer.release()
            }

            //"Combined" Visual Indicator
            Toast.makeText(this, "Mood and Genre Combined!", Toast.LENGTH_LONG).show()

            //================== SONG BUTTONS ==================

            //Get Song Action Buttons from activity_home.xml
            val playBtn = findViewById<Button>(R.id.button_play)
            val pauseBtn = findViewById<Button>(R.id.button_pause)
            val stopBtn = findViewById<Button>(R.id.button_stop)

            //Play Music After Submit
            playBtn.setOnClickListener {
                mediaPlayer.start()
                Toast.makeText(applicationContext, "Playing Music!", Toast.LENGTH_SHORT).show()

                // Change Button Appearance
                playBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.bright_green))
                pauseBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
                stopBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
            }

            //Pause Music After Submit
            pauseBtn.setOnClickListener {
                if (mediaPlayer.isPlaying) {
                    mediaPlayer.pause()
                    Toast.makeText(applicationContext, "Music Paused!", Toast.LENGTH_SHORT).show()

                    // Change Button Appearance
                    pauseBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.bright_green))
                    playBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
                    stopBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
                }
            }

            //Stop Music After Submit
            stopBtn.setOnClickListener {
                if (mediaPlayer.isPlaying) {
                    mediaPlayer.stop()

                    mediaPlayer.prepare()
                    Toast.makeText(applicationContext, "Music Stopped!", Toast.LENGTH_SHORT).show()

                    // Change Button Appearance
                    stopBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.bright_green))
                    playBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
                    pauseBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
                }
            }

            //Reset Button Appearance
            playBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
            pauseBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))
            stopBtn.setBackgroundTintList(ContextCompat.getColorStateList(this,R.color.dark_green))

            //================== SONG COMBINER ==================

            //Get Title and Artist from activity_home.xml
            val twSongTitle = findViewById<TextView>(R.id.song_title)
            val twArtist = findViewById<TextView>(R.id.artist)

            // Display Song
            when (spin.selectedItemPosition) {

                //================== HAPPY ==================

                //Indie
                0 if spin2.selectedItemPosition == 0 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.kissheryoufool)
                    twSongTitle.text = "Kiss her you fool"
                    twArtist.text = "By Kids That Fly"
                }

                //Rock
                0 if spin2.selectedItemPosition == 1 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.virginiahighlands)
                    twSongTitle.text = "Virginia Highlands"
                    twArtist.text = "By West 22nd"
                }

                //Pop
                0 if spin2.selectedItemPosition == 2 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.hottogo)
                    twSongTitle.text = "HOT TO GO!"
                    twArtist.text = "By Chappell Roan"
                }

                //Orchestral
                0 if spin2.selectedItemPosition == 3 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.lovergirl)
                    twSongTitle.text = "Lover Girl"
                    twArtist.text = "By Laufey"
                }

                //Dark Cabaret
                0 if spin2.selectedItemPosition == 4 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.imemyself)
                    twSongTitle.text = "I/Me/Myself"
                    twArtist.text = "By Will Wood"
                }

                //================== SAD ==================

                //Indie
                1 if spin2.selectedItemPosition == 0 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.takeitwithyou)
                    twSongTitle.text = "Take It With You"
                    twArtist.text = "By Cameron Winter"
                }

                //Rock
                1 if spin2.selectedItemPosition == 1 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.icanthandlechange)
                    twSongTitle.text = "I can't handle change"
                    twArtist.text = "By Roar"
                }

                //Pop
                1 if spin2.selectedItemPosition == 2 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.impostorsyndrome)
                    twSongTitle.text = "Impostor Syndrome"
                    twArtist.text = "By Sydney Gish"
                }

                //Orchestral
                1 if spin2.selectedItemPosition == 3 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.duet)
                    twSongTitle.text = "Omori - Duet"
                    twArtist.text = "By OMOCAT"
                }

                //Dark Cabaret
                1 if spin2.selectedItemPosition == 4 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.euthanasia)
                    twSongTitle.text = "Euthanasia"
                    twArtist.text = "By Will Wood"
                }

                //================== ENERGETIC ==================

                //Indie
                2 if spin2.selectedItemPosition == 0 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.everythingyoudo)
                    twSongTitle.text = "Everything You Do"
                    twArtist.text = "By The Happy Fits"
                }

                //Rock
                2 if spin2.selectedItemPosition == 1 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.suzerainty)
                    twSongTitle.text = "Suzerainty"
                    twArtist.text = "By Polite Fiction"
                }

                //Pop
                2 if spin2.selectedItemPosition == 2 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.deeplystillinlove)
                    twSongTitle.text = "Deeply Still In Love"
                    twArtist.text = "By ROLE MODEL"
                }

                //Orchestral
                2 if spin2.selectedItemPosition == 3 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.totoro)
                    twSongTitle.text = "My Neighbor Totoro Theme"
                    twArtist.text = "By Joe Hisaishi and Azumi Inoue"
                }

                //Dark Cabaret
                2 if spin2.selectedItemPosition == 4 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.secondsightseer)
                    twSongTitle.text = "2econd 2ight 2eer (that was fun, goodbye.)"
                    twArtist.text = "By Will Wood"
                }

                //================== CHILL ==================

                //Indie
                3 if spin2.selectedItemPosition == 0 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.illbedamned)
                    twSongTitle.text = "I'll Be Damned"
                    twArtist.text = "By Dutch Interior"
                }

                //Rock
                3 if spin2.selectedItemPosition == 1 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.kiwi)
                    twSongTitle.text = "Kiwi"
                    twArtist.text = "By Quarters"
                }

                //Pop
                3 if spin2.selectedItemPosition == 2 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.nicotinedream)
                    twSongTitle.text = "Nicotine Dream"
                    twArtist.text = "By Breakup Shoes"
                }

                //Orchestral
                3 if spin2.selectedItemPosition == 3 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.mrsmagicstrings)
                    twSongTitle.text = "Mrs Magic (Strings Version)"
                    twArtist.text = "By Strawberry Guy"
                }

                //Dark Cabaret
                3 if spin2.selectedItemPosition == 4 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.whitenoise)
                    twSongTitle.text = "White Noise"
                    twArtist.text = "By Will Wood"
                }

                //================== ANGRY ==================

                //Indie
                4 if spin2.selectedItemPosition == 0 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.beachlifeindeath)
                    twSongTitle.text = "Beach Life-In-Death"
                    twArtist.text = "By Car Seat Headrest"
                }

                //Rock
                4 if spin2.selectedItemPosition == 1 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.romanceisboring)
                    twSongTitle.text = "Romance Is Boring (2020 Remaster)"
                    twArtist.text = "By Los Campesinos!"
                }

                //Pop
                4 if spin2.selectedItemPosition == 2 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.jamesdean)
                    twSongTitle.text = "James Dean"
                    twArtist.text = "By The Wrecks"
                }

                //Orchestral
                4 if spin2.selectedItemPosition == 3 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.sonataindminorop27)
                    twSongTitle.text = "Ysaye Sonata in D Minor, Ballade, Op.27, No. 3"
                    twArtist.text = "By Chloe Chua"
                }

                //Dark Cabaret
                4 if spin2.selectedItemPosition == 4 -> {
                    mediaPlayer = MediaPlayer.create(this, R.raw.thermodynamiclawyer)
                    twSongTitle.text = "Thermodynamic Lawyer Esq, G.F.D."
                    twArtist.text = "By Will Wood and the Tapeworms"
                }
            }
        }
    }

    //Pause
    override fun onPause() {
        super.onPause()
        if (mediaPlayer.isPlaying) {
            mediaPlayer.pause()
        }
    }

    //Show Toast on select
    override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long)
    {
        // make toast of name of mood and genre
        // which is selected in spinner
        when (parent.id) {
            R.id.moodSpinner -> {
                Toast.makeText(applicationContext, listOfMoods[position], Toast.LENGTH_SHORT).show()
            }
            R.id.genreSpinner -> {
                Toast.makeText(applicationContext, listOfGenres[position], Toast.LENGTH_SHORT).show()
            }
        }
    }

    //No Selection
    override fun onNothingSelected(parent: AdapterView<*>?) {}

}
