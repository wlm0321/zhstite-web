/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbagricinsured;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonBathInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBAgricInsuredBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricinsured.JBAgricInsuredDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class JBAgricInsuredVS extends VSSupport {
/*     */   public JBAgricInsuredDTO personinfo(Long aac001) throws AppException {
/*  29 */     JBAgricInsuredBS bs = new JBAgricInsuredBS();
/*  30 */     return bs.getpersoninfo(aac001);
/*     */   }
/*     */   
/*     */   public boolean getAc02Info(Long aac001) throws AppException {
/*  34 */     JBAgricInsuredBS bs = new JBAgricInsuredBS();
/*  35 */     return bs.getAc02Info(aac001);
/*     */   }
/*     */   public Long save(JBAgricInsuredDTO dto) throws AppException {
/*  38 */     JBAgricInsuredBS bs = new JBAgricInsuredBS();
/*  39 */     Long aaz002 = null;
/*     */     try {
/*  41 */       aaz002 = BusinessLogBS.initializeBusLog("A20110", "1");
/*  42 */       dto.setAaz002(aaz002);
/*  43 */     } catch (Exception e) {
/*  44 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  46 */     bs.save(dto);
/*  47 */     System.out.print(aaz002);
/*  48 */     AuditManager.addAudit(aaz002);
/*  49 */     return aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  54 */     HBSession session = HBUtil.getHBSession();
/*  55 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/*  56 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*  57 */     PersonBathInsureEventBS eventbs = new PersonBathInsureEventBS();
/*  58 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  59 */     query.setLong("aaz002", aaz002.longValue());
/*  60 */     List<Aa50> listAa50 = query.list();
/*  61 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  62 */     List<Ac20> list_ac20 = new ArrayList<Ac20>();
/*     */     
/*  64 */     if (listAa50.size() <= 0) {
/*  65 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*  67 */     for (int i = 0; i < listAa50.size(); i++) {
/*  68 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/*  70 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/*  71 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/*  72 */         Ac02DTO ac02 = new Ac02DTO();
/*  73 */         CopyEventBeanExtends.copy(ac21, ac02);
/*  74 */         ac02.setEaz132("1");
/*  75 */         ac02.setEac070("0");
/*  76 */         ac02.setAac008("1");
/*  77 */         ac02.setAae031(ac21.getAae030());
/*  78 */         list_ac02.add(ac02);
/*     */       }
/*  80 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/*  81 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/*  82 */         Ac20DTO ac20 = new Ac20DTO();
/*  83 */         CopyEventBeanExtends.copy(ac22, ac20);
/*  84 */         ac20.setAae031(ac22.getAae030());
/*  85 */         ac20.setEaz132("1");
/*  86 */         ac20.setAac031("1");
/*  87 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */     
/*  91 */     bs.insuredRelationMaintain(list_ac02, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*  92 */     bs.entrustRelationMaintain(list_ac20, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*  93 */     session.flush();
/*     */     
/*  95 */     for (int k = 0; k < listAa50.size(); k++) {
/*  96 */       Aa50 aa50 = listAa50.get(k);
/*  97 */       if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/*  98 */         sxbs.load(aa50.getAaz308());
/*  99 */         sxbs.audit2();
/*     */       } 
/*     */     } 
/* 102 */     session.flush();
/* 103 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbagricinsured\JBAgricInsuredVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
