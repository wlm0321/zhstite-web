/*    */ package WEB.com.insigma.siis.local.module.common.sysdateparmmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.SysdateParammgmtDTO;
/*    */ import com.insigma.siis.local.business.common.bs.SysdateParammgmtEventBS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SysdateParammgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<SysdateParammgmtDTO> retriveSysdateParam(Long nd) throws AppException {
/* 26 */     return (new SysdateParammgmtEventBS()).retriveSysdateParam(nd);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(SysdateParammgmtDTO sysdateParammgmtDTO) throws AppException {
/* 37 */     String delData = sysdateParammgmtDTO.getDelData();
/* 38 */     List<String> delLst = new ArrayList<String>();
/* 39 */     if (delData != null && !delData.equals("")) {
/* 40 */       JSONArray jsonDelArray = JSONArray.fromObject(delData);
/* 41 */       for (int j = 0; j < jsonDelArray.size(); j++) {
/* 42 */         String aae002 = jsonDelArray.getString(j);
/* 43 */         delLst.add(aae002);
/*    */       } 
/*    */     } 
/*    */     
/* 47 */     String jsonstr = sysdateParammgmtDTO.getGridItemData();
/* 48 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 49 */     List<SysdateParammgmtDTO> ea04Lst = new ArrayList<SysdateParammgmtDTO>();
/* 50 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 51 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 52 */       SysdateParammgmtDTO newSysdateParammgmtDTO = new SysdateParammgmtDTO();
/* 53 */       String aae002 = jObj.getString("aae002");
/* 54 */       String eaz062 = jObj.getString("eaz062");
/* 55 */       String eaz063 = jObj.getString("eaz063");
/* 56 */       String eaz064 = jObj.getString("eaz064");
/* 57 */       String eaz065 = jObj.getString("eaz065");
/* 58 */       String eaz066 = jObj.getString("eaz066");
/* 59 */       String eaz067 = jObj.getString("eaz067");
/* 60 */       Long flag = Long.valueOf(jObj.getLong("flag"));
/* 61 */       newSysdateParammgmtDTO.setAae002(Long.valueOf(aae002));
/* 62 */       newSysdateParammgmtDTO.setEaz062(DateUtil.parseDate(eaz062));
/* 63 */       newSysdateParammgmtDTO.setEaz063(DateUtil.parseDate(eaz063));
/* 64 */       newSysdateParammgmtDTO.setEaz064(DateUtil.parseDate(eaz064));
/* 65 */       newSysdateParammgmtDTO.setEaz065(DateUtil.parseDate(eaz065));
/* 66 */       newSysdateParammgmtDTO.setEaz066(DateUtil.parseDate(eaz066));
/* 67 */       newSysdateParammgmtDTO.setEaz067(DateUtil.parseDate(eaz067));
/* 68 */       newSysdateParammgmtDTO.setFlag(flag);
/* 69 */       ea04Lst.add(newSysdateParammgmtDTO);
/*    */     } 
/*    */     
/* 72 */     SysdateParammgmtEventBS sysdateParammgmtEventBS = new SysdateParammgmtEventBS();
/* 73 */     sysdateParammgmtEventBS.setEa04ParamLst(ea04Lst);
/* 74 */     sysdateParammgmtEventBS.setDelLst(delLst);
/* 75 */     sysdateParammgmtEventBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\sysdateparmmgmt\SysdateParammgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
