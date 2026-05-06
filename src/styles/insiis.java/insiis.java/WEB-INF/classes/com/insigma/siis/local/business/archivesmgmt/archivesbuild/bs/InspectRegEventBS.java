/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InspectRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab61;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InspectRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private InspectRegDTO inspectRegDTO;
/*     */   private List<Ab61> ab61Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public void audit() throws AppException {
/*  31 */     Ab22 ab22 = new Ab22();
/*     */     try {
/*  33 */       ab22.setAaz058(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ040"))));
/*  34 */     } catch (Exception e) {
/*  35 */       throw new AppException("鐢熸垚绀句繚鐧昏璇佸勾妫€鏌ヤ俊鎭疘D鍑洪敊!", e);
/*     */     } 
/*  37 */     if (this.ab61Lst.size() <= 0) {
/*  38 */       throw new AppException("鍗曚綅骞存鐧昏浜嬩欢鍑洪敊");
/*     */     }
/*  40 */     Ab61 ab61 = this.ab61Lst.get(0);
/*  41 */     SysCal data = new SysCal();
/*  42 */     ab22.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  43 */     ab22.setAae036(data.getSysdate());
/*  44 */     ab22.setAaz306(ab61.getAaz306());
/*  45 */     ab22.setAab341(ab61.getAab341());
/*  46 */     ab22.setAae001(ab61.getAae001());
/*  47 */     ab22.setAaz308(ab61.getAaz308());
/*  48 */     ab22.setAae013(ab61.getAae013());
/*  49 */     HBUtil.getHBSession().save(ab22);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  57 */     Query query = HBUtil.getHBSession().createQuery(
/*  58 */         "from Ab61 a where a.aaz308=:aaz308");
/*  59 */     query.setLong("aaz308", aaz308.longValue());
/*  60 */     this.ab61Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  70 */     eventDto.setAaz002(this.inspectRegDTO.getAaz002());
/*  71 */     eventDto.setAaz309("AB61");
/*     */     
/*     */     try {
/*  74 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  75 */     } catch (Exception e) {
/*  76 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  78 */     this.inspectRegDTO.setAaz308(aaz308);
/*  79 */     Ab61 ab61 = new Ab61();
/*  80 */     ab61.setAab341(this.inspectRegDTO.getAab341());
/*  81 */     ab61.setAae001(this.inspectRegDTO.getAae001());
/*  82 */     ab61.setAaz306(this.inspectRegDTO.getAaz306());
/*  83 */     ab61.setAaz308(aaz308);
/*  84 */     ab61.setAae013(this.inspectRegDTO.getAae013());
/*  85 */     sess.save(ab61);
/*  86 */     return null;
/*     */   }
/*     */   public InspectRegDTO getInspectRegDTO() {
/*  89 */     return this.inspectRegDTO;
/*     */   }
/*     */   public void setInspectRegDTO(InspectRegDTO inspectRegDTO) {
/*  92 */     this.inspectRegDTO = inspectRegDTO;
/*     */   }
/*     */   public List<Ab61> getAb61Lst() {
/*  95 */     return this.ab61Lst;
/*     */   }
/*     */   public void setAb61Lst(List<Ab61> ab61Lst) {
/*  98 */     this.ab61Lst = ab61Lst;
/*     */   }
/*     */   public Long getAaz308() {
/* 101 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 104 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\InspectRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
