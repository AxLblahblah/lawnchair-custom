#!/system/bin/sh

PACKAGE=ginlemon.flowerfree
RESTART_COOLDOWN=60
was_running=0
last_restart=0

while true; do
    pids=$(pidof "$PACKAGE" 2>/dev/null)
    if [ -n "$pids" ]; then
        was_running=1
        for pid in $pids; do
            if [ -f "/proc/$pid/oom_score_adj" ]; then
                echo -1000 > "/proc/$pid/oom_score_adj" 2>/dev/null
            elif [ -f "/proc/$pid/oom_adj" ]; then
                echo -16 > "/proc/$pid/oom_adj" 2>/dev/null
            fi
        done
    elif [ "$was_running" -eq 1 ]; then
        now=$(date +%s)
        if [ $((now - last_restart)) -ge "$RESTART_COOLDOWN" ]; then
            was_running=0
            last_restart=$now
            monkey -p "$PACKAGE" -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1
        fi
    fi
    sleep 5
done
