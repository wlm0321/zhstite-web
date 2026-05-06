/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.zhuanylianxihan;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OldageTransinApplysBS;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7102DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7103CRDTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableBS;
/*     */ import com.insigma.siis.local.module.accoutmgmt.zhuanylianxihan.ZhuanylLianxihanDTO;
/*     */ import java.util.Iterator;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ZhuanylLianxihuanVS
/*     */   extends VSSupport
/*     */ {
/*     */   public OldageTransinApplyDTO getSIInfo(String aac079) throws AppException {
/*  31 */     OldageTransinApplysBS bsout = new OldageTransinApplysBS();
/*  32 */     OldageTransinApplyDTO retdto = new OldageTransinApplyDTO();
/*  33 */     retdto = bsout.getSIInfo1(aac079);
/*  34 */     return retdto;
/*     */   }
/*     */ 
/*     */   
/*     */   public ZY7102DTO get7102aaz308(Long aaz308) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     ZY7102DTO zydto = new ZY7102DTO();
/*  41 */     SQLQuery query = sess.createSQLQuery("select aga001,aaa027,aac002,aac003,aae030,aae031,aae100,bke420,aae011,aae013,aae005 from ZY_7102 where aaz308=:aaz308");
/*  42 */     query.setLong("aaz308", aaz308.longValue());
/*  43 */     Iterator<Object[]> ite = query.list().iterator();
/*  44 */     while (ite.hasNext()) {
/*  45 */       Object[] obj = ite.next();
/*  46 */       zydto.setAga001((obj[0] == null) ? "" : obj[0].toString());
/*  47 */       zydto.setAaa027((obj[1] == null) ? "" : obj[1].toString());
/*  48 */       zydto.setAac002((obj[2] == null) ? "" : obj[2].toString());
/*  49 */       zydto.setAac003((obj[3] == null) ? "" : obj[3].toString());
/*  50 */       zydto.setAae030((obj[4] == null) ? "" : obj[4].toString());
/*  51 */       zydto.setAae031((obj[5] == null) ? "" : obj[5].toString());
/*  52 */       zydto.setAae100((obj[6] == null) ? "" : obj[6].toString());
/*  53 */       zydto.setBke420((obj[7] == null) ? "" : obj[7].toString());
/*  54 */       zydto.setAae011((obj[8] == null) ? "" : obj[8].toString());
/*  55 */       zydto.setAae013((obj[9] == null) ? "" : obj[9].toString());
/*  56 */       zydto.setAae005((obj[10] == null) ? "" : obj[10].toString());
/*     */     } 
/*     */     
/*  59 */     return zydto;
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
/*     */   public void save(ZhuanylLianxihanDTO dto) throws AppException {
/* 156 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14929", "1");
/* 157 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 158 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "");
/* 159 */     if (dto.getAaz308_7102() != null && !dto.getAaz308_7102().equals("") && !dto.getAaz308_7102().equals("null")) {
/* 160 */       ZY7103CRDTO zydto = new ZY7103CRDTO();
/* 161 */       zydto.setAac001(dto.getAac001());
/* 162 */       zydto.setAaz308_7102(Long.valueOf(Long.parseLong(dto.getAaz308_7102())));
/* 163 */       zydto.setAaz002(aaz002);
/* 164 */       zydto.setAae005(dto.getAae007());
/* 165 */       zydto.setAac077(dto.getAac077());
/* 166 */       (new TaskTableBS()).SaveZy_7103Zhu(zydto);
/*     */     } 
/* 168 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 173 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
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
/*     */     try {
/* 260 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 261 */     } catch (Exception e) {
/* 262 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\zhuanylianxihan\ZhuanylLianxihuanVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
