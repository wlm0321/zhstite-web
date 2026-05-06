/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.doublepayinsure;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac25DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayRecoverBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayRecoverDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.Ab02DTO;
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
/*     */ public class PayRecoverVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ab02DTO> checkaaz001(Long aaz001) throws AppException {
/*  30 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  31 */     return bs.insurecheck(aaz001);
/*     */   }
/*     */   
/*     */   public boolean checkAac008(Long aac001) throws AppException {
/*  35 */     PayRecoverBS bs = new PayRecoverBS();
/*  36 */     return bs.checkAac008(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac25DTO> getPersonInfo(Long aac001) throws AppException {
/*  47 */     PayRecoverBS bs = new PayRecoverBS();
/*     */ 
/*     */     
/*  50 */     List<Ac25DTO> list = bs.personinsurecheck(aac001);
/*  51 */     if (list != null && !list.isEmpty()) {
/*  52 */       return list;
/*     */     }
/*  54 */     throw new AppException("璇ヤ汉鍛樻病鏈夎鎭㈠鐨勯櫓绉?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void recoverSave(PayRecoverDTO dto) throws AppException {
/*  62 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  63 */     logDto.setAaa121(dto.getAaa121());
/*  64 */     Long aaz002 = null;
/*     */     try {
/*  66 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/*  67 */     } catch (Exception e) {
/*  68 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  70 */     dto.setAaz002(aaz002);
/*  71 */     PayRecoverBS bs = new PayRecoverBS();
/*  72 */     bs.save(dto);
/*  73 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  85 */     HBSession session = HBUtil.getHBSession();
/*  86 */     PayRecoverBS eventbs = new PayRecoverBS();
/*  87 */     Query query = session
/*  88 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  89 */     query.setLong("aaz002", aaz002.longValue());
/*  90 */     List<Aa50> listAa50 = query.list();
/*  91 */     if (listAa50.size() <= 0) {
/*  92 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*  94 */     for (int i = 0; i < listAa50.size(); i++) {
/*  95 */       Aa50 aa50 = listAa50.get(i);
/*  96 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/*  97 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 100 */     eventbs.audit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\doublepayinsure\PayRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
