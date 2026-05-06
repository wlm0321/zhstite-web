/*     */ package WEB.com.insigma.siis.local.business.netbank.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import java.io.InputStream;
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.Properties;
/*     */ 
/*     */ 
/*     */ public class ConfigManager
/*     */ {
/*  14 */   private int seq = 0;
/*     */   
/*     */   private String cpId;
/*     */   
/*     */   private String netSafeHost;
/*     */   
/*     */   private Integer netSafePort;
/*     */   
/*     */   private Integer netSafeSignPort;
/*     */   
/*     */   private String netSafeServlet;
/*     */   
/*     */   private boolean configError = false;
/*     */   
/*  28 */   private String configErrorMessage = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ConfigManager() {
/*     */     try {
/*  41 */       readConfig();
/*  42 */     } catch (AppException e) {
/*  43 */       this.configError = true;
/*  44 */       this.configErrorMessage = e.getMessage();
/*  45 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*  50 */   private static com.insigma.siis.local.business.netbank.bs.ConfigManager instance = new com.insigma.siis.local.business.netbank.bs.ConfigManager();
/*     */   
/*     */   public static com.insigma.siis.local.business.netbank.bs.ConfigManager getInstance() {
/*  53 */     return instance;
/*     */   }
/*     */   
/*     */   public String generatePackageId() throws AppException {
/*  57 */     checkConfigError();
/*  58 */     Calendar cal = Calendar.getInstance();
/*  59 */     Date date = cal.getTime();
/*  60 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/*  61 */     DecimalFormat df = new DecimalFormat("00000");
/*  62 */     DecimalFormat df2 = new DecimalFormat("00");
/*  63 */     String datestr = sdf.format(date);
/*  64 */     int seconds = cal.get(11) * 3600 + 
/*  65 */       cal.get(12) * 60 + 
/*  66 */       cal.get(13);
/*  67 */     String secondstr = df.format(seconds);
/*  68 */     String seqstr = df2.format(getSeq());
/*  69 */     return String.valueOf(datestr) + secondstr + seqstr;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readConfig() throws AppException {
/*  74 */     Properties p = new Properties();
/*  75 */     InputStream is = com.insigma.siis.local.business.netbank.bs.ConfigManager.class.getResourceAsStream("/icbc.netsafe.config");
/*     */     try {
/*  77 */       p.load(is);
/*  78 */       this.cpId = p.getProperty("NetSafeCpId");
/*  79 */       this.netSafeHost = p.getProperty("NetSafeHost");
/*  80 */       this.netSafePort = new Integer(p.getProperty("NetSafePort"));
/*  81 */       this.netSafeSignPort = new Integer(p.getProperty("NetSafeSigPort"));
/*  82 */       this.netSafeServlet = p.getProperty("NetSafeServlet").trim();
/*     */       
/*  84 */       if (this.cpId == null || this.cpId == "")
/*  85 */         throw new AppException("NetSafe CpId 鏈缃?); 
/*  86 */       if (this.netSafeHost == null || this.netSafeHost == "")
/*  87 */         throw new AppException("NetSafe Host 鏈缃?); 
/*  88 */       if (this.netSafePort.intValue() <= 0 || this.netSafePort.intValue() > 65535)
/*  89 */         throw new AppException("NetSafe Port 鏈缃?); 
/*  90 */       if (this.netSafeSignPort.intValue() <= 0 || this.netSafeSignPort.intValue() > 65535)
/*  91 */         throw new AppException("NetSafe Signature Port 鏈缃?); 
/*  92 */       if (this.netSafeServlet == null || this.netSafeServlet == "") {
/*  93 */         throw new AppException("NetSafe Servlet 鏈缃?);
/*     */       }
/*  95 */       if (!this.netSafeServlet.startsWith("/")) {
/*  96 */         this.netSafeServlet = "/" + this.netSafeServlet;
/*     */       }
/*  98 */     } catch (Exception e) {
/*  99 */       e.printStackTrace();
/* 100 */       throw new AppException("璇诲彇icbc.netsafe.config鍑洪敊锛?, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void checkConfigError() throws AppException {
/* 106 */     if (this.configError) {
/* 107 */       throw new AppException(this.configErrorMessage);
/*     */     }
/*     */   }
/*     */   
/*     */   public int getSeq() {
/* 112 */     return this.seq;
/*     */   }
/*     */   
/*     */   public String getCpId() {
/* 116 */     return this.cpId;
/*     */   }
/*     */   
/*     */   public String getNetSafeHost() {
/* 120 */     return this.netSafeHost;
/*     */   }
/*     */   
/*     */   public Integer getNetSafePort() {
/* 124 */     return this.netSafePort;
/*     */   }
/*     */   
/*     */   public Integer getNetSafeSignPort() {
/* 128 */     return this.netSafeSignPort;
/*     */   }
/*     */   
/*     */   public String getNetSafeServlet() {
/* 132 */     return this.netSafeServlet;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\ConfigManager.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
