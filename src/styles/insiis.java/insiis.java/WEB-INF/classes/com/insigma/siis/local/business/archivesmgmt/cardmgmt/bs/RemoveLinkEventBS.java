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
/*     */ public class RemoveLinkEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private CardInfoDTO cardInfoDTO;
/*     */   private List<Ac93> ac93Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public void audit() throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Query queryAc93 = sess
/*  34 */       .createQuery("from Ac93 a where a.aaz308=:aaz308");
/*  35 */     queryAc93.setLong("aaz308", this.aaz308.longValue());
/*  36 */     List<Ac93> ac93Lst = queryAc93.list();
/*  37 */     Query queryAc90 = sess
/*  38 */       .createQuery("from Ac90 a where a.id.eac051=:eac051");
/*  39 */     queryAc90.setString("eac051", ((Ac93)ac93Lst.get(0)).getEac051());
/*  40 */     Ac90 ac90 = queryAc90.list().get(0);
/*  41 */     ac90.setEac054("2");
/*  42 */     sess.update(ac90);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  50 */     Query query = HBUtil.getHBSession().createQuery(
/*  51 */         "from Ac93 a where a.aaz308=:aaz308");
/*  52 */     query.setLong("aaz308", aaz308.longValue());
/*  53 */     this.ac93Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  62 */     eventDto.setAaz002(this.cardInfoDTO.getAaz002());
/*  63 */     eventDto.setAaz309("AC93");
/*     */     
/*     */     try {
/*  66 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  67 */     } catch (Exception e) {
/*  68 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  70 */     Ac93 ac93 = new Ac93();
/*  71 */     ac93.setAac001(this.cardInfoDTO.getAac001());
/*  72 */     ac93.setAaz308(aaz308);
/*  73 */     ac93.setEac051(this.cardInfoDTO.getEac051());
/*  74 */     ac93.setAlc152(this.cardInfoDTO.getAlc152());
/*  75 */     ac93.setEac056("03");
/*  76 */     ac93.setEac057(this.cardInfoDTO.getEac057());
/*  77 */     ac93.setAlc049(this.cardInfoDTO.getAlc049());
/*  78 */     ac93.setEac058(this.cardInfoDTO.getEac058());
/*  79 */     sess.save(ac93);
/*  80 */     return null;
/*     */   }
/*     */   
/*     */   public CardInfoDTO getCardInfoDTO() {
/*  84 */     return this.cardInfoDTO;
/*     */   }
/*     */   
/*     */   public void setCardInfoDTO(CardInfoDTO cardInfoDTO) {
/*  88 */     this.cardInfoDTO = cardInfoDTO;
/*     */   }
/*     */   
/*     */   public List<Ac93> getAc93Lst() {
/*  92 */     return this.ac93Lst;
/*     */   }
/*     */   
/*     */   public void setAc93Lst(List<Ac93> ac93Lst) {
/*  96 */     this.ac93Lst = ac93Lst;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 100 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 104 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\RemoveLinkEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
