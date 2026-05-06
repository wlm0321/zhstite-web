/*     */ package WEB.com.insigma.siis.local.module.zxtxInterface;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.zxtxInterface.ZxtxInterfaceBS;
/*     */ import com.insigma.siis.local.module.zxtxInterface.ZxtxDTO;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class ZxtxVS
/*     */   extends VSSupport {
/*     */   public ZxtxDTO ZxtxPljkcx(String aab004) throws AppException {
/*  13 */     ZxtxDTO zxtxdto = new ZxtxDTO();
/*  14 */     System.out.println("------------------------------------");
/*  15 */     if (aab004 != null && !aab004.equals("")) {
/*  16 */       String url = "http://10.22.230.40:8080/checkBatch";
/*  17 */       JSONObject msg = new JSONObject();
/*  18 */       msg.accumulate("use", "鍗曚綅淇＄敤鏌ヨ");
/*  19 */       msg.accumulate("serviceid", "1");
/*  20 */       msg.accumulate("servicename", "鏌ヨ绀句繚鏂板鍗曚綅淇℃伅鎯呭喌");
/*  21 */       msg.accumulate("keyword", aab004);
/*  22 */       msg.accumulate("creditkey", "8CHNGADTUM7426R1");
/*  23 */       String fkcheckcode = "";
/*  24 */       String fkid = "";
/*     */       
/*  26 */       ZxtxInterfaceBS zxtxbs = new ZxtxInterfaceBS();
/*     */ 
/*     */       
/*  29 */       String responseMsg = ZxtxInterfaceBS.requestPost(url, msg, "5b98782552faff000bf15c282001a9090e79434e908bd6be48a25686");
/*  30 */       if ("".equals(responseMsg) || responseMsg == null) {
/*  31 */         throw new AppException("鏈敹鍒拌繑鍥炴姤鏂?");
/*     */       }
/*  33 */       System.out.println("鏂规硶鏁版嵁涓猴細" + responseMsg);
/*     */       
/*  35 */       JSONObject ojb = JSONObject.fromObject(responseMsg);
/*     */ 
/*     */       
/*  38 */       System.out.println(ojb.get("checkcode"));
/*  39 */       fkcheckcode = ojb.get("checkcode").toString();
/*  40 */       System.out.println(ojb.get("resultmsg"));
/*     */ 
/*     */       
/*  43 */       if (!ojb.get("checkcode").equals("error")) {
/*     */         
/*  45 */         JSONObject resultdatas = JSONObject.fromObject(ojb.get("resultdatas"));
/*     */         
/*  47 */         zxtxdto.setName(resultdatas.get("name").toString());
/*     */         
/*  49 */         zxtxdto.setUscc("缁熶竴绀句細淇＄敤浠ｇ爜锛? + resultdatas.get("uscc").toString());
/*     */         
/*  51 */         zxtxdto.setScore("淇＄敤璇勪环锛? + resultdatas.get("score") + "鍒嗭紝绛夌骇" + resultdatas.get("level"));
/*  52 */         zxtxdto.setRank("銆? + resultdatas.get("rank").toString());
/*  53 */         zxtxdto.setInfo(resultdatas.get("info").toString());
/*  54 */         zxtxdto.setUrl(resultdatas.get("url").toString());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  61 */         JSONArray datasarray = resultdatas.getJSONArray("datas");
/*  62 */         for (int i = 0; i < datasarray.size(); i++) {
/*  63 */           JSONObject datas = JSONObject.fromObject(datasarray.get(i));
/*  64 */           System.out.println(datas.get("name"));
/*  65 */           System.out.println(datas.get("count"));
/*  66 */           JSONArray rowsarray = datas.getJSONArray("rows");
/*  67 */           for (int k = 0; k < rowsarray.size(); k++) {
/*  68 */             JSONObject rows = JSONObject.fromObject(rowsarray.get(i));
/*  69 */             System.out.println(rows.get("name"));
/*  70 */             System.out.println(rows.get("value"));
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/*  75 */         JSONObject advice = JSONObject.fromObject(resultdatas.get("advice"));
/*  76 */         zxtxdto.setPolicyname(advice.get("policyname").toString());
/*     */ 
/*     */ 
/*     */         
/*  80 */         JSONArray measurearray = advice.getJSONArray("measure");
/*  81 */         for (int j = 0; j < measurearray.size(); j++) {
/*  82 */           JSONObject measure = JSONObject.fromObject(measurearray.get(j));
/*  83 */           if (j == 0) {
/*  84 */             fkid = measure.get("id").toString();
/*     */           }
/*  86 */           System.out.println(measure.get("id"));
/*  87 */           System.out.println(measure.get("name"));
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  92 */       Plhcfk(fkcheckcode, fkid);
/*     */     } 
/*     */ 
/*     */     
/*  96 */     return zxtxdto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void Plhcfk(String checkcode, String id) throws AppException {
/* 101 */     String url = "http://10.22.230.40:8080/checkBatchResult";
/* 102 */     JSONObject msg = new JSONObject();
/* 103 */     msg.accumulate("checkcode", checkcode);
/* 104 */     msg.accumulate("resultCode", id);
/* 105 */     System.out.println("------------------------------------");
/* 106 */     System.out.println(checkcode);
/* 107 */     System.out.println(id);
/*     */     
/* 109 */     ZxtxInterfaceBS zxtxbs = new ZxtxInterfaceBS();
/* 110 */     ZxtxDTO zxtxdto = new ZxtxDTO();
/*     */     
/* 112 */     String responseMsg = ZxtxInterfaceBS.requestPost(url, msg, "5b98782552faff000bf15c28a59a460e9735437ba982a85f0cc8d9e3");
/* 113 */     if ("".equals(responseMsg) || responseMsg == null) {
/* 114 */       throw new AppException("鏈敹鍒拌繑鍥炴姤鏂?");
/*     */     }
/* 116 */     System.out.println("鏂规硶鏁版嵁涓猴細" + responseMsg);
/*     */     
/* 118 */     JSONObject ojb = JSONObject.fromObject(responseMsg);
/*     */ 
/*     */ 
/*     */     
/* 122 */     System.out.println(ojb.get("checkcode"));
/* 123 */     System.out.println(ojb.get("resultmsg"));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\zxtxInterface\ZxtxVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
