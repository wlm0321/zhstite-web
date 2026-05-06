/*    */ package WEB.com.insigma.siis.local.module.fundcollection.jbpaymentdataimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.JBAccountImportBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.JBBaymentDataImportBS;
/*    */ import com.insigma.siis.local.module.fundcollection.jbpaymentdataimport.JBAccountInfoDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBBaymentDataImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<JBAccountInfoDTO> checkAccountInfoIsRight(String info) throws AppException {
/* 20 */     List<JBAccountInfoDTO> items = new ArrayList<JBAccountInfoDTO>();
/* 21 */     JSONArray jList = JSONArray.fromObject(info);
/* 22 */     for (int i = 0; i < jList.size(); i++) {
/* 23 */       JSONObject jObj = jList.getJSONObject(i);
/* 24 */       JBAccountInfoDTO dto = new JBAccountInfoDTO();
/* 25 */       if (jObj.containsKey("aac003")) {
/* 26 */         dto.setaac003(jObj.getString("aac003"));
/*    */       }
/* 28 */       if (jObj.containsKey("aaz289s")) {
/* 29 */         dto.setAaz289s(jObj.getString("aaz289s"));
/* 30 */         if (jObj.getString("aaz289s").equals("鏈€浣?)) {
/* 31 */           dto.setAaz289ss("1701");
/* 32 */           dto.setaaz289("1201");
/* 33 */         }  if (jObj.getString("aaz289s").equals("鏈€楂?)) {
/* 34 */           dto.setAaz289ss("1702");
/* 35 */           dto.setaaz289("1202");
/* 36 */         }  if (jObj.getString("aaz289s").equals("骞冲潎")) {
/* 37 */           dto.setAaz289ss("1703");
/* 38 */           dto.setaaz289("1203");
/* 39 */         }  if (jObj.getString("aaz289s").equals("鍥哄畾")) {
/* 40 */           dto.setAaz289ss("1704");
/* 41 */           dto.setaaz289("1204");
/*    */         } 
/* 43 */       }  if (jObj.containsKey("aae135")) {
/* 44 */         dto.setaae135(jObj.getString("aae135"));
/*    */       }
/* 46 */       if (jObj.containsKey("aac013")) {
/* 47 */         if (jObj.getString("aac013").equals("鍐滄潙"))
/* 48 */           dto.setaac013("3"); 
/* 49 */         if (jObj.getString("aac013").equals("鍩庨晣")) {
/* 50 */           dto.setaac013("2");
/*    */         }
/*    */       } 
/*    */       
/* 54 */       if (jObj.containsKey("aab001")) {
/* 55 */         dto.setaab001(jObj.getString("aab001"));
/*    */       }
/* 57 */       if (jObj.containsKey("eab009")) {
/* 58 */         dto.seteab009(jObj.getString("eab009"));
/*    */       }
/* 60 */       if (jObj.containsKey("eab030")) {
/* 61 */         dto.seteab030(jObj.getString("eab030"));
/*    */       }
/* 63 */       if (jObj.containsKey("aae058")) {
/* 64 */         dto.setaae058(jObj.getString("aae058"));
/*    */       }
/* 66 */       if (jObj.containsKey("aae003")) {
/* 67 */         dto.setaae003(jObj.getString("aae003"));
/*    */       }
/* 69 */       if (jObj.containsKey("aae079")) {
/* 70 */         dto.setaae079(jObj.getString("aae079"));
/*    */       }
/* 72 */       if (jObj.containsKey("jfxz")) {
/* 73 */         dto.setjfxz(jObj.getString("jfxz"));
/*    */       }
/* 75 */       items.add(dto);
/*    */     } 
/*    */     
/* 78 */     JBAccountImportBS jbAccountImportBS = new JBAccountImportBS();
/* 79 */     return jbAccountImportBS.checkAccountInfoIsRight(items);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(JBAccountInfoDTO dto) throws AppException {
/* 85 */     JBBaymentDataImportBS bs = new JBBaymentDataImportBS();
/* 86 */     bs.save(dto);
/*    */ 
/*    */ 
/*    */     
/* 90 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\jbpaymentdataimport\JBBaymentDataImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
