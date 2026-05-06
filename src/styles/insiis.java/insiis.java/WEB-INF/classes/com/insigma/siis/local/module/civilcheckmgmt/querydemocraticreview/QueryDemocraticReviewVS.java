/*     */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.querydemocraticreview;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.democraticreview.DemocraticReviewBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea52;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.shujujiaohuan.Ftp;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.democraticreview.DemocraticReviewFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class QueryDemocraticReviewVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<TownCheckDTO> takeHK25(Long aac001) throws Exception {
/*  63 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     String str = "";
/*  67 */     if (aac001 != null && aac001.intValue() != -1) {
/*  68 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  70 */     CommonQueryBS query_person = new CommonQueryBS();
/*  71 */     query_person.setConnection(sess.connection());
/*     */     
/*  73 */     str = String.valueOf(str) + " and a.aae011 in (select username from sysuser where userid in(" + (new CivilUtil()).filterArea() + ")) ";
/*     */ 
/*     */     
/*  76 */     String sql = "select a.hkc001,a.aac001,d.aac003,d.aae135,f.hkc142,h.hkc602,decode(e.hkc053,'2',e.hkc037,c.hkc037) hkc037, b.hkc051, decode(e.hkc053,'2',e.hkc052,'') hkc052 , decode(e.hkc053,'2',e.hkc078,c.aae012) hkc078,decode(e.hkc053,'2',e.hkc079,to_char(c.aae217,'yyyy-mm-dd')) hkc079  from hk20 a,hkc4 b,hk20 c,ac01 d,(select * from hk07 where aae100='1') e,hk01 f ,hk25 g,ea52 h where a.hkc001=b.hkc001 and a.hkc001=c.hkc001(+) and a.hkc001=e.hkc001(+) and a.hkc001=f.hkc001(+)  and a.hkc001 = g.hkc001(+) and a.hkc001 = h.hkc001(+) and a.hkc053='1' and a.aac001=d.aac001 and ((b.hkc051='H10001' and b.hkc184='1' and g.functionid='6d08b47e354ade2512c25bd46888017c'and g.hkc312 = '1'and g.hkc313='0' and g.hkc314='1' and g.hkc184!='2' ) or (b.hkc051='H10004' and b.hkc184='2' and g.hkc312 = '1' and g.hkc313='0' and g.hkc314='1' ))" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  84 */       str;
/*  85 */     query_person.setQuerySQL(sql);
/*     */     
/*  87 */     Vector<?> vector_person = query_person.query();
/*  88 */     Iterator<?> iterator_person = vector_person.iterator();
/*  89 */     while (iterator_person.hasNext()) {
/*  90 */       HashMap tmp = (HashMap)iterator_person.next();
/*  91 */       TownCheckDTO dto = new TownCheckDTO();
/*  92 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  93 */       list.add(dto);
/*     */     } 
/*  95 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void Jxtxt() throws Exception {
/* 100 */     SimpleDateFormat df2 = new SimpleDateFormat("yyyyMMddHHmmss");
/* 101 */     Date date = new Date();
/* 102 */     String sys3 = df2.format(date).substring(2);
/* 103 */     String path = "/bea/MZ";
/* 104 */     File file = new File(path);
/* 105 */     file.mkdirs();
/* 106 */     Long time = Long.valueOf(0L);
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
/* 117 */     time = Long.valueOf(Long.parseLong(String.valueOf(sys3.substring(0, 4)) + "00000000"));
/*     */     
/* 119 */     Down("330411", time);
/* 120 */     Down("330402", time);
/* 121 */     Down("330403", time);
/* 122 */     readTXT(path, sys3);
/* 123 */     deleteDirectory(path);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void readTXT(String fileName, String time) throws Exception {
/* 129 */     File file = new File(fileName);
/*     */     
/* 131 */     String[] txts = file.list();
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     for (int i = 0; i < txts.length; i++) {
/*     */ 
/*     */       
/* 136 */       String encoding = "GBK";
/* 137 */       File file2 = new File(String.valueOf(fileName) + "/" + txts[i]);
/* 138 */       if (file2.isFile() && file2.exists() && file2.getName().indexOf("txt") > -1) {
/* 139 */         InputStreamReader read = new InputStreamReader(new FileInputStream(file2), encoding);
/* 140 */         String hkc601 = file2.toString().substring(file2.toString().length() - 16, file2.toString().length() - 4);
/* 141 */         BufferedReader bufferedReader = new BufferedReader(read);
/* 142 */         String lineTxt = null;
/* 143 */         while ((lineTxt = bufferedReader.readLine()) != null) {
/*     */ 
/*     */           
/* 146 */           String[] strs = lineTxt.replace("|", ",").split(",");
/* 147 */           String str1 = strs[0].substring(6);
/* 148 */           String str2 = strs[9];
/* 149 */           String str3 = strs[5];
/*     */ 
/*     */ 
/*     */           
/* 153 */           Ea52 ea52 = (Ea52)sess.createQuery("from Ea52 where hkc001 = " + str1).uniqueResult();
/* 154 */           if (ea52 != null) {
/* 155 */             Long hkc600 = ea52.getHkc600();
/* 156 */             if (Long.parseLong(hkc601) > hkc600.longValue()) {
/* 157 */               if (str3.equals("0") || str3.equals("")) {
/* 158 */                 ea52.setHkc602(Long.valueOf(Long.parseLong(str2)));
/* 159 */               } else if (str3.equals("1")) {
/* 160 */                 ea52.setHkc602(Long.valueOf(7L));
/*     */               } 
/* 162 */               ea52.setHkc601(hkc601);
/* 163 */               sess.saveOrUpdate(ea52);
/* 164 */               sess.flush();
/*     */             } 
/*     */           } 
/*     */         } 
/* 168 */         read.close();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void Down(String aab301, Long time) throws IOException {
/* 178 */     Ftp fu = new Ftp();
/* 179 */     fu.connectServer("172.17.13.140", 5607, aab301, "1", "/send");
/* 180 */     List<String> list = fu.download("/send");
/*     */ 
/*     */ 
/*     */     
/* 184 */     String localfile = "";
/* 185 */     String remotefile = "";
/*     */     
/* 187 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 189 */       String filename = list.get(i);
/*     */       
/* 191 */       if (filename.indexOf("txt") > -1) {
/* 192 */         Long a = Long.valueOf(Long.parseLong((new StringBuilder(String.valueOf(filename.substring(filename.length() - 16, filename.length() - 4)))).toString()));
/* 193 */         if (a.longValue() >= time.longValue()) {
/* 194 */           localfile = filename;
/* 195 */           remotefile = "/bea/MZ/" + localfile;
/* 196 */           fu.download(localfile, remotefile);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean deleteDirectory(String sPath) {
/* 205 */     if (!sPath.endsWith(File.separator)) {
/* 206 */       sPath = String.valueOf(sPath) + File.separator;
/*     */     }
/* 208 */     File dirFile = new File(sPath);
/*     */     
/* 210 */     if (!dirFile.exists() || !dirFile.isDirectory()) {
/* 211 */       return false;
/*     */     }
/* 213 */     boolean flag = true;
/*     */     
/* 215 */     File[] files = dirFile.listFiles();
/* 216 */     for (int i = 0; i < files.length; i++) {
/*     */       
/* 218 */       if (files[i].isFile()) {
/* 219 */         flag = deleteFile(files[i].getAbsolutePath());
/* 220 */         if (!flag)
/*     */           break; 
/*     */       } else {
/* 223 */         flag = deleteDirectory(files[i].getAbsolutePath());
/* 224 */         if (!flag)
/*     */           break; 
/*     */       } 
/* 227 */     }  if (!flag) return false;
/*     */     
/* 229 */     if (dirFile.delete()) {
/* 230 */       return true;
/*     */     }
/* 232 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean deleteFile(String sPath) {
/* 237 */     boolean flag = false;
/* 238 */     File file = new File(sPath);
/*     */     
/* 240 */     if (file.isFile() && file.exists()) {
/* 241 */       file.delete();
/* 242 */       flag = true;
/*     */     } 
/* 244 */     return flag;
/*     */   }
/*     */   
/*     */   public AlterInfoDTO checkPerson(Long hkc001) throws AppException {
/* 248 */     return (new DemocraticReviewBS()).checkPerson(hkc001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DemocraticReviewFormDTO drdto) throws AppException {
/* 256 */     Long aaz002 = BusinessLogBS.initializeBusLog("H10002", "2");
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
/* 272 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/* 273 */     JSONArray jList = JSONArray.fromObject(drdto.getHkc2Data());
/* 274 */     for (int i = 0; i < jList.size(); i++) {
/* 275 */       JSONObject jObj = jList.getJSONObject(i);
/* 276 */       HKC2DTO dto = new HKC2DTO();
/* 277 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 278 */       dto.setHkc023(jObj.getString("hkc023"));
/* 279 */       dto.setAae044(jObj.getString("aae044"));
/* 280 */       dto.setEac149(jObj.getString("eac149"));
/* 281 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/* 282 */       dto.setHkc025(jObj.getString("hkc025"));
/* 283 */       dto.setHkc026(jObj.getString("hkc026"));
/* 284 */       dto.setHkc027(jObj.getString("hkc027"));
/* 285 */       dto.setHkc028(jObj.getString("hkc028"));
/* 286 */       dto.setHkc029(jObj.getString("hkc029"));
/* 287 */       dto.setHkc030(jObj.getString("hkc030"));
/* 288 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/* 289 */       dto.setHkc032(jObj.getString("hkc032"));
/* 290 */       dto.setHkc033(jObj.getString("hkc033"));
/* 291 */       dto.setHkc034(jObj.getString("hkc034"));
/* 292 */       dto.setHkc072(jObj.getString("aae144"));
/* 293 */       dto.setHkc073(jObj.getString("hkc073"));
/* 294 */       dto.setHkc167(jObj.getString("hkc167"));
/* 295 */       dto.setHkc168(jObj.getString("hkc168"));
/* 296 */       dto.setAac011(jObj.getString("aac011"));
/* 297 */       items.add(dto);
/*     */     } 
/* 299 */     List<HK11DTO> items2 = new ArrayList<HK11DTO>();
/* 300 */     if (drdto.getHk11Data() != null && !drdto.getHk11Data().equals("")) {
/* 301 */       JSONArray jList2 = JSONArray.fromObject(drdto.getHk11Data());
/* 302 */       for (int j = 0; j < jList2.size(); j++) {
/* 303 */         JSONObject jObj = jList2.getJSONObject(j);
/* 304 */         HK11DTO dto = new HK11DTO();
/* 305 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK11");
/* 306 */         dto.setAaz308(aaz308);
/* 307 */         dto.setHkc001(drdto.getHkc001());
/* 308 */         dto.setHkc307(jObj.getString("hkc307"));
/* 309 */         dto.setHkc308(jObj.getString("hkc308"));
/* 310 */         dto.setHkc058(jObj.getString("hkc058"));
/* 311 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/* 312 */         items2.add(dto);
/*     */       } 
/*     */     } 
/* 315 */     List<HK12DTO> items3 = new ArrayList<HK12DTO>();
/* 316 */     if (drdto.getHk12Data() != null && !drdto.getHk12Data().equals("")) {
/* 317 */       JSONArray jList3 = JSONArray.fromObject(drdto.getHk12Data());
/* 318 */       for (int j = 0; j < jList3.size(); j++) {
/* 319 */         JSONObject jObj = jList3.getJSONObject(j);
/* 320 */         HK12DTO dto = new HK12DTO();
/* 321 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "HK12");
/* 322 */         dto.setAaz308(aaz308);
/* 323 */         dto.setHkc001(drdto.getHkc001());
/* 324 */         dto.setHkc060(jObj.getString("hkc060"));
/* 325 */         dto.setHkc061(jObj.getString("hkc061"));
/* 326 */         dto.setHkc062(jObj.getString("hkc062"));
/* 327 */         dto.setAae019(Double.valueOf(Double.parseDouble(jObj.getString("aae019").equals("") ? "0" : jObj.getString("aae019"))));
/* 328 */         items3.add(dto);
/*     */       } 
/*     */     } 
/* 331 */     DemocraticReviewBS bs = new DemocraticReviewBS();
/* 332 */     drdto.setHkc037((new CivilUtil()).takeUserArea());
/* 333 */     drdto.setAaz002(aaz002);
/* 334 */     drdto.setHkc051("H10002");
/* 335 */     drdto.setHkc037((new CivilUtil()).takeUserArea());
/* 336 */     bs.setItems(items);
/* 337 */     bs.setItems2(items2);
/* 338 */     bs.setItems3(items3);
/* 339 */     bs.save(drdto);
/*     */     
/* 341 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\querydemocraticreview\QueryDemocraticReviewVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
