/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medicalretirestop;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.EndInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kcit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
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
/*     */ public class MedicalRetireStopVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SearchDTO canChange(SearchDTO dto) throws AppException {
/*  44 */     PersonnelInsuranceDTO personnelInsuranceDTO = (new PersonnelInsuranceBS()).getPersonnelInsuranceOne((new Long(dto.getAac001())).longValue(), "20");
/*  45 */     if (!personnelInsuranceDTO.getAac008().equals("1")) {
/*  46 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲尰鐤椾繚闄╋紒");
/*     */     }
/*  48 */     HBSession session = HBUtil.getHBSession();
/*  49 */     Query query = session
/*  50 */       .createQuery("select count(*) from Ac02 a where a.aac001=" + dto.getAac001() + " and a.aae140 like '1%' and a.aac008='1'  ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  62 */     return dto;
/*     */   }
/*     */   
/*     */   public Long save(SearchDTO dto) throws AppException {
/*  66 */     HBSession session = HBUtil.getHBSession();
/*  67 */     Long aaz002 = null;
/*  68 */     SysCal syscal = new SysCal();
/*  69 */     aaz002 = BusinessLogBS.initializeBusLog("K10054", "2");
/*  70 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KCIT");
/*  71 */     Kcit kcit = new Kcit();
/*  72 */     kcit.setAac001(new Long(dto.getAac001()));
/*  73 */     kcit.setAae002(syscal.getPjym());
/*  74 */     kcit.setAaz308(aaz308);
/*  75 */     kcit.setAae013(dto.getAae013());
/*  76 */     kcit.setAaz002(aaz002);
/*  77 */     kcit.setEac059("09");
/*  78 */     kcit.setEac060("鍖讳繚閫€浼戞浜?);
/*  79 */     session.save(kcit);
/*  80 */     AuditManager.addAudit(aaz002);
/*     */     
/*  82 */     return Long.valueOf(OpLogManager.getOpseno());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  88 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */     
/* 102 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */   public void getMedStop(Long aaz308) throws AppException {
/* 105 */     String hql_ac02 = null;
/* 106 */     HBSession session = HBUtil.getHBSession();
/* 107 */     String s = "from Kcit where aaz308 = " + aaz308 + " ";
/* 108 */     List<Kcit> kcitlist = session.createQuery(s).list();
/* 109 */     if (kcitlist.isEmpty()) {
/* 110 */       throw new AppException("寮傚父鏁版嵁锛?);
/*     */     }
/* 112 */     hql_ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140 like '2%' and a.aac008<>'4'  ";
/*     */     
/* 114 */     Query query_ac02 = session.createQuery(hql_ac02);
/*     */     
/* 116 */     Kcit kcit = kcitlist.get(0);
/* 117 */     query_ac02.setLong("aac001", kcit.getAac001().longValue());
/* 118 */     List<Ac02> list_ac02 = query_ac02.list();
/* 119 */     if (!list_ac02.isEmpty()) {
/* 120 */       setInsureStateIsTerminate1(kcit.getAac001(), kcit.getAaz308(), "2");
/*     */       
/*     */       try {
/* 123 */         MedicalCommonBS.getChangeQualification(String.valueOf(kcit.getAac001()), "4", "0", "0", "0", "0", HBUtil.getSysdate(), SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 124 */       } catch (Exception e) {
/* 125 */         if (e instanceof AppException) {
/* 126 */           throw (AppException)e;
/*     */         }
/* 128 */         throw new AppException("鍖讳繚寰呴亣缁堟澶辫触!", e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 135 */     (new EndInsureEventBS()).Personmedaccounthandle(new Long(session.createSQLQuery(" select aaz002 from Aa50   where aaz308 = " + aaz308 + " ").uniqueResult().toString()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setInsureStateIsTerminate1(Long aac001, Long aaz308, String aae140) throws AppException {
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     String hql_ac02 = "from Ac02 a where a.aac001=" + aac001 + " and aae140  like '2%'  ";
/* 144 */     Query query_ac02 = sess.createQuery(hql_ac02);
/*     */     
/* 146 */     List<Ac02> list_ac02 = query_ac02.list();
/*     */     
/* 148 */     if (list_ac02.isEmpty()) {
/* 149 */       throw new AppException("璇ヤ汉鍛樻棤姝ゅ弬淇濋櫓绉嶏紒");
/*     */     }
/*     */     
/* 152 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 153 */     for (Ac02 ac02 : list_ac02) {
/* 154 */       Ac02DTO ac02_new = new Ac02DTO();
/* 155 */       CopyEventBeanExtends.copy(ac02, ac02_new);
/* 156 */       ac02_new.setAac008("4");
/* 157 */       ac02_new.setAaz308(aaz308);
/* 158 */       ac02_new.setEaz132("2");
/* 159 */       ac02_new.setAae031((new SysCal()).getOpym());
/* 160 */       ac02_new.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 161 */       ac02_new.setAae036((new SysCal()).getSysdate());
/* 162 */       list.add(ac02_new);
/*     */     } 
/* 164 */     (new ArchivesPublicBS()).insuredRelationMaintain(list, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */ 
/*     */     
/* 167 */     String hql = "from Ac20 a where a.aac001=" + aac001 + " and aae140  like '2%'  and aac031='1' ";
/* 168 */     Query query = sess.createQuery(hql);
/*     */     
/* 170 */     List<Ac20> list_ac20 = query.list();
/* 171 */     if (!list_ac20.isEmpty()) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 176 */       List<Ac20DTO> list_dto = new ArrayList<Ac20DTO>();
/* 177 */       for (Ac20 ac20 : list_ac20) {
/* 178 */         Ac20DTO ac20DTO = new Ac20DTO();
/* 179 */         CopyEventBeanExtends.copy(ac20, ac20DTO);
/* 180 */         ac20DTO.setAac031("3");
/* 181 */         ac20DTO.setAaz308(aaz308);
/* 182 */         ac20DTO.setEaz132("2");
/* 183 */         ac20DTO.setAae031((new SysCal()).getOpym());
/* 184 */         ac20DTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 185 */         ac20DTO.setAae036((new SysCal()).getSysdate());
/* 186 */         list_dto.add(ac20DTO);
/*     */       } 
/* 188 */       (new ArchivesPublicBS()).entrustRelationMaintain(list_dto, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/*     */     
/* 191 */     String hql_ac25 = "from Ac25 a where a.aac001=" + aac001 + " and aae140  like '2%' and aac031='1'  ";
/* 192 */     Query query_ac25 = sess.createQuery(hql_ac25);
/* 193 */     SysCal syscal = new SysCal();
/* 194 */     List<Ac25> list_ac25 = query_ac25.list();
/* 195 */     for (Ac25 ac25 : list_ac25) {
/* 196 */       Ea31 ea31 = new Ea31();
/* 197 */       CopyEventBeanExtends.copy(ac25, ea31);
/* 198 */       ea31.setAae031(syscal.getPjym());
/* 199 */       ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 200 */       sess.save(ea31);
/*     */       
/* 202 */       ac25.setAac031("3");
/* 203 */       ac25.setAaz308(aaz308);
/* 204 */       ac25.setEaz132("2");
/* 205 */       ac25.setAae030((new SysCal()).getOpym());
/* 206 */       ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 207 */       ac25.setAae036((new SysCal()).getSysdate());
/* 208 */       sess.update(ac25);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medicalretirestop\MedicalRetireStopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
