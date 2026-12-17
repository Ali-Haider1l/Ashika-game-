package com.ashika.game

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*
import android.content.res.ColorStateList
import kotlin.random.Random

class MainActivity : Activity() {
    private val bg = Color.rgb((10),15,29)
    private val panel = Color.rgb(22,31,51)
    private val gold = Color.rgb(255,190,65)
    private val muted = Color.rgb(160,174,199)
    private val prefs by lazy { getSharedPreferences("ashika_game", MODE_PRIVATE) }
    private var coins = 0
    private var points = 0
    private var tab = "Home"
    private lateinit var body: LinearLayout
    private lateinit var coinLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        coins = prefs.getInt("coins", 500)
        points = prefs.getInt("points", 0)
        showApp()
    }
    private fun save() { prefs.edit().putInt("coins", coins).putInt("points", points).apply() }
    private fun dp(n: Int) = (n * resources.displayMetrics.density).toInt()

    private fun showApp() {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(bg) }
        val header = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; setPadding(dp(18),dp(18),dp(18),dp(14)); setBackgroundColor(Color.rgb(14,21,38)) }
        header.addView(TextView(this).apply { text = "✦ ASHIKA GAME"; textSize = 21f; typeface = Typeface.DEFAULT_BOLD; setTextColor(gold) }, LinearLayout.LayoutParams(0,dp(42),1f))
        coinLabel = TextView(this).apply { textSize=14f; typeface=Typeface.DEFAULT_BOLD; setTextColor(gold); gravity=Gravity.CENTER }
        header.addView(coinLabel)
        root.addView(header)
        val scroll = ScrollView(this).apply { setFillViewport(true) }
        body = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(16),dp(16),dp(16),dp(22)) }
        scroll.addView(body); root.addView(scroll,LinearLayout.LayoutParams(-1,0,1f))
        val nav=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL; setPadding(dp(4),dp(8),dp(4),dp(8)); setBackgroundColor(Color.rgb(14,21,38)) }
        listOf("Home","Games","Rewards","Profile").forEach { name ->
            nav.addView(TextView(this).apply {
                text=when(name) { "Home"->"⌂\nHome"; "Games"->"🎮\nGames"; "Rewards"->"★\nRewards"; else->"☺\nProfile" }
                gravity=Gravity.CENTER; textSize=12f; setTextColor(if(tab==name) gold else muted); setPadding(0,dp(5),0,dp(5))
                setOnClickListener { tab=name; render() }
            },LinearLayout.LayoutParams(0,dp(54),1f))
        }
        root.addView(nav); setContentView(root); render()
    }
    private fun render() {
        coinLabel.text="🟡 $coins"; body.removeAllViews()
        when(tab) { "Home"->home(); "Games"->games(); "Rewards"->rewards(); else->profile() }
    }
    private fun heading(text:String, sub:String?=null) {
        body.addView(TextView(this).apply { this.text=text; textSize=23f; typeface=Typeface.DEFAULT_BOLD; setTextColor(Color.WHITE); setPadding(0,dp(4),0,dp(4)) })
        if(sub!=null) body.addView(TextView(this).apply { this.text=sub; textSize=13f; setTextColor(muted); setPadding(0,0,0,dp(12)) })
    }
    private fun card(title:String, description:String, action:String, onClick:()->Unit) {
        val box=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(16),dp(15),dp(16),dp(15)); setBackgroundColor(panel) }
        box.addView(TextView(this).apply { text=title; textSize=18f; typeface=Typeface.DEFAULT_BOLD; setTextColor(Color.WHITE) })
        box.addView(TextView(this).apply { text=description; textSize=13f; setTextColor(muted); setPadding(0,dp(5),0,dp(12)) })
        box.addView(Button(this).apply { text=action; isAllCaps=false; backgroundTintList=ColorStateList.valueOf(gold); setTextColor(Color.BLACK); setOnClickListener { onClick() } })
        body.addView(box,LinearLayout.LayoutParams(-1,-2).apply { bottomMargin=dp(12) })
    }
    private fun home() {
        heading("Welcome to Ashika Game","Play mini games, complete missions and collect virtual coins.")
        val hero=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(18),dp(20),dp(18),dp(20)); setBackgroundColor(Color.rgb(47,39,57)) }
        hero.addView(TextView(this).apply { text="YOUR PLAY ZONE"; textSize=12f; setTextColor(gold) })
        hero.addView(TextView(this).apply { text="Have fun. Earn points."; textSize=24f; typeface=Typeface.DEFAULT_BOLD; setTextColor(Color.WHITE); setPadding(0,dp(6),0,dp(5)) })
        hero.addView(TextView(this).apply { text="Demo coins only • No deposits • No cash prizes"; textSize=12f; setTextColor(muted) })
        body.addView(hero,LinearLayout.LayoutParams(-1,-2).apply { bottomMargin=dp(18) })
        heading("Featured games")
        card("⚡ Quick Tap Challenge","Tap as fast as you can and collect points.","PLAY NOW"){quickTap()}
        card("🔢 Number Guess","Find the secret number in a few attempts.","PLAY NOW"){numberGuess()}
        card("🎯 Daily Mission","Claim your daily virtual coin bonus.","VIEW REWARDS"){tab="Rewards";render()}
    }
    private fun games() {
        heading("Game Arcade","Choose a mini game. All rewards are virtual demo points.")
        card("⚡ Quick Tap Challenge","A 10-second reflex challenge. Each tap adds score.","START CHALLENGE"){quickTap()}
        card("🔢 Number Guess","Guess a number from 1 to 10. Correct guesses earn points.","PLAY"){numberGuess()}
        card("🧠 Daily Brain Teaser","A simple daily question for practice.","PLAY"){brainTeaser()}
    }
    private fun quickTap() {
        var count=0
        val box=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(16),dp(16),dp(16),dp(16)); setBackgroundColor(panel) }
        box.addView(TextView(this).apply { text="QUICK TAP"; textSize=22f; typeface=Typeface.DEFAULT_BOLD; setTextColor(gold) })
        val score=TextView(this).apply { text="Taps: 0"; textSize=20f; setTextColor(Color.WHITE); setPadding(0,dp(16),0,dp(16)) }; box.addView(score)
        box.addView(Button(this).apply { text="TAP ME!"; isAllCaps=false; textSize=20f; backgroundTintList=ColorStateList.valueOf(gold); setTextColor(Color.BLACK); setOnClickListener { count++; score.text="Taps: $count" } })
        box.addView(Button(this).apply { text="FINISH & SAVE SCORE"; isAllCaps=false; setOnClickListener { points+=count; coins+=count; save(); Toast.makeText(this@MainActivity,"Added $count demo coins!",Toast.LENGTH_SHORT).show(); tab="Games"; render() } })
        body.addView(box)
    }
    private fun numberGuess() {
        val answer=Random.nextInt(1,11); var attempts=0
        val box=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(dp(16),dp(16),dp(16),dp(16)); setBackgroundColor(panel) }
        box.addView(TextView(this).apply { text="GUESS THE NUMBER"; textSize=20f; typeface=Typeface.DEFAULT_BOLD; setTextColor(gold) })
        val input=EditText(this).apply { hint="Enter 1 to 10"; inputType=2; setTextColor(Color.WHITE); setHintTextColor(muted) }; box.addView(input)
        val result=TextView(this).apply { text="You have 3 attempts."; setTextColor(muted); setPadding(0,dp(8),0,dp(8)) }; box.addView(result)
        val guess=Button(this).apply { text="CHECK"; isAllCaps=false; setOnClickListener {
            val n=input.text.toString().toIntOrNull()
            if(n==null || n !in 1..10) { input.error="Choose 1–10"; return@setOnClickListener }
            attempts++
            if(n==answer) { coins+=25; points+=25; save(); result.text="Correct! +25 demo coins. 🎉"; isEnabled=false; coinLabel.text="🟡 $coins" }
            else if(attempts>=3) { result.text="Out of attempts. The number was $answer."; isEnabled=false }
            else result.text=if(n<answer) "Try a higher number. ${3-attempts} left." else "Try a lower number. ${3-attempts} left."
        } }; box.addView(guess); body.addView(box)
    }
    private fun brainTeaser() {
        heading("Brain Teaser","Which one is an even number?")
        listOf("7","12","15").forEach { choice ->
            body.addView(Button(this).apply { text=choice; isAllCaps=false; setOnClickListener {
                if(choice=="12") { coins+=10; points+=10; save(); coinLabel.text="🟡 $coins"; Toast.makeText(this@MainActivity,"Correct! +10 demo coins",Toast.LENGTH_SHORT).show() }
                else Toast.makeText(this@MainActivity,"Try again next time.",Toast.LENGTH_SHORT).show()
            } })
        }
    }
    private fun rewards() {
        heading("Rewards & Missions","Earn virtual coins by playing. Coins have no cash value.")
        card("🎁 Daily login bonus","A one-time demo bonus for this installation.","CLAIM 50 COINS") {
            val today=java.text.SimpleDateFormat("yyyyMMdd",java.util.Locale.US).format(java.util.Date())
            if(prefs.getString("claimed_day","")==today) Toast.makeText(this,"Today's bonus already claimed.",Toast.LENGTH_SHORT).show()
            else { coins+=50; prefs.edit().putString("claimed_day",today).apply(); save(); render(); Toast.makeText(this,"50 demo coins added!",Toast.LENGTH_SHORT).show() }
        }
        card("🏅 Player progress","Total earned points: $points","VIEW PROFILE"){tab="Profile";render()}
        val level=if(points>=500) "Gold" else if(points>=150) "Silver" else "Bronze"
        card("⭐ VIP progress","Demo level: $level. Play mini games to gain points.","PLAY GAMES"){tab="Games";render()}
    }
    private fun profile() {
        heading("Player Profile","Your local demo account")
        val level=if(points>=500) "Gold" else if(points>=150) "Silver" else "Bronze"
        card("👤 Guest Player","Account type: Offline guest\nVirtual coins: $coins\nTotal points: $points\nVIP demo level: $level","RESET DEMO PROGRESS") {
            coins=500; points=0; prefs.edit().clear().apply(); save(); render()
        }
        card("🛟 Help & Support","This prototype works offline. No account, payment or server connection is configured.","OK"){Toast.makeText(this,"Support section is a demo placeholder.",Toast.LENGTH_SHORT).show()}
        body.addView(TextView(this).apply { text="ASHIKA GAME • DEMO EDITION\nNo real-money gambling, betting, deposits, withdrawals or cash prizes. Coins are stored locally on this device and have no monetary value."; textSize=12f; setTextColor(muted); setPadding(dp(4),dp(8),dp(4),dp(8)) })
    }
    @Deprecated("Deprecated in Android")
    override fun onBackPressed() { if(tab!="Home"){tab="Home";render()} else super.onBackPressed() }
}
