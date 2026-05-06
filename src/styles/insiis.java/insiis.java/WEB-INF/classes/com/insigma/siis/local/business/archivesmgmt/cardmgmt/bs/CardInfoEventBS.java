/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac93;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ public class CardInfoEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private CardInfoDTO cardInfoDTO;
/*     */   private List<Ac93> ac93Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public void audit() throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     Query queryAc93 = sess
/*  35 */       .createQuery("from Ac93 a where a.aaz308=:aaz308");
/*  36 */     queryAc93.setLong("aaz308", this.aaz308.longValue());
/*  37 */     List<Ac93> ac93Lst = queryAc93.list();
/*  38 */     Query queryAc90 = sess
/*  39 */       .createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac054='2'");
/*  40 */     queryAc90.setLong("aac001", ((Ac93)ac93Lst.get(0)).getAac001().longValue());
/*  41 */     Ac90 ac90 = queryAc90.list().get(0);
/*  42 */     Ac90Id ac90id = ac90.getId();
/*  43 */     ac90.setEac054("3");
/*  44 */     ac90.setId(ac90id);
/*  45 */     sess.update(ac90);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  53 */     Query query = HBUtil.getHBSession().createQuery(
/*  54 */         "from Ac93 a where a.aaz308=:aaz308");
/*  55 */     query.setLong("aaz308", aaz308.longValue());
/*  56 */     this.ac93Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  65 */     eventDto.setAaz002(this.cardInfoDTO.getAaz002());
/*  66 */     eventDto.setAaz309("AC93");
/*     */     
/*     */     try {
/*  69 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  70 */     } catch (Exception e) {
/*  71 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  73 */     Ac93 ac93 = new Ac93();
/*  74 */     ac93.setAac001(this.cardInfoDTO.getAac001());
/*  75 */     ac93.setAaz308(aaz308);
/*  76 */     ac93.setEac056(this.cardInfoDTO.getEac056());
/*  77 */     ac93.setEac051(this.cardInfoDTO.getEac051());
/*  78 */     ac93.setEac057(this.cardInfoDTO.getEac057());
/*  79 */     ac93.setAlc152(this.cardInfoDTO.getAlc152());
/*  80 */     ac93.setAlc049(this.cardInfoDTO.getAlc049());
/*  81 */     ac93.setEac058(this.cardInfoDTO.getEac058());
/*  82 */     sess.save(ac93);
/*  83 */     return null;
/*     */   }
/*     */   
/*     */   public CardInfoDTO getCardInfoDTO() {
/*  87 */     return this.cardInfoDTO;
/*     */   }
/*     */   
/*     */   public void setCardInfoDTO(CardInfoDTO cardInfoDTO) {
/*  91 */     this.cardInfoDTO = cardInfoDTO;
/*     */   }
/*     */   
/*     */   public List<Ac93> getAc93Lst() {
/*  95 */     return this.ac93Lst;
/*     */   }
/*     */   
/*     */   public void setAc93Lst(List<Ac93> ac93Lst) {
/*  99 */     this.ac93Lst = ac93Lst;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 103 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 107 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\CardInfoEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
