/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.insurealter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsureAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureChangeEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsureAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SaveOrgInsDTO findOrgInfo(Long aaz001) throws AppException {
/*  54 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  55 */     return bs.getInfoByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> getAb02Info(Long aaz001, String choose) throws AppException {
/*  64 */     OrgInsureAlterBS bs = new OrgInsureAlterBS();
/*  65 */     List<InsureDTO> dtolist = bs.getOrgInsureInfo(aaz001, choose);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkinsureterminate(Long aaz001, Long aaz289) throws AppException {
/*  89 */     return (new OrgInsureAlterBS()).checkinsureterminate(aaz001, aaz289);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkOrgFund(Long aaz001) throws AppException {
/*  97 */     (new OrgInfoPublicBS()).getOrgFundType(aaz001);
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
/*     */   public Long save(OrgInsureInfoDTO dto) throws Exception {
/*     */     Long aaz002;
/*     */     try {
/* 113 */       aaz002 = BusinessLogBS.initializeBusLog("A10006", "1");
/*     */     }
/* 115 */     catch (Exception e) {
/* 116 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 118 */     OrgInsureChangeEventBS bs = new OrgInsureChangeEventBS();
/* 119 */     dto.setAaz002(aaz002);
/* 120 */     bs.save(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     AuditManager.addAudit(aaz002);
/* 152 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 162 */     Long aaz001 = null;
/* 163 */     HBSession session = HBUtil.getHBSession();
/* 164 */     Query query_aa50 = session.createQuery("from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 165 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 166 */     List<Aa50> listAa50 = query_aa50.list();
/* 167 */     List<Ab02> list_ab02 = new ArrayList<Ab02>();
/* 168 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 169 */     OrgInsureChangeEventBS bs = new OrgInsureChangeEventBS();
/* 170 */     List<Ab02> list_del = new ArrayList<Ab02>();
/* 171 */     for (int i = 0; i < listAa50.size(); i++) {
/* 172 */       Aa50 aa50 = listAa50.get(i);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 177 */       if ("AB32".equalsIgnoreCase(aa50.getAaz309())) {
/* 178 */         InsureAlterDTO dto = bs.terminateInsure(aa50.getAaz308());
/*     */ 
/*     */         
/* 181 */         dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 182 */         dto.setAae036(HBUtil.getSysdate());
/* 183 */         aaz001 = dto.getAaz001();
/* 184 */         list_ab02.add(dto);
/* 185 */         list_del.add(dto);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 190 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 191 */         Ac20DTO dto = bs.changeStaffInsured(aa50.getAaz308());
/* 192 */         dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 193 */         dto.setAae036(HBUtil.getSysdate());
/* 194 */         aaz001 = dto.getAaz001();
/* 195 */         list_ac20.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 201 */       else if ("AB31".equalsIgnoreCase(aa50.getAaz309())) {
/* 202 */         Ab31 ab31 = (Ab31)session.get(Ab31.class, aa50.getAaz308());
/* 203 */         InsureAlterDTO ab02 = new InsureAlterDTO();
/* 204 */         CopyEventBeanExtends.copy(ab31, ab02);
/* 205 */         ab02.setAae030(ab02.getAab050());
/* 206 */         ab02.setAab051("1");
/* 207 */         ab02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 208 */         ab02.setAae036(HBUtil.getSysdate());
/* 209 */         ab02.setAaz040(Long.valueOf(HBUtil.getSequence("SQ_AAZ040")));
/* 210 */         aaz001 = ab02.getAaz001();
/* 211 */         list_ab02.add(ab02);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 290 */     bs.clearmedaccount(list_ac20);
/* 291 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_ac20, "", (InsuranceRelationInterFace)new InsuranceRelation());
/* 292 */     (new ArchivesPublicBS()).unitInsuredRelationMaintain(list_ab02, ((Ab02)list_ab02.get(0)).getAae030().longValue());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 332 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 333 */     } catch (Exception e) {
/* 334 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/* 336 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\insurealter\InsureAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
