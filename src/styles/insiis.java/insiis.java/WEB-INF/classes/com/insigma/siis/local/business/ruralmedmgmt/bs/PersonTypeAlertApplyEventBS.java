/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac08;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonTypeAlertApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedInsureDTO rurmedDTO;
/*     */   private Ac08 ac08;
/*     */   
/*     */   public Object save() throws AppException {
/*  29 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  30 */     eventDto.setAaz002(this.rurmedDTO.getBusinessID());
/*  31 */     eventDto.setAaz309("AC08");
/*  32 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     Ac06 ac06 = (Ac06)sess.load(Ac06.class, this.rurmedDTO.getEaz089());
/*  35 */     Ac08 ac08 = new Ac08();
/*  36 */     BeanUtil.propertyCopy(ac06, ac08);
/*  37 */     ac08.setEac048(this.rurmedDTO.getEac048());
/*  38 */     ac08.setEac093(this.rurmedDTO.getEac093());
/*  39 */     ac08.setEac094(this.rurmedDTO.getEac094());
/*  40 */     ac08.setEac095(this.rurmedDTO.getEac095());
/*  41 */     ac08.setEac096(this.rurmedDTO.getEac096());
/*  42 */     ac08.setEac097(this.rurmedDTO.getEac097());
/*  43 */     ac08.setEac098(this.rurmedDTO.getEac098());
/*  44 */     ac08.setAaz308(aaz308);
/*  45 */     sess.save(ac08);
/*  46 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     Query query = sess.createQuery("from Ac08 a where a.aaz308=:aaz308");
/*  52 */     query.setLong("aaz308", aaz308.longValue());
/*  53 */     List<Ac08> list = query.list();
/*  54 */     if (list.size() <= 0) {
/*  55 */       throw new AppException("鏈壘鍒颁簨浠朵俊鎭?);
/*     */     }
/*  57 */     this.ac08 = new Ac08();
/*  58 */     this.ac08 = list.get(0);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  62 */     if (this.ac08 == null) {
/*  63 */       throw new AppException("鎵句笉鍒颁簨浠朵俊鎭紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     Ac06 ac06 = (Ac06)sess.load(Ac06.class, this.ac08.getEaz089());
/*  71 */     ac06.setEac048(this.ac08.getEac048());
/*  72 */     ac06.setEac093(this.ac08.getEac093());
/*  73 */     ac06.setEac094(this.ac08.getEac094());
/*  74 */     ac06.setEac095(this.ac08.getEac095());
/*  75 */     ac06.setEac096(this.ac08.getEac096());
/*  76 */     ac06.setEac097(this.ac08.getEac097());
/*  77 */     ac06.setEac098(this.ac08.getEac098());
/*  78 */     sess.update(ac06);
/*     */     
/*  80 */     Query query07 = sess.createQuery("from Ac07 a where a.aae135=:aae135 and a.aae001=:aae001");
/*  81 */     query07.setString("aae135", this.ac08.getAae135());
/*  82 */     query07.setLong("aae001", ac06.getAae001().longValue());
/*  83 */     List<Ac07> ac07list = query07.list();
/*  84 */     if (ac07list.size() > 0) {
/*  85 */       Ac07 ac07 = ac07list.get(0);
/*  86 */       ac07.setEac048(this.ac08.getEac048());
/*  87 */       ac07.setEac094(this.ac08.getEac094());
/*  88 */       ac07.setEac095(this.ac08.getEac095());
/*  89 */       ac07.setEac096(this.ac08.getEac096());
/*  90 */       ac07.setEac097(this.ac08.getEac097());
/*  91 */       ac07.setEac098(this.ac08.getEac098());
/*  92 */       sess.update(ac07);
/*     */     } 
/*  94 */     Query queryAc01 = sess.createQuery("select a.aac001 from Ac01 a where a.aae135=:aae135");
/*  95 */     queryAc01.setString("aae135", this.ac08.getAae135());
/*  96 */     List<Long> listAac001 = queryAc01.list();
/*  97 */     if (listAac001.size() > 0) {
/*  98 */       Long aac001 = listAac001.get(0);
/*  99 */       Query queryAc47 = sess.createQuery("from Ac47 a where a.aac001=:aac001 and a.aae001=:aae001");
/* 100 */       queryAc47.setLong("aac001", aac001.longValue());
/* 101 */       queryAc47.setLong("aae001", ac06.getAae001().longValue());
/* 102 */       List<Ac47> ac47list = queryAc47.list();
/* 103 */       if (ac47list.size() > 0) {
/* 104 */         Ac47 ac47 = ac47list.get(0);
/* 105 */         ac47.setEac048(this.ac08.getEac048());
/* 106 */         ac47.setEac094(this.ac08.getEac094());
/* 107 */         ac47.setEac095(this.ac08.getEac095());
/* 108 */         ac47.setEac096(this.ac08.getEac096());
/* 109 */         ac47.setEac097(this.ac08.getEac097());
/* 110 */         ac47.setEac098(this.ac08.getEac098());
/* 111 */         sess.update(ac47);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public RuralMedInsureDTO getRurmedDTO() {
/* 116 */     return this.rurmedDTO;
/*     */   }
/*     */   public void setRurmedDTO(RuralMedInsureDTO rurmedDTO) {
/* 119 */     this.rurmedDTO = rurmedDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\PersonTypeAlertApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
