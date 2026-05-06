/*     */ package WEB.com.insigma.siis.local.module.fundcollection.orgfunadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgFunAdjustDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class OrgFunAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OrgInsureInfoDTO> getAb02Info(Long aaz001) throws AppException {
/*  38 */     OrgInsureAlterBS bs = new OrgInsureAlterBS();
/*  39 */     return bs.getOrgPayInsureInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OrgFunAdjustDTO orgdto) throws AppException {
/*  46 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  49 */     JSONArray jList = JSONArray.fromObject(orgdto.getAb02Data());
/*  50 */     for (int i = 0; i < jList.size(); i++) {
/*  51 */       JSONObject jObj = jList.getJSONObject(i);
/*  52 */       boolean checked = jObj.getBoolean("check");
/*  53 */       if (checked) {
/*  54 */         OrgFunAdjustDTO dto = new OrgFunAdjustDTO();
/*  55 */         dto.setAab033(jObj.getString("aab033"));
/*  56 */         dto.setAae140(jObj.getString("aae140"));
/*  57 */         dto.setAaz001(orgdto.getAaz001());
/*  58 */         dto.setAab120(Double.valueOf(jObj.getDouble("aab120")));
/*  59 */         dto.setEab024(Double.valueOf(jObj.getDouble("eab024")));
/*  60 */         dto.setAae020(Double.valueOf(jObj.getDouble("aae020")));
/*  61 */         dto.setAae022(Double.valueOf(jObj.getDouble("aae022")));
/*     */         
/*  63 */         Ab10 ab10 = new Ab10();
/*  64 */         ab10.setEaz035(Long.valueOf(HBUtil.getSequence("SQ_EAZ035")));
/*  65 */         ab10.setEaz058(Long.valueOf(HBUtil.getSequence("SQ_EAZ058")));
/*  66 */         ab10.setAaz001(orgdto.getAaz001());
/*  67 */         ab10.setAae140(dto.getAae140());
/*  68 */         ab10.setAab033(dto.getAab033());
/*  69 */         ab10.setAac001(Long.valueOf(0L));
/*  70 */         Query ab01query = session.createQuery("from Ab01 a where a.aaz001=" + orgdto.getAaz001());
/*  71 */         List<Ab01> ab01list = ab01query.list();
/*  72 */         ab10.setAab019(((Ab01)ab01list.get(0)).getAab019());
/*  73 */         ab10.setAab020(((Ab01)ab01list.get(0)).getAab020());
/*  74 */         ab10.setAae002((new SysCal()).getOpym());
/*  75 */         ab10.setAab120(dto.getAab120());
/*  76 */         ab10.setAab121(dto.getEab024());
/*  77 */         ab10.setAae020(dto.getAae020());
/*  78 */         ab10.setAae021(Double.valueOf(0.0D));
/*  79 */         ab10.setAae022(dto.getAae022());
/*  80 */         ab10.setAae023(Double.valueOf(0.0D));
/*  81 */         ab10.setAae024(Double.valueOf(0.0D));
/*  82 */         ab10.setAae025(Double.valueOf(0.0D));
/*  83 */         ab10.setAae026(Double.valueOf(0.0D));
/*  84 */         ab10.setAae027(Double.valueOf(0.0D));
/*  85 */         ab10.setAae028(Double.valueOf(0.0D));
/*  86 */         ab10.setAae029(Double.valueOf(0.0D));
/*  87 */         ab10.setAae079(Long.valueOf(0L));
/*  88 */         if (dto.getAab120().doubleValue() < 0.0D || dto.getEab024().doubleValue() < 0.0D || dto.getAae020().doubleValue() < 0.0D || dto.getAae022().doubleValue() < 0.0D) {
/*  89 */           ab10.setAaa121("A30001");
/*     */         } else {
/*  91 */           ab10.setAaa121("A30003");
/*     */         } 
/*  93 */         ab10.setAaz308(Long.valueOf(0L));
/*  94 */         ab10.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  95 */         ab10.setAae036((new SysCal()).getSysdate());
/*     */         
/*  97 */         ab10.setEad001(Long.valueOf(0L));
/*  98 */         ab10.setEaa035("1");
/*  99 */         ab10.setAaa027("330728");
/* 100 */         ab10.setAae017("0");
/* 101 */         ab10.setAae078("0");
/* 102 */         ab10.setAab119(Long.valueOf(1L));
/* 103 */         session.save(ab10);
/*     */       } 
/*     */     } 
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
/* 119 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 142 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 143 */     } catch (Exception e) {
/* 144 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\orgfunadjust\OrgFunAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
