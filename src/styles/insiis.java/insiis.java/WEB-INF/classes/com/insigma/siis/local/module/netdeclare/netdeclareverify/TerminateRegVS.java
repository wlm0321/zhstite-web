/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BackEventDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackEventBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class TerminateRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(ArchiveregDTO archiveregDto) throws AppException {
/*  51 */     OrgInfoPublicBS publicBs = new OrgInfoPublicBS();
/*     */ 
/*     */ 
/*     */     
/*  55 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  56 */     logDto.setAaa121("A40004");
/*  57 */     Long aaz002 = null;
/*     */     try {
/*  59 */       aaz002 = BusinessLogBS.initializeBusLog("A40004", "1");
/*  60 */     } catch (Exception e) {
/*  61 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */ 
/*     */     
/*  65 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/*  66 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/*  67 */     String aab033 = null;
/*  68 */     for (int i = 0; i < jList.size(); i++) {
/*  69 */       JSONObject jObj = jList.getJSONObject(i);
/*  70 */       boolean checked = jObj.getBoolean("check");
/*  71 */       if (checked) {
/*  72 */         InsureDTO insureDto = new InsureDTO();
/*  73 */         insureDto.setAae140(jObj.getString("aae140"));
/*  74 */         insureDto.setAaz289(Long.valueOf(jObj.getString("aaz289")));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  81 */         alterBs.setInsureDto(insureDto);
/*  82 */         alterBs.setArchiveregDto(archiveregDto);
/*  83 */         alterBs.setFlag("A20007");
/*  84 */         alterBs.save();
/*  85 */         if (archiveregDto.isCheck()) {
/*  86 */           FundBackEventBS bs = new FundBackEventBS();
/*  87 */           FundBackBS backBs = new FundBackBS();
/*  88 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/*  89 */           eventDto.setAaz002(aaz002);
/*  90 */           eventDto.setAaz309("AC13");
/*  91 */           Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*     */           
/*  93 */           List<BackEventDetailsDTO> backeventdetailsDTOList = new ArrayList<BackEventDetailsDTO>();
/*  94 */           SysCal syscal = new SysCal();
/*  95 */           Long endDate = syscal.getOpym();
/*  96 */           Long aaz001 = null;
/*  97 */           if (archiveregDto.getAaz001() != null && !archiveregDto.getAaz001().equalsIgnoreCase("") && !archiveregDto.getAaz001().equalsIgnoreCase("undefined")) {
/*  98 */             aaz001 = Long.valueOf(archiveregDto.getAaz001());
/*     */           } else {
/* 100 */             aaz001 = Long.valueOf(insureDto.getAaz001().longValue());
/*     */           } 
/*     */         } 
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
/* 128 */     audit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 142 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 177 */       HBSession sess = HBUtil.getHBSession();
/* 178 */       Query query = sess.createQuery("from Ac05 a where a.aaz308 =(select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC05' and rownum=1)");
/* 179 */       query.setLong("aaz002", aaz002.longValue());
/* 180 */       Ac05 ac05 = (Ac05)query.uniqueResult();
/* 181 */       NetDeclareBS bs = new NetDeclareBS();
/*     */       
/* 183 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 184 */     } catch (Exception e) {
/* 185 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\TerminateRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
