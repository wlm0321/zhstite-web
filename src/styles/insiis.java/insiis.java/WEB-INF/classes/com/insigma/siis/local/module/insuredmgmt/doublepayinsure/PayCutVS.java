/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.doublepayinsure;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayCutBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayCutDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class PayCutVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInsureInfo(Long aac001) throws AppException {
/*  51 */     PayCutBS bs = new PayCutBS();
/*  52 */     return bs.getUnitsInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkCut(Long aac001, Long aaz001) throws AppException {
/*  57 */     PayCutBS bs = new PayCutBS();
/*  58 */     boolean flag = bs.checkybinsure(aac001, aaz001);
/*  59 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac25> findInfo(Long aac001, Long aaz001) throws AppException {
/*  70 */     PayCutBS bs = new PayCutBS();
/*     */     
/*  72 */     List<Ac25> list = bs.findInsureInfo(aac001, aaz001);
/*  73 */     if (list != null && !list.isEmpty()) {
/*  74 */       return list;
/*     */     }
/*  76 */     throw new AppException("璇ヤ汉鍛樻病鏈夎鍑忓皯鐨勯櫓绉?);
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
/*     */   public Long cutSave(PayCutDTO savedto) throws AppException {
/* 102 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 103 */     logDto.setAaa121("A20007");
/* 104 */     Long aaz002 = null;
/*     */     try {
/* 106 */       aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/* 107 */     } catch (Exception e) {
/* 108 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 110 */     savedto.setAaz002(aaz002);
/* 111 */     PayCutBS bs = new PayCutBS();
/* 112 */     bs.save(savedto);
/* 113 */     AuditManager.addAudit(aaz002);
/* 114 */     return aaz002;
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
/* 126 */     HBSession session = HBUtil.getHBSession();
/* 127 */     PayCutBS eventbs = new PayCutBS();
/* 128 */     Query query = session
/* 129 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 130 */     query.setLong("aaz002", aaz002.longValue());
/* 131 */     List<Aa50> listAa50 = query.list();
/* 132 */     if (listAa50.size() <= 0) {
/* 133 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 135 */     for (int i = 0; i < listAa50.size(); i++) {
/* 136 */       Aa50 aa50 = listAa50.get(i);
/* 137 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 138 */         eventbs.load(aa50.getAaz308());
/*     */       }
/* 140 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 141 */         eventbs.load2(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 144 */     eventbs.audit(aaz002);
/* 145 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\doublepayinsure\PayCutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
