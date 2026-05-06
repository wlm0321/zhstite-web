/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealterverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealterverify.PensionInsuredBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealterverify.PensionInsuredDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class PensionInsuredVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/*  47 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  48 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Value() throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     Query query = sess.createQuery("from Aa02 a where a.eaa022='46'  order by a.eaa021 asc");
/*  60 */     List<Aa02> aa02Lst = query.list();
/*  61 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 sycheckaaz001(Long aaz001) throws AppException {
/*  71 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  72 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getysUnits(Long aaz001, String aae140) throws AppException {
/*  83 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  84 */     return bs.findUnitstwo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkAac001(Long aac001) throws AppException {
/*  94 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  95 */     return bs.checkPension(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PensionInsuredDTO vsdto) throws AppException {
/* 104 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 105 */     logDto.setAaa121("A21008");
/* 106 */     Long aaz002 = null;
/*     */     try {
/* 108 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 109 */     } catch (Exception e) {
/* 110 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 112 */     vsdto.setAaz002(aaz002);
/* 113 */     PensionInsuredBS bs = new PensionInsuredBS();
/* 114 */     bs.save(vsdto);
/* 115 */     AuditManager.addAudit(aaz002);
/* 116 */     return aaz002;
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
/* 131 */     SysCal syscal = new SysCal();
/* 132 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 133 */     HBSession session = HBUtil.getHBSession();
/* 134 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 135 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 136 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 137 */     query.setLong("aaz002", aaz002.longValue());
/* 138 */     List<Aa50> listAa50 = query.list();
/* 139 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 140 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 141 */     if (listAa50.size() <= 0) {
/* 142 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*     */     
/* 145 */     for (int i = 0; i < listAa50.size(); i++) {
/* 146 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 148 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 149 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 150 */         Ac02DTO ac02 = new Ac02DTO();
/* 151 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 152 */         ac02.setEaz132("1");
/*     */         
/* 154 */         ac02.setAac008("1");
/* 155 */         ac02.setAae031(ac21.getAae030());
/* 156 */         list_ac02.add(ac02);
/* 157 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 158 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 159 */         Ac20DTO ac20 = new Ac20DTO();
/* 160 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 161 */         ac20.setEaz132("1");
/* 162 */         ac20.setAac031("1");
/* 163 */         ac20.setAae031(ac22.getAae030());
/* 164 */         list_ac20.add(ac20);
/* 165 */       } else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 166 */         sxbs.load(aa50.getAaz308());
/* 167 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 172 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 173 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 174 */     session.flush();
/*     */ 
/*     */     
/* 177 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 178 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealterverify\PensionInsuredVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
