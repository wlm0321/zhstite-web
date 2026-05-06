/*     */ package WEB.com.insigma.siis.local.business.unionrescue.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.unionrescue.entity.Kc84;
/*     */ import com.insigma.siis.local.module.unionrescue.personimport.PersonImportDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class PersonImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<PersonImportDTO> check(Long aae001, String listData) throws AppException {
/*  31 */     List<PersonImportDTO> batchList = new ArrayList<PersonImportDTO>();
/*  32 */     JSONArray list = JSONArray.fromObject(listData);
/*  33 */     for (int i = 0; i < list.size(); i++) {
/*  34 */       JSONObject jObj = list.getJSONObject(i);
/*  35 */       boolean checked = jObj.getBoolean("check");
/*  36 */       if (checked) {
/*  37 */         PersonImportDTO dto = new PersonImportDTO();
/*  38 */         StringBuffer error = new StringBuffer();
/*  39 */         Long aac001 = null;
/*  40 */         dto.setCheck(Boolean.valueOf(true));
/*  41 */         dto.setNum(Long.valueOf(jObj.getLong("num")));
/*     */         
/*  43 */         if (jObj.containsKey("aac003")) {
/*  44 */           dto.setAac003(
/*  45 */               jObj.getString("aac003").replace(" ", "").replace("\n", "").replace("\\s", "").replace("\t", "").replace("\r", "").replace("銆€", "").replace("聽", "").replace(" ", ""));
/*     */         } else {
/*  47 */           error.append("濮撳悕涓嶈兘涓虹┖!");
/*  48 */           dto.setCheck(Boolean.valueOf(false));
/*  49 */           dto.setError(error.toString());
/*  50 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  53 */         if (jObj.containsKey("aae135")) {
/*  54 */           dto.setAae135(
/*  55 */               jObj.getString("aae135").replace(" ", "").replace("\n", "").replace("\\s", "").replace("\t", "").replace("\r", "").replace("銆€", "").replace("聽", "").replace(" ", "").toUpperCase());
/*     */         } else {
/*  57 */           error.append("璇佷欢鍙风爜涓嶈兘涓虹┖!");
/*  58 */           dto.setCheck(Boolean.valueOf(false));
/*  59 */           dto.setError(error.toString());
/*  60 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  63 */         if (jObj.containsKey("aab004")) {
/*  64 */           dto.setAab004(jObj.getString("aab004"));
/*     */         } else {
/*  66 */           error.append("宸ヤ綔鍗曚綅涓嶈兘涓虹┖!");
/*  67 */           dto.setCheck(Boolean.valueOf(false));
/*  68 */           dto.setError(error.toString());
/*  69 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  72 */         if (jObj.containsKey("aae013")) {
/*  73 */           dto.setAae013(jObj.getString("aae013"));
/*     */         } else {
/*  75 */           dto.setAae013("");
/*     */         } 
/*     */         
/*  78 */         Query query1 = HBUtil.getHBSession().createQuery("from Ac01 where aae135=:aae135 and aac003=:aac003 ");
/*  79 */         query1.setString("aae135", dto.getAae135());
/*  80 */         query1.setString("aac003", dto.getAac003());
/*  81 */         List<Ac01> list1 = query1.list();
/*  82 */         if (list1 != null && !list1.isEmpty() && list1.size() == 1)
/*  83 */         { dto.setAac001(((Ac01)list1.get(0)).getAac001());
/*  84 */           aac001 = ((Ac01)list1.get(0)).getAac001();
/*  85 */           String aac004 = ((Ac01)list1.get(0)).getAac004();
/*  86 */           String aaa029 = ((Ac01)list1.get(0)).getAaa029();
/*  87 */           if (!aaa029.equals("1"))
/*  88 */           { dto.setCheck(Boolean.valueOf(false));
/*  89 */             dto.setError("闈炶韩浠借瘉鐧昏浜哄憳璇疯嚦浜哄憳缁存姢妯″潡鎿嶄綔!");
/*  90 */             batchList.add(dto);
/*     */              }
/*     */           
/*  93 */           else if (!aac004.equals("1") && !aac004.equals("2"))
/*  94 */           { dto.setCheck(Boolean.valueOf(false));
/*  95 */             dto.setError("璇ヤ汉鍛樻€у埆鏈煡锛岃鑷充汉鍛樼淮鎶ゆā鍧楁搷浣?");
/*  96 */             batchList.add(dto);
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
/*     */              }
/*     */           
/*     */           else
/*     */           
/*     */           { 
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
/* 127 */             Query query2 = HBUtil.getHBSession().createQuery("from Kc84 where Aac001=:aac001 and aae001=:aae001 and aae100='1' ");
/* 128 */             query2.setLong("aac001", aac001.longValue());
/* 129 */             query2.setLong("aae001", aae001.longValue());
/* 130 */             List<Kc84> list2 = query2.list();
/* 131 */             if (list2.size() > 0)
/* 132 */             { error.append("璇ヤ汉鍛? + aae001 + "骞村害鍦ㄥ尰淇濈郴缁熼噷宸插瓨鍦ㄥ伐浼氫簰鍔╀汉鍛樹俊鎭?");
/* 133 */               dto.setCheck(Boolean.valueOf(false));
/* 134 */               dto.setError(error.toString());
/* 135 */               batchList.add(dto); }
/*     */             
/*     */             else
/*     */             
/* 139 */             { batchList.add(dto); }  }  } else if (list1 != null && !list1.isEmpty() && list1.size() > 1) { dto.setCheck(Boolean.valueOf(false)); dto.setError("濮撳悕:" + jObj.getString("aac003") + ",璇佷欢鍙风爜:<" + jObj.getString("aae135") + ">鍦ㄥ尰淇濈郴缁熶腑瀛樺湪澶氭潯浜哄憳淇℃伅!"); batchList.add(dto); } else { error.append("濮撳悕:" + jObj.getString("aac003") + ",璇佷欢鍙风爜:<" + jObj.getString("aae135") + ">鍦ㄥ尰淇濈郴缁熶腑涓嶅瓨鍦ㄤ汉鍛樹俊鎭?"); dto.setCheck(Boolean.valueOf(false)); dto.setError(error.toString()); batchList.add(dto); }
/*     */       
/*     */       } 
/* 142 */     }  return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(PersonImportDTO dto) throws AppException {
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     List<Kc84> list = DateFactory.JsonOne(Kc84.class, dto.getGrid1Data(), null);
/* 149 */     for (int i = 0; i < list.size(); i++) {
/* 150 */       ((Kc84)list.get(i)).setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 151 */       ((Kc84)list.get(i)).setAab301(dto.getAab301());
/* 152 */       ((Kc84)list.get(i)).setAae001(dto.getAae001());
/* 153 */       ((Kc84)list.get(i)).setAae030(Long.valueOf(Long.parseLong(dto.getAae001() + "0101")));
/* 154 */       ((Kc84)list.get(i)).setAae031(Long.valueOf(Long.parseLong(dto.getAae001() + "1231")));
/* 155 */       ((Kc84)list.get(i)).setEac184("0");
/* 156 */       ((Kc84)list.get(i)).setAae100("1");
/* 157 */       ((Kc84)list.get(i)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 158 */       ((Kc84)list.get(i)).setAae036(HBUtil.getSysdate());
/* 159 */       sess.save(list.get(i));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unionrescue\bs\PersonImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
