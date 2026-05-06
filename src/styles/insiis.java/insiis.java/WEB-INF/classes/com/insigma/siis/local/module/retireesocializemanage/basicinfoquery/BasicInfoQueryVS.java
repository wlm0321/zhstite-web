/*     */ package WEB.com.insigma.siis.local.module.retireesocializemanage.basicinfoquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.BasicInfoQueryBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.If02Dto;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.bs.RetireeSocializeManageBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If02;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.basicinfoquery.BasicInfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.basicinfoquery.BasicinfoQueryDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.basicinfoquery.If02InfoDto;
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
/*     */ public class BasicInfoQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BasicInfoDto getIc10(Long aac001) throws AppException {
/*  36 */     return (new BasicInfoQueryBS()).getIc10(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public If01 getIf01(Long aac001) throws AppException {
/*  45 */     return (new RetireeSocializeManageBS()).getIf01(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<If02> getIf02s(Long aac001) throws AppException {
/*  53 */     return (new RetireeSocializeManageBS()).getIf02s(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<If02Dto> getIf02s_2(Long aac001) throws AppException {
/*  63 */     return (new RetireeSocializeManageBS()).getIf02s_2(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac01 checkPerson(Long aac001) throws AppException {
/*  70 */     return (new BasicInfoQueryBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BasicinfoQueryDto dto) throws AppException {
/*  77 */     Long aaz002 = null;
/*     */     try {
/*  79 */       aaz002 = BusinessLogBS.initializeBusLog("I30001", "1");
/*  80 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  84 */     List<If02InfoDto> lists = new ArrayList<If02InfoDto>();
/*  85 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data()); int i;
/*  86 */     for (i = 0; i < jList.size(); i++) {
/*  87 */       JSONObject jObj = jList.getJSONObject(i);
/*  88 */       If02InfoDto list = new If02InfoDto();
/*  89 */       boolean check = jObj.getBoolean("check");
/*  90 */       if (check) {
/*  91 */         list.setSign(jObj.getString("sign"));
/*  92 */         list.setAac001(dto.getAac001());
/*  93 */         list.setAae036(HBUtil.getSysdate());
/*  94 */         list.setAac001_2(Long.valueOf(jObj.getLong("aac001_2")));
/*  95 */         list.setAaa156(jObj.getString("aaa156"));
/*  96 */         list.setIfa011(jObj.getString("ifa011"));
/*  97 */         list.setIfa012(jObj.getString("ifa012"));
/*  98 */         list.setIfa003(jObj.getString("ifa003"));
/*  99 */         list.setAae005(jObj.getString("aae005"));
/* 100 */         list.setAae007(jObj.getString("aae007"));
/* 101 */         list.setIfa013(jObj.getString("ifa013"));
/* 102 */         lists.add(list);
/*     */       } 
/*     */     } 
/* 105 */     jList = null;
/* 106 */     jList = JSONArray.fromObject(dto.getGrid2Data());
/* 107 */     for (i = 0; i < jList.size(); i++) {
/* 108 */       JSONObject jObj = jList.getJSONObject(i);
/* 109 */       If02InfoDto list = new If02InfoDto();
/* 110 */       boolean check = jObj.getBoolean("check");
/* 111 */       if (check) {
/* 112 */         list.setSign(jObj.getString("sign"));
/* 113 */         list.setAac001(dto.getAac001());
/* 114 */         list.setAae036(HBUtil.getSysdate());
/* 115 */         list.setAac001_2(Long.valueOf(jObj.getLong("aac001_2")));
/* 116 */         list.setAaa156(jObj.getString("aaa156"));
/* 117 */         list.setIfa011(jObj.getString("ifa011"));
/* 118 */         list.setIfa012(jObj.getString("ifa012"));
/* 119 */         list.setIfa003(jObj.getString("ifa003"));
/* 120 */         list.setAae005(jObj.getString("aae005"));
/* 121 */         list.setAae007(jObj.getString("aae007"));
/* 122 */         list.setIfa013(jObj.getString("ifa013"));
/* 123 */         lists.add(list);
/*     */       } 
/*     */     } 
/*     */     
/* 127 */     dto.setLists(lists);
/* 128 */     dto.setAaz002(aaz002);
/* 129 */     (new BasicInfoQueryBS()).saveIf02(dto);
/* 130 */     AuditManager.addAudit(aaz002);
/* 131 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 140 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\basicinfoquery\BasicInfoQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
