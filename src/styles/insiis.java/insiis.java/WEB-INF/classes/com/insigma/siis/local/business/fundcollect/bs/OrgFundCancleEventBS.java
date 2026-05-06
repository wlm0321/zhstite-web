/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgFundCancleDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aba3;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aba4;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aba4Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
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
/*     */ public class OrgFundCancleEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgFundCancleDTO orgFundCancleDTO;
/*     */   private Long aaz308;
/*     */   private List<Aba4> aba4List;
/*     */   private List<OrgFundCancleDTO> orgFundlist;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  37 */     HBSession session = HBUtil.getHBSession();
/*  38 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  39 */     eventDto.setAaz002(this.orgFundCancleDTO.getAaz002());
/*  40 */     eventDto.setAaz309("ABA3");
/*     */     
/*     */     try {
/*  43 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  44 */     } catch (Exception e) {
/*  45 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  47 */     Aba3 aba3 = new Aba3();
/*  48 */     aba3.setAaz308(aaz308);
/*  49 */     aba3.setAae002((new SysCal()).getOpym());
/*  50 */     aba3.setAaz002(this.orgFundCancleDTO.getAaz002());
/*  51 */     aba3.setAae013(this.orgFundCancleDTO.getAae013());
/*  52 */     aba3.setAaz001(this.orgFundCancleDTO.getAaz001());
/*  53 */     session.save(aba3);
/*  54 */     for (int i = 0; i < this.orgFundlist.size(); i++) {
/*  55 */       Aba4 aba4 = new Aba4();
/*  56 */       Aba4Id aba4Id = new Aba4Id();
/*  57 */       aba4Id.setEad001(((OrgFundCancleDTO)this.orgFundlist.get(i)).getEad001());
/*  58 */       aba4Id.setAaz308(aaz308);
/*  59 */       aba4.setId(aba4Id);
/*  60 */       session.save(aba4);
/*     */     } 
/*  62 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  70 */     Query query_aba4 = HBUtil.getHBSession().createQuery(
/*  71 */         "from Aba4 a where a.id.aaz308=:aaz308");
/*  72 */     query_aba4.setLong("aaz308", aaz308.longValue());
/*  73 */     this.aba4List = query_aba4.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  80 */     HBSession session = HBUtil.getHBSession();
/*  81 */     Connection conn = HBUtil.getHBSession().connection();
/*  82 */     for (int i = 0; i < this.aba4List.size(); i++) {
/*     */       try {
/*  84 */         session.flush();
/*  85 */         CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT.P_Collectioncancel_account(?) }");
/*  86 */         proc.setLong(1, ((Aba4)this.aba4List.get(i)).getId().getEad001().longValue());
/*  87 */         proc.execute();
/*  88 */       } catch (Exception e) {
/*  89 */         if (e instanceof AppException) {
/*  90 */           throw (AppException)e;
/*     */         }
/*  92 */         throw new AppException("璋冪敤瀛樺偍杩囩▼澶辫触", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public OrgFundCancleDTO getOrgFundCancleDTO() {
/*  98 */     return this.orgFundCancleDTO;
/*     */   }
/*     */   public void setOrgFundCancleDTO(OrgFundCancleDTO orgFundCancleDTO) {
/* 101 */     this.orgFundCancleDTO = orgFundCancleDTO;
/*     */   }
/*     */   public Long getAaz308() {
/* 104 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 107 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public List<Aba4> getAba4List() {
/* 110 */     return this.aba4List;
/*     */   }
/*     */   public void setAba4List(List<Aba4> aba4List) {
/* 113 */     this.aba4List = aba4List;
/*     */   }
/*     */   public List<OrgFundCancleDTO> getOrgFundlist() {
/* 116 */     return this.orgFundlist;
/*     */   }
/*     */   public void setOrgFundlist(List<OrgFundCancleDTO> orgFundlist) {
/* 119 */     this.orgFundlist = orgFundlist;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\OrgFundCancleEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
