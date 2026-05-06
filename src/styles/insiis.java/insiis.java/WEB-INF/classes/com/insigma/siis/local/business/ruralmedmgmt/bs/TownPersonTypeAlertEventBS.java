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
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac09;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class TownPersonTypeAlertEventBS
/*     */   implements IEvent {
/*     */   private RuralMedInsureDTO rurmedDTO;
/*     */   private Ac08 ac08;
/*     */   
/*     */   public Object save() throws AppException {
/*  25 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  26 */     eventDto.setAaz002(this.rurmedDTO.getBusinessID());
/*  27 */     eventDto.setAaz309("AC08");
/*  28 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     Ac06 ac06 = (Ac06)sess.load(Ac06.class, this.rurmedDTO.getEaz089());
/*  31 */     Ac08 ac08 = new Ac08();
/*  32 */     BeanUtil.propertyCopy(ac06, ac08);
/*  33 */     ac08.setEac048(this.rurmedDTO.getEac048());
/*  34 */     ac08.setEac093(this.rurmedDTO.getEac093());
/*  35 */     ac08.setEac094(this.rurmedDTO.getEac094());
/*  36 */     ac08.setEac095(this.rurmedDTO.getEac095());
/*  37 */     ac08.setEac096(this.rurmedDTO.getEac096());
/*  38 */     ac08.setEac097(this.rurmedDTO.getEac097());
/*  39 */     ac08.setEac098(this.rurmedDTO.getEac098());
/*  40 */     ac08.setEac114(this.rurmedDTO.getEac114());
/*  41 */     ac08.setAaz308(aaz308);
/*  42 */     sess.save(ac08);
/*  43 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     Query query = sess.createQuery("from Ac08 a where a.aaz308=:aaz308");
/*  50 */     query.setLong("aaz308", aaz308.longValue());
/*  51 */     List<Ac08> list = query.list();
/*  52 */     if (list.size() <= 0) {
/*  53 */       throw new AppException("鏈壘鍒颁簨浠朵俊鎭?);
/*     */     }
/*  55 */     this.ac08 = new Ac08();
/*  56 */     this.ac08 = list.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  61 */     if (this.ac08 == null) {
/*  62 */       throw new AppException("鎵句笉鍒颁簨浠朵俊鎭紒");
/*     */     }
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     Ac06 ac06 = (Ac06)sess.load(Ac06.class, this.ac08.getEaz089());
/*  66 */     ac06.setEac048(this.ac08.getEac048());
/*  67 */     ac06.setEac093(this.ac08.getEac093());
/*  68 */     ac06.setEac094(this.ac08.getEac094());
/*  69 */     ac06.setEac095(this.ac08.getEac095());
/*  70 */     ac06.setEac096(this.ac08.getEac096());
/*  71 */     ac06.setEac097(this.ac08.getEac097());
/*  72 */     ac06.setEac098(this.ac08.getEac098());
/*  73 */     sess.update(ac06);
/*     */     
/*  75 */     Query query07 = sess.createQuery("from Ac07 a where a.eaz089=:eaz089 and a.aae001=:aae001");
/*  76 */     query07.setLong("eaz089", this.ac08.getEaz089().longValue());
/*  77 */     query07.setLong("aae001", ac06.getAae001().longValue());
/*  78 */     List<Ac07> ac07list = query07.list();
/*  79 */     if (ac07list.size() > 0) {
/*  80 */       Ac07 ac07 = ac07list.get(0);
/*  81 */       ac07.setEac048(this.ac08.getEac048());
/*  82 */       ac07.setEac093(this.ac08.getEac093());
/*  83 */       ac07.setEac094(this.ac08.getEac094());
/*  84 */       ac07.setEac095(this.ac08.getEac095());
/*  85 */       ac07.setEac096(this.ac08.getEac096());
/*  86 */       ac07.setEac097(this.ac08.getEac097());
/*  87 */       ac07.setEac098(this.ac08.getEac098());
/*  88 */       Long aaz289_old = ac07.getAaz289();
/*  89 */       if (!ac07.getEaz090().equals("0")) {
/*  90 */         String eae049 = "";
/*  91 */         if (ac07.getEac094().equals("0") && ac07.getEac048().equals("0") && 
/*  92 */           ac07.getEac095().equals("0") && ac07.getEac096().equals("0") && 
/*  93 */           ac07.getEac097().equals("0") && ac07.getEac098().equals("0")) {
/*  94 */           eae049 = "3";
/*     */         }
/*  96 */         else if (!ac07.getEac097().equals("0") || !ac07.getEac098().equals("0")) {
/*  97 */           eae049 = "2";
/*     */         } else {
/*  99 */           eae049 = "1";
/*     */         } 
/*     */         
/* 102 */         Query queryAan1 = sess.createQuery("select a.aaz289 from Aan1 a where a.id.aae140=:aae140 and a.id.eae049=:eae049");
/* 103 */         queryAan1.setString("aae140", ac07.getEaz090());
/* 104 */         queryAan1.setString("eae049", eae049);
/* 105 */         List<Long> listAaz289 = queryAan1.list();
/* 106 */         if (listAaz289.size() <= 0) {
/* 107 */           throw new AppException("鏈壘鍒板緛缂磋鍒欏弬鏁?);
/*     */         }
/* 109 */         ac07.setAaz289(listAaz289.get(0));
/*     */       } else {
/*     */         
/* 112 */         ac07.setAaz289(Long.valueOf(0L));
/*     */       } 
/* 114 */       ac07.setEac114(this.ac08.getEac114());
/* 115 */       if (!this.ac08.getEac114().equals("1")) {
/* 116 */         Ac09 ac09 = new Ac09();
/* 117 */         ac09.setAaz308(this.ac08.getAaz308());
/* 118 */         ac09.setEaz089(this.ac08.getEaz089());
/* 119 */         ac09.setAae001(this.ac08.getAae001());
/* 120 */         ac09.setEae036(ac07.getEaz090());
/* 121 */         ac09.setEaz090(ac07.getEaz090());
/* 122 */         ac09.setEaz099(aaz289_old);
/* 123 */         ac09.setAaz289(ac07.getAaz289());
/* 124 */         ac09.setAac050(" ");
/* 125 */         ac09.setAae160("绐楀彛浜哄憳鐗规畩绫诲埆淇敼");
/* 126 */         ac09.setAae035(DateUtil.sysDateToNum());
/* 127 */         sess.save(ac09);
/*     */       } 
/* 129 */       sess.update(ac07);
/*     */     } 
/*     */   }
/*     */   
/*     */   public RuralMedInsureDTO getRurmedDTO() {
/* 134 */     return this.rurmedDTO;
/*     */   }
/*     */   public void setRurmedDTO(RuralMedInsureDTO rurmedDTO) {
/* 137 */     this.rurmedDTO = rurmedDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\TownPersonTypeAlertEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
