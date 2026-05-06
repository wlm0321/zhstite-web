/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac93;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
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
/*     */ public class TerminateCardEventBS
/*     */ {
/*     */   private CardInfoDTO cardInfoDTO;
/*     */   private List<Ac93> ac93Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public void audit() throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Query queryAc93 = sess
/*  33 */       .createQuery("from Ac93 a where a.aaz308=:aaz308");
/*  34 */     queryAc93.setLong("aaz308", this.aaz308.longValue());
/*  35 */     List<Ac93> ac93Lst = queryAc93.list();
/*  36 */     Query queryAc90 = sess
/*  37 */       .createQuery("from Ac90 a where a.id.aac001=:aac001");
/*  38 */     queryAc90.setLong("aac001", ((Ac93)ac93Lst.get(0)).getAac001().longValue());
/*  39 */     Ac90 ac90 = queryAc90.list().get(0);
/*  40 */     ac90.setEac054("4");
/*  41 */     sess.update(ac90);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  49 */     Query query = HBUtil.getHBSession().createQuery(
/*  50 */         "from Ac93 a where a.aaz308=:aaz308");
/*  51 */     query.setLong("aaz308", aaz308.longValue());
/*  52 */     this.ac93Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  61 */     eventDto.setAaz002(this.cardInfoDTO.getAaz002());
/*  62 */     eventDto.setAaz309("AC93");
/*     */     
/*     */     try {
/*  65 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  66 */     } catch (Exception e) {
/*  67 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  69 */     Ac93 ac93 = new Ac93();
/*  70 */     ac93.setAac001(this.cardInfoDTO.getAac001());
/*  71 */     ac93.setAaz308(aaz308);
/*  72 */     ac93.setEac051(this.cardInfoDTO.getEac051());
/*  73 */     ac93.setAlc152(this.cardInfoDTO.getAlc152());
/*  74 */     ac93.setEac056("04");
/*  75 */     ac93.setEac057(this.cardInfoDTO.getEac057());
/*  76 */     ac93.setAlc049(this.cardInfoDTO.getAlc049());
/*  77 */     ac93.setEac058(this.cardInfoDTO.getEac058());
/*  78 */     sess.save(ac93);
/*  79 */     return null;
/*     */   }
/*     */   
/*     */   public CardInfoDTO getCardInfoDTO() {
/*  83 */     return this.cardInfoDTO;
/*     */   }
/*     */   
/*     */   public void setCardInfoDTO(CardInfoDTO cardInfoDTO) {
/*  87 */     this.cardInfoDTO = cardInfoDTO;
/*     */   }
/*     */   
/*     */   public List<Ac93> getAc93Lst() {
/*  91 */     return this.ac93Lst;
/*     */   }
/*     */   
/*     */   public void setAc93Lst(List<Ac93> ac93Lst) {
/*  95 */     this.ac93Lst = ac93Lst;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/*  99 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 103 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\TerminateCardEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
