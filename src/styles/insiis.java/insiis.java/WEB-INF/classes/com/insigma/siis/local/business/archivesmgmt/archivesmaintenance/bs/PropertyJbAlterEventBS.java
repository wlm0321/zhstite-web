/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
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
/*     */ public class PropertyJbAlterEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private PropertyAlterDTO propertyAlterDTO;
/*     */   private List<Ac31> ac31Lst;
/*     */   private Ac30 ac30;
/*     */   
/*     */   public void audit() throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     Ac01DTO ac01dto = new Ac01DTO();
/*  40 */     Long aac001 = this.ac30.getAac001();
/*  41 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/*  42 */     if (ac01 == null)
/*  43 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/*  44 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/*  45 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/*  46 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/*  47 */     sess.update(ac01);
/*     */   }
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
/*     */   public void load(Long aaz308) throws AppException {
/*  60 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/*  61 */         "from Ac30 a where a.aaz308=:aaz308");
/*  62 */     query_ac30.setLong("aaz308", aaz308.longValue());
/*  63 */     this.ac30 = (Ac30)query_ac30.uniqueResult();
/*  64 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/*  65 */         "from Ac31 a where a.aaz308=:aaz308");
/*  66 */     query_ac31.setLong("aaz308", aaz308.longValue());
/*  67 */     this.ac31Lst = query_ac31.list();
/*     */   }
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
/*     */   public Object save(PropertyAlterDTO savedto) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  82 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  83 */     eventDto.setAaz002(savedto.getAaz002());
/*  84 */     eventDto.setAaz309("AC30");
/*  85 */     Long aaz308 = null;
/*     */     try {
/*  87 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  88 */     } catch (Exception e) {
/*  89 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  91 */     Long aaz308_final = aaz308;
/*     */     
/*  93 */     PropertyAlterBS bs = new PropertyAlterBS();
/*  94 */     PropertyAlterDTO dto = bs.getPersonInfo(this.propertyAlterDTO.getAac001());
/*  95 */     List<Ac31> ac31Lst = null;
/*     */     try {
/*  97 */       ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/*  98 */           savedto, Ac31.class, 
/*  99 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 117 */     catch (Exception e) {
/* 118 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 120 */     Ac30 ac30 = new Ac30();
/* 121 */     ac30.setAaz308(aaz308);
/* 122 */     ac30.setAac001(Long.valueOf(savedto.getAac001().longValue()));
/* 123 */     ac30.setAae035(Long.valueOf(savedto.getAae035().longValue()));
/* 124 */     ac30.setAae160(savedto.getAae160());
/* 125 */     sess.save(ac30);
/* 126 */     for (int i = 0; i < ac31Lst.size(); i++) {
/* 127 */       Ac31 ac31 = ac31Lst.get(i);
/* 128 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 131 */         sess.save(ac31); } 
/*     */     } 
/* 133 */     return null;
/*     */   }
/*     */   
/*     */   public PropertyAlterDTO getPropertyAlterDTO() {
/* 137 */     return this.propertyAlterDTO;
/*     */   }
/*     */   
/*     */   public void setPropertyAlterDTO(PropertyAlterDTO propertyAlterDTO) {
/* 141 */     this.propertyAlterDTO = propertyAlterDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\PropertyJbAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
