/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac95;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac96;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MadeCardEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private CardRegDTO cardRegDTO;
/*     */   private List<Ac95> ac95Lst;
/*     */   private Long aaz308;
/*     */   private List<CardRegDTO> ac95DtoList;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  31 */     eventDto.setAaz002(this.cardRegDTO.getAaz002());
/*  32 */     eventDto.setAaz309("AC96");
/*     */     
/*     */     try {
/*  35 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  36 */     } catch (Exception e) {
/*  37 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  39 */     Ac96 ac96 = new Ac96();
/*  40 */     ac96.setAaz308(aaz308);
/*     */ 
/*     */     
/*  43 */     ac96.setEac109(this.cardRegDTO.getEac109());
/*  44 */     ac96.setEac111("1");
/*  45 */     sess.save(ac96);
/*  46 */     for (int i = 0; i < this.ac95DtoList.size(); i++) {
/*  47 */       Ac95 ac95 = new Ac95();
/*  48 */       ac95.setAaz308(aaz308);
/*  49 */       ac95.setEac051(((CardRegDTO)this.ac95DtoList.get(i)).getEac051());
/*  50 */       ac95.setEac055("1");
/*  51 */       String eac110 = HBUtil.getSequence("SQ_EAC110");
/*  52 */       ac95.setEac110(Long.valueOf(eac110));
/*  53 */       sess.save(ac95);
/*     */     } 
/*  55 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  63 */     Query query = HBUtil.getHBSession().createQuery(
/*  64 */         "from Ac95 a where a.aaz308=:aaz308");
/*  65 */     query.setLong("aaz308", aaz308.longValue());
/*  66 */     this.ac95Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     Query queryAc95 = sess
/*  76 */       .createQuery("from Ac95 a where a.aaz308=:aaz308");
/*  77 */     queryAc95.setLong("aaz308", this.aaz308.longValue());
/*  78 */     List<Ac95> ac95Lst = queryAc95.list();
/*  79 */     for (int i = 0; i < ac95Lst.size(); i++) {
/*  80 */       Query queryAc90 = sess
/*  81 */         .createQuery("from Ac90 a where a.id.eac051=:eac051");
/*  82 */       queryAc90.setString("eac051", ((Ac95)ac95Lst.get(i)).getEac051());
/*  83 */       Ac90 ac90 = queryAc90.list().get(0);
/*  84 */       ac90.setEac054("5");
/*  85 */       sess.update(ac90);
/*  86 */       sess.flush();
/*     */     } 
/*     */   }
/*     */   
/*     */   public CardRegDTO getCardRegDTO() {
/*  91 */     return this.cardRegDTO;
/*     */   }
/*     */   
/*     */   public void setCardRegDTO(CardRegDTO cardRegDTO) {
/*  95 */     this.cardRegDTO = cardRegDTO;
/*     */   }
/*     */   
/*     */   public List<Ac95> getAc95Lst() {
/*  99 */     return this.ac95Lst;
/*     */   }
/*     */   
/*     */   public void setAc95Lst(List<Ac95> ac95Lst) {
/* 103 */     this.ac95Lst = ac95Lst;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 107 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 111 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public List<CardRegDTO> getAc95DtoList() {
/* 115 */     return this.ac95DtoList;
/*     */   }
/*     */   
/*     */   public void setAc95DtoList(List<CardRegDTO> ac95DtoList) {
/* 119 */     this.ac95DtoList = ac95DtoList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\MadeCardEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
