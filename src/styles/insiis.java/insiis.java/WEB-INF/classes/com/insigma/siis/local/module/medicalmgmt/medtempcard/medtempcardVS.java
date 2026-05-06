/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtempcard;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac93;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medtempcard.MedTempCardDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class medtempcardVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String insertcard(Long aac001, String eac051) throws AppException {
/*  25 */     String ss = "";
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     List<?> list = sess.createQuery("from Ac90 where aac001=" + aac001).list();
/*  28 */     Ac90 ac90 = new Ac90();
/*  29 */     Ac93 ac93 = new Ac93();
/*  30 */     Ac90Id ac90id = new Ac90Id();
/*     */     
/*  32 */     if (list.size() <= 0) {
/*  33 */       ac90id.setAac001(aac001);
/*  34 */       ac90id.setEac051(eac051);
/*  35 */       ac90.setId(ac90id);
/*  36 */       ac90.setEac054("2");
/*  37 */       ac90.setEac055("1");
/*  38 */       sess.save(ac90);
/*  39 */       ac93.setAac001(aac001);
/*  40 */       ac93.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/*  41 */       ac93.setEac051(eac051);
/*  42 */       ac93.setEac056("08");
/*  43 */       ac93.setEac057("涓氬姟鎶ラ攢闇€瑕?);
/*  44 */       sess.save(ac93);
/*  45 */       sess.flush();
/*     */     } 
/*  47 */     JSONArray jsac90 = JSONArray.fromObject(list);
/*  48 */     for (int i = 0; i < list.size(); i++) {
/*  49 */       if (list.size() > 0 && jsac90.getJSONObject(i).getString("eac054").equals("2")) {
/*  50 */         throw new AppException("璇ヤ汉鍛樺凡鏈夋甯稿崱鍙?);
/*     */       }
/*     */ 
/*     */       
/*  54 */       if (list.size() > 0 && !jsac90.getJSONObject(i).getString("eac054").equals("2")) {
/*  55 */         ss = "0";
/*     */       }
/*     */     } 
/*     */     
/*  59 */     if (ss == "0") {
/*  60 */       ac90id.setAac001(aac001);
/*  61 */       ac90id.setEac051(eac051);
/*  62 */       ac90.setId(ac90id);
/*  63 */       ac90.setEac054("2");
/*  64 */       ac90.setEac055("1");
/*  65 */       sess.save(ac90);
/*  66 */       ac93.setAac001(aac001);
/*  67 */       ac93.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/*  68 */       ac93.setEac051(eac051);
/*  69 */       ac93.setEac056("08");
/*  70 */       ac93.setEac057("涓氬姟鎶ラ攢闇€瑕?);
/*  71 */       sess.save(ac93);
/*  72 */       sess.flush();
/*     */     } 
/*  74 */     return ss;
/*     */   }
/*     */   public String deletecard(Long aac001, String eac051) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     List<?> list = sess.createQuery("from Ac90 where aac001=" + aac001 + " and eac051=" + eac051).list();
/*  79 */     Ac90 ac90 = new Ac90();
/*  80 */     Ac93 ac93 = new Ac93();
/*  81 */     Ac90Id ac90id = new Ac90Id();
/*  82 */     JSONArray jsac90 = JSONArray.fromObject(list);
/*     */     
/*  84 */     if (list.size() == 0)
/*     */     {
/*  86 */       throw new AppException("鎵句笉鍒拌浜哄憳姝ゅ崱鐨勪俊鎭?);
/*     */     }
/*  88 */     for (int i = 0; i < list.size(); i++) {
/*  89 */       if (!jsac90.getJSONObject(i).getString("eac054").equals("2")) {
/*  90 */         StringBuffer sql = new StringBuffer();
/*  91 */         sql.append("  delete from ac90 where aac001=" + aac001 + " and eac051=" + eac051);
/*     */         
/*  93 */         HBUtil.executeUpdate(sql.toString());
/*  94 */         ac93.setAac001(aac001);
/*  95 */         ac93.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/*  96 */         ac93.setEac051(eac051);
/*  97 */         ac93.setEac056("08");
/*  98 */         ac93.setEac057("涓氬姟鎶ラ攢闇€瑕?鍒犻櫎)");
/*  99 */         sess.save(ac93);
/* 100 */         sess.flush();
/*     */       } 
/* 102 */       if (jsac90.getJSONObject(i).getString("eac054").equals("2"))
/*     */       {
/* 104 */         throw new AppException("璇ヤ汉鍛樻鍗′负姝ｅ父涓嶈兘鍒犻櫎");
/*     */       }
/*     */     } 
/*     */     
/* 108 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedTempCardDTO msmDTO) throws AppException {
/* 114 */     Long aac001 = Long.valueOf(msmDTO.getAac001());
/* 115 */     String eac051 = msmDTO.getEac051();
/* 116 */     insertcard(aac001, eac051);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtempcard\medtempcardVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
