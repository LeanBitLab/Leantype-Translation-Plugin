### 💖 Support Our Work

Keep LeanType fast and independent. As a community-funded, open-source project, we rely on users like you to stay alive. If this plugin saves you time, consider backing us on [GitHub Sponsors](https://github.com/sponsors/LeanBitLab) or [Open Collective](https://opencollective.com/leanbitlab-org) or simply share it with a friend!

## Translation Plugin 1.0.8

### Fixed
- **Interrupted downloads**: A language counts as installed only when all its files are unpacked, in the place where the translator looks for them.
- **Repeated downloads**: Each language is downloaded once at a time, and a timeout has its own message.

### Maintenance
- **Checked pull requests**: Unit tests and a debug build now run on every pull request.

### Download by Architecture

| Architecture | File | For |
|:---|:---|:---|
| arm64-v8a | `translation_plugin-arm64-v8a.apk` | Current phones and tablets |
| armeabi-v7a | `translation_plugin-armeabi-v7a.apk` | Older 32-bit phones |
| x86_64 | `translation_plugin-x86_64.apk` | Emulators and x86 devices |
| x86 | `translation_plugin-x86.apk` | Older 32-bit x86 devices |

Import it in LeanType under `Settings → Plugins`.
