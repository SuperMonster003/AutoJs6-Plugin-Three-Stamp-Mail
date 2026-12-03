******

### 發行歷史

******

# v2.1.2

###### 2026/12/03

* `修復` 外掛外觀與系統深淺色不同時 (例如系統是淺色, 外掛跟隨 AutoJs6 使用深色), 冷啟動時會先按系統的深淺色與語言顯示, 開啟後再跳成外掛的外觀. 現在外掛會記住上次 AutoJs6 的語言, 深淺色與主題色, 冷啟動的第一個畫面就按它顯示; 在 Android 12 以上還會把外觀告訴系統, 從安裝後第二次啟動起, 啟動畫面也直接使用外掛的外觀 (Android 11 以下的啟動畫面仍按系統深淺色)
* `修復` 其餘法語與西班牙語介面文字也補上了缺少的重音符號
* `優化` 使用說明與 README 寫明 Google 帳號的瀏覽器登入只對本專案在 Google 登記的測試使用者開放, 其他 Gmail 帳戶建議使用應用程式專用密碼或由指令碼提供存取權杖
* `優化` 指向 autojs6.com 的連結改為 GitHub 上的網址 (該網域將於 2027 年 3 月到期)

# v2.1.1

###### 2026/11/20

* `修復` 發行歷史頁中, 項目裡的名稱兩側不再顯示多餘的反引號
* `修復` 部分法語與西班牙語介面文字補上了缺少的重音符號
* `優化` 版本記錄頁更名為發行歷史頁, 按版本展開或收起: 收起時顯示日期與各類別的項目數, 展開後每個類別只標示一次, 可一次展開或收起全部, 開啟時展開最新版本; 副標題為外掛名稱
* `優化` 外掛中心中的使用說明重新撰寫, 分為開始使用, 主要功能, 在指令碼中使用, 執行需求與常見問題五部分
* `相依性` 新增 Jetpack Compose BOM 2026.09.00 (發行歷史頁)
* `相依性` 升級共用建置外掛版本 1.9.0 -> 1.9.7

# v2.1.0

###### 2026/10/21

* `新增` 獨立簽署應用程式可使用自身明確提供的憑證連線郵件服務, 已儲存帳戶與背景監看保留宿主簽署保護

# v2.0.1

###### 2026/10/16

* `修復` 阿拉伯語介面中, 3-Stamp Mail 不再被倒序顯示成 Stamp Mail-3
* `優化` 外掛程式中心圖示採用統一工作台調整後的尺寸, 位置, 明暗圖稿與圓形底色, 保留可重建原稿和參數
* `優化` Android 系統應用程式資訊圖示與圖示工作台共用圖稿及明暗底色, 保留外掛程式中心透明圖稿與現有啟動器選項

# v2.0.0

###### 2026/10/03

* `提示` 新套件 io.github.supermonster003.autojs6.plugin.three.stamp.mail 與 Angus Mail 獨立安裝, 帳戶, 設定及監看不會自動遷移, 需要重新設定與登入, 舊應用程式可以保留並存. 需要 AutoJs6 6.8.0 build 5316 或更新版本
* `提示` 在外掛中心啟用 3-Stamp Mail. 若新舊應用程式均啟用, 請將 3-Stamp Mail 設為優先使用的郵件外掛
* `新增` 設定中可選擇自適應亮色, 自適應暗色, 自動 (預設) 或透明背景啟動器圖示. 自動配色與透明效果取決於啟動器支援.
* `修復` 應用程式更新後保持唯一啟動器入口, 保留先前明確選擇的圖示. 宿主外觀改為背景讀取, 非同步結果不會中斷正在編輯的設定草稿.
* `修復` Android 7 在淺色模式下保留深色導覽列, 確保系統導覽按鈕清晰可見
* `優化` 應用程式更名為 3-Stamp Mail, 同步更新套件名稱, 外掛識別, 儲存庫與發行檔名
* `優化` 應用程式內與啟動器使用新的明暗信封圖案, 保留四種啟動器圖示選項
* `優化` 統一語言, 夜間模式, 主題色和啟動器圖示設定, 使用中性背景, 跟隨主題的控制項和確認對話框. 預設或 HEX/RGB 色彩可在套用前預覽, 取消不會改動已儲存設定.
* `優化` 啟動器與外掛中心圖示按統一視覺尺寸標準調整, 外掛中心採用透明背景和黑白或中性灰階圖案

# v1.2.1

###### 2026/09/22

* `修復` 會話關閉時守望的 `closed` 事件原因固定為 `closed`: 此前會話的工作執行緒可能先以 `session-closed` 停掉部分守望 (API 24 模擬器的 connected 套件曾出現一次).
* `優化` 發布建置也攜帶維護者的 Google OAuth 2.0 用戶端 id (2026-09-22 註冊的 Android 用戶端), Gmail 預設提供 "使用 Google 登入 (瀏覽器)". Google 專案處於測試狀態: 只有專案的測試使用者能登入, 且其更新權杖 7 天後過期 (隨後顯示 "重新登入"); 其他 Google 帳戶會看到 Google 的拒絕存取頁面, 權杖與應用程式專用密碼路徑不變.

# v1.2.0

###### 2026/09/22

* `提示` 只有攜帶對應服務商 OAuth 2.0 用戶端 id 的建置才提供瀏覽器登入 (維護者的註冊資訊在建置時從 Git 忽略的 `oauth-clients.properties` 讀取); 沒有它們的建置保留權杖與應用程式專用密碼路徑, 並在驗證方式對話框中說明. Google 用戶端需先通過 Google Cloud 專案的敏感 scope 審核, 之後任意帳戶才能登入; 在此之前 Google 只允許專案的測試使用者.
* `新增` Google 與 Microsoft 帳號的瀏覽器登入 (郵件路線圖 P9): 帳戶編輯器為 Gmail 預設提供 "使用 Google 帳號登入 (瀏覽器)", 為 Outlook.com 與 Microsoft 365 預設提供 "使用 Microsoft 帳號登入 (瀏覽器)"; 登入在 Custom Tab (回退為任意瀏覽器) 中開啟服務商頁面, 攜帶 PKCE (`S256`) 與隨機 `state` 的 OAuth 2.0 授權碼請求, 重新導向 (`<applicationId>://oauth2/microsoft`, 或 Google 反轉用戶端 id 的 scheme) 落在 `OAuthRedirectActivity`, 由它交給等待中的登入頁面; 頁面拒絕任何 `state` 不匹配的重新導向, 經 HTTPS 在權杖端點交換授權碼 (`HttpsFormPoster`, 外掛唯一的 HTTP 用戶端), 並從 id 權杖預填地址
* `新增` 權杖儲存與續期: 瀏覽器登入的權杖是帳戶儲存中新種類 `OAUTH2` 的一條加密記錄 (從不作為 Binder 欄位, 從不出現在 `mail.accounts.list()`), 帳戶文件帶有 `oauth` 物件 (`provider`, `authorizedAt`, `expiresAt`, `needsReauth`), `mail.accounts.list()` 會報告它; 該別名的每個工作階段 (指令碼, 連線測試, 背景守望) 都從 `AccountSecrets` 取存取權杖, 剩餘不足五分鐘時經重新整理權杖續期, 按帳戶串行; 續期被拒 (`invalid_grant`) 時記錄標記 `needsReauth`, 工作階段以 `AUTH_FAILED` ("sign in again") 失敗, 帳戶頁在該帳戶旁顯示 "需要重新登入"
* `新增` 帳戶頁操作 "重新登入" (新的瀏覽器登入存入同一記錄) 與 "撤銷登入" (記錄的權杖立即換成已撤銷標記, 請求 Google 撤銷重新整理權杖, 帳戶在重新登入前停止運作); `gmail`, `outlook` 與 `office365` 預設的 `authHint` 首先提及瀏覽器登入 (`providers.json` 版本 4); 11 語言各 35 條新字串; JVM 測試覆蓋 PKCE, 授權請求與重新導向解析, 基於指令碼化傳輸的權杖用戶端, 權杖文件, 服務商表, 建置的用戶端與重新導向 URI, `AccountSecrets` (續期, 拒絕標記, 已撤銷記錄, 擦除) 以及帳戶選項, 表單與帳戶文件中的 `oauth` 物件

# v1.1.0

###### 2026/09/21

* `提示` 1.1.0 新增背景守望 (郵件路線圖 P8): 設定頁的守望頁面在沒有指令碼執行時以前景服務保持已儲存帳戶的守望, 並喚醒 AutoJs6 的 "郵件到達時" 任務. 該任務及其守望選擇器需要攜帶郵件契約版本 2 的宿主組建 (AutoJs6 6.8.0 組建 5282 之後); 舊版宿主上頁面會提示無法喚醒 AutoJs6, 新郵件只進入守望的記錄清單. 此功能新增四項權限, 理由見 README 安全章節: FOREGROUND_SERVICE 與 FOREGROUND_SERVICE_SPECIAL_USE (守望服務), POST_NOTIFICATIONS (其常駐通知, 僅在啟用守望時申請) 與 RECEIVE_BOOT_COMPLETED (守望頁面的開機自啟開關, 預設關閉).
* `新增` 背景守望 (郵件路線圖 P8): 設定頁新增守望頁面, 可為已儲存帳戶設定至多 16 個守望 (`MAX_TRIGGERS`), 每個含名稱, 帳戶別名, 資料夾, 模式 (自動, IDLE 或帶間隔的輪詢) 與可選的寄件者 / 主旨過濾, 存於 no-backup 目錄下的 `mail-triggers/triggers.json`; `specialUse` 前景服務 `MailWatchService` 在沒有指令碼執行時以 P5 的監聽器執行已啟用的守望 (伺服器推送時用 IDLE, 否則輪詢, 斷線按退避重連, 網路變化時立即重連) 並顯示一則低優先級通知; 每封新郵件進入守望的記錄清單 (最近 100 筆信封摘要, `MAX_TRIGGER_RECORDS`, 不含正文), 頁面顯示連線狀態, 最近錯誤, 記錄與重連操作; 開機自啟開關 (預設關閉) 啟用 `BOOT_COMPLETED` 接收器, 重新開機後重新拉起服務
* `新增` 郵件契約版本 2 (`IMailPlugin.openTrigger` / `listTriggers`, `IMailTrigger`, `IMailTriggerCallback`, 能力特性 `backgroundWatch`): 宿主以 generation 與可選過濾訂閱已設定的守望, 立即收到目前狀態, 之後收到 `onStatus` (stopped, connecting, connected 或 failed, 附原因與最近錯誤) 與每封符合郵件的 `onMail(generation, seq, event)`, `mail` 事件攜帶守望 id, 別名, 地址, 資料夾, 郵件信封與 `receivedAt`; 每個守望至多 4 個訂閱者 (`MAX_TRIGGER_SUBSCRIBERS`), 已停用或不存在的守望與不可用的選項以 reason 為 `refused` 的 `stopped` 狀態拒絕, `update` 取代訂閱者的過濾, `stop` 只結束訂閱; 沒有活動訂閱者時每個事件以明確廣播 `org.autojs.autojs6.action.MAIL_TRIGGER` 發往 AutoJs6 (受其 `PLUGIN` 簽章權限保護), 即使沒有指令碼執行也能啟動宿主的 "郵件到達時" 任務 (`MailTriggerBinderTest` 於 API 37 AVD; `TriggerStoreTest`, `TriggerFilterTest`, `TriggerConfigTest`, `TriggerDocumentsTest`)
* `新增` 郵件核心新增頁面, 服務與 Binder 共用的觸發文件與規則 (`TriggerConfig`, 寄件者與主旨子字串不區分大小寫的 `TriggerFilter`, `TriggerOptions`, `TriggerStatusDocument`, `TriggerEventDocument`, `TriggerRecord`) 與上限 `MAX_TRIGGERS`, `MAX_TRIGGER_SUBSCRIBERS`, `MAX_TRIGGER_RECORDS`, `MIN_TRIGGER_INTERVAL_MS` (3 s, 宿主每任務的節流間隔), 監聽器新增 `onConnected` 回呼, 背景守望在資料夾開啟後即顯示 `connected`

# v1.0.1

###### 2026/09/21

* `修復` Outlook.com 的 POP3 以 OAuth 2.0 權杖登入 (郵件路線圖 P6 服務商矩陣, 2026-09-21): 伺服器對 Angus Mail 預設傳送的單行 `AUTH XOAUTH2 <base64>` 答 `-ERR Protocol error. Connection is closed.` 並中斷連線, `outlook` 預設的 POP3 帳號因此以 `AUTH_FAILED` 失敗; 服務商預設新增 `pop3Xoauth2TwoLine` (目錄版本 3, `outlook` 與 `office365` 為 true), 郵件核心對這兩個預設以及未用預設而填寫的微軟 POP3 主機改為先傳送裸命令, 收到伺服器的 `+` 續行後再傳送 base64 回應 (`Pop3OAuthScriptedTest` 5 例; 已在真實帳號上經 JVM 與 API 33 真機核實)
* `優化` 服務商矩陣的 Outlook.com 欄 (郵件路線圖 P6) 與 P5 裝置列, 以維護者 Entra 公用用戶端的權杖在一個個人帳號上跑通: 工作階段測試, 資料夾 (角色來自常規名稱, 無 SPECIAL-USE), 傳送 (`sentCopy = server`, Message-ID 被伺服器改寫), 列表 (約 7 s 可見), 伺服器搜尋 (各鍵均命中; 中文主旨能正確命中但伺服器在 2300 封的收件匣上要花數分鐘), 內文, 附件, 標記 (自訂關鍵字不儲存), 建立資料夾, `MOVE`, 監聽 (IDLE 在提交後約 10 s 內推送, 七家中最快), POP3 (UIDL 5 字元, 剛傳送的郵件在檢視中) 與清理 (已傳送副本可按 UID 定址) 全部通過; Redmi (API 33) 上 baseline / 殺外掛 / 關 Wi-Fi 三個監聽情境 9 到 14 s 到達, 事件順序與 Gmail 一致; 預設 notes, README 與證據檔案記錄了差異, 包括微軟對較新個人信箱給出的 `535 5.7.139 SmtpClientAuthentication is disabled for the Mailbox` 拒絕

# v1.0.0

###### 2026/09/19

* `提示` 首個正式版本: 郵件核心, Binder 契約, 指令碼 API `mail`, 設定頁與別名帳號, 新郵件監聽, 以及 TLS, 字元集, 服務商, 生命週期, 敵意輸入, 秘密稽核與效能矩陣均已完成並附有證據 (ROADMAP.md P0 至 P6). 需要 AutoJs6 6.8.0 (組建 5282) 或更高版本.
* `新增` 外掛程式標識 `angus-mail` (engine `mail`), 含 INFO 服務, Wake Activity 以及 `org.autojs.plugin.MAIL` 服務; 其 `IMailPlugin` Binder 應答外掛程式資訊, 能力, 服務商與已儲存帳戶列表以及工作階段信封 (具體操作隨 P2 落地)
* `新增` 基於 Eclipse Angus Mail 的郵件核心: IMAP / POP3 / SMTP 的工作階段屬性 (SSL 或 STARTTLS), 密碼與 XOAUTH2 驗證, SMTP 寄信與 IMAP 收件匣列表, 已在本機 GreenMail 伺服器上驗證
* `新增` 郵件核心帳戶層 (路線圖 P2.1): 帳戶選項支援 Gmail, Outlook.com, Microsoft 365, QQ, 163, 126, iCloud, Yahoo, Sina 與 Aliyun 的服務商預設, 按協定區分的逾時, `tls.trustAll`, IMAP `ID` 命令與脫敏的 `debug` 協定摘要; 工作階段延遲連線, 閒置時中斷並在斷線後重連; `session.test` 經 Binder 回傳各端點的能力與往返耗時
* `新增` 寄信 (路線圖 P2.2): `mail.send` 支援 to / cc / bcc / replyTo, 純文字與 HTML 內文 (`multipart/alternative`), 經宿主傳入的檔案描述符讀取的附件與內嵌圖片 (`multipart/mixed` / `multipart/related`), 自訂標頭, 優先順序, `inReplyTo` / `references` 與日期; 收件者, 附件與標頭的上限, 拒絕標頭注入; `saveToSent` 僅在服務商不自動儲存時經 IMAP 附加副本; `messages.append` 寫入草稿並回傳 UID; 已在實機上對 QQ 郵箱與 Gmail 驗證
* `新增` 收信 (路線圖 P2.3): `folders.list` (樹狀, special-use 角色取自 LIST / XLIST 屬性或約定名稱, 可選計數), `folders.status` / `create` / `delete` / `rename`; `messages.list` 以 UID 為游標 (`before` / `after`), 支援 `order` 與 `unseenOnly`, 只取信封 (`hasAttachments` 由 BODYSTRUCTURE 判定); `messages.search` 把查詢 JSON (`from` / `to` / `subject` / `body` / `text` / 日期 / 旗標 / 大小 / `header` / `messageId` / `uid` 與 `and` / `or` / `not`) 編譯為 IMAP SEARCH, 伺服器拒絕時在用戶端過濾 (`fallback`); `messages.get` 回傳純文字與 HTML 內文 (只有 HTML 的郵件衍生文字), 全部標頭, 帶 `partId` 的附件清單, 內嵌預算 (`bodyTruncated` / `bodyParts`) 與 `includeRaw`; `attachments.download` 與 `messages.raw` 串流寫入宿主描述符並回報進度; `messages.setFlags` / `move` / `copy` / `delete` / `expunge`; 字元集復原涵蓋 GBK / GB 18030 / ISO-2022-JP, 未宣告與未知字元集, 原始 8 位元標頭與 RFC 2231 / 2047 檔名, 檔名淨化; IMAP `ID` 命令在每條連線上發送 (163 / 126 拒絕未識別的連線), 伺服器不能解析 `UID EXPUNGE` 時改用整個資料夾的 `EXPUNGE`; 已在實機上對 QQ 郵箱, 163 郵箱與 Gmail 驗證
* `新增` POP3 (路線圖 P2.4): `receive: "pop3"` 的帳戶透過同一組操作讀取唯一的 `INBOX`, `uid` 為 UIDL 字串: `folders.list` 只回傳 `INBOX` (可帶計數), `messages.list` 依 UIDL 游標分頁且只取信頭 (`TOP`), `messages.search` 在用戶端依信頭由新到舊過濾, 湊足 `limit` 筆即停 (最多 200 個候選, 每個一次 `TOP` 往返), `messages.get` / `messages.raw` / `attachments.download` 下載整封郵件, `messages.delete` 發 `DELE` 並在信箱關閉時生效; 旗標, 移動, 複製, expunge, 附加, `folders.status` / `create` / `delete` / `rename`, `unseenOnly` 與內文搜尋在連線之前即回傳 `UNSUPPORTED_OPERATION`; 已在實機上對 QQ 郵箱驗證
* `新增` Binder 工作階段控制 (路線圖 P2.5): 只有已安裝且與本外掛程式同簽章的 AutoJs6 宿主能開啟工作階段或列出已儲存帳戶 (否則 `SecurityException`, 規則與 MCP Server 外掛程式一致); 請求與回應信封不超過 `MAX_ENVELOPE_BYTES`, 錯誤訊息不超過 `MAX_ERROR_MESSAGE_BYTES`; 每個工作階段依序執行呼叫, 執行中的呼叫之後最多排隊 `MAX_QUEUED_CALLS` 個, 再多則 `LIMIT_EXCEEDED`; `cancel` 立即回應排隊中的呼叫, 並透過關閉通訊端中斷執行中的呼叫, 伺服器無回應時不再等到讀取逾時; `close` 讓全部待處理呼叫回應 `SESSION_CLOSED`; `getStatus` 回報 `queued` 與 `active`; 操作表標明每個操作支援的收信協定, POP3 帳戶在解析參數前即被拒絕; 能力集宣告 `append` 與 `clientSearchFallback`
* `新增` 10 種語言的 README, 外掛程式中心說明與更新日誌
* `新增` 已儲存帳戶儲存 (路線圖 P4.1): 在外掛程式內儲存的帳戶把非秘密的帳戶文件與經 Android Keystore 主金鑰 AES-256-GCM 加密的密碼或存取權杖存在一起; 驗證資料綁定別名, 秘密類型與帳戶文件, 在磁碟上被改動或移動的記錄不再能解密; 記錄存於 `noBackupFilesDir` (本已排除在備份之外), 在檔案鎖下原子寫入, 秘密只經過用後即清零的 `CharArray` / `ByteArray` 緩衝區; 別名去除首尾空白, 經 NFC 正規化且不區分大小寫
* `新增` 已儲存帳戶工作階段 (路線圖 P4.3): `openSession` 接受別名形態 (`accountAlias`) 並在外掛程式處理程序內解密秘密, `mail.connect('alias')` 因此不經 Binder 傳遞任何憑證; `listSavedAccounts` 回傳每個已儲存帳戶的別名, 地址, 使用者名稱, 服務商, 驗證方式, 收信協定, 端點與預設標記, 不含任何秘密; 能力集合新增 `savedAccounts`
* `新增` 設定頁 (路線圖 P4.2): 啟動器圖示開啟帳戶頁, 列出每個已儲存帳戶的地址, 服務商, 收信協定與驗證方式, 提供編輯, 測試連線, 設為或取消預設以及刪除; 帳戶編輯頁可按服務商預設自動填入, 也可填寫自訂 IMAP / POP3 / SMTP 伺服器及其加密方式與連接埠, 密碼或存取權杖直接從輸入欄讀入用後即清零的 `CharArray`, 編輯時留空則沿用已儲存的秘密, 儲存前可對所填伺服器執行 `session.test` 並按協定顯示結果與耗時而不寫入磁碟; 頁面跟隨 AutoJs6 宿主的主題, 夜間模式與語言, 編輯頁重建後還原除秘密外的全部欄位
* `新增` 設定入口 (路線圖 P4.3): AutoJs6 宿主經匯出的 `org.autojs.plugin.MAIL_SETTINGS` 活動開啟帳戶頁, 該活動要求外掛程式權限, 只接受無參數的請求並立即結束; 能力集合宣告 `mailSettingsVersion` 1; 啟動器入口本身不帶該權限
* `新增` 發行歷史 (路線圖 P4.5): 設定頁與關於頁可開啟發行歷史頁, 內容取自隨外掛程式打包的目前語言更新記錄 (無對應翻譯時回退英語), 每個版本一張卡片, 含日期與帶標籤的條目; 外掛程式不做自身的更新檢查, 更新跟隨 AutoJs6 外掛程式中心
* `新增` 電池最佳化引導 (路線圖 P4.6): 設定頁顯示系統是否可能在背景暫停本外掛程式 (`PowerManager.isIgnoringBatteryOptimizations`), 說明影響後經 `ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` 開啟系統對話方塊; 資訊清單因此宣告 `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`; 啟動時不發起任何請求, 也沒有功能依賴該排除
* `新增` 新郵件監聽, IMAP IDLE (路線圖 P5): 郵件核心以獨立連線用 `IMAPFolder.idle` 監聽資料夾, 每 24 分鐘續期一次 IDLE, 新郵件按 UID 抓取 (信封, 或按需內文) 且只回報一次, 斷線後按指數退避重連 (1 s 起, 上限 5 min, 帶抖動), 資料夾 UIDVALIDITY 變更時回報 `resync`; 伺服器無 IDLE 或 IDLE 連續失敗 3 次則切換為輪詢並發出 `mode` 事件; 每個工作階段最多 `MAX_WATCHES_PER_SESSION` 個監聽, 工作階段關閉時一併關閉
* `新增` 新郵件監聽, 輪詢 (路線圖 P5): `mode: "poll"` 的監聽每 `pollIntervalMs` (預設 60 s, 下限 `MIN_POLL_INTERVAL_MS`, 上限 1 小時) 按 UID 對資料夾做差分, 連線在輪次之間保持; POP3 帳戶一律輪詢, 按 UIDL 差分且每輪登入一次, 輪次之間不鎖定信箱, 只回報新增, 不回報刪除; 首輪只取快照, 不回報積壓
* `新增` 經 Binder 的新郵件監聽 (路線圖 P5): `IMailSession.watch` 在郵件核心的監聽器上開啟監聽並立即回應 (工作階段已關閉, 達到 `MAX_WATCHES_PER_SESSION`, 參數不可用或宿主回呼已死亡時回傳 null, 原因記入工作階段狀態); 事件由投遞執行緒帶宿主的 `generation` 與自 1 起計數的 `seq` 送達宿主的 `oneway` 回呼, 宿主停止消費時 `MAX_WATCH_QUEUE` 條事件的佇列摺疊為一條 `resync`, 超過 `MAX_ENVELOPE_BYTES` 的事件去掉內文或退化為 `resync` 後送出, `stop`, 工作階段關閉與宿主死亡均以單條 `closed` 事件結束監聽, 預設網路變更或遺失時執行中的監聽立即重連, 能力集現在宣告 `idle`
* `修復` 服務商預設 (路線圖 P3.2): 163 信箱與 126 信箱會在伺服器端保存每封經 SMTP 發出的郵件, 兩者的 `autoSavesSent` 改為 true, 預設 `saveToSent` 不再向 `已发送` 追加第二份副本 (真實 163 帳戶核實: `saveToSent: false` 發出的郵件數分鐘後出現在已發送資料夾)
* `修復` AGP 9.1 建置時的 SDK XML v4 解析警告及 JVM 單元測試組裝工作誤觸發 APK 原生程式庫對齊檢查的問題 (共用建置外掛 1.8.3)
* `修復` 帳戶編輯器 (路線圖 P4.7): 整個表單退出 Android 自動填入框架, 密碼管理器不再索取授權碼; 此前 HyperOS (API 35) 會在儲存後關閉編輯器時彈出 "自動儲存帳號密碼".
* `修復` QQ, Sina, 163 與 126 的新郵件監聽 (郵件路線圖 P5 裝置矩陣): 服務商預設新增 `idlePush` (預設表版本 2), 這四家上 `mode: auto` 從一開始就輪詢而不再進入 IDLE, 因為 QQ 與 Sina 接受 IMAP IDLE 卻在用戶端閒置期間從不推送 (真實帳號, 2026-09-19: 10 分鐘內沒有任何未標記回應; Sina 還會在 60 s 後斷開連線), 而 163 與 126 根本沒有 IDLE; 明確的 `mode: 'idle'` 仍會進入 IDLE. 矩陣本身 (QQ 在 API 24 模擬器與兩台 Sony 手機, 163 在一台 Redmi: 終止外掛程序, 斷網, Wi-Fi 切行動網路, 強制 Doze) 記錄於 `docs/dev/p5-watch-evidence.md`, 搭配冒煙指令碼 `docs/smoke/watch.js` 與驅動 `.python/run_watch_matrix.py`; 同一矩陣還表明 Doze 會凍結背景應用程式的網路 (監聽的重連逾時, Android 9 上新郵件在喚醒後約四分鐘才回報), 因此外掛程式現在在裝置離開 Doze 的瞬間重連其監聽, 設定頁的電池最佳化引導文案說明了該排除的用途
* `修復` TLS 矩陣 (郵件路線圖 P6): 隱式 SSL, STARTTLS (經 GreenMail 前置的 STARTTLS 代理), 明文, 帶 / 不帶 `tls.trustAll` 的自簽憑證, 主機名稱不符的受信憑證, 連接埠模式錯配以及不提供升級的連接埠, 現已對 IMAP / POP3 / SMTP 逐一測試 (`TlsMatrixTest`, `docs/dev/p6-tls-matrix.md`); 測試發現 Angus 的 POP3 存放區把缺少的 STLS 升級與交握前逾時回報為驗證失敗, 錯誤對應器現改為 `TLS_FAILED` 與 `TIMEOUT` 而非 `AUTH_FAILED`; `TlsDeviceTest` 在 API 24 / 28 / 33 上確認郵件核心以平台預設設定即可連線僅 TLS 1.2 的伺服器, 並自 API 29 起協商 TLS 1.3
* `修復` 字元集矩陣 (郵件路線圖 P6): GB18030 / GBK / GB2312 / Big5 / ISO-2022-JP / EUC-KR / UTF-8 在主旨, 顯示名稱, 內文與兩種檔名形態中按宣告, 未宣告與誤宣告三種情形逐一斷言 (`CharsetMatrixTest`, `docs/dev/p6-charset-matrix.md`), 並在 API 24 / 28 / 33 上核對 (`CharsetDeviceTest`); 本輪修正兩處解碼缺口: 宣告為 `us-ascii` / ISO-8859-1 卻攜帶 UTF-8 或 GB 18030 位元組的內文或標頭此前解出 Latin-1 亂碼 (Jakarta 把 `us-ascii` 對應為永不失敗的 ISO-8859-1), 現改走猜測鏈; 無編碼字的原始 ISO-2022-JP 主旨與內文現按其跳脫序列識別; Big5 與 EUC-KR 仍需宣告 (其位元組對在 GB 18030 中同樣合法)
* `修復` 服務商相容矩陣 (郵件路線圖 P6): QQ, 163, 126, yeah.net 與 Sina 以真實帳戶跑完寄信, 列表, 伺服器與用戶端中文搜尋, 內文, 附件位元組, 標記, 建立資料夾, 移動, 監聽與 POP3 (`ProviderMatrixProbe`, `.python/run_provider_matrix.py`, `docs/dev/p6-provider-matrix.md`), 差異記入預設 notes: QQ 對中文 SEARCH 答 OK 零命中 (請用 `fallback: 'always'`), 改寫 Message-ID 與 ENVELOPE 的 To 顯示名稱, 拒絕 CREATE, 且其自存的寄件備份一段時間內無法按 UID 定址; 163 對近期郵件的文字搜尋零命中; Sina 只接受 ALL, SINCE 與旗標搜尋鍵; 五家均不儲存自訂關鍵字. 本輪同時修正一處用戶端缺陷: POP3 XOAUTH2 登入被以 SASL continuation 拒絕時 (Gmail) 因 Angus Mail 忽略拒絕而回報為可重試的 `IO_FAILED`, 現由郵件核心核實登入並回傳 `AUTH_FAILED` (`Pop3OAuthScriptedTest`). Gmail (權杖過期), Outlook.com 與 iCloud (無帳戶) 仍為未核實
* `修復` 生命週期矩陣 (郵件路線圖 P6): 在 Redmi (API 33) 上以八種方式結束一個持有工作階段與 watch 的指令碼: 正常結束, 開著 watch 與用戶端 `exit()`, `engines.stopAll()`, 強制停止宿主, 強制停止外掛, 原地升級外掛, 停用外掛, 解除安裝外掛; 每種情況下外掛的連線, 繫結與檔案描述元都在 30 s 內回到指令碼前的狀態, 宿主從不直接連線伺服器 (`docs/dev/p6-lifecycle-matrix.md`, `.python/run_lifecycle_matrix.py`, `docs/smoke/lifecycle.js`). 矩陣發現並修復一處洩漏: Angus Mail 為每個通訊端的寫入逾時自建執行緒池, 只在 TLS 通訊端經該包裝層關閉時才關掉它, 而底層明文通訊端已被 cancel 或 watch 停止關閉後 Android 會跳過這一步, 於是每條這樣的連線在行程存續期間留下一條執行緒; 郵件核心現在把一個共用的守護計時器交給 Angus (`WriteTimeouts`, `WriteTimeoutExecutorTest`)
* `修復` 服務商矩陣的 Gmail 與 Outlook.com 欄 (郵件路線圖 P6, 維護者更新 Gmail 權杖並提供三個 Outlook.com / Hotmail 帳戶後回填): Gmail 以權杖通過工作階段測試, 資料夾, 寄信, 列表, 伺服器搜尋, 內文, 附件, 標記與關鍵字, 建立資料夾, 移動, 監看與 POP3, 其 IDLE 確實推送 (新郵件在投遞後約 30 s 回報, 即 Gmail 的通知節奏), P5 裝置矩陣 (基線, 終止外掛, 關閉 Wi-Fi) 在 Redmi (API 33) 上以 IDLE 路徑重跑 (`docs/dev/p6-provider-matrix.md`, `docs/dev/p5-watch-evidence.md`). 兩個發現改動了郵件核心: Gmail 宣告 `UTF8=ACCEPT`, Angus Mail 啟用後 Gmail 反而拒絕所有含非 ASCII 文字的搜尋 (`BAD Could not parse command`), 中文主旨搜尋因此退回用戶端; 現在不再啟用該擴充, 搜尋如同在其他伺服器上一樣帶著 `CHARSET UTF-8` (`Utf8SearchTest`). 用戶端過濾現在每 25 個候選向偵錯軌跡回報一次進度, 因為 `fallback: 'always'` 的內文搜尋在命中不足 `limit` 時會掃完 2000 個候選的整個視窗, 每個候選兩到三次往返, 在本網路下對 Gmail 約 43 分鐘. Outlook.com: 三個帳戶對應用程式密碼在 IMAP 與 POP3 上都回 `Basic authentication is disabled`, SMTP 回 `535`, 預設的僅 XOAUTH2 規則成立, 操作列等待權杖 (路線圖 P9); 繞過預設後伺服器自身的拒絕 (`LOGINDISABLED`, 僅 `AUTH=XOAUTH2`) 回報為 `AUTH_MECHANISM_UNSUPPORTED` 而非 `SERVER_ERROR` (`LoginDisabledTest`)
* `優化` 錯誤對應: POP3 伺服器在登入後因帳戶未開啟 POP 存取而拒絕信箱 (Gmail 對 STAT 回應 `[SYS/PERM] Your account is not enabled for POP access`) 時, 現在得到說明原因的 `UNSUPPORTED_OPERATION`, 而不是可重試的 `IO_FAILED` "I/O failed"
* `優化` 服務商預設: Sina 信箱補上已傳送資料夾名稱 (`已发送`), 並註明伺服器不保存已傳送郵件副本且拒絕 IMAP CREATE (資料夾只能在網頁端建立); 126 信箱伺服器保存已傳送郵件副本已用真實帳戶驗證
* `優化` 服務商預設: Yahoo Mail 與 Aliyun Mail 的說明註明這兩個預設未經真實帳號核實 (專案無法取得測試帳號), 其已傳送副本行為按公開文件推定.
* `優化` 秘密稽核 (郵件路線圖 P6): 對郵件核心與應用程式搜尋記錄陳述式, 主控台輸出, Jakarta 偵錯開關以及每一處秘密被具體化的位置; 結果 (`docs/dev/p6-secret-audit.md`) 由 `SecretAuditTest` 強制執行: 任何記錄或偵錯陳述式都會使建置失敗, `reveal()` 被固定在三處 Jakarta 驗證呼叫, 並檢查 Jakarta 工作階段永不偵錯, 帳號 JSON 中的秘密被拒絕且不回顯, 值物件, 例外對應器與協定摘要在秘密傳播的每種形式下都將其遮蔽
* `優化` 敵意輸入 (郵件路線圖 P6): 無論郵件攜帶什麼, 郵件文件現在都有界 (四個位址清單合計 500 項, 位址與顯示名稱截至 320 字元, 主旨 / 識別碼 / 標頭值截至 4096 字元, `headers` 對應至多 64 KiB, MIME 樹深度至多 32 且部件至多 256, 未知大小的內文按內嵌預算截讀), 單封敵意郵件不再能以 `LIMIT_EXCEEDED` 封死整頁清單; 損壞的 base64, 未知傳輸編碼, 無 boundary 或空的 multipart 改為寬鬆解碼而不再被誤判為斷線; 過深或無法解析的 multipart 作為一個葉子保持可下載; `HostileInputTest` 與 `HostileInputGreenMailTest` (17 例, `docs/dev/p6-hostile-input.md`) 涵蓋超深 / 超寬 MIME, 20000 收件者, 標頭炸彈, 缺少 Content-Type, 非法 base64, 遞迴 `message/rfc822`, 敵意檔名, 大小不符與非法 UTF-8
* `優化` 效能基準 (郵件路線圖 P6): 以本機種子伺服器 (10000 封收件匣, 一封 50 MiB 附件) 在 JVM, Redmi (API 33) 與 Sony (API 28) 上跑列表, 搜尋, 下載, 傳送與一小時 IDLE 待機, 資料記入 `docs/dev/p6-performance-baseline.md`. 由此變更兩處: IMAP 分段擷取由 64 KiB 提高到 1 MiB, 50 MiB 附件從約 1100 次往返降到 69 次 (回環 10 MiB/s, 下載常駐記憶體仍約 2 MiB); 用戶端搜尋在命中 `limit` 筆後即停止而不再掃遍全部候選. 待機顯示外掛約 32 MiB PSS, 每小時 3.5 s CPU 與 40 KB 流量, 且長時監聽需要宿主的前景服務 (否則 Android 9 在 31 分鐘時把宿主與外掛當作快取空行程終止)
* `優化` 發布體積 (郵件路線圖 P6): R8 規則不再按原名保留整個 `jakarta.mail`, `jakarta.activation` 與 Angus Mail 命名空間, 只保留程式庫按名載入的 20 個類別 (IMAP / POP3 / SMTP 的 store 與 transport, 其 Provider, 串流提供者, activation 登錄表與五個資料內容處理器), 每條規則的依據資源記入 `app/proguard-rules.pro` 與 `docs/dev/p6-size.md`. release universal APK 由 2,254,035 位元組降至 2,153,957 位元組 (下載體積 1,507,931 -> 1,407,295), 去掉 2,319 個 DEX 方法與 162 個程式庫類別 (`MailHandler` 記錄元件, GraalVM 特性, 圖片處理器, SASL 用戶端); 儀器測試套件在實機上對裁剪後的組建通過 (27 例)
* `相依性` Eclipse Angus Mail 2.0.5 (`org.eclipse.angus:jakarta.mail`) 及 Angus Activation 2.0.3 與 Jakarta Activation API 2.1.4
* `相依性` 附加 GreenMail 2.1.13 用於 JVM 郵件核心測試 (僅測試範圍)
* `相依性` 附加 `common-plugin-api.aar` (AutoJs6 模組 `plugin-api/common-plugin-api`, 宿主組建 6.8.0 / 5282, MPL 2.0) 作為共用外掛程式契約, 並在 `locks/host-api-aars.lock` 中鎖定雜湊
* `相依性` 附加 `mail-api.aar` (AutoJs6 模組 `plugin-api/mail-api`, 宿主組建 6.8.0 / 5282, MPL 2.0) 作為郵件 Binder 契約 (六個 AIDL 介面, `MailContract`, `MailActions`, `MailIds`, `MailCapabilityKeys`, `MailErrorCodes`), 並在 `locks/host-api-aars.lock` 中鎖定雜湊
