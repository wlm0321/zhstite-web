/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.terminatereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsureAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureChangeEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgOffBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTerminateRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ public class TerminateRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void checkOrgInsType(Long aaz001) throws AppException {
/*  40 */     (new OrgInfoPublicBS()).getOrgInsType(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkOrgFund(Long aaz001) throws AppException {
/*  48 */     return (new OrgInfoPublicBS()).getOrgFundType(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkOrgPersonType(Long aaz001) throws AppException {
/*  56 */     (new OrgInfoPublicBS()).getOrgPersonType(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SaveOrgInsDTO findOrgInfo(Long aaz001) throws AppException {
/*  65 */     if (!AuditingBS.checkOrgAuditingIsDoneOrNot(aaz001, "ab43", "A10019").booleanValue()) {
/*  66 */       throw new AppException("璇ュ崟浣嶅凡缁忓仛杩囧崟浣嶆敞閿€鐧昏锛屼絾鏈鏍革紝璇峰幓瀹℃牳绐楀彛锛?);
/*     */     }
/*  68 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  69 */     if (bs.getInfoByAaz001(aaz001).getEab026().equalsIgnoreCase("1"))
/*  70 */       throw new AppException("璇ュ崟浣嶅凡娉ㄩ攢鐧昏锛岃纭鍗曚綅"); 
/*  71 */     return bs.getInfoByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ab02> getAb02Info(Long aaz001) throws AppException {
/*  78 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  79 */     return bs.getOrgInsureInfo(aaz001, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OrgTerminateRegDTO dto) throws AppException {
/*  85 */     Long aaz002 = null;
/*     */     try {
/*  87 */       aaz002 = BusinessLogBS.initializeBusLog("A10019", "1");
/*     */     }
/*  89 */     catch (Exception e) {
/*  90 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  92 */     dto.setAaz002(aaz002);
/*  93 */     OrgOffBS bs = new OrgOffBS();
/*  94 */     bs.save(dto);
/*  95 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 156 */     HBSession session = HBUtil.getHBSession();
/* 157 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 158 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 159 */     List<Aa50> listAa50 = query_aa50.list();
/* 160 */     List<Ab02> list_ab02 = new ArrayList<Ab02>();
/* 161 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 162 */     OrgOffBS oobs = new OrgOffBS();
/* 163 */     OrgInsureChangeEventBS bs = new OrgInsureChangeEventBS();
/* 164 */     List<Ab02> list_del = new ArrayList<Ab02>();
/* 165 */     for (int i = 0; i < listAa50.size(); i++) {
/*     */       
/* 167 */       Aa50 aa50 = listAa50.get(i);
/* 168 */       if ("AE43".equalsIgnoreCase(aa50.getAaz309()))
/*     */       {
/* 170 */         oobs.audit(aa50.getAaz308());
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 176 */       if ("AB32".equalsIgnoreCase(aa50.getAaz309())) {
/* 177 */         InsureAlterDTO dto = bs.terminateInsure(aa50.getAaz308());
/*     */ 
/*     */         
/* 180 */         dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 181 */         dto.setAae036(HBUtil.getSysdate());
/* 182 */         list_ab02.add(dto);
/* 183 */         list_del.add(dto);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 188 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 189 */         Ac20DTO dto = bs.changeStaffInsured(aa50.getAaz308());
/* 190 */         dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 191 */         dto.setAae036(HBUtil.getSysdate());
/* 192 */         list_ac20.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_ac20, "", (InsuranceRelationInterFace)new InsuranceRelation());
/* 200 */     (new ArchivesPublicBS()).unitInsuredRelationMaintain(list_ab02, ((Ab02)list_ab02.get(0)).getAae030().longValue());
/*     */     
/*     */     try {
/* 203 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 204 */     } catch (Exception e) {
/* 205 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/* 207 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\terminatereg\TerminateRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
