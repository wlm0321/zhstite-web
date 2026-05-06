/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuStateDTO;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersonInsuState
/*    */   extends BSSupport
/*    */ {
/*    */   public List<PersonInsuStateDTO> get_PersonState(Long aaac001) throws AppException {
/* 23 */     HBSession session = HBUtil.getHBSession();
/* 24 */     String sql = "select /*+rule*/d.EAB001 ,c.AAE044,a.AAE140  ,decode(a.aac008,'2','渚涘吇',decode(b.aac031||a.eac070,'10','鍦ㄨ亴缂磋垂',decode(b.aac031||a.eac070,'12','閫€浼戠即璐?,decode(b.aac031||a.eac070,'31','鍦ㄨ亴涓柇','閫€浼戜笉缂磋垂')))) as aae141  from ac02 a,AC20 b,ae10 c,ab01 d  where a.AAZ159=  b.AAZ159  and b.aaz001 = c.AAZ001  and c.AAZ001 = d.AAZ001  and a.AAC008 in('1','2')  and b.AAC031 in('1')  and a.AAC001 = " + 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 32 */       aaac001 + 
/* 33 */       " union all " + 
/* 34 */       " select '','',a.AAE140 " + 
/* 35 */       " ,decode(a.aac008,'2','渚涘吇',decode(a.eac070,'0','鍦ㄨ亴涓柇','閫€浼戜腑鏂?)) as aae141 " + 
/* 36 */       " from ac02 a " + 
/* 37 */       " where a.AAC008 in('1','2') " + 
/* 38 */       " and not EXISTS (select 1 from ac20 where ac20.AAZ159 = a.AAZ159) " + 
/* 39 */       " and a.AAC001 = " + aaac001;
/* 40 */     CommonQueryBS query = new CommonQueryBS();
/* 41 */     query.setConnection(session.connection());
/* 42 */     query.setQuerySQL(sql);
/* 43 */     Vector<?> vector = query.query();
/* 44 */     Iterator<?> iterator = vector.iterator();
/* 45 */     List<PersonInsuStateDTO> pislst = new ArrayList<PersonInsuStateDTO>();
/* 46 */     if (iterator.hasNext()) {
/* 47 */       while (iterator.hasNext()) {
/* 48 */         PersonInsuStateDTO pisdto = new PersonInsuStateDTO();
/* 49 */         HashMap tmp = (HashMap)iterator.next();
/* 50 */         pisdto.setEab001(tmp.get("eab001").toString());
/* 51 */         pisdto.setAae044(tmp.get("aae044").toString());
/* 52 */         pisdto.setAae140(tmp.get("aae140").toString());
/* 53 */         pisdto.setAae141(tmp.get("aae141").toString());
/* 54 */         pislst.add(pisdto);
/*    */       } 
/*    */     }
/* 57 */     return pislst;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonInsuState.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
