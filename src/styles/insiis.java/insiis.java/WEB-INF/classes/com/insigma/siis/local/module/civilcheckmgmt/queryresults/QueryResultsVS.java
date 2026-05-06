/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.queryresults;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.queryresults.QueryResultsBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.QueryInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*    */ import java.util.List;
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
/*    */ public class QueryResultsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public AlterInfoDTO checkPerson(Long aac001, Long hkc001) throws AppException {
/* 27 */     return (new QueryResultsBS()).checkPerson(aac001, hkc001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AlterInfoDTO checkPersonHD(Long aac001, Long hkc001) throws AppException {
/* 37 */     return (new QueryResultsBS()).checkPersonHD(hkc001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String takeHkc001(Long aac001) throws AppException {
/* 47 */     HBSession session = HBUtil.getHBSession();
/* 48 */     Object hkc001 = session.createSQLQuery("select hkc001 from Hk01 where aac001=" + aac001 + " and aae100='1'").uniqueResult().toString();
/* 49 */     if (hkc001 == null) {
/* 50 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鐢宠淇℃伅锛?);
/*    */     }
/* 52 */     return hkc001.toString();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<QueryInfoDTO> queryInfo(InterfaceQueryDTO dto) throws AppException {
/* 63 */     CivilUtil cu = new CivilUtil();
/* 64 */     String flag = dto.getFlag();
/* 65 */     if (flag != null && flag.equals("1")) {
/* 66 */       cu.takeInterface(dto);
/*    */     }
/* 68 */     return cu.queryInfo(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\queryresults\QueryResultsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
