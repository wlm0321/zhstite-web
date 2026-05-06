/*    */ package WEB.com.insigma.siis.local.module.retireesocializemanage.infoimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.bs.InfoImportBS;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.infoimport.InfoImportDto;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class InfoImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<InfoImportDto> contrastInfo(String grid1Data) throws AppException {
/* 16 */     List<InfoImportDto> lists2 = new ArrayList<InfoImportDto>();
/*    */     
/* 18 */     JSONArray jList = JSONArray.fromObject(grid1Data);
/* 19 */     for (int i = 0; i < jList.size(); i++) {
/* 20 */       JSONObject jObj = jList.getJSONObject(i);
/* 21 */       InfoImportDto list = new InfoImportDto();
/* 22 */       list.setAac003(jObj.getString("aac003"));
/* 23 */       list.setAae135(jObj.getString("aae135"));
/* 24 */       list.setEac001(jObj.getString("eac001"));
/* 25 */       lists2.add(list);
/*    */     } 
/* 27 */     InfoImportBS bs = new InfoImportBS();
/* 28 */     return bs.contrastInfo(lists2);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\retireesocializemanage\infoimport\InfoImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
