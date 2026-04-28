# Android低代码软件架构及环境说明

# 环境

## Java

> 需求：运行配置后端管理程序和Android Studio
>
> 下载：企微云盘/低代码/环境/java/jdk-17.0.14_windows-x64_bin.exe

## Android

> 需求：开发自定义代码
>
> 下载：企微云盘/低代码/环境/android/android-studio-2025.2.3.9-windows.exe



# 软件说明

## 软件列表

| 软件                        | 功能                                              | 备注             |
| --------------------------- | ------------------------------------------------- | ---------------- |
| isdn-lowcode-manage-service | 后端服务(配置、应用等管理功能)                    | java -jar {file} |
| isdn_lowcode_designer       | 前端设计软件(配置界面，配置Android程序，上传云端) |                  |
| isdn_lowcode_bms            | 后端网站                                          | 8051端口         |
| isdn_lowcode_android        | 基于低代码SDK开发定制软件                         |                  |

## 系统总体架构

![](.\img\架构.svg)

## 流程图

![](.\img\流程.svg)