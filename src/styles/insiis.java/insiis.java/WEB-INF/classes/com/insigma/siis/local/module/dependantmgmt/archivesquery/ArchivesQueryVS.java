/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.archivesquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.dependant.bs.ArchivesQueryDTO;
/*    */ import com.insigma.siis.local.business.dependant.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.dependant.bs.DeadRelationDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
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
/*    */ public class ArchivesQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ArchivesQueryDTO retrieveArchives(Long aac001) throws AppException {
/* 28 */     return (new ArchivesQueryEventBS()).retrieveArchives(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<HistoryPayInfoDTO> retrieveHisPayInfoDetail(Long aac001, Long eaz047) throws AppException {
/* 38 */     return (new ArchivesQueryEventBS()).retrieveHisPayInfoDetail(aac001, eaz047);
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
/*    */   public PageQueryData retrieveHisPayInfo(Long aac001, String start, String limit) throws NumberFormatException, AppException {
/* 50 */     CommQueryBS bs = new CommQueryBS();
/* 51 */     String sql = "select t.aae002,t.aae145,m.eac064,m.aaa036,x.aaa037,m.aae019 from ac82 t,ac83 m,aa17 x where t.eae003 in ('90','91','92','93') and t.aac001=" + aac001 + " and t.eaz047=m.eaz047 and m.aaa036=x.aaa036 order by t.aae002,t.aae145,m.eac064,m.aaa036";
/* 52 */     return bs.query(sql, "SQL", (start == null) ? 0 : Integer.parseInt(start), Integer.parseInt(limit));
/*    */   }
/*    */ 
/*    */   
/*    */   public DeadRelationDTO retrieveDeadRelation(Long aac001) throws AppException {
/* 57 */     return (new ArchivesQueryEventBS()).retrieveDeadRelation(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\archivesquery\ArchivesQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
