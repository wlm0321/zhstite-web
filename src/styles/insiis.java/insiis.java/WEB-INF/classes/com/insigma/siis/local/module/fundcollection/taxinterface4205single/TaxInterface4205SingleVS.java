/*    */ package WEB.com.insigma.siis.local.module.fundcollection.taxinterface4205single;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.TAXParam;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.TaxInterface4205SingleBS;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.TaxDb03;
/*    */ import com.insigma.siis.local.module.fundcollection.taxinterface4205single.TaxInterface4205SingleDTO;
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
/*    */ public class TaxInterface4205SingleVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<TaxDb03> queryDb03(Long aae002, String aab001) throws AppException {
/* 24 */     return (new TaxInterface4205SingleBS()).queryTaxDb03(aae002, aab001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(TaxInterface4205SingleDTO dto) throws AppException {
/* 35 */     JSONArray jList = JSONArray.fromObject(dto.getDb03listData());
/* 36 */     TaxInterface4205SingleBS bs = new TaxInterface4205SingleBS();
/* 37 */     Long linkid = (new TAXParam()).getLinkid();
/* 38 */     for (int i = 0; i < jList.size(); i++) {
/* 39 */       JSONObject jObj = jList.getJSONObject(i);
/* 40 */       boolean checked = jObj.getBoolean("check");
/* 41 */       if (checked) {
/* 42 */         Long id = Long.valueOf(jObj.getLong("id"));
/* 43 */         bs.save(id, linkid);
/*    */       } 
/*    */     } 
/* 46 */     return linkid;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void send(Long linkid) throws AppException {
/* 56 */     (new TaxInterface4205SingleBS()).send(linkid);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\taxinterface4205single\TaxInterface4205SingleVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
