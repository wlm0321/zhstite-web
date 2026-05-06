/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ 
/*     */ public class RuralMedInsureAlterBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<RuralMedInsureDTO> getInsInfoByAae135(Long aae001, String aae135) throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     Query query = sess.createQuery("from Ac07 a where a.aae135=:aae135 and a.aae001=:aae001");
/*  30 */     query.setString("aae135", aae135);
/*  31 */     query.setLong("aae001", aae001.longValue());
/*  32 */     List<Ac07> listAc07 = query.list();
/*  33 */     if (listAc07.size() <= 0) {
/*  34 */       throw new AppException("鏈壘鍒拌浜哄憳鍙備繚淇℃伅");
/*     */     }
/*  36 */     Ac07 ac07 = listAc07.get(0);
/*  37 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:eaz076");
/*  38 */     queryEab009.setString("eaz076", ac07.getEaz076());
/*  39 */     List<String> listEab009 = queryEab009.list();
/*  40 */     if (listEab009.size() <= 0) {
/*  41 */       throw new AppException("鏈壘鍒版墍鍦ㄩ晣琛椾俊鎭?);
/*     */     }
/*  43 */     String eab009 = listEab009.get(0);
/*  44 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/*  45 */     if (ac07.getEaz079().equals("3") || ac07.getEaz079().equals("4")) {
/*     */       
/*  47 */       RuralMedInsureDTO dto = new RuralMedInsureDTO();
/*  48 */       BeanUtil.propertyCopy(ac07, dto);
/*  49 */       dto.setEab009(eab009);
/*  50 */       list.add(dto);
/*     */     } else {
/*     */       
/*  53 */       Query queryByEaz088 = sess.createQuery("from Ac07 a where a.eaz088=:eaz088 and a.aae001=:aae001 and a.eaz076=:eaz076 and a.eaz077=:eaz077");
/*  54 */       queryByEaz088.setString("eaz088", ac07.getEaz088());
/*  55 */       queryByEaz088.setLong("aae001", aae001.longValue());
/*  56 */       queryByEaz088.setString("eaz076", ac07.getEaz076());
/*  57 */       queryByEaz088.setString("eaz077", ac07.getEaz077());
/*  58 */       List<Ac07> listAc07ByEaz088 = queryByEaz088.list();
/*  59 */       for (Ac07 i : listAc07ByEaz088) {
/*  60 */         RuralMedInsureDTO dto = new RuralMedInsureDTO();
/*  61 */         BeanUtil.propertyCopy(i, dto);
/*  62 */         dto.setEab009(eab009);
/*  63 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  66 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RuralMedInsureDTO> getRuralMedInsureInfo(Long aae001, String eaz088) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     Query query = sess.createQuery("from Ac07 a where a.eaz088=:eaz088 and a.aae001=:aae001");
/*  79 */     query.setString("eaz088", eaz088);
/*  80 */     query.setLong("aae001", aae001.longValue());
/*  81 */     List<Ac07> list_Ac07 = query.list();
/*  82 */     if (list_Ac07.size() <= 0) {
/*  83 */       throw new AppException("璇ユ埛鍙锋病鏈夋柊鍐滃尰浜哄憳鍙備繚淇℃伅锛?);
/*     */     }
/*     */     
/*  86 */     query = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:eaz076");
/*  87 */     query.setString("eaz076", ((Ac07)list_Ac07.get(0)).getEaz076());
/*  88 */     List<String> listEab009 = query.list();
/*  89 */     if (listEab009.size() <= 0) {
/*  90 */       throw new AppException("鏈壘鍒版墍鍦ㄩ晣琛椾俊鎭?);
/*     */     }
/*  92 */     String eab009 = listEab009.get(0);
/*     */     
/*  94 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/*  95 */     for (Ac07 i : list_Ac07) {
/*  96 */       RuralMedInsureDTO dto = new RuralMedInsureDTO();
/*  97 */       BeanUtil.propertyCopy(i, dto);
/*  98 */       dto.setEab009(eab009);
/*  99 */       list.add(dto);
/*     */     } 
/* 101 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedInsureAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
