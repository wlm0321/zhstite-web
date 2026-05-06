/*     */ package WEB.com.insigma.siis.local.module.civilmedical.civilthreenoorholder;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmedical.civilthreenoorholder.CivilThreeNoOrHolderBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholder.CivilThreeNoOrHolderDTO;
/*     */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholder.Hkm1DTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class CivilThreeNoOrHolderVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Hkm1DTO> checkInsureInfo(String hkm1Data, String aae030) throws AppException {
/*  22 */     CivilThreeNoOrHolderBS bs = new CivilThreeNoOrHolderBS();
/*  23 */     return bs.checkInsureInfo(hkm1Data, aae030);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Hkm1DTO> save(CivilThreeNoOrHolderDTO dto) throws AppException {
/*     */     Long aaz002;
/*     */     try {
/* 169 */       aaz002 = BusinessLogBS.initializeBusLog("H50001", "1");
/* 170 */     } catch (Exception e) {
/* 171 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 173 */     CivilThreeNoOrHolderBS bs = new CivilThreeNoOrHolderBS();
/* 174 */     dto.setAaz002(aaz002);
/* 175 */     List<Hkm1DTO> batchList = new ArrayList<Hkm1DTO>();
/* 176 */     batchList = bs.save(dto);
/* 177 */     AuditManager.addAudit(aaz002);
/* 178 */     return batchList;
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
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 193 */     HBSession session = HBUtil.getHBSession();
/* 194 */     CivilThreeNoOrHolderBS bs = new CivilThreeNoOrHolderBS();
/* 195 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 196 */     query.setLong("aaz002", aaz002.longValue());
/* 197 */     List<Aa50> listAa50 = query.list();
/* 198 */     if (listAa50.size() <= 0) {
/* 199 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 201 */     for (int i = 0; i < listAa50.size(); i++) {
/* 202 */       Aa50 aa50 = listAa50.get(i);
/* 203 */       if ("HKM1T".equalsIgnoreCase(aa50.getAaz309()))
/* 204 */         bs.auditHKM1T(aa50.getAaz308()); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmedical\civilthreenoorholder\CivilThreeNoOrHolderVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
