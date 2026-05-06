/*    */ package WEB.com.insigma.siis.local.module.civiladmin.civilinfoalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminDTO;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAlterBS;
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
/*    */ 
/*    */ public class CivilInfoAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CivilAdminDTO> getPersonCivilInfo(Long aac001) throws AppException {
/* 22 */     return (new CivilAlterBS()).getPersonCivilInfoForChange(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CivilAdminDTO civilauditdto) throws AppException {
/* 32 */     JSONArray jList = JSONArray.fromObject(civilauditdto.getGrid1Data());
/* 33 */     List<CivilAdminDTO> list = new ArrayList<CivilAdminDTO>();
/* 34 */     CivilAlterBS bs = new CivilAlterBS();
/* 35 */     for (int i = 0; i < jList.size(); i++) {
/* 36 */       JSONObject jObj = jList.getJSONObject(i);
/* 37 */       boolean checked = jObj.getBoolean("check");
/* 38 */       if (checked) {
/* 39 */         CivilAdminDTO dto = new CivilAdminDTO();
/* 40 */         dto.setEkz004(Long.valueOf(jObj.getLong("ekz004")));
/* 41 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 42 */         dto.setAkc021(jObj.getString("akc021"));
/* 43 */         dto.setEae020(jObj.getString("eae020"));
/* 44 */         dto.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 45 */         dto.setAae100(jObj.getString("aae100"));
/* 46 */         list.add(dto);
/*    */       } 
/*    */     } 
/* 49 */     bs.save(list);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civiladmin\civilinfoalter\CivilInfoAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
