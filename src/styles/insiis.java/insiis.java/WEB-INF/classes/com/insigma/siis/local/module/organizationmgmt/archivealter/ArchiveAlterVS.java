/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.archivealter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoUpdataBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrganizationInfoCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae51;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class ArchiveAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public FindOrgInfoRtnDTO findOrgInfo(String aab001) throws AppException {
/*  42 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  43 */     if (!AuditingBS.checkOrgAuditingIsDoneOrNot(orgBs.getOrgId(aab001), "ae18", "A10005").booleanValue()) {
/*  44 */       throw new AppException("璇ュ崟浣嶅凡缁忓仛杩囧崟浣嶅熀鏈俊鎭慨鏀癸紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  46 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  47 */     return bs.getOrginfo(aab001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOneDayBefore(String aab036) throws AppException {
/*  56 */     Long time = Long.valueOf(Long.valueOf(aab036).longValue() + 40000L);
/*  57 */     return DateUtil.dateToString(DateUtil.addDays(time.toString(), "yyyyMMdd", -1), "yyyyMMdd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ae52> getOrgAccInfo(Long aaz001) throws AppException {
/*  66 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  67 */     return bs.getOrgAccInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 getOrgInfo(String aab001) throws AppException {
/*  77 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  78 */     return bs.getOrgInfo(aab001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkTaxid(String aab030) throws AppException {
/*  87 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  88 */     return bs.checkTaxid(aab030);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  97 */     IdCardManageBS bs = new IdCardManageBS();
/*  98 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAaa149ByAab022(String aab022) throws AppException {
/* 107 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 108 */     return bs.getAaa149ByAab022(aab022);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkAab030IsPaternityOrNot(Long aaz001, String aab030) throws AppException {
/* 118 */     OrganizationInfoCheckBS bs = new OrganizationInfoCheckBS();
/* 119 */     return bs.checkAab030IsPaternityOrNot(aaz001, aab030);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab030ByAab001(String aab001) throws AppException {
/* 129 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 130 */     String aab030 = bs.getOrgInfo(aab001).getAab030();
/* 131 */     return aab030;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkAab001IsExistOrNot(String aab001) throws AppException {
/* 140 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 141 */     String s = bs.checkAab001(aab001);
/* 142 */     if (s != null) {
/* 143 */       return s;
/*     */     }
/* 145 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateInfo(FindOrgInfoRtnDTO dto) throws AppException {
/* 153 */     Long aaz002 = null;
/*     */     try {
/* 155 */       aaz002 = BusinessLogBS.initializeBusLog("A10005", "1");
/* 156 */     } catch (Exception e) {
/* 157 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 159 */     dto.setAaz002(aaz002);
/* 160 */     String aae005 = dto.getAae005();
/* 161 */     String aae005_ = dto.getAae005_();
/* 162 */     String eac153_ = dto.getEac153_();
/* 163 */     String eac153 = dto.getEac153();
/*     */     
/* 165 */     String aab003_ = dto.getAab003_();
/* 166 */     String aab003 = dto.getAab003();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     if (!"".equalsIgnoreCase(aae005_) && !"".equalsIgnoreCase(aae005) && aae005_ != null && aae005 != null) {
/* 172 */       dto.setAae005(String.valueOf(aae005_) + "-" + aae005);
/*     */     }
/* 174 */     else if (aae005 != null || !"".equalsIgnoreCase(aae005)) {
/* 175 */       dto.setAae005(aae005);
/* 176 */     }  if (!"".equalsIgnoreCase(eac153_) && !"".equalsIgnoreCase(eac153) && eac153_ != null && eac153 != null) {
/* 177 */       dto.setEac153(String.valueOf(eac153_) + "-" + eac153);
/*     */     }
/* 179 */     else if (eac153 != null || !"".equalsIgnoreCase(eac153)) {
/* 180 */       dto.setEac153(eac153);
/*     */     } 
/* 182 */     if (!"".equalsIgnoreCase(aab003_) && !"".equalsIgnoreCase(aab003) && aab003_ != null && aab003 != null) {
/* 183 */       dto.setAab003(String.valueOf(aab003_) + aab003);
/*     */     }
/* 185 */     else if (aab003 != null || !"".equalsIgnoreCase(aab003)) {
/* 186 */       dto.setAab003(aab003);
/* 187 */     }  OrgInfoUpdataBS bs = new OrgInfoUpdataBS();
/* 188 */     bs.save(dto);
/* 189 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 199 */     HBSession session = HBUtil.getHBSession();
/* 200 */     OrgInfoUpdataBS bs = new OrgInfoUpdataBS();
/* 201 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 202 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 203 */     List<Aa50> listAa50 = query_aa50.list();
/* 204 */     List<Ae51> list_ae51 = new ArrayList<Ae51>();
/* 205 */     for (int i = 0; i < listAa50.size(); i++) {
/* 206 */       Aa50 aa50 = listAa50.get(i);
/* 207 */       if ("AE18".equalsIgnoreCase(aa50.getAaz309())) {
/* 208 */         bs.audit(aa50.getAaz308());
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 213 */       else if ("AE51".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/*     */         try {
/* 216 */           Ae51 ae51 = (Ae51)session.get(Ae51.class, aa50.getAaz308());
/* 217 */           list_ae51.add(ae51);
/* 218 */         } catch (Exception e) {
/* 219 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */         } 
/*     */       } 
/*     */     } 
/* 223 */     bs.UpdateBankInfo(list_ae51);
/*     */ 
/*     */     
/*     */     try {
/* 227 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 228 */     } catch (Exception e) {
/* 229 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/* 231 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\archivealter\ArchiveAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
