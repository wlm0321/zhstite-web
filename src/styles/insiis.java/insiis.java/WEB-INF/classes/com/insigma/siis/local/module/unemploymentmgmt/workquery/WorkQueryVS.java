/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.workquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.WorkQueryDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.WorkQueyBS;
/*    */ 
/*    */ 
/*    */ public class WorkQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 14 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */   
/*    */   public WorkQueryDTO personQuery(Long aac001, String aab003, String aab030, String workplace1, String aab020, String aab021, String aac004, String eab009, String aab019, String aac009, String cbsj, String cbsj_1, String tbsj, String tbsj_1, String aab001) throws AppException {
/* 18 */     WorkQueyBS bs = new WorkQueyBS();
/* 19 */     return bs.personQuery(aac001, aab003, aab030, workplace1, aab020, aab021, aac004, eab009, aab019, aac009, cbsj, cbsj_1, tbsj, tbsj_1, aab001);
/*    */   }
/*    */   
/*    */   public WorkQueryDTO CountQuery(Long aac001, String aab003, String aab030, String workplace1, String aab020, String aab021, String aac004, String eab009, String aab019, String aac009, String cbsj, String cbsj_1, String tbsj, String tbsj_1, String aab001) throws AppException {
/* 23 */     WorkQueyBS bs = new WorkQueyBS();
/* 24 */     return bs.CountQuery(aac001, aab003, aab030, workplace1, aab020, aab021, aac004, eab009, aab019, aac009, cbsj, cbsj_1, tbsj, tbsj_1, aab001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\workquery\WorkQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
