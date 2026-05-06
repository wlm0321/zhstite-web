/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.terminatereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CutInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.EndInsureEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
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
/*     */ public class EndInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ac02DTO> findPersonInsureInfoEnd(Long aac001) throws AppException {
/*  32 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  33 */     return bs.findInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAlate(Long aac001) throws AppException {
/*  44 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  45 */     return bs.checkAlate(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getJBInfo(Long aac001) throws AppException {
/*  56 */     EndInsureEventBS eventbs = new EndInsureEventBS();
/*  57 */     return eventbs.getJBInfo(aac001);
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
/*     */   public Long endSave(CutInsureDTO savedto) throws AppException {
/*  71 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  72 */     logDto.setAaa121("A20085");
/*  73 */     Long aaz002 = null;
/*     */     try {
/*  75 */       aaz002 = BusinessLogBS.initializeBusLog("A20085", "1");
/*  76 */     } catch (Exception e) {
/*  77 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  79 */     savedto.setAaz002(aaz002);
/*  80 */     EndInsureEventBS bs = new EndInsureEventBS();
/*  81 */     bs.save(savedto);
/*  82 */     AuditManager.addAudit(aaz002);
/*  83 */     return Long.valueOf(OpLogManager.getOpseno());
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
/*  98 */     HBSession session = HBUtil.getHBSession();
/*  99 */     EndInsureEventBS eventbs = new EndInsureEventBS();
/* 100 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 101 */     query.setLong("aaz002", aaz002.longValue());
/* 102 */     List<Aa50> listAa50 = query.list();
/* 103 */     if (listAa50.size() <= 0) {
/* 104 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 106 */     for (int i = 0; i < listAa50.size(); i++) {
/* 107 */       Aa50 aa50 = listAa50.get(i);
/* 108 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 109 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 112 */     eventbs.audit(aaz002);
/* 113 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 114 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\terminatereg\EndInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
