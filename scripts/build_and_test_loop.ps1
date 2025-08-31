Param(
    [int]$MaxIter = 10,
    [double]$Threshold = 0.95,
    [string]$Ref = ".\html5\reference.png"
)

$Art = "artifacts"
New-Item -ItemType Directory -Force -Path $Art | Out-Null

For ($i = 1; $i -le $MaxIter; $i++) {
    Write-Host "=== ITERATION $i ==="
    $iterJson = @{
        iteration = $i
        ts        = (Get-Date).ToString("o")
    } | ConvertTo-Json
    $iterJson | Out-File "$Art\iteration_${i}.json" -Encoding UTF8

    # build
    try {
        .\gradlew.bat assembleDebug *> "$Art\build_iter_${i}.log"
    } catch {
        Write-Host "BUILD FAILED on iter $i — check $Art\build_iter_${i}.log"
        Exit 1
    }

    $apk = "app\build\outputs\apk\debug\app-debug.apk"
    $screenPath = "$Art\screen_iter_${i}.png"
    $compareJson = "$Art\compare_iter_${i}.json"

    if (Get-Command adb -ErrorAction SilentlyContinue) {
        $devices = & adb devices | Select-String "device$"
        if ($devices) {
            & adb install -r $apk *> "$Art\adb_install_iter_${i}.log"
            & adb shell am start -n com.example.penaltikicks/.MainActivity
            Start-Sleep -Seconds 3
            & adb shell screencap -p /sdcard/screen.png
            & adb pull /sdcard/screen.png $screenPath
        } else {
            "No adb device found; simulating screenshot..." | Out-File "$Art\adb_install_iter_${i}.log"
        }
    } else {
        "ADB not available; simulating screenshot..." | Out-File "$Art\adb_install_iter_${i}.log"
    }

    python scripts\compare_images.py $Ref $screenPath $compareJson
    $sim = (Get-Content $compareJson | ConvertFrom-Json).ssim
    Write-Host "SSIM=$sim"

    if ($sim -ge $Threshold) {
        Write-Host "SUCCESS on iter $i"
        Exit 0
    } else {
        Write-Host "Not good enough — agent must produce patch artifacts/patch_iter_${i}.patch and continue"
    }
}

Write-Host "Max iterations reached"
Exit 2
