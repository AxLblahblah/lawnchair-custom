# Smart Launcher OOM Guard

A Magisk module that sets `oom_score_adj` to `-1000` for every running `ginlemon.flowerfree` process. It checks every five seconds so newly started processes are covered too.

The module does not relaunch the app or open the home screen.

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

This module only influences the kernel's out-of-memory killer. It cannot prevent force-stops, crashes, OEM task killer policies, or user-initiated removal from recents. Android may also reset the value when a process changes state, which is why the module reapplies it continuously.
