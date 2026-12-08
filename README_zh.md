# TermuPy

TermuPy 是一款适用于 Android 的 Python 代码编辑器，使用 Termux 运行 Python 文件和项目。项目基于 [RainbowC0/TermuC](https://github.com/RainbowC0/TermuC) 改编，保留了 Android 编辑器、文件浏览器、补全面板和 Termux 命令集成。

## 功能

- `.py`、`.pyw` 和 `.pyi` 文件的 Python 语法高亮
- 通过 `python-lsp-server`（`pylsp`）提供补全、诊断、格式化、跳转定义、重命名和代码操作
- 使用 Termux 运行 Python 文件和项目
- Python 文件图标和项目模板

## 环境要求

- Android
- Termux
- Termux 中安装 Python 和 `python-lsp-server`

使用应用中的“初始化 Termux”来配置所需权限并安装 Python 与 `python-lsp-server`。Termux 与应用需要来自兼容的签名来源，否则 Android 可能拒绝 Termux 命令权限。

## 许可与致谢

TermuPy 基于 RainbowC0 的 TermuC，并保留 `LICENSE.md` 中的上游许可和声明。内嵌的 CodeEditor 库保留其原始版权和 Apache 2.0 声明。
