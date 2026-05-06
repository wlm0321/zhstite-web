/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad90;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad91;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.insuredmgmt.transinwarrantreg.TransinWarrantInsureDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.transinwarrantreg.TransinWarrantRegDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ 
/*     */ 
/*     */ public class TransinWarrantRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private TransinWarrantRegDTO dto;
/*     */   private TransinWarrantInsureDTO insureDto;
/*     */   private Ad90 ad90;
/*     */   
/*     */   public void audit() throws AppException {
/*  34 */     if (this.ad90 != null) {
/*  35 */       Ad91 ad91 = new Ad91();
/*  36 */       CopyIgnoreProperty.copy(this.ad90, ad91);
/*  37 */       ad91.setEad164("0");
/*  38 */       HBUtil.getHBSession().save(ad91);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  47 */     Query query = HBUtil.getHBSession().createQuery("from Ad90 a where a.aaz308=:aaz308");
/*  48 */     query.setLong("aaz308", aaz308.longValue());
/*  49 */     this.ad90 = (Ad90)query.uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  56 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  57 */     eventDto.setAaz002(this.dto.getAaz002());
/*  58 */     eventDto.setAaz309("AD90");
/*     */ 
/*     */     
/*     */     try {
/*  62 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  63 */     } catch (Exception e) {
/*  64 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!", e);
/*     */     } 
/*  66 */     SysCal syscal = new SysCal();
/*  67 */     this.ad90 = new Ad90();
/*  68 */     CopyIgnoreProperty.copy(this.dto, this.ad90);
/*  69 */     this.ad90.setAae140(this.insureDto.getAae140());
/*  70 */     this.ad90.setEad014(Long.valueOf(this.insureDto.getEad014()));
/*  71 */     this.ad90.setAaz308(aaz308);
/*  72 */     this.ad90.setAae002(syscal.getOpym());
/*  73 */     this.ad90.setEad131(HBUtil.getSysdate());
/*  74 */     this.ad90.setAae036(HBUtil.getSysdate());
/*  75 */     this.ad90.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  76 */     this.ad90.setEzz004(this.dto.getEzz004());
/*  77 */     HBUtil.getHBSession().save(this.ad90);
/*  78 */     return aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEzz004() throws AppException {
/*  88 */     SysCal syscal = new SysCal();
/*  89 */     Query query = HBUtil.getHBSession().createQuery("from Ad90 a where substr(a.ezz004,1,6)=:ym order by to_number(a.ezz004) desc");
/*  90 */     query.setString("ym", syscal.getOpym().toString());
/*  91 */     List<Ad90> ad90Lst = query.list();
/*  92 */     if (ad90Lst.size() > 0) {
/*  93 */       Ad90 ad90 = ad90Lst.get(0);
/*  94 */       return Long.valueOf(ad90.getEzz004()).longValue() + 1L;
/*     */     } 
/*  96 */     return String.valueOf(syscal.getOpym().toString()) + "0001";
/*     */   }
/*     */ 
/*     */   
/*     */   public TransinWarrantRegDTO getDto() {
/* 101 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(TransinWarrantRegDTO dto) {
/* 105 */     this.dto = dto;
/*     */   }
/*     */   
/*     */   public TransinWarrantInsureDTO getInsureDto() {
/* 109 */     return this.insureDto;
/*     */   }
/*     */   
/*     */   public void setInsureDto(TransinWarrantInsureDTO insureDto) {
/* 113 */     this.insureDto = insureDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\TransinWarrantRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
