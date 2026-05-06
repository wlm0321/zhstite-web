/*    */ package WEB.com.insigma.siis.local.module.civiladmin.civiladminaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminDTO;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAuditBS;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CivilAdminAuditVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CivilAdminDTO> getinfoforaudit(String aac001, String aae030, String aae100) throws AppException {
/* 21 */     CivilAuditBS bs = new CivilAuditBS();
/* 22 */     return bs.getInfoForAudit(aac001, aae030, aae100);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CivilAdminDTO civilauditdto) throws AppException {
/* 28 */     JSONArray jList = JSONArray.fromObject(civilauditdto.getGrid1Data());
/* 29 */     List<CivilAdminDTO> list = new ArrayList<CivilAdminDTO>();
/* 30 */     CivilAuditBS bs = new CivilAuditBS();
/* 31 */     for (int i = 0; i < jList.size(); i++) {
/* 32 */       JSONObject jObj = jList.getJSONObject(i);
/* 33 */       boolean checked = jObj.getBoolean("check");
/* 34 */       if (checked) {
/* 35 */         CivilAdminDTO dto = new CivilAdminDTO();
/* 36 */         dto.setEkz004(Long.valueOf(jObj.getLong("ekz004")));
/* 37 */         dto.setAac003(jObj.getString("aac003"));
/* 38 */         dto.setAae135(jObj.getString("aae135"));
/* 39 */         dto.setAkc021(jObj.getString("akc021"));
/* 40 */         dto.setEae020(jObj.getString("eae020"));
/* 41 */         dto.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 42 */         dto.setAae100(jObj.getString("aae100"));
/* 43 */         list.add(dto);
/*    */       } 
/*    */     } 
/* 46 */     bs.save(list);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civiladmin\civiladminaudit\CivilAdminAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
