/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ac91;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ac92;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ac92Id;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CardRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private CardRegDTO cardRegDTO;
/*     */   private List<Ac91> ac91Lst;
/*     */   private List<Ac92> ac92Lst;
/*     */   private Long aaz308;
/*     */   private List<CardRegDTO> ac92DtoList;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  32 */     eventDto.setAaz002(this.cardRegDTO.getAaz002());
/*  33 */     eventDto.setAaz309("AC91");
/*     */     
/*     */     try {
/*  36 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  37 */     } catch (Exception e) {
/*  38 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  40 */     Ac91 ac91 = new Ac91();
/*  41 */     ac91.setAaz308(aaz308);
/*  42 */     if (this.cardRegDTO.getAaz001() == null) {
/*  43 */       ac91.setAaz001(Long.valueOf(0L));
/*     */     } else {
/*  45 */       ac91.setAaz001(this.cardRegDTO.getAaz001());
/*     */     } 
/*  47 */     ac91.setEaz042(this.cardRegDTO.getEaz042());
/*  48 */     ac91.setEaz043("1");
/*  49 */     ac91.setEaz044(this.cardRegDTO.getEaz044());
/*  50 */     ac91.setEaz045(this.cardRegDTO.getEaz045());
/*  51 */     sess.save(ac91);
/*  52 */     for (int i = 0; i < this.ac92DtoList.size(); i++) {
/*  53 */       Ac92Id id = new Ac92Id();
/*  54 */       Ac92 ac92 = new Ac92();
/*  55 */       id.setAac001(((CardRegDTO)this.ac92DtoList.get(i)).getAac001());
/*  56 */       id.setAaz308(aaz308);
/*  57 */       ac92.setId(id);
/*  58 */       ac92.setEac051(((CardRegDTO)this.ac92DtoList.get(i)).getEac051());
/*  59 */       ac92.setEac052("1");
/*  60 */       sess.save(ac92);
/*     */     } 
/*  62 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  70 */     Query query = HBUtil.getHBSession().createQuery(
/*  71 */         "from Ac92 a where a.id.aaz308=:aaz308");
/*  72 */     query.setLong("aaz308", aaz308.longValue());
/*  73 */     this.ac92Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     Query queryAc92 = sess
/*  83 */       .createQuery("from Ac92 a where a.id.aaz308=:aaz308");
/*  84 */     queryAc92.setLong("aaz308", this.aaz308.longValue());
/*  85 */     List<Ac92> ac92Lst = queryAc92.list();
/*  86 */     for (int i = 0; i < ac92Lst.size(); i++) {
/*  87 */       Query queryAc90 = sess
/*  88 */         .createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac054='5'");
/*  89 */       queryAc90.setLong("aac001", ((Ac92)ac92Lst.get(i)).getId().getAac001().longValue());
/*  90 */       Ac90 ac90 = queryAc90.list().get(0);
/*  91 */       ac90.setEac054("2");
/*  92 */       sess.update(ac90);
/*     */     } 
/*     */   }
/*     */   public CardRegDTO getCardRegDTO() {
/*  96 */     return this.cardRegDTO;
/*     */   }
/*     */   public void setCardRegDTO(CardRegDTO cardRegDTO) {
/*  99 */     this.cardRegDTO = cardRegDTO;
/*     */   }
/*     */   public List<Ac91> getAc91Lst() {
/* 102 */     return this.ac91Lst;
/*     */   }
/*     */   public void setAc91Lst(List<Ac91> ac91Lst) {
/* 105 */     this.ac91Lst = ac91Lst;
/*     */   }
/*     */   public List<Ac92> getAc92Lst() {
/* 108 */     return this.ac92Lst;
/*     */   }
/*     */   public void setAc92Lst(List<Ac92> ac92Lst) {
/* 111 */     this.ac92Lst = ac92Lst;
/*     */   }
/*     */   public Long getAaz308() {
/* 114 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 117 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public List<CardRegDTO> getAc92DtoList() {
/* 120 */     return this.ac92DtoList;
/*     */   }
/*     */   
/*     */   public void setAc92DtoList(List<CardRegDTO> ac92DtoList) {
/* 124 */     this.ac92DtoList = ac92DtoList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\CardRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
