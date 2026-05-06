/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.fpcdatacheck;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonReadEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVSDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class PersonReadVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Ab01 checkaaz001(Long aaz001) throws AppException {
/*  39 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  40 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/*  50 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  51 */     return bs.getPeopleInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> findEac066(String aac012) throws AppException {
/*  62 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  63 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/*  64 */     return insureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getUnits(Long aaz001, String eac066, Long aae035) throws AppException {
/*  75 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  76 */     List<UnitsInsureDTO> list = new ArrayList<UnitsInsureDTO>();
/*  77 */     SysCal syscal = new SysCal();
/*  78 */     aae035 = syscal.getOpym();
/*  79 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/*  80 */     for (int i = 0; i < unitList.size(); i++) {
/*  81 */       if (!((UnitsInsureDTO)unitList.get(i)).getAae140().equals("13") && !((UnitsInsureDTO)unitList.get(i)).getAab033().equals("0")) {
/*  82 */         list.add(unitList.get(i));
/*     */       }
/*     */     } 
/*  85 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(AddRegVSDTO vsdto) throws AppException {
/*  94 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  95 */     logDto.setAaa121("A90107");
/*  96 */     Long aaz002 = null;
/*     */     try {
/*  98 */       aaz002 = BusinessLogBS.initializeBusLog("A90107", "1");
/*  99 */     } catch (Exception e) {
/* 100 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 102 */     vsdto.setAaz002(aaz002);
/* 103 */     PersonReadEventBS bs = new PersonReadEventBS();
/* 104 */     bs.save(vsdto);
/* 105 */     AuditManager.addAudit(aaz002);
/* 106 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 123 */     HBSession session = HBUtil.getHBSession();
/* 124 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 125 */     query.setLong("aaz002", aaz002.longValue());
/* 126 */     List<Aa50> listAa50 = query.list();
/* 127 */     if (listAa50.size() <= 0) {
/* 128 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 130 */     for (int i = 0; i < listAa50.size(); i++) {
/* 131 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 133 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 134 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 135 */         Ac02 ac02 = new Ac02();
/* 136 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 137 */         ac02.setEaz132("1");
/* 138 */         ac02.setAac008("1");
/* 139 */         session.save(ac02);
/* 140 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 141 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 142 */         Ac20 ac20 = new Ac20();
/* 143 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 144 */         ac20.setEaz132("1");
/* 145 */         ac20.setAac031("3");
/* 146 */         session.save(ac20);
/*     */       } 
/*     */     } 
/* 149 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\fpcdatacheck\PersonReadVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
