/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialcareentry;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.SpecialCareEntryBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcareentry.Acn5DTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcareentry.SpecialCareEntryDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class SpecialCareEntryVS
/*    */   extends VSSupport {
/*    */   public List<Acn5DTO> checkInsureInfo(String acn5Data, String aae030) throws AppException {
/* 20 */     SpecialCareEntryBS bs = new SpecialCareEntryBS();
/* 21 */     return bs.checkInsureInfo(acn5Data, aae030);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Acn5DTO> save(SpecialCareEntryDTO dto) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 32 */       aaz002 = BusinessLogBS.initializeBusLog("N20010", "1");
/* 33 */     } catch (Exception e) {
/* 34 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 36 */     SpecialCareEntryBS bs = new SpecialCareEntryBS();
/* 37 */     dto.setAaz002(aaz002);
/* 38 */     List<Acn5DTO> batchList = new ArrayList<Acn5DTO>();
/* 39 */     batchList = bs.save(dto);
/* 40 */     AuditManager.addAudit(aaz002);
/* 41 */     return batchList;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 56 */     HBSession session = HBUtil.getHBSession();
/* 57 */     SpecialCareEntryBS bs = new SpecialCareEntryBS();
/* 58 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 59 */     query.setLong("aaz002", aaz002.longValue());
/* 60 */     List<Aa50> listAa50 = query.list();
/* 61 */     if (listAa50.size() <= 0) {
/* 62 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*    */     }
/* 64 */     for (int i = 0; i < listAa50.size(); i++) {
/* 65 */       Aa50 aa50 = listAa50.get(i);
/* 66 */       if ("ACN5".equalsIgnoreCase(aa50.getAaz309()))
/* 67 */         bs.auditACN5(aa50.getAaz308()); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialcareentry\SpecialCareEntryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
