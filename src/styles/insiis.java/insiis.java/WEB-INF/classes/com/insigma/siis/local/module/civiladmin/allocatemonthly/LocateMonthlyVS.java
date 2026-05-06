/*    */ package WEB.com.insigma.siis.local.module.civiladmin.allocatemonthly;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAllocateMonthlyBS;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.MonthlyDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import java.sql.SQLException;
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
/*    */ 
/*    */ 
/*    */ public class LocateMonthlyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> getmonthdata(MonthlyDTO amdto) throws AppException {
/* 29 */     CivilAllocateMonthlyBS ambs = new CivilAllocateMonthlyBS();
/* 30 */     return ambs.queryInfo(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MonthlyDTO dto) throws AppException, SQLException {
/* 42 */     Long aaz002, aaz308, aaz107 = null;
/* 43 */     String aka030 = null;
/* 44 */     Long aae030 = null;
/* 45 */     Long aae031 = null;
/*    */     try {
/* 47 */       aaz002 = BusinessLogBS.initializeBusLog("K10058", "2");
/* 48 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KFI1");
/* 49 */     } catch (Exception e) {
/* 50 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 52 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 53 */     for (int i = 0; i < jList.size(); i++) {
/* 54 */       JSONObject jObj = jList.getJSONObject(i);
/* 55 */       boolean checked = jObj.getBoolean("check");
/* 56 */       if (checked) {
/* 57 */         MonthlyDTO monthlydto = new MonthlyDTO();
/* 58 */         monthlydto.setAaz002(aaz002);
/* 59 */         monthlydto.setAaz308(aaz308);
/* 60 */         aaz107 = Long.valueOf(jObj.getLong("aaz107"));
/* 61 */         aae031 = Long.valueOf(jObj.getLong("aae031"));
/* 62 */         aae030 = Long.valueOf(jObj.getLong("aae030"));
/* 63 */         aka030 = jObj.getString("aka030");
/* 64 */         monthlydto.setAka030(jObj.getString("aka030"));
/* 65 */         monthlydto.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 66 */         monthlydto.setAae031(Long.valueOf(jObj.getLong("aae031")));
/* 67 */         monthlydto.setAaz107(aaz107);
/* 68 */         CivilAllocateMonthlyBS bs = new CivilAllocateMonthlyBS();
/* 69 */         bs.save(monthlydto);
/*    */       } 
/*    */     } 
/* 72 */     PrintManager.addBillPrint("YW03010028", "", "AAE030 " + aae030 + " AAE031 " + aae031 + "  AKA030 " + aka030 + " AAZ107 " + aaz107, true, 1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civiladmin\allocatemonthly\LocateMonthlyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
