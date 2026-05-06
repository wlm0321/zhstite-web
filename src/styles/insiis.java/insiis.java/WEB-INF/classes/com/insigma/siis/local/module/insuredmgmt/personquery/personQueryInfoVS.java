/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.personquery;
/*     */ 
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.personQueryInfoBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ 
/*     */ public class personQueryInfoVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean getQueryInfo(String aac001) throws NumberFormatException, Exception {
/*  12 */     SendYgzw(Long.valueOf(aac001));
/*  13 */     personQueryInfoBS bs = new personQueryInfoBS();
/*  14 */     return bs.personQueryInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String saveErweima(String path, Long aac001) throws Exception {
/*  23 */     SendYgzw(aac001);
/*     */     
/*  25 */     personQueryInfoBS bs = new personQueryInfoBS();
/*  26 */     return bs.saveErweima(path, aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String saveLn(Long aac001, String path) throws Exception {
/*  31 */     SendYgzw(aac001);
/*  32 */     return (new personQueryInfoBS()).saveLn(aac001, path);
/*     */   }
/*     */ 
/*     */   
/*     */   public String saveybLn(Long aac001, String path) throws Exception {
/*  37 */     SendYgzw(aac001);
/*  38 */     return (new personQueryInfoBS()).saveybLn(aac001, path);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void SendYgzw(Long aac001) throws Exception {
/*  44 */     YgDTO dto1 = new YgDTO();
/*  45 */     dto1.setAaa121("A3201");
/*  46 */     dto1.setAac001(aac001.toString());
/*  47 */     dto1.setFunctionid("A3201");
/*  48 */     dto1.setSyncStatus("I");
/*  49 */     dto1.setSystemid("003");
/*  50 */     dto1.setFromdata("0");
/*  51 */     dto1.setEae024("0");
/*  52 */     YgBS ygbs = new YgBS();
/*  53 */     ygbs.shenbao(dto1);
/*     */     
/*  55 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/*  58 */     YgDTO dto2 = new YgDTO();
/*  59 */     dto2.setAaa121("A3202");
/*  60 */     dto2.setAac001(aac001.toString());
/*  61 */     dto2.setFunctionid("A3202");
/*  62 */     dto2.setSyncStatus("I");
/*  63 */     dto2.setSystemid("003");
/*  64 */     dto2.setFromdata("0");
/*  65 */     dto2.setEae024("0");
/*  66 */     YgBS ygbs2 = new YgBS();
/*  67 */     ygbs2.shouli(dto2);
/*     */     
/*  69 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/*  72 */     YgDTO dto3 = new YgDTO();
/*  73 */     dto3.setAaa121("A3203");
/*  74 */     dto3.setAac001(aac001.toString());
/*  75 */     dto3.setFunctionid("A3203");
/*  76 */     dto3.setSyncStatus("I");
/*  77 */     dto3.setSystemid("003");
/*  78 */     dto3.setFromdata("0");
/*  79 */     dto3.setEae024("0");
/*  80 */     YgBS ygbs3 = new YgBS();
/*  81 */     ygbs3.banli(dto3);
/*     */     
/*  83 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/*  86 */     YgDTO dto4 = new YgDTO();
/*  87 */     dto4.setAaa121("A3204");
/*  88 */     dto4.setAac001(aac001.toString());
/*  89 */     dto4.setFunctionid("A3204");
/*  90 */     dto4.setSyncStatus("I");
/*  91 */     dto4.setSystemid("003");
/*  92 */     dto4.setFromdata("0");
/*  93 */     dto4.setEae024("0");
/*  94 */     YgBS ygbs4 = new YgBS();
/*  95 */     ygbs4.banjie(dto4);
/*     */     
/*  97 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/* 100 */     YgDTO dto5 = new YgDTO();
/* 101 */     dto5.setAaa121("A3205");
/* 102 */     dto5.setAac001(aac001.toString());
/* 103 */     dto5.setFunctionid("A3205");
/* 104 */     dto5.setSyncStatus("I");
/* 105 */     dto5.setSystemid("003");
/* 106 */     dto5.setFromdata("0");
/* 107 */     dto5.setEae024("0");
/* 108 */     YgBS ygbs5 = new YgBS();
/* 109 */     ygbs5.songda(dto5);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\personquery\personQueryInfoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
