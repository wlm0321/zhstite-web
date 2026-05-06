/*     */ package WEB.com.insigma.siis.local.module.netdeclare.appinsureterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.AppinsureterminateBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminat2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminatDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetinsureterminatBS;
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
/*     */ public class AppInsureTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getPerInsuerTerminatInfo(String aac001, String aaz001, String cae005, String aac003, String aae135, String eac001) throws AppException {
/*  46 */     AppinsureterminateBS bs = new AppinsureterminateBS();
/*  47 */     return bs.getPerInsuerTerminatInfo(aac001, aaz001, cae005, aac003, aae135, eac001);
/*     */   }
/*     */   
/*     */   public List getRegInfo(String aaz001, String aae135) throws AppException {
/*  51 */     AppinsureterminateBS bs = new AppinsureterminateBS();
/*  52 */     return bs.getRegInfo(aaz001, aae135);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  56 */     AppinsureterminateBS bs = new AppinsureterminateBS();
/*  57 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getError(String data) throws AppException {
/*  61 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  62 */     JSONArray list = JSONArray.fromObject(data);
/*  63 */     SysCal syscal = new SysCal();
/*  64 */     UnitsPublicBS payBs = new UnitsPublicBS();
/*  65 */     List<NetInsureTerminat2DTO> rtList = new ArrayList<NetInsureTerminat2DTO>();
/*  66 */     boolean bool = false;
/*  67 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  68 */     String aac001_1 = "00";
/*  69 */     if (list != null && !list.isEmpty())
/*  70 */       for (int i = 0; i < list.size(); i++) {
/*  71 */         JSONObject jObj = list.getJSONObject(i);
/*  72 */         String aac001 = null;
/*  73 */         String aaz001 = null;
/*  74 */         String aae135 = null;
/*  75 */         NetInsureTerminat2DTO dto = new NetInsureTerminat2DTO();
/*  76 */         dto.setCheck(jObj.getBoolean("check"));
/*  77 */         dto.setCae001(jObj.getString("cae001"));
/*  78 */         dto.setCae0005(jObj.getString("cae0005"));
/*  79 */         dto.setEac001(jObj.getString("eac001"));
/*  80 */         dto.setAac001(jObj.getString("aac001"));
/*  81 */         dto.setAab001(jObj.getString("aab001"));
/*  82 */         dto.setAab004(jObj.getString("aab004"));
/*  83 */         dto.setAaz001(jObj.getString("aaz001"));
/*  84 */         dto.setAac003(jObj.getString("aac003"));
/*  85 */         dto.setAae135(jObj.getString("aae135"));
/*  86 */         dto.setAae035(jObj.getString("aae035"));
/*  87 */         dto.setAae160(jObj.getString("aae160"));
/*  88 */         bool = jObj.getBoolean("check");
/*  89 */         if (bool)
/*  90 */         { if (aac001_1.equals(dto.getAac001()))
/*  91 */           { dto.setError("浜哄憳閲嶅!");
/*  92 */             dto.setCae009("浜哄憳閲嶅!");
/*  93 */             dto.setCheck(false);
/*  94 */             dto.setFlag("1");
/*  95 */             rtList.add(dto); }
/*     */           else
/*     */           
/*  98 */           { aac001 = dto.getAac001();
/*  99 */             aaz001 = dto.getAaz001();
/* 100 */             aae135 = dto.getAae135();
/* 101 */             aac001_1 = dto.getAac001();
/* 102 */             String aae135_new = idCardManageBS.checkIdCard(aae135);
/* 103 */             if (aae135_new.equalsIgnoreCase("Error"))
/* 104 */             { dto.setError("韬唤璇佹湁璇?);
/* 105 */               dto.setCae009("韬唤璇佹湁璇?);
/* 106 */               dto.setCheck(false);
/* 107 */               dto.setFlag("1");
/* 108 */               rtList.add(dto); }
/*     */             else
/*     */             
/* 111 */             { String msg = bs.getError(aac001, aaz001, aae135_new);
/* 112 */               if (msg == "0") {
/* 113 */                 dto.setError("鏈崟浣嶆棤姝や汉");
/* 114 */                 dto.setCae009("鏈崟浣嶆棤姝や汉");
/* 115 */                 dto.setCheck(false);
/* 116 */                 dto.setFlag("1");
/* 117 */               } else if (msg == "1") {
/* 118 */                 dto.setError("宸茬粓姝?);
/* 119 */                 dto.setCae009("宸茬粓姝?);
/* 120 */                 dto.setCheck(false);
/* 121 */                 dto.setFlag("1");
/* 122 */               } else if (msg == "2") {
/* 123 */                 dto.setError("宸蹭腑鏂?);
/* 124 */                 dto.setCae009("宸蹭腑鏂?);
/* 125 */                 dto.setCheck(false);
/* 126 */                 dto.setFlag("1");
/* 127 */               } else if (msg == "3") {
/* 128 */                 dto.setError("姝や汉闇€绐楀彛鍔炵悊");
/* 129 */                 dto.setCae009("姝や汉闇€绐楀彛鍔炵悊");
/* 130 */                 dto.setCheck(false);
/* 131 */                 dto.setFlag("1");
/*     */               } else {
/* 133 */                 dto.setError("鍙互瀹℃牳锛?);
/* 134 */                 dto.setFlag("0");
/* 135 */                 dto.setCae009("");
/*     */               } 
/* 137 */               boolean flag = payBs.checkAac001(Long.valueOf(aac001), Long.valueOf(aaz001), syscal.getOpym());
/* 138 */               if (!flag) {
/* 139 */                 dto.setError("鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒");
/* 140 */                 dto.setCheck(true);
/* 141 */                 dto.setFlag("0");
/*     */                 
/* 143 */                 dto.setCae009("鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒");
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 150 */               rtList.add(dto); }  }  } else { dto.setError(""); dto.setFlag(""); dto.setCae009(""); rtList.add(dto); }
/*     */       
/*     */       }  
/* 153 */     return rtList;
/*     */   }
/*     */   
/*     */   public void save(NetInsureTerminatDTO dto) throws AppException {
/* 157 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 158 */     logDto.setAaa121("A40004");
/* 159 */     Long aaz002 = null;
/*     */     try {
/* 161 */       aaz002 = BusinessLogBS.initializeBusLog("A40004", "1");
/* 162 */     } catch (Exception e) {
/* 163 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 165 */     dto.setAaz002(aaz002);
/* 166 */     AppinsureterminateBS bs = new AppinsureterminateBS();
/* 167 */     bs.save(dto);
/* 168 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 180 */     HBSession session = HBUtil.getHBSession();
/* 181 */     NetinsureterminatBS eventbs = new NetinsureterminatBS();
/* 182 */     Query query = session
/* 183 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 184 */     query.setLong("aaz002", aaz002.longValue());
/* 185 */     List<Aa50> listAa50 = query.list();
/* 186 */     if (listAa50.size() <= 0) {
/* 187 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 189 */     for (int i = 0; i < listAa50.size(); i++) {
/* 190 */       Aa50 aa50 = listAa50.get(i);
/* 191 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 192 */         eventbs.load(aa50.getAaz308());
/*     */       }
/* 194 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 195 */         eventbs.load1(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 198 */     eventbs.audit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetInsureTerminatDTO dto) throws AppException {
/* 207 */     AppinsureterminateBS bs = new AppinsureterminateBS();
/* 208 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\appinsureterminate\AppInsureTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
