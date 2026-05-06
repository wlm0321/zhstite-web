/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.UmemploymentInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UmemploymentInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Ab01 sycheckaaz001(Long aaz001) throws AppException {
/*  34 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  35 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getysUnits(Long aaz001) throws AppException {
/*  46 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  47 */     return bs.findUnits(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long Umploysave(UmemploymentInsureDTO vsdto) throws AppException {
/*  55 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  56 */     logDto.setAaa121("A20002");
/*  57 */     Long aaz002 = null;
/*     */     try {
/*  59 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/*  60 */     } catch (Exception e) {
/*  61 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  63 */     vsdto.setAaz002(aaz002);
/*  64 */     UmemploymentInsureEventBS bs = new UmemploymentInsureEventBS();
/*  65 */     bs.save(vsdto);
/*  66 */     AuditManager.addAudit(aaz002);
/*  67 */     return aaz002;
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
/*  82 */     HBSession session = HBUtil.getHBSession();
/*  83 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*  84 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  85 */     query.setLong("aaz002", aaz002.longValue());
/*  86 */     List<Aa50> listAa50 = query.list();
/*  87 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  88 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  89 */     if (listAa50.size() <= 0) {
/*  90 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*  92 */     for (int i = 0; i < listAa50.size(); i++) {
/*  93 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/*  95 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/*  96 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/*  97 */         Ac02DTO ac02 = new Ac02DTO();
/*  98 */         CopyEventBeanExtends.copy(ac21, ac02);
/*  99 */         ac02.setEaz132("1");
/* 100 */         ac02.setEac070("0");
/* 101 */         ac02.setAac008("1");
/* 102 */         ac02.setAae031(ac21.getAae030());
/* 103 */         list_ac02.add(ac02);
/* 104 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 105 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 106 */         Ac20DTO ac20 = new Ac20DTO();
/* 107 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 108 */         ac20.setEaz132("1");
/* 109 */         ac20.setAac031("3");
/* 110 */         ac20.setAae031(ac22.getAae030());
/* 111 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/* 114 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 115 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\UmemploymentInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
