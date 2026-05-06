/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonCollectionRelationEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuRegEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.EventInsureSaveBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.IEventInsureSave;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareBS;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsureRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long save(ArchiveregDTO archiveregDto) throws AppException {
/*  54 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  55 */     logDto.setAaa121("A40003");
/*  56 */     Long aaz002 = null;
/*  57 */     String aae140 = null;
/*  58 */     String eac066 = null;
/*     */     
/*     */     try {
/*  61 */       aaz002 = BusinessLogBS.initializeBusLog("A40003", "1");
/*  62 */     } catch (Exception e) {
/*  63 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  66 */     archiveregDto.setAaz002(aaz002);
/*  67 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  68 */     Long aaz001 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     if (aaz001 != null) {
/*  75 */       archiveregDto.setAaz001(aaz001.toString());
/*     */     }
/*  77 */     PersonInsuRegEventBS insuBs = new PersonInsuRegEventBS();
/*  78 */     PersonCollectionRelationEventBS relationBs = new PersonCollectionRelationEventBS();
/*  79 */     PersonPublicBS personBs = new PersonPublicBS();
/*  80 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/*     */ 
/*     */     
/*  83 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/*  84 */     List<InsureDTO> insureList = EventInsureSaveBS.eventPersonnelInsureSave(jList, archiveregDto, true, true, (IEventInsureSave)new Object(this, personBs, personInsureBs, insuBs, relationBs));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     for (int j = 0; j < insureList.size(); j++) {
/* 115 */       InsureDTO insureDto = insureList.get(j);
/* 116 */       aae140 = insureDto.getAae140();
/*     */       
/* 118 */       if (aae140 != null && aae140.equalsIgnoreCase("20")) {
/* 119 */         String aaa179 = archiveregDto.getAaa179();
/* 120 */         String akc021 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 126 */         archiveregDto.setAkc021(akc021);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*     */     
/* 132 */     insuBs.setArchiveregDto(archiveregDto);
/* 133 */     insuBs.setEventFlag("0");
/* 134 */     insuBs.save();
/* 135 */     audit(aaz002);
/* 136 */     return aaz002;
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
/* 151 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 187 */     HBSession sess = HBUtil.getHBSession();
/* 188 */     Query query = sess.createQuery("from Ac21 a where a.aaz308 =(select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC21' and rownum=1)");
/* 189 */     query.setLong("aaz002", aaz002.longValue());
/* 190 */     Ac21 ac21 = (Ac21)query.uniqueResult();
/* 191 */     NetDeclareBS bs = new NetDeclareBS();
/* 192 */     bs.operationAudit(aaz002, ac21.getAac001().toString(), null);
/* 193 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\InsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
