/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import java.util.List;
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
/*     */ public class PropertyBathAlterBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(List<PropertyAlterDTO> list) throws AppException {
/*  34 */     for (int i = 0; i < list.size(); i++) {
/*  35 */       PropertyAlterDTO savedto = list.get(i);
/*  36 */       PropertyAlterBS bs = new PropertyAlterBS();
/*  37 */       HBSession sess = HBUtil.getHBSession();
/*     */       
/*  39 */       BusinessEventDTO eventDto = new BusinessEventDTO();
/*  40 */       eventDto.setAaz002(savedto.getAaz002());
/*  41 */       eventDto.setAaz309("AC30");
/*  42 */       Long aaz308 = null;
/*     */       try {
/*  44 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  45 */       } catch (Exception e) {
/*  46 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  48 */       Long aaz308_final = aaz308;
/*     */ 
/*     */       
/*  51 */       PropertyAlterDTO dto = bs.getPersonInfo(savedto.getAac001());
/*  52 */       List<Ac31> ac31Lst = null;
/*     */       try {
/*  54 */         ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/*  55 */             savedto, Ac31.class, 
/*  56 */             (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/*     */       }
/*  74 */       catch (Exception e) {
/*  75 */         throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */       } 
/*  77 */       Ac30 ac30 = new Ac30();
/*  78 */       ac30.setAaz308(aaz308);
/*  79 */       ac30.setAac001(Long.valueOf(savedto.getAac001().longValue()));
/*  80 */       ac30.setAae035(Long.valueOf(savedto.getAae035().longValue()));
/*  81 */       ac30.setAae160(savedto.getAae160());
/*  82 */       sess.save(ac30);
/*  83 */       for (int j = 0; j < ac31Lst.size(); j++) {
/*  84 */         Ac31 ac31 = ac31Lst.get(j);
/*  85 */         if (ac31.getAaz205() != null)
/*     */         {
/*     */           
/*  88 */           sess.save(ac31);
/*     */         }
/*     */       } 
/*  91 */       BusinessLogBS.eventAudit(savedto.getAaz002(), (IEventAudit)new Object(this));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 113 */       BusinessLogBS.auditBusLog(savedto.getAaz002(), "1", "1");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PropertyBathAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
