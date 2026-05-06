/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.medtransoutapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7104DTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableBS;
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsydylzcsq.MedTransoutApplyDTO;
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsydylzcsq.MedTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.module.xianshangylzy.medtransoutapply.Aaz308Dto;
/*     */ import com.insigma.siis.local.module.xianshangylzy.medtransoutapply.MedTransoutDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class MedTransoutApply_xsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void checkPersonIsMedicalTransferOrNot(Long aac001) throws AppException {
/*  50 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "kc05", "A20024").booleanValue()) {
/*  51 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濆紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  53 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/*  54 */     if (accountBs.checkPersonIsMedicalTransferOrNot(aac001, "4", "3", "out").booleanValue()) {
/*  55 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濆紓鍦拌浆鍑虹敵璇凤紒");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransoutDTO checkPersonMedicalInsureState(Long aac001, String aga001) throws AppException {
/*  66 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*     */     
/*  68 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getPersonnelInsuranceInfo(aac001, "4", "3", "20");
/*  69 */     if (lst.size() > 0) {
/*  70 */       MedTransoutDTO medTransoutDTO = new MedTransoutDTO();
/*  71 */       medTransoutDTO.setAac001("zz");
/*  72 */       medTransoutDTO.setAga001(aga001);
/*  73 */       return medTransoutDTO;
/*     */     } 
/*  75 */     MedTransoutDTO dto = new MedTransoutDTO();
/*  76 */     dto.setAac001(null);
/*  77 */     dto.setAga001(aga001);
/*  78 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ZY7104DTO getzy7104(Long aaz308) throws AppException {
/*  84 */     ZY7104DTO dto = new ZY7104DTO();
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     ZY7104DTO dto7104 = new ZY7104DTO();
/*  87 */     SQLQuery query = sess.createSQLQuery("select aaz159,aaz308,aga001,aab301,aab299,aac002,aac003,aac004,bkc120,aae005,aac009,aae140,aac010,aae006,aae007,bac200,aae009,aae008,aae010,eab218,bae214,bae007,aae011,aae036,DECODE((SELECT AAB303 FROM jgzhb WHERE AAB301=a.AAB301 and rownum=1),'',a.AAB301,(SELECT AAB303 FROM jgzhb WHERE AAB301=a.AAB301 and rownum=1)) aab301_mc,BKE554 from ZY_7104 a where aaz308=:aaz308");
/*  88 */     query.setLong("aaz308", aaz308.longValue());
/*  89 */     Iterator<Object[]> ite = query.list().iterator();
/*  90 */     while (ite.hasNext()) {
/*  91 */       Object[] obj = ite.next();
/*  92 */       dto7104.setAaz159(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  93 */       dto7104.setAaz308(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  94 */       dto7104.setAga001((obj[2] == null) ? "" : obj[2].toString());
/*  95 */       dto7104.setAab301((obj[3] == null) ? "" : obj[3].toString());
/*  96 */       dto7104.setAab299((obj[4] == null) ? "" : obj[4].toString());
/*  97 */       dto7104.setAac002((obj[5] == null) ? "" : obj[5].toString());
/*  98 */       dto7104.setAac003((obj[6] == null) ? "" : obj[6].toString());
/*  99 */       dto7104.setAac004((obj[7] == null) ? "" : obj[7].toString());
/* 100 */       dto7104.setBkc120((obj[8] == null) ? "" : obj[8].toString());
/* 101 */       dto7104.setAae005((obj[9] == null) ? "" : obj[9].toString());
/* 102 */       dto7104.setAac009((obj[10] == null) ? "" : obj[10].toString());
/* 103 */       dto7104.setAae140((obj[11] == null) ? "" : obj[11].toString());
/* 104 */       dto7104.setAac010((obj[12] == null) ? "" : obj[12].toString());
/* 105 */       dto7104.setAae006((obj[13] == null) ? "" : obj[13].toString());
/* 106 */       dto7104.setAae007((obj[14] == null) ? "" : obj[14].toString());
/* 107 */       dto7104.setBac200((obj[15] == null) ? "" : obj[15].toString());
/* 108 */       dto7104.setAae009((obj[16] == null) ? "" : obj[16].toString());
/* 109 */       dto7104.setAae008((obj[17] == null) ? "" : obj[17].toString());
/* 110 */       dto7104.setAae010((obj[18] == null) ? "" : obj[18].toString());
/* 111 */       dto7104.setEab218((obj[19] == null) ? "" : obj[19].toString());
/* 112 */       dto7104.setBae214((obj[20] == null) ? "" : obj[20].toString());
/* 113 */       dto7104.setBae007((obj[21] == null) ? "" : obj[21].toString());
/* 114 */       dto7104.setAae011((obj[22] == null) ? "" : obj[22].toString());
/* 115 */       dto7104.setAae036((obj[23] == null) ? "" : obj[23].toString());
/* 116 */       dto7104.setAab301_mc((obj[24] == null) ? "" : obj[24].toString());
/* 117 */       dto7104.setBke554((obj[25] == null) ? "" : obj[25].toString());
/*     */     } 
/* 119 */     return dto7104;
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
/*     */   public MedCollectApplyDTO computeMedAccount(Long aac001) throws Exception, AppException {
/* 132 */     HashMap hp = MedicalAccountBS.computeMedAccount(aac001, "20");
/* 133 */     Double principal_d = (Double)hp.get("principal_d");
/* 134 */     Double principal_l = (Double)hp.get("principal_l");
/* 135 */     Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/* 136 */     Double interest = (Double)hp.get("interest");
/* 137 */     Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/* 138 */     MedCollectApplyDTO medDto = new MedCollectApplyDTO();
/* 139 */     medDto.setAae019(principal);
/* 140 */     medDto.setAae239(interest);
/* 141 */     medDto.setMoney(money);
/* 142 */     return medDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(MedTransoutApplyDTO medTransoutApplyDTO) throws Exception {
/* 151 */     Long aaz002 = null;
/*     */     try {
/* 153 */       aaz002 = BusinessLogBS.initializeBusLog("A20224", "1");
/* 154 */     } catch (Exception e) {
/* 155 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 157 */     MedTransoutApplyEventBS medTransoutApplyEventBS = new MedTransoutApplyEventBS();
/* 158 */     medTransoutApplyDTO.setAaz002(aaz002);
/* 159 */     medTransoutApplyEventBS.setMedTransoutApplyDTO(medTransoutApplyDTO);
/* 160 */     medTransoutApplyEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 194 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     if (medTransoutApplyDTO.getAaz308_7104() != null && !medTransoutApplyDTO.getAaz308_7104().equals("") && !medTransoutApplyDTO.getAaz308_7104().equals("null")) {
/* 200 */       (new TaskTableBS()).SaveZy_7105Zhu(Long.valueOf(Long.parseLong(medTransoutApplyDTO.getAaz308_7104())), medTransoutApplyDTO.getAac001().toString(), aaz002);
/*     */     }
/* 202 */     String aaz7105308 = get7015_308(aaz002);
/* 203 */     PrintManager.addBillPrint("JX0101002A", "", "aaz308 " + aaz7105308, true, 1);
/* 204 */     PrintManager.addBillPrint("JX1107220B", "", "aaz308 " + aaz7105308, true, 2);
/*     */     
/* 206 */     return aaz002;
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
/* 218 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 247 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 248 */     } catch (Exception e) {
/* 249 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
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
/*     */   public MedTransoutApplyDTO getTransinformation(String aac078) throws AppException {
/* 270 */     MedTransoutApplyEventBS bsout = new MedTransoutApplyEventBS();
/* 271 */     MedTransoutApplyDTO retdto = new MedTransoutApplyDTO();
/* 272 */     retdto = bsout.getTransinformation(aac078);
/*     */     
/* 274 */     return retdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransoutApplyDTO getSIInfo(String aac079) throws AppException {
/* 283 */     MedTransoutApplyEventBS bsout = new MedTransoutApplyEventBS();
/* 284 */     MedTransoutApplyDTO retdto = new MedTransoutApplyDTO();
/* 285 */     retdto = bsout.getSIInfo(aac079);
/*     */     
/* 287 */     return retdto;
/*     */   }
/*     */   
/*     */   public String get7015_308(Long aaz002) throws AppException {
/* 291 */     HBSession sess = HBUtil.getHBSession();
/* 292 */     String sql = "SELECT aaz308 FROM upload_table WHERE aaz002= '" + aaz002 + "'";
/* 293 */     CommonQueryBS query = new CommonQueryBS();
/* 294 */     query.setConnection(sess.connection());
/* 295 */     query.setQuerySQL(sql);
/* 296 */     Vector<?> vector = query.query();
/* 297 */     Iterator<?> iterator = vector.iterator();
/* 298 */     List<Aaz308Dto> list = new ArrayList<Aaz308Dto>();
/* 299 */     if (iterator.hasNext()) {
/* 300 */       while (iterator.hasNext()) {
/* 301 */         HashMap tmp = (HashMap)iterator.next();
/* 302 */         Aaz308Dto dto = new Aaz308Dto();
/* 303 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 304 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 307 */       throw new AppException("鏈彇鍒癮az308");
/*     */     } 
/* 309 */     if (list.size() > 0) {
/* 310 */       return ((Aaz308Dto)list.get(0)).getAaz308();
/*     */     }
/* 312 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\medtransoutapply\MedTransoutApply_xsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
