/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netinsureterminat2;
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
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetinsureterminatTwoBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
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
/*     */   public List getPerInsuerTerminatInfo(String aac001, String aaz001, String cae005) throws AppException {
/*  47 */     NetinsureterminatTwoBS bs = new NetinsureterminatTwoBS();
/*  48 */     return bs.getPerInsuerTerminatInfo(aac001, aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getRegInfo(String aaz001, String aae135) throws AppException {
/*  52 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  53 */     return bs.getRegInfo(aaz001, aae135);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  57 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  58 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getError(List<Object[]> list) throws AppException {
/*  62 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/*  63 */     SysCal syscal = new SysCal();
/*  64 */     UnitsPublicBS payBs = new UnitsPublicBS();
/*  65 */     List<NetInsureTerminat2DTO> rtList = new ArrayList<NetInsureTerminat2DTO>();
/*  66 */     boolean bool = false;
/*  67 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  68 */     String aac001_1 = "00";
/*  69 */     if (list != null && !list.isEmpty()) {
/*  70 */       int count = 0;
/*  71 */       for (int i = 0; i < list.size(); i++) {
/*     */         
/*  73 */         Object[] obj = list.get(i);
/*  74 */         String aac001 = null;
/*  75 */         String aaz001 = null;
/*  76 */         String aae135 = null;
/*  77 */         NetInsureTerminat2DTO dto = new NetInsureTerminat2DTO();
/*  78 */         dto.setCheck(true);
/*  79 */         if (obj[0] != null) {
/*  80 */           dto.setCae001(obj[0].toString());
/*     */         } else {
/*  82 */           dto.setCae001("");
/*     */         } 
/*  84 */         if (obj[1] != null) {
/*  85 */           dto.setCae0005(obj[1].toString());
/*     */         } else {
/*  87 */           dto.setCae0005("");
/*     */         } 
/*  89 */         if (obj[2] != null) {
/*  90 */           dto.setEac001(obj[2].toString());
/*     */         } else {
/*  92 */           dto.setEac001("");
/*     */         } 
/*  94 */         if (obj[3] != null) {
/*  95 */           dto.setAac001(obj[3].toString());
/*     */         } else {
/*  97 */           dto.setAac001("");
/*     */         } 
/*  99 */         if (obj[4] != null) {
/* 100 */           dto.setAab001(obj[4].toString());
/*     */         } else {
/* 102 */           dto.setAab001("");
/*     */         } 
/* 104 */         if (obj[5] != null) {
/* 105 */           dto.setAab004(obj[5].toString());
/*     */         } else {
/* 107 */           dto.setAab004("");
/*     */         } 
/* 109 */         if (obj[6] != null) {
/* 110 */           dto.setAac003(obj[6].toString());
/*     */         } else {
/* 112 */           dto.setAac003("");
/*     */         } 
/* 114 */         if (obj[7] != null) {
/* 115 */           dto.setAae135(obj[7].toString());
/*     */         } else {
/* 117 */           dto.setAae135("");
/*     */         } 
/* 119 */         if (obj[8] != null) {
/* 120 */           dto.setAae035(obj[8].toString());
/*     */         } else {
/* 122 */           dto.setAae035("");
/*     */         } 
/* 124 */         if (obj[9] != null) {
/* 125 */           dto.setAae160(obj[9].toString());
/*     */         } else {
/* 127 */           dto.setAae160("");
/*     */         } 
/* 129 */         if (obj[10] != null) {
/* 130 */           dto.setAaz001(obj[10].toString());
/*     */         } else {
/* 132 */           dto.setAaz001("");
/*     */         } 
/* 134 */         bool = dto.isCheck();
/* 135 */         if (bool)
/* 136 */         { if (aac001_1.equals(dto.getAac001()))
/* 137 */           { dto.setError("浜哄憳閲嶅!");
/* 138 */             dto.setCae009("浜哄憳閲嶅!");
/* 139 */             dto.setCheck(false);
/* 140 */             dto.setFlag("1");
/* 141 */             rtList.add(dto); }
/*     */           else
/*     */           
/* 144 */           { aac001 = dto.getAac001();
/* 145 */             aaz001 = dto.getAaz001();
/* 146 */             aae135 = dto.getAae135();
/* 147 */             aac001_1 = dto.getAac001();
/* 148 */             String aae135_new = idCardManageBS.checkIdCard(aae135);
/* 149 */             if (aae135_new.equalsIgnoreCase("Error"))
/* 150 */             { dto.setError("韬唤璇佹湁璇?);
/* 151 */               dto.setCae009("韬唤璇佹湁璇?);
/* 152 */               dto.setCheck(false);
/* 153 */               dto.setFlag("1");
/* 154 */               rtList.add(dto); }
/*     */             else
/*     */             
/* 157 */             { String msg = bs.getError(aac001, aaz001, aae135_new);
/* 158 */               if (msg == "0") {
/* 159 */                 dto.setError("鏈崟浣嶆棤姝や汉");
/* 160 */                 dto.setCae009("鏈崟浣嶆棤姝や汉");
/* 161 */                 dto.setCheck(false);
/* 162 */                 dto.setFlag("1");
/* 163 */               } else if (msg == "1") {
/* 164 */                 dto.setError("宸茬粓姝?);
/* 165 */                 dto.setCae009("宸茬粓姝?);
/* 166 */                 dto.setCheck(false);
/* 167 */                 dto.setFlag("1");
/* 168 */               } else if (msg == "2") {
/* 169 */                 dto.setError("宸蹭腑鏂?);
/* 170 */                 dto.setCae009("宸蹭腑鏂?);
/* 171 */                 dto.setCheck(false);
/* 172 */                 dto.setFlag("1");
/* 173 */               } else if (msg == "3") {
/* 174 */                 dto.setError("姝や汉闇€绐楀彛鍔炵悊");
/* 175 */                 dto.setCae009("姝や汉闇€绐楀彛鍔炵悊");
/* 176 */                 dto.setCheck(false);
/* 177 */                 dto.setFlag("1");
/*     */               } else {
/* 179 */                 dto.setError("鍙互瀹℃牳锛?);
/* 180 */                 dto.setFlag("0");
/* 181 */                 dto.setCae009("");
/*     */               } 
/* 183 */               boolean flag = payBs.checkAac001(Long.valueOf(aac001), Long.valueOf(aaz001), syscal.getOpym());
/* 184 */               if (!flag) {
/* 185 */                 dto.setError("鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒");
/* 186 */                 dto.setCheck(false);
/* 187 */                 dto.setFlag("1");
/*     */                 
/* 189 */                 dto.setCae009("鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒");
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 196 */               if (dto.isCheck())
/* 197 */               { count++;
/* 198 */                 if (count > 100) {
/*     */                   break;
/*     */                 }
/* 201 */                 rtList.add(dto); }  }  }  } else { dto.setError(""); dto.setFlag(""); dto.setCae009(""); if (dto.isCheck()) { count++; if (count > 100) break;  rtList.add(dto); }
/*     */            }
/*     */       
/*     */       } 
/*     */     } 
/* 206 */     return rtList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save() throws AppException {
/* 211 */     List list = getPerInsuerTerminatInfo("", "", "");
/* 212 */     List list1 = getError(list);
/*     */     
/* 214 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 215 */     logDto.setAaa121("A40010");
/* 216 */     Long aaz002 = null;
/*     */     try {
/* 218 */       aaz002 = BusinessLogBS.initializeBusLog("A40010", "1");
/* 219 */     } catch (Exception e) {
/* 220 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 223 */     NetinsureterminatTwoBS bs = new NetinsureterminatTwoBS();
/* 224 */     bs.save(list1, aaz002);
/* 225 */     AuditManager.addAudit(aaz002);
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
/* 237 */     HBSession session = HBUtil.getHBSession();
/* 238 */     NetinsureterminatBS eventbs = new NetinsureterminatBS();
/* 239 */     Query query = session
/* 240 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 241 */     query.setLong("aaz002", aaz002.longValue());
/* 242 */     List<Aa50> listAa50 = query.list();
/* 243 */     if (listAa50.size() <= 0) {
/* 244 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 246 */     for (int i = 0; i < listAa50.size(); i++) {
/* 247 */       Aa50 aa50 = listAa50.get(i);
/* 248 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 249 */         eventbs.load(aa50.getAaz308());
/*     */       }
/* 251 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 252 */         eventbs.load1(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 255 */     eventbs.audit(aaz002);
/*     */ 
/*     */     
/* 258 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetInsureTerminatDTO dto) throws AppException {
/* 264 */     NetinsureterminatBS bs = new NetinsureterminatBS();
/* 265 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netinsureterminat2\NetInsureTerminatVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
