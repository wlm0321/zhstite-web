/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.depbatchquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.module.dependantmgmt.depbatchquery.DepBatchQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.HashMap;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DepBatchQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public DepBatchQueryDTO depBatchQuery(String sql) throws AppException {
/* 31 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 32 */     DepBatchQueryDTO p = new DepBatchQueryDTO();
/* 33 */     for (int i = 0; i < hmLst.size(); i++) {
/* 34 */       HashMap hp = hmLst.get(i);
/*    */       
/* 36 */       CopyIgnoreProperty.copyHashMap(hp, p);
/*    */     } 
/*    */     
/* 39 */     return p;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DepBatchQueryDTO depBatchQuery1(String sql) throws AppException {
/* 46 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 47 */     DepBatchQueryDTO p = new DepBatchQueryDTO();
/* 48 */     for (int i = 0; i < hmLst.size(); i++) {
/* 49 */       HashMap hp = hmLst.get(i);
/*    */       
/* 51 */       CopyIgnoreProperty.copyHashMap(hp, p);
/*    */     } 
/*    */     
/* 54 */     return p;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\depbatchquery\DepBatchQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
