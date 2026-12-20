#!/system/bin/sh

PACKAGE=ginlemon.flowerfree

while true; do
    for pid in $(pidof "$PACKAGE" 2>/dev/null); do
        if [ -f "/proc/$pid/oom_score_adj" ]; then
            echo -1000 > "/proc/$pid/oom_score_adj" 2>/dev/null
        elif [ -f "/proc/$pid/oom_adj" ]; then
            echo -16 > "/proc/$pid/oom_adj" 2>/dev/null
        fi
    done
    sleep 5
done
