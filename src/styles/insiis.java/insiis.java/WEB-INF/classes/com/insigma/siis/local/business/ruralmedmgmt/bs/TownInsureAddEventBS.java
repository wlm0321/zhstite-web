/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAddDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TownInsureAddEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedInsureAddDTO dto;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz289;
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     Query queryAc06 = sess.createQuery("from Ac06 a where a.eaz089=:eaz089");
/*  27 */     queryAc06.setLong("eaz089", this.dto.getEaz089().longValue());
/*  28 */     List<Ac06> list = queryAc06.list();
/*  29 */     if (list.size() <= 0) {
/*  30 */       throw new AppException("鏈壘鍒扮浉鍏充汉鍛樹俊鎭紒");
/*     */     }
/*  32 */     Ac06 ac06 = list.get(0);
/*     */     
/*  34 */     if (this.dto.getEaz090().equals("0")) {
/*  35 */       aaz289 = Long.valueOf(0L);
/*     */     } else {
/*     */       
/*  38 */       String eae049 = "";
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
/*  49 */       if (ac06.getEac094().equals("0") && ac06.getEac048().equals("0") && 
/*  50 */         ac06.getEac095().equals("0") && ac06.getEac096().equals("0") && 
/*  51 */         ac06.getEac097().equals("0") && ac06.getEac098().equals("0")) {
/*  52 */         eae049 = "3";
/*     */       }
/*  54 */       else if (!ac06.getEac097().equals("0") || !ac06.getEac098().equals("0")) {
/*  55 */         eae049 = "2";
/*     */       } else {
/*  57 */         eae049 = "1";
/*     */       } 
/*     */       
/*  60 */       Query queryAan1 = sess.createQuery("select a.aaz289 from Aan1 a where a.id.aae140=:aae140 and a.id.eae049=:eae049");
/*  61 */       queryAan1.setString("aae140", this.dto.getEaz090());
/*  62 */       queryAan1.setString("eae049", eae049);
/*  63 */       List<Long> listAaz289 = queryAan1.list();
/*  64 */       if (listAaz289.size() <= 0) {
/*  65 */         throw new AppException("鏈壘鍒板緛缂磋鍒欏弬鏁?);
/*     */       }
/*  67 */       aaz289 = listAaz289.get(0);
/*     */     } 
/*     */ 
/*     */     
/*  71 */     if (ac06.getEac100().equals("1")) {
/*  72 */       Query queryAc07 = sess.createQuery("select a.eaz090 from Ac07 a where a.eaz089=:eaz089");
/*  73 */       queryAc07.setLong("eaz089", ac06.getEaz089().longValue());
/*  74 */       List<String> listAc07 = queryAc07.list();
/*  75 */       if (listAc07.size() > 0) {
/*  76 */         String eaz090 = listAc07.get(0);
/*  77 */         if (!eaz090.equals("0")) {
/*  78 */           throw new AppException("璇ヤ汉鍛樺凡杩涜鍙備繚澶勭悊锛屽闇€淇敼璇峰仛浜哄憳鍙備繚淇℃伅淇敼锛?);
/*     */         }
/*     */       } else {
/*     */         
/*  82 */         Ac07 ac07 = new Ac07();
/*  83 */         BeanUtil.propertyCopy(ac06, ac07);
/*  84 */         ac07.setEaz090(this.dto.getEaz090());
/*     */         
/*  86 */         ac07.setAaz289(aaz289);
/*  87 */         ac07.setEac114(this.dto.getEac114());
/*  88 */         ac07.setAaz308(this.dto.getAaz308());
/*  89 */         sess.save(ac07);
/*     */       } 
/*     */     } else {
/*     */       
/*  93 */       Ac07 ac07 = new Ac07();
/*  94 */       BeanUtil.propertyCopy(ac06, ac07);
/*  95 */       ac07.setEaz090(this.dto.getEaz090());
/*  96 */       ac07.setAaz289(aaz289);
/*  97 */       ac07.setEac114(this.dto.getEac114());
/*  98 */       ac07.setAaz308(this.dto.getAaz308());
/*  99 */       sess.save(ac07);
/*     */       
/* 101 */       ac06.setEac100("1");
/* 102 */       sess.update(ac06);
/*     */     } 
/* 104 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public RuralMedInsureAddDTO getDto() {
/* 113 */     return this.dto;
/*     */   }
/*     */   public void setDto(RuralMedInsureAddDTO dto) {
/* 116 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RuralMedInsureDTO> getRuralMedInsureInfo(Long aae001, String eaz088, String eaz076, String eaz077) throws AppException {
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     Query query = sess.createQuery("from Ac07 a where a.eaz088=:eaz088 and a.aae001=:aae001 and a.eaz076=:eaz076 and a.eaz077=:eaz077");
/* 129 */     query.setString("eaz088", eaz088);
/* 130 */     query.setLong("aae001", aae001.longValue());
/* 131 */     query.setString("eaz077", eaz077);
/* 132 */     query.setString("eaz076", eaz076);
/* 133 */     if (query.list().size() <= 0) {
/* 134 */       throw new AppException("璇ユ埛鍙锋病鏈夋柊鍐滃尰浜哄憳鍙備繚淇℃伅锛?);
/*     */     }
/* 136 */     List<RuralMedInsureDTO> list = query.list();
/* 137 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\TownInsureAddEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
