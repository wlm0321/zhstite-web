/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.archivesquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArchivesQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 20 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ArchivesQueryDTO retrieveArchives(Long aac001) throws AppException {
/* 30 */     return (new ArchivesQueryEventBS()).retrieveArchives(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PageQueryData retrieveUnEMPHisPayInfo(Long aac001, String start, String limit) throws AppException {
/* 40 */     CommQueryBS bs = new CommQueryBS();
/* 41 */     String sql = "select t.aae002,t.aae145,m.eac064,sum(decode(m.aaa036,'500001',m.aae019,0)) syj,sum(decode(m.aaa036,'500002',m.aae019,0)) syylj,sum(m.aae019) ffze from ac82 t,ac83 m,aa17 x where t.eae003='50' and t.aac001=" + aac001 + " and t.eaz047=m.eaz047 and m.aaa036=x.aaa036 GROUP BY t.aae002,t.aae145,m.eac064 order by t.aae002,t.aae145,m.eac064";
/* 42 */     return bs.query(sql, "SQL", (start == null) ? 0 : Integer.parseInt(start), Integer.parseInt(limit));
/*    */   }
/*    */   
/*    */   public List<UnemploymentRegDTO> retrieveRegInfo(Long aac001) throws AppException {
/* 46 */     return (new ArchivesQueryEventBS()).retrieveRegInfo(aac001);
/*    */   }
/*    */   public List<UnemploymentBenefitDTO> retriveConfirmInfo(Long aac001) throws AppException {
/* 49 */     return (new ArchivesQueryEventBS()).retriveConfirmInfo(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\archivesquery\ArchivesQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
