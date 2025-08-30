fun loadAssets() {
        // Ball assets
        ballSprite = AssetManager.loadSprite("ball.png")
        ballShadowSprite = AssetManager.loadSprite("ball_shadow.png")
        
        // Goalkeeper assets
        goalkeeperIdleSprites = AssetManager.loadSprites("gk_idle", 24)
        goalkeeperSaveRightSprites = AssetManager.loadSprites("gk_save_right", 34)
        goalkeeperSaveLeftSprites = AssetManager.loadSprites("gk_save_left", 34)
        goalkeeperSaveCenterDownSprites = AssetManager.loadSprites("gk_save_center_down", 51)
        goalkeeperSaveCenterUpSprites = AssetManager.loadSprites("gk_save_center_up", 25)
        goalkeeperSaveDownLeftSprites = AssetManager.loadSprites("gk_save_down_left", 34)
        goalkeeperSaveDownRightSprites = AssetManager.loadSprites("gk_save_down_right", 34)
        goalkeeperSaveCenterSprites = AssetManager.loadSprites("gk_save_center", 25)
        goalkeeperSaveSideLeftSprites = AssetManager.loadSprites("gk_save_side_left", 30)
        goalkeeperSaveSideRightSprites = AssetManager.loadSprites("gk_save_side_right", 30)
        goalkeeperSaveSideUpLeftSprites = AssetManager.loadSprites("gk_save_side_up_left", 30)
        goalkeeperSaveSideUpRightSprites = AssetManager.loadSprites("gk_save_side_up_right", 30)
        goalkeeperSaveSideLowLeftSprites = AssetManager.loadSprites("gk_save_side_low_left", 51)
        goalkeeperSaveSideLowRightSprites = AssetManager.loadSprites("gk_save_side_low_right", 51)
        goalkeeperSaveUpLeftSprites = AssetManager.loadSprites("gk_save_up_left", 36)
        goalkeeperSaveUpRightSprites = AssetManager.loadSprites("gk_save_up_right", 36)
        
        // Player assets
        playerSprites = AssetManager.loadSprites("player", 31)
        
        // UI assets
        goalSprite = AssetManager.loadSprite("goal.png")
        fieldBackgroundSprite = AssetManager.loadSprite("bg_game.jpg")
        menuBackgroundSprite = AssetManager.loadSprite("bg_menu.jpg")
        startBallSprite = AssetManager.loadSprite("start_ball.png")
        handTouchSprite = AssetManager.loadSprite("hand_touch.png")
        cursorSprite = AssetManager.loadSprite("cursor.png")
        shotLeftSprite = AssetManager.loadSprite("shot_left.png")
        
        // Button assets
        playButtonSprite = AssetManager.loadSprite("but_play.png")
        exitButtonSprite = AssetManager.loadSprite("but_exit.png")
        pauseButtonSprite = AssetManager.loadSprite("but_pause.png")
        continueButtonSprite = AssetManager.loadSprite("but_continue.png")
        restartButtonSprite = AssetManager.loadSprite("but_restart.png")
        homeButtonSprite = AssetManager.loadSprite("but_home.png")
        infoButtonSprite = AssetManager.loadSprite("but_info.png")
        audioIconSprite = AssetManager.loadSprite("audio_icon.png")
        fullscreenButtonSprite = AssetManager.loadSprite("but_fullscreen.png")
        yesButtonSprite = AssetManager.loadSprite("but_yes.png")
        noButtonSprite = AssetManager.loadSprite("but_no.png")
        arrowLeftSprite = AssetManager.loadSprite("arrow_left.png")
        arrowRightSprite = AssetManager.loadSprite("arrow_right.png")
        
        // Other assets
        messageBoxSprite = AssetManager.loadSprite("msg_box.png")
        progressBarSprite = AssetManager.loadSprite("progress_bar.png")
        logoSprite = AssetManager.loadSprite("logo_ctl.png")
    }