/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.ybzlsl;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OldageTransinApplysBS;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7102DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7103CRDTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableBS;
/*     */ import com.insigma.siis.local.module.xianshangylzy.ybzlsl.ZhuanylLianxihanDTO;
/*     */ import java.util.Iterator;
/*     */ import org.apache.commons.lang.StringUtils;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   public ZY7102DTO queryInfoByAGA001(String aga001) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     ZY7102DTO zydto = new ZY7102DTO();
/*  41 */     SQLQuery query = sess.createSQLQuery("select aga001,aaa027,aac002,aac003,aae030,aae031,aae100,bke420,aae011,aae013,aae005,aaz308,BKE554 from ZY_7102 where aga001=:aga001");
/*  42 */     query.setString("aga001", aga001);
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
/*  57 */       zydto.setAaz308((obj[11] == null) ? null : Long.valueOf(Long.parseLong(obj[11].toString())));
/*  58 */       zydto.setBke554((obj[12] == null) ? "" : obj[12].toString());
/*     */     } 
/*     */     
/*  61 */     if (!StringUtils.isEmpty(zydto.getAaa027())) {
/*  62 */       query = sess.createSQLQuery("select aab303 from JGZHB where aab301=:aab301");
/*  63 */       query.setString("aab301", zydto.getAaa027());
/*  64 */       ite = query.list().iterator();
/*  65 */       while (ite.hasNext()) {
/*  66 */         Object obj = ite.next();
/*  67 */         zydto.setAab303((obj == null) ? "" : obj.toString());
/*     */       } 
/*     */     } 
/*     */     
/*  71 */     if (!StringUtils.isEmpty(zydto.getAac002())) {
/*  72 */       query = sess.createSQLQuery("select aac001 from ac01 where aae135=:aae135 and aac003=:aac003");
/*  73 */       query.setString("aae135", zydto.getAac002());
/*  74 */       query.setString("aac003", zydto.getAac003().trim());
/*  75 */       ite = query.list().iterator();
/*  76 */       while (ite.hasNext()) {
/*  77 */         Object obj = ite.next();
/*  78 */         zydto.setAac001((obj == null) ? "" : obj.toString());
/*     */       } 
/*     */     } 
/*  81 */     return zydto;
/*     */   }
/*     */   
/*     */   public OldageTransinApplyDTO getSIInfo(String aac079) throws AppException {
/*  85 */     OldageTransinApplysBS bsout = new OldageTransinApplysBS();
/*  86 */     OldageTransinApplyDTO retdto = new OldageTransinApplyDTO();
/*  87 */     retdto = bsout.getSIInfo1(aac079);
/*  88 */     return retdto;
/*     */   }
/*     */ 
/*     */   
/*     */   public ZY7102DTO get7102aaz308(Long aaz308) throws AppException {
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     ZY7102DTO zydto = new ZY7102DTO();
/*  95 */     SQLQuery query = sess.createSQLQuery("select aga001,aaa027,aac002,aac003,aae030,aae031,aae100,bke420,aae011,aae013,aae005 from ZY_7102 where aaz308=:aaz308");
/*  96 */     query.setLong("aaz308", aaz308.longValue());
/*  97 */     Iterator<Object[]> ite = query.list().iterator();
/*  98 */     while (ite.hasNext()) {
/*  99 */       Object[] obj = ite.next();
/* 100 */       zydto.setAga001((obj[0] == null) ? "" : obj[0].toString());
/* 101 */       zydto.setAaa027((obj[1] == null) ? "" : obj[1].toString());
/* 102 */       zydto.setAac002((obj[2] == null) ? "" : obj[2].toString());
/* 103 */       zydto.setAac003((obj[3] == null) ? "" : obj[3].toString());
/* 104 */       zydto.setAae030((obj[4] == null) ? "" : obj[4].toString());
/* 105 */       zydto.setAae031((obj[5] == null) ? "" : obj[5].toString());
/* 106 */       zydto.setAae100((obj[6] == null) ? "" : obj[6].toString());
/* 107 */       zydto.setBke420((obj[7] == null) ? "" : obj[7].toString());
/* 108 */       zydto.setAae011((obj[8] == null) ? "" : obj[8].toString());
/* 109 */       zydto.setAae013((obj[9] == null) ? "" : obj[9].toString());
/* 110 */       zydto.setAae005((obj[10] == null) ? "" : obj[10].toString());
/*     */     } 
/*     */     
/* 113 */     return zydto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String save(ZhuanylLianxihanDTO dto) throws AppException {
/* 122 */     Long aaz002 = BusinessLogBS.initializeBusLog("A15929", "1");
/* 123 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 124 */     ZY7103CRDTO zydto = new ZY7103CRDTO();
/* 125 */     zydto.setAac001(dto.getAac001());
/* 126 */     zydto.setAaz308_7102(Long.valueOf(Long.parseLong(dto.getAaz308_7102())));
/* 127 */     zydto.setAaz002(aaz002);
/* 128 */     zydto.setAae005(dto.getAae007());
/* 129 */     zydto.setAac077(dto.getAac077());
/* 130 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "");
/* 131 */     if (dto.getAaz308_7102() != null && !dto.getAaz308_7102().equals("") && !dto.getAaz308_7102().equals("null")) {
/* 132 */       (new TaskTableBS()).SaveZy_7103Zhu(zydto);
/*     */     }
/* 134 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 137 */     String printAaz308 = null;
/*     */     try {
/* 139 */       HBSession sess = HBUtil.getHBSession();
/* 140 */       SQLQuery query = sess.createSQLQuery("select aaz308 from upload_table where aaz002 =:aaz002");
/* 141 */       query.setLong("aaz002", aaz002.longValue());
/* 142 */       Iterator ite = query.list().iterator();
/* 143 */       while (ite.hasNext()) {
/* 144 */         Object obj = ite.next();
/* 145 */         printAaz308 = obj.toString();
/*     */       } 
/* 147 */     } catch (Exception e) {
/* 148 */       throw new AppException("鑾峰彇鎵撳嵃缂栧彿寮傚父", e);
/*     */     } 
/* 150 */     PrintManager.addBillPrint("JX0101002B", "", "aaz308 " + printAaz308, true, 1);
/*     */     
/* 152 */     return printAaz308;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 157 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 244 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 245 */     } catch (Exception e) {
/* 246 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\ybzlsl\ZhuanylLianxihuanVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
