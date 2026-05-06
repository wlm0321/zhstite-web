/*     */ package WEB.com.insigma.siis.local.module.retireesocializemanage.familyinfo;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.BasicInfoQueryBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.FamilyInfoBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.If02Dto;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.RetireeSocializeManageBS;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.familyinfo.FamilyInfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.familyinfo.If02InfoDto;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FamilyInfoVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean checkSocialize(Long aac001) throws AppException {
/*  35 */     FamilyInfoBS bs = new FamilyInfoBS();
/*  36 */     return bs.checkSocialize(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac01 checkPerson(Long aac001) throws AppException {
/*  43 */     return (new BasicInfoQueryBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<If02Dto> getIf02s_2(Long aac001) throws AppException {
/*  53 */     return (new RetireeSocializeManageBS()).getIf02s_2(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(FamilyInfoDto dto) throws AppException {
/*  60 */     Long aaz002 = null;
/*     */     try {
/*  62 */       aaz002 = BusinessLogBS.initializeBusLog("I30001", "1");
/*  63 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  67 */     List<If02InfoDto> lists = new ArrayList<If02InfoDto>();
/*  68 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data()); int i;
/*  69 */     for (i = 0; i < jList.size(); i++) {
/*  70 */       JSONObject jObj = jList.getJSONObject(i);
/*  71 */       If02InfoDto list = new If02InfoDto();
/*  72 */       boolean check = jObj.getBoolean("check");
/*  73 */       if (check) {
/*  74 */         list.setSign(jObj.getString("sign"));
/*  75 */         list.setAac001(dto.getAac001());
/*  76 */         list.setAae036(HBUtil.getSysdate());
/*  77 */         list.setAac001_2(Long.valueOf(jObj.getLong("aac001_2")));
/*  78 */         list.setAaa156(jObj.getString("aaa156"));
/*  79 */         list.setIfa011(jObj.getString("ifa011"));
/*  80 */         list.setIfa012(jObj.getString("ifa012"));
/*  81 */         list.setIfa003(jObj.getString("ifa003"));
/*  82 */         list.setAae005(jObj.getString("aae005"));
/*  83 */         list.setAae007(jObj.getString("aae007"));
/*  84 */         list.setIfa013(jObj.getString("ifa013"));
/*  85 */         lists.add(list);
/*     */       } 
/*     */     } 
/*  88 */     jList = null;
/*  89 */     jList = JSONArray.fromObject(dto.getGrid2Data());
/*  90 */     for (i = 0; i < jList.size(); i++) {
/*  91 */       JSONObject jObj = jList.getJSONObject(i);
/*  92 */       If02InfoDto list = new If02InfoDto();
/*  93 */       boolean check = jObj.getBoolean("check");
/*  94 */       if (check) {
/*  95 */         list.setSign(jObj.getString("sign"));
/*  96 */         list.setAac001(dto.getAac001());
/*  97 */         list.setAae036(HBUtil.getSysdate());
/*  98 */         list.setAac001_2(Long.valueOf(jObj.getLong("aac001_2")));
/*  99 */         list.setAaa156(jObj.getString("aaa156"));
/* 100 */         list.setIfa011(jObj.getString("ifa011"));
/* 101 */         list.setIfa012(jObj.getString("ifa012"));
/* 102 */         list.setIfa003(jObj.getString("ifa003"));
/* 103 */         list.setAae005(jObj.getString("aae005"));
/* 104 */         list.setAae007(jObj.getString("aae007"));
/* 105 */         list.setIfa013(jObj.getString("ifa013"));
/* 106 */         lists.add(list);
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     dto.setLists(lists);
/* 111 */     dto.setAaz002(aaz002);
/* 112 */     (new FamilyInfoBS()).saveIf02(dto);
/* 113 */     AuditManager.addAudit(aaz002);
/* 114 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 123 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\familyinfo\FamilyInfoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
