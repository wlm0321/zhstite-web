/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netinsureterminat;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminat2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminatDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetinsureterminatBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class NetInsureTerminatVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getAaz001(String aab001) {
/*  44 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*     */     
/*  46 */     return bs.getAaz001(aab001);
/*     */   }
/*     */   
/*     */   public List getPerInsuerTerminatInfo(String aac001, String aaz001, String cae005) throws AppException {
/*  50 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  51 */     return bs.getPerInsuerTerminatInfo(aac001, aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getRegInfo(String aaz001, String aae135) throws AppException {
/*  55 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  56 */     return bs.getRegInfo(aaz001, aae135);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  60 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  61 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   public List getOrganizationInfo2(String aaz001, String cae005, String aab301) throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     StringBuffer buff = new StringBuffer(
/*  66 */         "SELECT distinct a.aab001 aaz001,d.aab001,e.aab004,d.eab009,e.aab301 from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */ 
/*     */     
/*  70 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  71 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  73 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  74 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  76 */     if (aab301 != null && !"".equalsIgnoreCase(aab301)) {
/*  77 */       buff.append(" and e.aab301='" + aab301 + "'");
/*     */     }
/*  79 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  80 */     List list = sQLQuery.list();
/*  81 */     return list;
/*     */   }
/*     */   public List getError(String data) throws AppException {
/*  84 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  85 */     JSONArray list = JSONArray.fromObject(data);
/*  86 */     SysCal syscal = new SysCal();
/*  87 */     UnitsPublicBS payBs = new UnitsPublicBS();
/*  88 */     List<NetInsureTerminat2DTO> rtList = new ArrayList<NetInsureTerminat2DTO>();
/*  89 */     boolean bool = false;
/*  90 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  91 */     String aac001_1 = "00";
/*  92 */     if (list != null && !list.isEmpty())
/*  93 */       for (int i = 0; i < list.size(); i++) {
/*  94 */         JSONObject jObj = list.getJSONObject(i);
/*  95 */         String aac001 = null;
/*  96 */         String aaz001 = null;
/*  97 */         String aae135 = null;
/*  98 */         NetInsureTerminat2DTO dto = new NetInsureTerminat2DTO();
/*  99 */         dto.setCheck(jObj.getBoolean("check"));
/* 100 */         dto.setCae001(jObj.getString("cae001"));
/* 101 */         dto.setCae0005(jObj.getString("cae0005"));
/* 102 */         dto.setEac001(jObj.getString("eac001"));
/* 103 */         dto.setAac001(jObj.getString("aac001"));
/* 104 */         dto.setAab001(jObj.getString("aab001"));
/* 105 */         dto.setAab004(jObj.getString("aab004"));
/* 106 */         dto.setAaz001(jObj.getString("aaz001"));
/* 107 */         dto.setAac003(jObj.getString("aac003"));
/* 108 */         dto.setAae135(jObj.getString("aae135"));
/* 109 */         dto.setAae035(jObj.getString("aae035"));
/* 110 */         dto.setAae160(jObj.getString("aae160"));
/* 111 */         dto.setAae160s(jObj.getString("aae160s"));
/* 112 */         bool = jObj.getBoolean("check");
/* 113 */         if (bool)
/* 114 */         { if (aac001_1.equals(dto.getAac001()))
/* 115 */           { dto.setError("浜哄憳閲嶅!");
/* 116 */             dto.setCae009("浜哄憳閲嶅!");
/* 117 */             dto.setCheck(false);
/* 118 */             dto.setFlag("1");
/* 119 */             rtList.add(dto); }
/*     */           else
/*     */           
/* 122 */           { aac001 = dto.getAac001();
/* 123 */             aaz001 = dto.getAaz001();
/* 124 */             aae135 = dto.getAae135();
/* 125 */             aac001_1 = dto.getAac001();
/* 126 */             String aae135_new = idCardManageBS.checkIdCard(aae135);
/* 127 */             if (aae135_new.equalsIgnoreCase("Error"))
/* 128 */             { dto.setError("韬唤璇佹湁璇?);
/* 129 */               dto.setCae009("韬唤璇佹湁璇?);
/* 130 */               dto.setCheck(false);
/* 131 */               dto.setFlag("1");
/* 132 */               rtList.add(dto);
/*     */ 
/*     */               
/*     */                }
/*     */             
/*     */             else
/*     */             
/*     */             { 
/*     */ 
/*     */               
/* 142 */               String msg = bs.getError(aac001, aaz001, aae135_new);
/* 143 */               if (msg == "0") {
/* 144 */                 dto.setError("鏈崟浣嶆棤姝や汉");
/* 145 */                 dto.setCae009("鏈崟浣嶆棤姝や汉");
/* 146 */                 dto.setCheck(false);
/* 147 */                 dto.setFlag("1");
/* 148 */               } else if (msg == "1") {
/* 149 */                 dto.setError("宸茬粓姝?);
/* 150 */                 dto.setCae009("宸茬粓姝?);
/* 151 */                 dto.setCheck(false);
/* 152 */                 dto.setFlag("1");
/* 153 */               } else if (msg == "2") {
/* 154 */                 dto.setError("宸蹭腑鏂?);
/* 155 */                 dto.setCae009("宸蹭腑鏂?);
/* 156 */                 dto.setCheck(false);
/* 157 */                 dto.setFlag("1");
/* 158 */               } else if (msg == "3") {
/* 159 */                 dto.setError("姝や汉闇€绐楀彛鍔炵悊");
/* 160 */                 dto.setCae009("姝や汉闇€绐楀彛鍔炵悊");
/* 161 */                 dto.setCheck(false);
/* 162 */                 dto.setFlag("1");
/*     */               }
/* 164 */               else if (msg == "9") {
/* 165 */                 dto.setError("鍙互瀹℃牳锛佷絾璇ヤ汉鍛樹负閫€浼戜汉鍛?);
/* 166 */                 dto.setFlag("0");
/* 167 */                 dto.setCae009("");
/*     */               } else {
/* 169 */                 dto.setError("鍙互瀹℃牳锛?);
/* 170 */                 dto.setFlag("0");
/* 171 */                 dto.setCae009("");
/*     */               } 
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
/* 188 */               rtList.add(dto); }  }  } else { dto.setError(""); dto.setFlag(""); dto.setCae009(""); rtList.add(dto); }
/*     */       
/*     */       }  
/* 191 */     return rtList;
/*     */   }
/*     */   
/*     */   public void save(NetInsureTerminatDTO dto) throws AppException {
/* 195 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 196 */     logDto.setAaa121("A40004");
/* 197 */     Long aaz002 = null;
/*     */     try {
/* 199 */       aaz002 = BusinessLogBS.initializeBusLog("A40004", "1");
/* 200 */     } catch (Exception e) {
/* 201 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 203 */     dto.setAaz002(aaz002);
/* 204 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/* 205 */     bs.save(dto);
/* 206 */     AuditManager.addAudit(aaz002);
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
/* 218 */     HBSession session = HBUtil.getHBSession();
/* 219 */     NetinsureterminatBS eventbs = new NetinsureterminatBS();
/* 220 */     Query query = session
/* 221 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 222 */     query.setLong("aaz002", aaz002.longValue());
/* 223 */     List<Aa50> listAa50 = query.list();
/* 224 */     if (listAa50.size() <= 0) {
/* 225 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 227 */     for (int i = 0; i < listAa50.size(); i++) {
/* 228 */       Aa50 aa50 = listAa50.get(i);
/* 229 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 230 */         eventbs.load(aa50.getAaz308());
/*     */       }
/* 232 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 233 */         eventbs.load1(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 236 */     eventbs.audit(aaz002);
/* 237 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     
/* 239 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetInsureTerminatDTO dto) throws AppException {
/* 245 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/* 246 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netinsureterminat\NetInsureTerminatVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
