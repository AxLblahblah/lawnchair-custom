# Smart Launcher OOM Guard

A Magisk module that sets `oom_score_adj` to `-1000` for every running `ginlemon.flowerfree` process. It checks every five seconds so newly started processes are covered too.

## Watchdog

If Smart Launcher was running and its process disappears, the module tries to relaunch it with Android's `monkey` command. It does not launch Smart Launcher at boot, and restart attempts have a 60-second cooldown.

## Build

The `magisk-module` GitHub Actions workflow builds `smart-launcher-oom-guard.zip` and uploads it as the `smart-launcher-oom-guard` workflow artifact.

To build locally with Python 3:

```sh
python3 -c "from shutil import make_archive; make_archive('smart-launcher-oom-guard', 'zip', 'magisk/module')"
```

## Install

1. Download the ZIP from the workflow artifact.
2. Open Magisk and choose **Install from storage** in the Modules section.
3. Select the ZIP and reboot.

## Verify

After opening Smart Launcher, run:

```sh
pidof ginlemon.flowerfree
cat /proc/<pid>/oom_score_adj
```

Replace `<pid>` with a PID printed by `pidof`. The expected value is `-1000`.

## Limitations

This module cannot guarantee that Smart Launcher will never be killed. Force-stops, crashes, OEM task killer policies, background-start restrictions, and user-initiated removal from recents can still affect it. The watchdog tries to relaunch the app but cannot override every Android restriction.
