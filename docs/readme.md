# ISDN Compose

## 配置文件说明

```shell
- config.json
- res
  --color
    ---color.json
  --layout
    ---item.json
```

### 配置节点&属性

#### basicConfig(基础配置)

- width/height：期望页面尺寸(在不同屏幕尺寸得设备上，实现等比例缩放)
- themeColor：主题色（控件、状态栏等默认颜色）
- screenOrientation：屏幕方向
- desc：此项目的描述
- launchView：指定某个页面为启动页

#### netConfig(网络配置)

- baseUrl：服务地址
- api：接口配置
    - name：别名
    - method：接口方法类型
    - params：get参数
    - body：post请求体

#### activityConfig(页面配置)

- page：页面属性
    - activityName：页面别名（不可重复）
    - background：背景色
- view:
    - viewType：视图类型(Android基础View和自定义的封装View）
    - x/y/width/height：视图坐标，高宽
    - child：子布局
    - 其他参数(title\subTitle\leading\tailing\text\textColor\textSize\font\\background\)
    - expandable 是否支持展开收起功能(true/false)
    - expandOrientation 是展开收起功能的方向(bottom/right)
    - expandIcon 展开图标，旋转180°即为收起图标
    - scrollAble 是否可滑动，若可滑动则外层包含一个NestedScrollView
    - @field/ 参数绑定
    - @cache/ 缓存数据获取

### Android端开发设计

- 自定义LinearLayout
    - 支持expandable属性，控制子控件的显示和隐藏(expandable)
    - 暂时只支持纵向

### 资源引用

- @img/[path]：../display/files/res/img/[name].jpg
- @file/[path]：../display/files/res/img/[path].jpg